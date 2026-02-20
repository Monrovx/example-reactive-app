package artem.kanteruk.reactive.controller;

import artem.kanteruk.reactive.dto.PostDto;
import artem.kanteruk.reactive.security.CustomPrincipal;
import artem.kanteruk.reactive.service.ContentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/content")
@RequiredArgsConstructor
public class ContentControllerV1 {
    private final ContentService contentService;

    @PostMapping("/post/add")
    public Mono<PostDto> addPost(@RequestBody PostDto postDto, Authentication authentication) {
        CustomPrincipal principal = (CustomPrincipal) authentication.getPrincipal();
        return contentService.addPost(principal.getId(), postDto);
    }

    @GetMapping("/post/all")
    public Flux<PostDto> getAllPosts(Authentication authentication) {
        CustomPrincipal principal = (CustomPrincipal) authentication.getPrincipal();
        return contentService.getAllPostsForUser(principal.getId());
    }

    @PutMapping("/post/update")
    public Mono<PostDto> updatePost(@RequestBody PostDto postDto, Authentication authentication) {
        CustomPrincipal principal = (CustomPrincipal) authentication.getPrincipal();
        return contentService.updatePost(principal.getId(), postDto);
    }

    @DeleteMapping("/post/{postId}")
    public Mono<UUID> deletePost(@PathVariable("postId") String postId) {
        return contentService.deletePost(UUID.fromString(postId));
    }
}
