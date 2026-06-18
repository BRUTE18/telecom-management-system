package om.telecom.billing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import om.telecom.billing.entity.Bill;

public interface BillRepository extends JpaRepository<Bill, Long> {

    List<Bill> findByUserId(Long userId);

}