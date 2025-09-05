package com.flm.sistema_gestion_flm.specification;

import com.flm.sistema_gestion_flm.model.entity.Proyecto;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class ProyectoSpecification {

    public static Specification<Proyecto> conCriterios(
            String nombre, Long paisId, Long areaId,
            String estado, Double presupuestoMin, Double presupuestoMax) {

        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (nombre != null && !nombre.isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("nombre")),
                        "%" + nombre.toLowerCase() + "%"
                ));
            }

            if (paisId != null) {
                predicates.add(criteriaBuilder.equal(root.get("pais").get("id"), paisId));
            }

            if (areaId != null) {
                predicates.add(criteriaBuilder.equal(root.get("areaProgramatica").get("id"), areaId));
            }

            if (estado != null && !estado.isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("estado"), estado));
            }

            if (presupuestoMin != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("presupuesto"), presupuestoMin));
            }

            if (presupuestoMax != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("presupuesto"), presupuestoMax));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}