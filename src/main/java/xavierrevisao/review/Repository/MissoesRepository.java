package xavierrevisao.review.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import xavierrevisao.review.Model.MissoesModel;

public interface MissoesRepository extends JpaRepository<MissoesModel,Long> {
}
