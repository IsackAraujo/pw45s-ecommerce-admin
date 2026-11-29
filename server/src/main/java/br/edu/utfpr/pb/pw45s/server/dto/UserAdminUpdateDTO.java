package br.edu.utfpr.pb.pw45s.server.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserAdminUpdateDTO {

    @NotNull
    private Boolean ativo;

    @Pattern(regexp = "ADMIN|OPERADOR|VISUALIZADOR")
    private String perfil;
}
