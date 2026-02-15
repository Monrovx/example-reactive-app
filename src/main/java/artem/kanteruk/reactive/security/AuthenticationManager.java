package artem.kanteruk.reactive.security;

import artem.kanteruk.reactive.entity.UserEntity;
import artem.kanteruk.reactive.exception.UnauthorizedException;
import artem.kanteruk.reactive.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class AuthenticationManager implements ReactiveAuthenticationManager {

    private final UserService userService;

    @Override
    public Mono<Authentication> authenticate(Authentication authentication) {
        CustomPrincipal principal = (CustomPrincipal) authentication.getPrincipal();
        return userService.getUserById(principal.getId()).filter(UserEntity::isEnabled)
                .switchIfEmpty(Mono.error(new UnauthorizedException("User not found")))
                .flatMap(userEntity -> Mono.just(authentication));
    }
}
