package hct.matos.guando.eloy.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "Shipping")
public class Shipping {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Shipping_id")
    private Integer id;
    @NotBlank @Size(max = 20)
    @Column(nullable = false, unique = true, length = 20)
    private String trackingCode;
    @NotBlank @Size(max = 100) @Column(nullable = false, length = 100)
    private String senderName;
    @NotBlank @Size(max = 100) @Column(nullable = false, length = 100)
    private String recipientName;
    @NotBlank @Size(max = 20) @Column(nullable = false, length = 20)
    private String recipientDoc;
    @NotBlank @Size(max = 20) @Column(nullable = false, length = 20)
    private String contactNumber;
    @NotNull @DecimalMin("0.01") @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal packageWeight;
    @NotBlank @Size(max = 100) @Column(nullable = false, length = 100)
    private String serviceType;
    @NotBlank @Size(max = 100) @Column(nullable = false, length = 100)
    private String department;
    @NotBlank @Size(max = 100) @Column(nullable = false, length = 100)
    private String province;
    @NotBlank @Size(max = 100) @Column(nullable = false, length = 100)
    private String district;
    @NotBlank @Size(max = 100) @Column(nullable = false, length = 100)
    private String deliveryAddress;
    @NotBlank @Pattern(regexp = "PENDIENTE|EN_TRANSITO|ENTREGADO|CANCELADO")
    @Column(nullable = false, length = 20)
    private String shipmentStatus;
    @Column(nullable = false)
    private LocalDateTime registrationDate;
    @Column(nullable = false)
    private boolean active = true;

    @PrePersist
    void beforeInsert() {
        if (registrationDate == null) registrationDate = LocalDateTime.now();
    }

    public Integer getId() { return id; }
    public void setId(Integer value) { id = value; }
    public String getTrackingCode() { return trackingCode; }
    public void setTrackingCode(String value) { trackingCode = value; }
    public String getSenderName() { return senderName; }
    public void setSenderName(String value) { senderName = value; }
    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String value) { recipientName = value; }
    public String getRecipientDoc() { return recipientDoc; }
    public void setRecipientDoc(String value) { recipientDoc = value; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String value) { contactNumber = value; }
    public BigDecimal getPackageWeight() { return packageWeight; }
    public void setPackageWeight(BigDecimal value) { packageWeight = value; }
    public String getServiceType() { return serviceType; }
    public void setServiceType(String value) { serviceType = value; }
    public String getDepartment() { return department; }
    public void setDepartment(String value) { department = value; }
    public String getProvince() { return province; }
    public void setProvince(String value) { province = value; }
    public String getDistrict() { return district; }
    public void setDistrict(String value) { district = value; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String value) { deliveryAddress = value; }
    public String getShipmentStatus() { return shipmentStatus; }
    public void setShipmentStatus(String value) { shipmentStatus = value; }
    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime value) { registrationDate = value; }
    public boolean isActive() { return active; }
    public void setActive(boolean value) { active = value; }
}
