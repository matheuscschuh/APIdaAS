package API.AS.APIdaAS.dto;

public record CreateUserDto(
        String username,
        String email,
        String password
) {}