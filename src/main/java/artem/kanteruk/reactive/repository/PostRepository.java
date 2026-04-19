package artem.kanteruk.reactive.repository;

import artem.kanteruk.reactive.entity.PostEntity;
import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.data.repository.query.Param;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface PostRepository extends R2dbcRepository<PostEntity, UUID> {

    @Modifying
    @Query("UPDATE posts SET title = :#{#post.title}, content = :#{#post.content} " +
            "WHERE post_id = :#{#post.postId} AND author_id = :#{#post.authorId}")
    Mono<Integer> updateByPostId(@Param("post") PostEntity post);

    @Query("SELECT * FROM posts WHERE author_id = :authorId ORDER BY created_at DESC ")
    Flux<PostEntity> findAllByAuthorId(@Param("authorId") Long authorId);
}
