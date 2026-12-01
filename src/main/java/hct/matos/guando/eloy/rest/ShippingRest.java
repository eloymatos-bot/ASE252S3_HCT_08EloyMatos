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
    public List<Shipping> list(@RequestParam(defaultValue = "true") boolean active,
                               @RequestParam(required = false) String code,
                               @RequestParam(required = false) String recipient,
                               @RequestParam(required = false) String document,
                               @RequestParam(required = false) String department,
                               @RequestParam(required = false) String province,
                               @RequestParam(required = false) String district) {
        return repository.findByActiveOrderByRegistrationDateDesc(active).stream()
            .filter(s -> contains(s.getTrackingCode(), code))
            .filter(s -> contains(s.getRecipientName(), recipient))
            .filter(s -> contains(s.getRecipientDoc(), document))
            .filter(s -> contains(s.getDepartment(), department))
            .filter(s -> contains(s.getProvince(), province))
            .filter(s -> contains(s.getDistrict(), district))
            .toList();
    }

    @GetMapping("/{id}")
    public Shipping get(@PathVariable Integer id) { return find(id); }

    @PostMapping
    public ResponseEntity<Shipping> create(@Valid @RequestBody Shipping input) {
        input.setId(null);
        input.setActive(true);
        input.setRegistrationDate(null);
        Shipping saved = repository.save(input);
        return ResponseEntity.created(URI.create("/api/shipping/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public Shipping edit(@PathVariable Integer id, @Valid @RequestBody Shipping input) {
        Shipping shipping = find(id);
        shipping.setTrackingCode(input.getTrackingCode());
        shipping.setSenderName(input.getSenderName());
        shipping.setRecipientName(input.getRecipientName());
        shipping.setRecipientDoc(input.getRecipientDoc());
        shipping.setContactNumber(input.getContactNumber());
        shipping.setPackageWeight(input.getPackageWeight());
        shipping.setServiceType(input.getServiceType());
        shipping.setDepartment(input.getDepartment());
        shipping.setProvince(input.getProvince());
        shipping.setDistrict(input.getDistrict());
        shipping.setDeliveryAddress(input.getDeliveryAddress());
        shipping.setShipmentStatus(input.getShipmentStatus());
        return repository.save(shipping);
    }

    @PatchMapping("/{id}/deactivate")
    public Shipping deactivate(@PathVariable("id") Integer id) {
        Shipping shipping = find(id);
        shipping.setActive(false);
        return repository.save(shipping);
    }

    @PatchMapping("/{id}/restore")
    public Shipping restore(@PathVariable("id") Integer id) {
        Shipping shipping = find(id);
        shipping.setActive(true);
        return repository.save(shipping);
    }

    private Shipping find(Integer id) {
        return repository.findById(id).orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Envío no encontrado"));
    }

    private boolean contains(String value, String filter) {
        return filter == null || filter.isBlank()
            || value.toLowerCase().contains(filter.trim().toLowerCase());
    }
}
