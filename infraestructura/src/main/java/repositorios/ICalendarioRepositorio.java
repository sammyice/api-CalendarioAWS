package calendariolaboral.api.infraestructura.repositorios;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import calendariolaboral.api.dominio.entidades.*;

public interface ICalendarioRepositorio extends JpaRepository<Calendario, Long> {

    @Query("SELECT c FROM Calendario c  WHERE year(c.fecha) = :año AND c.pais.id=:idPais")
    public List<Calendario> listarPorAño(@Param("idPais") int idPais, @Param("año") int año);

    @Query("SELECT c FROM Calendario c WHERE c.fecha = :fecha AND c.pais.id=:idPais")
    public Calendario obtener(@Param("idPais") int idPais, @Param("fecha") Date fecha);

}
