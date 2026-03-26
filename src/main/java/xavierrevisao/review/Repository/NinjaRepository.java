package xavierrevisao.review.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import xavierrevisao.review.Model.NinjaModel;

public interface NinjaRepository extends JpaRepository<NinjaModel,Long> {
}
