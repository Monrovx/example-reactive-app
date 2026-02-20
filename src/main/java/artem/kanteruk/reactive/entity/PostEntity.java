package artem.kanteruk.reactive.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
@Table("posts")
public class PostEntity {
    @Id
    private UUID postId;
    private String title;
    private String content;
    private List<String> tags;
    private LocalDateTime createdAt;
    private Long authorId;
}
