package br.edu.utfpr.pb.pw45s.server.dto;

import br.edu.utfpr.pb.pw45s.server.model.Authority;
import br.edu.utfpr.pb.pw45s.server.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserAdminDTO {

    private Long id;
    private String username;
    private String displayName;
    private String email;
    private boolean ativo;
    private String perfil;

    public UserAdminDTO(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.displayName = user.getDisplayName();
        this.email = user.getEmail();
        this.ativo = user.isAtivo();
        if (user.getUserAuthorities() != null) {
            for (Authority authority : user.getUserAuthorities()) {
                this.perfil = authority.getAuthority().replace("ROLE_", "");
            }
        }
    }
}
