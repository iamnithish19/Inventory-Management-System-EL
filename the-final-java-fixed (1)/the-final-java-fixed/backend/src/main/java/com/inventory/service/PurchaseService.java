package com.inventory.service;

import com.inventory.dto.PurchaseDTOs;
import com.inventory.entity.Product;
import com.inventory.entity.Purchase;
import com.inventory.entity.User;
import com.inventory.repository.PurchaseRepository;
import com.inventory.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PurchaseService {

    @Autowired
    private PurchaseRepository purchaseRepository;

    @Autowired
    private ProductService productService;

    @Autowired
    private UserRepository userRepository;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Transactional
    public PurchaseDTOs.PurchaseResponse buyProduct(PurchaseDTOs.PurchaseRequest request, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productService.findById(request.getProductId());

        if (product.getStock() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock. Available: " + product.getStock());
        }

        double totalPrice = product.getPrice() * request.getQuantity();

        product.setStock(product.getStock() - request.getQuantity());
        productService.save(product);

        Purchase purchase = new Purchase();
        purchase.setUser(user);
        purchase.setProduct(product);
        purchase.setQuantity(request.getQuantity());
        purchase.setTotalPrice(totalPrice);

        Purchase saved = purchaseRepository.save(purchase);
        return toResponse(saved);
    }

    public List<PurchaseDTOs.PurchaseResponse> getPurchaseHistory(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return purchaseRepository.findByUserOrderByPurchasedAtDesc(user)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<PurchaseDTOs.PurchaseResponse> getAllPurchases() {
        return purchaseRepository.findAllByOrderByPurchasedAtDesc()
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    private PurchaseDTOs.PurchaseResponse toResponse(Purchase purchase) {
        String bill = String.format("Bill: %d x %s @ ₹%.2f = ₹%.2f",
                purchase.getQuantity(),
                purchase.getProduct().getName(),
                purchase.getProduct().getPrice(),
                purchase.getTotalPrice());

        return new PurchaseDTOs.PurchaseResponse(
                purchase.getId(),
                purchase.getProduct().getId(),
                purchase.getProduct().getName(),
                purchase.getProduct().getCategory(),
                purchase.getQuantity(),
                purchase.getProduct().getPrice(),
                purchase.getTotalPrice(),
                purchase.getPurchasedAt() != null ? purchase.getPurchasedAt().format(FORMATTER) : "",
                purchase.getUser().getUsername(),
                bill
        );
    }
}
