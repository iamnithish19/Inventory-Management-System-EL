package com.inventory.repository;

import com.inventory.entity.Purchase;
import com.inventory.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
    List<Purchase> findByUserOrderByPurchasedAtDesc(User user);
    List<Purchase> findAllByOrderByPurchasedAtDesc();
}
