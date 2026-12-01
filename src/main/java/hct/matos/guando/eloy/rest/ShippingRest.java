package hct.matos.guando.eloy.rest;

import hct.matos.guando.eloy.repository.ShippingRepository;
import hct.matos.guando.eloy.model.Shipping;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/shipping")
@CrossOrigin(origins = "http://localhost:4200")
public class ShippingRest {
    private final ShippingRepository repository;

    public ShippingRest(ShippingRepository repository) { this.repository = repository; }

    @GetMapping
    public List<Shipping> list(@RequestParam(defaultValue = "true") boolean active) {
        return repository.findByActiveOrderByIdAsc(active);
    }

    @GetMapping("/{id}")
    public Shipping get(@PathVariable Integer id) { return find(id); }

    @PostMapping
    public ResponseEntity<Shipping> create(@Valid @RequestBody Shipping input) {
        input.setShipping_id(null);
        input.setActive(true);
        Shipping saved = repository.save(input);
        return ResponseEntity.created(URI.create("/api/shipping/" + saved.getShipping_id())).body(saved);
    }

    @PutMapping("/{id}")
    public Shipping edit(@PathVariable Integer id, @Valid @RequestBody Shipping input) {
        Shipping shipping = find(id);
        shipping.setShipping_id(input.getShipping_id());
        shipping.setProduct_id(input.getProduct_id());
        shipping.setTrackingCode(input.getTrackingCode());
        shipping.setSenderName(input.getSenderName());
        shipping.setRecipientName(input.getRecipientName());
        shipping.setRecipientDoc(input.getRecipientDoc());
        shipping.setContactNumber(input.getContactNumber());
        shipping.setPackageWeight(input.getPackageWeight());
        shipping.setServiceType(input.getServiceType());
        shipping.setUbiEntrega(input.getUbiEntrega());
        shipping.setDeliveryAddress(input.getDeliveryAddress());
        shipping.setShipmentStatus(input.getShipmentStatus());
        shipping.setRegistrationDate(input.getRegistrationDate());
        shipping.setRegistrationStatus(input.getRegistrationStatus());
        shipping.setActive(input.isActive());
        return repository.save(shipping);
    }

    @PatchMapping("/{id}/deactivate")
    public Shipping deactivate(@PathVariable Integer Shipping_id) {
        Shipping shipping = find(Shipping_id);
        shipping.setActive(false);
        return repository.save(shipping);
    }

    @PatchMapping("/{id}/restore")
    public Shipping restore(@PathVariable Integer Shipping_id) {
        Shipping shipping = find(Shipping_id);
        shipping.setActive(true);
        return repository.save(shipping);
    }

    private Shipping find(Integer Shipping_id) {
        return repository.findById(Shipping_id).orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Envío no encontrado"));
    }
}
