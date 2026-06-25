package rajeev.binary.teams.user.dto.adduser;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddUserDto {

    @NotBlank(message="email cannot be null")
    @Email(message = "must be email")
    private String email;

    @NotNull(message="workspaceId cannot be null")
    private Long workspaceId;

    @NotNull(message="roleId cannot be null")
    private Long roleId;

}
