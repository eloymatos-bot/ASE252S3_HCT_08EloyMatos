package hct.matos.guando.eloy.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Shipping")
public class Shipping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Shipping_id;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private Integer product_id ;

    @Size(max = 20)
    @Column(length = 20)
    private Integer trackingCode;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String senderName;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String recipientName;

    @NotBlank
    @Size(max = 8)
    @Column(nullable = false, length = 8)
    private Integer recipientDoc;

    @NotBlank
    @Size(max = 9)
    @Column(nullable = false, length = 9)
    private Integer contactNumber;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private Integer packageWeight;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String serviceType;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String ubiEntrega;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String deliveryAddress;

    @NotBlank
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String shipmentStatus;

    @Column(name = "registrationDate", nullable = false)
    private LocalDateTime registrationDate;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String registrationStatus;

    @Column(nullable = false)
    private boolean active = true;

    public Integer getShipping_id() { return Shipping_id; }
    public void setShipping_id(Integer Shipping_id) { this.Shipping_id = Shipping_id; }
    public Integer getProduct_id() { return product_id; }
    public void setProduct_id(Integer product_id) { this.product_id = product_id; }
    public Integer getTrackingCode() { return trackingCode; }
    public void setTrackingCode(Integer trackingCode) { this.trackingCode = trackingCode; }
    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }
    public Integer getRecipientDoc() { return recipientDoc; }
    public void setRecipientDoc(Integer recipientDoc) { this.recipientDoc = recipientDoc; }
    public Integer getContactNumber() { return contactNumber; }
    public void setContactNumber(Integer contactNumber) { this.contactNumber = contactNumber; }
    public Integer getPackageWeight() { return packageWeight; }
    public void setPackageWeight(Integer packageWeight) { this.packageWeight = packageWeight; }
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
    public String getUbiEntrega() { return ubiEntrega; }
    public void setUbiEntrega(String ubiEntrega) { this.ubiEntrega = ubiEntrega; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public String getShipmentStatus() { return shipmentStatus; }
    public void setShipmentStatus(String shipmentStatus) { this.shipmentStatus = shipmentStatus; }
    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }
    public String getRegistrationStatus() { return registrationStatus; }
    public void setRegistrationStatus(String registrationStatus) { this.registrationStatus = registrationStatus; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
