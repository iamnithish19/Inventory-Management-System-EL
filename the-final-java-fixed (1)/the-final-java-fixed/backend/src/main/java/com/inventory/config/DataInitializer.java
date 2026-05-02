package com.inventory.config;

import com.inventory.entity.Product;
import com.inventory.entity.User;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    // Reliable Unsplash image helper — appends sizing params
    private static String img(String id) {
        return "https://images.unsplash.com/photo-" + id + "?auto=format&fit=crop&w=600&q=80";
    }

    @Override
    public void run(String... args) {

        // ── Users ──────────────────────────────────────────────────────────
        if (userRepository.count() == 0) {
            userRepository.save(new User(null, "owner",      passwordEncoder.encode("owner123"), "owner@store.com",    User.Role.OWNER));
            userRepository.save(new User(null, "admin",      passwordEncoder.encode("admin123"), "admin@store.com",    User.Role.ADMIN));
            userRepository.save(new User(null, "shopkeeper", passwordEncoder.encode("shop123"),  "shop@store.com",     User.Role.SHOPKEEPER));
            userRepository.save(new User(null, "customer",   passwordEncoder.encode("cust123"),  "customer@store.com", User.Role.CUSTOMER));
            System.out.println("✅ Demo users created.");
        }

        // ── Textile Products ───────────────────────────────────────────────
        if (productRepository.count() == 0) {

            // Sarees & Traditional Wear
            productRepository.save(new Product(null,
                "Pure Cotton Saree",         "Sarees",
                850.00,  40,
                "Handwoven pure cotton saree with traditional zari border — lightweight and breathable.",
                img("1610189019599-0f2b9985c5d3"), null, null));

            productRepository.save(new Product(null,
                "Banarasi Silk Saree",        "Sarees",
                3500.00, 15,
                "Authentic Banarasi silk saree with intricate gold brocade work, perfect for weddings.",
                img("1583391733956-62e02f4be61d"), null, null));

            productRepository.save(new Product(null,
                "Kanjivaram Silk Saree",      "Sarees",
                4800.00, 10,
                "Premium Kanjivaram silk saree with rich temple border and vibrant colour palette.",
                img("1594938298603-e0d3e0ef5a1a"), null, null));

            productRepository.save(new Product(null,
                "Chiffon Saree",              "Sarees",
                650.00,  55,
                "Flowy chiffon saree with printed floral motifs — ideal for parties and functions.",
                img("1585487000160-6a2b24d74e86"), null, null));

            // Kurtas & Kurtis
            productRepository.save(new Product(null,
                "Cotton Kurti (Women)",       "Kurtas & Kurtis",
                399.00, 120,
                "Floral printed pure cotton kurti, available in sizes S–XXL. Machine washable.",
                img("1614251056216-f748f76cd228"), null, null));

            productRepository.save(new Product(null,
                "Anarkali Kurti",             "Kurtas & Kurtis",
                799.00,  65,
                "Elegant floor-length Anarkali kurti with embroidered yoke — festive ready.",
                img("1617019109609-4dc0a95a5d78"), null, null));

            productRepository.save(new Product(null,
                "Men's Ethnic Kurta",         "Kurtas & Kurtis",
                599.00,  80,
                "Classic straight-cut men's cotton kurta — solid colours, perfect for festivals.",
                img("1585487000160-6a2b24d74e86"), null, null));

            // Dress Materials & Fabrics
            productRepository.save(new Product(null,
                "Pure Silk Fabric (1 metre)", "Fabrics",
                420.00,  200,
                "Lustrous pure mulberry silk fabric, 44 inches wide. Ideal for blouses and linings.",
                img("1558769132-90ab8f4b27ff"), null, null));

            productRepository.save(new Product(null,
                "Linen Fabric (1 metre)",     "Fabrics",
                180.00,  300,
                "Natural linen fabric — breathable, eco-friendly, 56 inches wide. Perfect for summer wear.",
                img("1558770452-2cccda3d91b3"), null, null));

            productRepository.save(new Product(null,
                "Cotton Lawn Fabric (1 m)",   "Fabrics",
                95.00,   400,
                "Fine 100% cotton lawn, soft texture, great for salwar suits and children's wear.",
                img("1558769132-90ab8f4b27ff"), null, null));

            // Western Wear
            productRepository.save(new Product(null,
                "Denim Jeans (Men)",          "Western Wear",
                999.00,  85,
                "Classic straight-fit denim jeans in stonewash blue, sizes 28–40.",
                img("1542272604-787c3835535d"), null, null));

            productRepository.save(new Product(null,
                "Women's Palazzo Pants",      "Western Wear",
                449.00,  90,
                "Wide-leg palazzo pants in rayon fabric — comfortable and trendy, sizes S–XXL.",
                img("1567401893414-76b7b1e5a7a5"), null, null));

            productRepository.save(new Product(null,
                "Linen Shirt (Men)",          "Western Wear",
                749.00,  70,
                "Breathable linen shirt in solid colours — relaxed fit, sizes S–XL.",
                img("1596755094514-f87e34085b2c"), null, null));

            productRepository.save(new Product(null,
                "Floral Maxi Dress (Women)",  "Western Wear",
                899.00,  50,
                "Boho-style floral maxi dress in chiffon fabric — perfect for summer outings.",
                img("1585487000160-6a2b24d74e86"), null, null));

            // Woollens & Winter
            productRepository.save(new Product(null,
                "Woolen Shawl",               "Woollens",
                650.00,  35,
                "Soft pure wool shawl with traditional Kashmiri embroidery — warm and elegant.",
                img("1601924921557-45e6dea0a157"), null, null));

            productRepository.save(new Product(null,
                "Acrylic Sweater (Men)",      "Woollens",
                550.00,  60,
                "Full-sleeve acrylic sweater in ribbed pattern — machine washable, sizes M–XXL.",
                img("1621184065258-e2fa2e7e7e8a"), null, null));

            productRepository.save(new Product(null,
                "Woolen Blanket (Double)",    "Woollens",
                1400.00, 20,
                "Heavy pure wool double-bed blanket — superior warmth for harsh winters.",
                img("1631049307264-da0ec9d70304"), null, null));

            // Home Textiles
            productRepository.save(new Product(null,
                "Cotton Bed Sheet (King)",    "Home Textiles",
                1200.00, 25,
                "400 thread-count king-size cotton bed sheet set with 2 pillow covers.",
                img("1631049307264-da0ec9d70304"), null, null));

            productRepository.save(new Product(null,
                "Terry Towel Set (3 pcs)",    "Home Textiles",
                380.00,  90,
                "Soft-loop terry cotton bath towels in assorted colours — highly absorbent.",
                img("1563453392212-326f5e854473"), null, null));

            productRepository.save(new Product(null,
                "Polyester Curtains (Pair)",  "Home Textiles",
                560.00,  45,
                "Blackout polyester curtains 7 ft — blocks 99% light, multiple colour options.",
                img("1600585152220-90363fe7e115"), null, null));

            productRepository.save(new Product(null,
                "Cotton Table Runner",        "Home Textiles",
                220.00, 110,
                "Hand-block printed cotton table runner — 14×72 inches, adds charm to dining.",
                img("1558769132-90ab8f4b27ff"), null, null));

            // Accessories
            productRepository.save(new Product(null,
                "Silk Dupatta",               "Accessories",
                450.00,  60,
                "Premium silk dupatta with zari-embroidered edges — pairs with any ethnic outfit.",
                img("1583391733956-62e02f4be61d"), null, null));

            productRepository.save(new Product(null,
                "Cotton Stole (Assorted)",    "Accessories",
                180.00, 150,
                "Lightweight cotton stole with block-print design — great as a scarf or wrap.",
                img("1601924921557-45e6dea0a157"), null, null));

            productRepository.save(new Product(null,
                "Jute Bag (Pack of 3)",       "Accessories",
                210.00, 160,
                "Eco-friendly natural jute shopping bags — reusable, sturdy and stylish.",
                img("1597484661973-ee6cd0b6482c"), null, null));

            productRepository.save(new Product(null,
                "Embroidered Handkerchief Set","Accessories",
                 99.00, 250,
                "Pack of 6 pure cotton handkerchiefs with hand-embroidered floral corners.",
                img("1558769132-90ab8f4b27ff"), null, null));

            System.out.println("✅ 25 textile products created with images.");
        }
    }
}
