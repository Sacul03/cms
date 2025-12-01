package crm.svc.cms.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "customer_his", schema = "cms")
@Data
public class CustomerHis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_his_id", updatable = false, nullable = false)
    Long customerHisId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
    
}
