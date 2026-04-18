package artem.kanteruk.reactive.service;

import artem.kanteruk.reactive.dto.PostDto;
import artem.kanteruk.reactive.entity.PostEntity;
import artem.kanteruk.reactive.mapper.PostMapper;
import artem.kanteruk.reactive.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContentService {
    private final PostRepository postRepository;
    private final PostMapper postMapper;

    public Mono<PostDto> addPost(Long userId, PostDto postDto) {
        return Mono.just(postDto.toBuilder().createdAt(LocalDateTime.now()).build())
                .flatMap(it -> postRepository.save(
                        PostEntity.builder()
                                .title(it.getTitle())
                                .content(it.getContent())
                                .tags(it.getTags())
                                .authorId(userId)
                                .build())
                ).map(it -> {
                    it.getContent();
                 return postMapper.toDto(it);
                })
                .doOnSuccess(post -> log.info("Post with id - {} created successful", post.getId()));
    }

    public Mono<Integer> updatePost(Long userId, PostDto postDto) {
        return Mono.just(postDto.toBuilder().createdAt(LocalDateTime.now()).build())
                .flatMap(it -> postRepository.updateByPostId(
                        postDto.getId(),
                        PostEntity.builder()
                                .title(it.getTitle())
                                .content(it.getContent())
                                .tags(it.getTags())
                                .authorId(userId)
                                .build())
                )
                .doOnSuccess(updatedCount -> log.info("{} posts are updated successful", updatedCount));
    }

    public Mono<UUID> deletePost(UUID postId) {
        return postRepository.deleteById(postId)
                .thenReturn(postId)
                .doOnSuccess(post -> log.info("Post with id - {} deleted successful", postId));
    }

    public Flux<PostDto> getAllPostsForUser(Long userId) {
        return postRepository.findAllByAuthorId(userId)
                .map(postMapper::toDto)
                .doFinally(signalType -> log.info("Received all posts for user with id - {}", userId));
    }
}