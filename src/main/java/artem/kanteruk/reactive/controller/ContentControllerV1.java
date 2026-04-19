package artem.kanteruk.reactive.controller;

import artem.kanteruk.reactive.dto.ErrorMessageDto;
import artem.kanteruk.reactive.dto.PostDto;
import artem.kanteruk.reactive.security.CustomPrincipal;
import artem.kanteruk.reactive.service.ContentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/v1/content")
@RequiredArgsConstructor
@Tag(name = "Post manager", description = "Api for users posts managing")
public class ContentControllerV1 {
    private final ContentService contentService;

    @PostMapping("/post/add")
    @Operation(summary = "Add post from user", security = @SecurityRequirement(name = "jwt-auth"),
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
    public Mono<PostDto> addPost(@RequestBody PostDto postDto, Authentication authentication) {
        CustomPrincipal principal = (CustomPrincipal) authentication.getPrincipal();
        return contentService.addPost(principal.getId(), postDto);
    }

    @GetMapping("/post/all")
    @Operation(summary = "Add post from user", security = @SecurityRequirement(name = "jwt-auth"),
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
    public Flux<PostDto> getAllPosts(Authentication authentication) {
        CustomPrincipal principal = (CustomPrincipal) authentication.getPrincipal();
        return contentService.getAllPostsForUser(principal.getId());
    }

    @PutMapping("/post/update")
    @Operation(summary = "Update post", security = @SecurityRequirement(name = "jwt-auth"),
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
    public Mono<Integer> updatePost(@RequestBody PostDto postDto, Authentication authentication) {
        CustomPrincipal principal = (CustomPrincipal) authentication.getPrincipal();
        return contentService.updatePost(principal.getId(), postDto);
    }

    @DeleteMapping("/post/{postId}")
    @Operation(summary = "Delete post", security = @SecurityRequirement(name = "jwt-auth"),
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
    public Mono<UUID> deletePost(@PathVariable("postId") String postId) {
        return contentService.deletePost(UUID.fromString(postId));
    }
}
