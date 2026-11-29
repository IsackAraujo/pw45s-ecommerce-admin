package br.edu.utfpr.pb.pw45s.server.service;

import br.edu.utfpr.pb.pw45s.server.dto.UserAdminDTO;
import br.edu.utfpr.pb.pw45s.server.dto.UserAdminUpdateDTO;
import br.edu.utfpr.pb.pw45s.server.error.BusinessException;
import br.edu.utfpr.pb.pw45s.server.error.NotFoundException;
import br.edu.utfpr.pb.pw45s.server.model.AuthProvider;
import br.edu.utfpr.pb.pw45s.server.model.Authority;
import br.edu.utfpr.pb.pw45s.server.model.User;
import br.edu.utfpr.pb.pw45s.server.repository.AuthorityRepository;
import br.edu.utfpr.pb.pw45s.server.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@Slf4j
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthorityRepository authorityRepository;
    private final EmailService emailService;

    public UserService(UserRepository userRepository, AuthorityRepository authorityRepository,
                       EmailService emailService) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.authorityRepository = authorityRepository;
        this.emailService = emailService;
    }

    public void save(User user) {
        if (userRepository.findUserByUsername(user.getUsername()) != null) {
            throw new BusinessException("Já existe um usuário com esse login.");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setProvider(AuthProvider.local);
        user.setAtivo(false);
        user.setUserAuthorities(new HashSet<>());
        this.userRepository.save(user);
        log.info("Novo usuário cadastrado: {} (aguardando ativação)", user.getUsername());
    }

    @Transactional(readOnly = true)
    public Page<UserAdminDTO> findAll(Pageable pageable) {
        return userRepository.findAll(pageable).map(UserAdminDTO::new);
    }

    @Transactional
    public UserAdminDTO updateAccess(Long id, UserAdminUpdateDTO dto, String adminUsername) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado."));

        if (user.getUsername().equals(adminUsername) && !dto.getAtivo()) {
            throw new BusinessException("Você não pode desativar o seu próprio usuário.");
        }

        if (dto.getPerfil() != null) {
            Authority authority = authorityRepository.findByAuthority("ROLE_" + dto.getPerfil());
            if (authority == null) {
                throw new BusinessException("Perfil inválido.");
            }
            Set<Authority> authorities = new HashSet<>();
            authorities.add(authority);
            user.setUserAuthorities(authorities);
        }

        if (dto.getAtivo() && user.getUserAuthorities().isEmpty()) {
            throw new BusinessException("Defina um perfil antes de ativar o usuário.");
        }

        boolean wasActive = user.isAtivo();
        user.setAtivo(dto.getAtivo());
        userRepository.save(user);
        log.info("Usuário {} atualizado por {}: ativo={}, perfil={}",
                user.getUsername(), adminUsername, dto.getAtivo(), dto.getPerfil());

        UserAdminDTO result = new UserAdminDTO(user);
        if (!wasActive && dto.getAtivo()) {
            emailService.sendAccountActivated(user, result.getPerfil());
        }
        return result;
    }
}
