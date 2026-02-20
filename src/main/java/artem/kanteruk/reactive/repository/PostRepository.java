package artem.kanteruk.reactive.repository;

import artem.kanteruk.reactive.entity.PostEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface PostRepository extends R2dbcRepository<PostEntity, UUID> {

    Mono<PostEntity> updateByPostId(UUID postId, PostEntity post);

    Flux<PostEntity> findAllByAuthorId(Long authorId);
}
