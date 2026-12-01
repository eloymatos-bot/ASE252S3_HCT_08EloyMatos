package hct.matos.guando.eloy.repository;

import hct.matos.guando.eloy.model.Shipping;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShippingRepository extends JpaRepository<Shipping, Integer> {
    List<Shipping> findByActiveOrderByRegistrationDateDesc(boolean active);
}
