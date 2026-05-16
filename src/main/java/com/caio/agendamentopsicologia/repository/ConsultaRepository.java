package com.caio.agendamentopsicologia.repository;

import com.caio.agendamentopsicologia.model.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
}