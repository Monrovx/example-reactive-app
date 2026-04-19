package artem.kanteruk.reactive.controller;

import artem.kanteruk.reactive.dto.AuthRequestDto;
import artem.kanteruk.reactive.dto.AuthResponseDto;
import artem.kanteruk.reactive.dto.ErrorMessageDto;
import artem.kanteruk.reactive.dto.UserDto;
import artem.kanteruk.reactive.entity.UserEntity;
import artem.kanteruk.reactive.mapper.UserMapper;
import artem.kanteruk.reactive.security.CustomPrincipal;
import artem.kanteruk.reactive.security.SecurityService;
import artem.kanteruk.reactive.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/auth")
@Tag(name = "User manager", description = "Api for users managing")
public class AuthControllerV1 {

    private final SecurityService securityService;
    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping("/register")
    @Operation(summary = "Register user", security = @SecurityRequirement(name = "jwt-auth"),
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400",
                            content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
                    @ApiResponse(responseCode = "401",
                            content = @Content(schema = @Schema(hidden = true))),
                    @ApiResponse(responseCode = "403",
                            content = @Content(schema = @Schema(hidden = true))),
                    @ApiResponse(responseCode = "404",
                            content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
                    @ApiResponse(responseCode = "500",
                            content = @Content(schema = @Schema(implementation = ErrorMessageDto.class)))
            })
    public Mono<UserDto> register(@RequestBody UserDto userDto) {
        UserEntity entity = userMapper.toEntity(userDto);
        return userService.registerUser(entity).map(userMapper::toDto);
    }

    @PostMapping("/login")
    @Operation(summary = "Login user and get token", security = @SecurityRequirement(name = "jwt-auth"),
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400",
                            content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
                    @ApiResponse(responseCode = "401",
                            content = @Content(schema = @Schema(hidden = true))),
                    @ApiResponse(responseCode = "403",
                            content = @Content(schema = @Schema(hidden = true))),
                    @ApiResponse(responseCode = "404",
                            content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
                    @ApiResponse(responseCode = "500",
                            content = @Content(schema = @Schema(implementation = ErrorMessageDto.class)))
            })
    public Mono<AuthResponseDto> login(@RequestBody AuthRequestDto requestDto) {
        return securityService.authenticate(requestDto.getUsername(), requestDto.getPassword())
                .flatMap(tokenDetails -> Mono.just(
                        AuthResponseDto.builder()
                                .token(tokenDetails.getToken())
                                .userId(tokenDetails.getUserId())
                                .issuedAt(tokenDetails.getIssuedAt())
                                .expiresAt(tokenDetails.getExpiresAt())
                                .build()
                        ));
    }

    @GetMapping("/info")
    @Operation(summary = "Receive user info", security = @SecurityRequirement(name = "jwt-auth"),
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400",
                            content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
                    @ApiResponse(responseCode = "401",
                            content = @Content(schema = @Schema(hidden = true))),
                    @ApiResponse(responseCode = "403",
                            content = @Content(schema = @Schema(hidden = true))),
                    @ApiResponse(responseCode = "404",
                            content = @Content(schema = @Schema(implementation = ErrorMessageDto.class))),
                    @ApiResponse(responseCode = "500",
                            content = @Content(schema = @Schema(implementation = ErrorMessageDto.class)))
            })
    public Mono<UserDto> getUserInfo(Authentication authentication) {
        CustomPrincipal principal = (CustomPrincipal) authentication.getPrincipal();
        return userService.getUserById(principal.getId()).map(userMapper::toDto);
    }
}
