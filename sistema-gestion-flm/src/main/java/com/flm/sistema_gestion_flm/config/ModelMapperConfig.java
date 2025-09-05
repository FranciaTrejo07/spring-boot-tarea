package com.flm.sistema_gestion_flm.config;

import com.flm.sistema_gestion_flm.dto.request.ProyectoRequest;
import com.flm.sistema_gestion_flm.dto.response.ProyectoResponse;
import com.flm.sistema_gestion_flm.model.entity.Proyecto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de ModelMapper para mapeo entre entidades y DTOs
 * Define mapeos personalizados para conversiones complejas
 */
@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        // Configurar estrategia de coincidencia estricta
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setSkipNullEnabled(true)
                .setFieldMatchingEnabled(true)
                .setFieldAccessLevel(org.modelmapper.config.Configuration.AccessLevel.PRIVATE);

        // Configurar mapeos personalizados
        configureProyectoMappings(modelMapper);

        return modelMapper;
    }

    private void configureProyectoMappings(ModelMapper modelMapper) {
        // Mapeo personalizado de ProyectoRequest a Proyecto
        modelMapper.createTypeMap(ProyectoRequest.class, Proyecto.class)
                .addMappings(mapper -> {
                    mapper.skip(Proyecto::setId);
                    mapper.skip(Proyecto::setFechaCreacion);
                    mapper.skip(Proyecto::setFechaActualizacion);
                });

        // Mapeo personalizado de Proyecto a ProyectoResponse
        modelMapper.createTypeMap(Proyecto.class, ProyectoResponse.class)
                .addMappings(mapper -> {
                    mapper.map(src -> src.getPais().getNombre(), ProyectoResponse::setPaisNombre);
                    mapper.map(src -> src.getAreaProgramatica().getNombre(), ProyectoResponse::setAreaProgramaticaNombre);
                    mapper.map(src -> src.getCreadoPor().getUsername(), ProyectoResponse::setCreadoPor);
                    mapper.map(src -> src.getActualizadoPor().getUsername(), ProyectoResponse::setActualizadoPor);
                });
    }
}
