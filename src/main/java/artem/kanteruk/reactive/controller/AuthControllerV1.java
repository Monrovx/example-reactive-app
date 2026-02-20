package artem.kanteruk.reactive.controller;

import artem.kanteruk.reactive.dto.AuthRequestDto;
import artem.kanteruk.reactive.dto.AuthResponseDto;
import artem.kanteruk.reactive.dto.UserDto;
import artem.kanteruk.reactive.entity.UserEntity;
import artem.kanteruk.reactive.mapper.UserMapper;
import artem.kanteruk.reactive.security.CustomPrincipal;
import artem.kanteruk.reactive.security.SecurityService;
import artem.kanteruk.reactive.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthControllerV1 {

    private final SecurityService securityService;
    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping("/register")
    public Mono<UserDto> register(@RequestBody UserDto userDto) {
        UserEntity entity = userMapper.toEntity(userDto);
        return userService.registerUser(entity).map(userMapper::toDto);
    }

    @PostMapping("/login")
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
    public Mono<UserDto> getUserInfo(Authentication authentication) {
        CustomPrincipal principal = (CustomPrincipal) authentication.getPrincipal();
        return userService.getUserById(principal.getId()).map(userMapper::toDto);
    }
}
