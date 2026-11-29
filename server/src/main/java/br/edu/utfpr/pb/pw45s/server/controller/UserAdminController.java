package br.edu.utfpr.pb.pw45s.server.controller;

import br.edu.utfpr.pb.pw45s.server.dto.UserAdminDTO;
import br.edu.utfpr.pb.pw45s.server.dto.UserAdminUpdateDTO;
import br.edu.utfpr.pb.pw45s.server.service.UserService;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("admin/users")
public class UserAdminController {

    private final UserService userService;

    public UserAdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<PagedModel<UserAdminDTO>> findAll(
            @ParameterObject @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return ResponseEntity.ok(new PagedModel<>(userService.findAll(pageable)));
    }

    @PutMapping("{id}")
    public ResponseEntity<UserAdminDTO> update(@PathVariable Long id,
                                               @RequestBody @Valid UserAdminUpdateDTO dto,
                                               Principal principal) {
        return ResponseEntity.ok(userService.updateAccess(id, dto, principal.getName()));
    }
}
