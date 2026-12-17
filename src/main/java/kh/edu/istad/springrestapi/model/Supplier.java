package kh.edu.istad.springrestapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "suppliers")
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 100, nullable = false, unique = true)
    private String Name;

    @Column(length = 15, nullable = false, unique = true)
    private String phone;

    @Column(length = 40, nullable = false, unique = true)
    private String Email;

    @Column(length = 150)
    private String Address;

    @Column(nullable = false)
    private String createAt;

    private String updateAt;

    @OneToMany(mappedBy = "supplier")
    private List<Product> products;

    @OneToMany(mappedBy = "supplier")
    private List<PurchaseOrder> purchaseOrders;
}