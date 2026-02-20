package artem.kanteruk.reactive.mapper;

import artem.kanteruk.reactive.dto.PostDto;
import artem.kanteruk.reactive.entity.PostEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PostMapper {

    @Mapping(source = "postId", target = "id")
    PostDto toDto(PostEntity entity);

    @Mapping(source = "id", target = "postId")
    @Mapping(target = "authorId", ignore = true)
    PostEntity toEntity(PostDto dto);
}
