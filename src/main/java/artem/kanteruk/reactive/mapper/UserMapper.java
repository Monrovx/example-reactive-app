package artem.kanteruk.reactive.mapper;

import artem.kanteruk.reactive.dto.UserDto;
import artem.kanteruk.reactive.entity.UserEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDto map(UserEntity userEntity);

    @InheritInverseConfiguration
    UserEntity map(UserDto userDto);
}
