package dto.request;

import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class CreateTokenDTO {
    private String username;
    private String password;
}
