CREATE TABLE `products` (
                            `id` int unsigned NOT NULL AUTO_INCREMENT,
                            `name` varchar(256) NOT NULL,
                            `type` varchar(256) NOT NULL,
                            `quantity` varchar(256) NOT NULL,
                            `price` decimal(15,2) NOT NULL,
                            `weight` decimal(15,2) NOT NULL,
                            `calories` decimal(15,2) NOT NULL,
                            `image` varchar(2083) NOT NULL,
                            PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO products
VALUES (1, 'Potatoes', 'Vegetables', 'kg', 1.00, 1000, 77, 'http://clipart-library.com/image_gallery2/Potato-Free-Download-PNG.png');

INSERT INTO products
VALUES (2, 'Eggs Large 12 Pack', 'Eggs', 'case', 4.40, 900, 155, 'https://m.media-amazon.com/images/I/411IYeXfFxL.jpg');

INSERT INTO products
VALUES (3, 'Oranges', 'Fruits', 'kg', 3.00, 1000, 47, 'http://clipart-library.com/images_k/orange-transparent-png/orange-transparent-png-10.png');

INSERT INTO products
VALUES (4, 'Carrots', 'Vegetables', 'kg', 1.50, 1000, 41, 'https://cdn.pixabay.com/photo/2016/09/25/16/34/carrots-1694087_960_720.jpg');

INSERT INTO products
VALUES (5, 'Cabbage', 'Vegetables', 'kg', 2.10, 1000, 25, 'https://cdn.pixabay.com/photo/2020/05/04/11/15/cabbage-5128735_960_720.png');

INSERT INTO products
VALUES (6, 'Napa Cabbage', 'Vegetables', 'kg', 2.70, 1000, 12, 'http://cdn.shopify.com/s/files/1/0357/4054/9164/products/3367_10a134851ad00b52fd24_9c64086d-cbef-4ef6-bf22-51821f30795e_grande.png?v=1672909200');

INSERT INTO products
VALUES (7, 'Bananas', 'Fruits', 'kg', 1.80, 1000, 89, 'http://clipart-library.com/image_gallery2/Banana.png');

INSERT INTO products
VALUES (8, 'Tomato', 'Vegetables', 'kg', 3.50, 1000, 18, 'http://clipart-library.com/img/2062367.png');

INSERT INTO products
VALUES (9, 'Chicken Breast Tenderloins', 'Chicken', 'kg', 8.00, 1000, 110, 'https://i5.walmartimages.com/asr/c5007a39-21f7-4018-af94-8c56ed6fa1ce.8766ff8315cb3a4b443c9f1727a15d74.jpeg');

INSERT INTO products
VALUES (10, 'Chicken Drumsticks', 'Chicken', 'kg', 5.85, 1000, 215, 'https://i5.walmartimages.com/asr/a0e1874e-c732-4bbc-8cb3-780861c1993f.83cb6a7d03071ee08844473430480e33.jpeg');

INSERT INTO products
VALUES (11, 'Pork Chops Boneless', 'Pork', 'kg', 10.75, 1000, 231, 'https://i5.walmartimages.com/asr/e32d9620-8abe-4df7-8cd7-9fbc1f532342.dd9abfb7d354cfd16288d8e060027bbf.jpeg');

INSERT INTO products
VALUES (12, 'Sliced Bacon Peppered', 'Pork', 'kg', 12.54, 1000, 541, 'https://i5.walmartimages.com/asr/07b5139e-137f-4053-87c6-2af023c56318_1.6db1b3da5654e616427ca19098a755a5.jpeg');

INSERT INTO products
VALUES (13, 'Pork Tenderloin', 'Pork', 'kg', 9.59, 1000, 143, 'https://cdn.shopify.com/s/files/1/0364/9277/1372/products/raw-pork-tenderloin-TOPIC_480x480.jpg?v=1585445453');

INSERT INTO products
VALUES (14, 'Ground Beef Burgers 4 Count', 'Beef', 'case', 7.37, 600, 212, 'https://i5.walmartimages.com/asr/f8d9306d-9d01-451c-b5f3-69c5d5bf2626.824cc1c2ad79f0423a73ebfa9941b269.jpeg');

INSERT INTO products
VALUES (15, 'Beef Chuck Roast', 'Beef', 'kg', 14.23, 1000, 295, 'https://i5.walmartimages.com/asr/184ef56e-0dcf-44d4-a523-10f2ef2f5d70.a502738ef6aab21da565dd6c0bf5f7af.jpeg');

INSERT INTO products
VALUES (16, 'Angus Premium Ground Beef', 'Beef', 'kg', 10.63, 1000, 303, 'https://i5.walmartimages.com/asr/97fa48bf-9070-4a50-b08d-b05e9c6dfbd3.257ca952fdda94fb05dc7215a0a0ee1d.jpeg');

INSERT INTO products
VALUES (17, 'Salmon Fillets', 'Fish', 'kg', 23.06, 1000, 208, 'https://i5.walmartimages.com/asr/ca0d0d94-704a-4a9d-be99-f82c0e362cf5_2.1efd6b7036d5de796c684ac00d0af9a1.jpeg');

INSERT INTO products
VALUES (18, 'Tilapia Fillets', 'Fish', 'kg', 10.30, 1000, 129, 'https://i5.walmartimages.com/asr/a938e6f6-5e74-4756-91d4-9b6bf4c3f36a_2.259bb7cc71cea181fafb5fb9bee61d1f.jpeg');

INSERT INTO products
VALUES (19, 'Frosted Flakes Breakfast Cereal', 'Cereal', 'pack', 4.28, 680, 351, 'https://i5.walmartimages.com/asr/df0a6f53-869b-4a52-9a0d-15834ce49e91.959e6e0dbab40e04aedf224a0ca504b2.jpeg');

INSERT INTO products
VALUES (20, 'Cap`n Crunch Cereal', 'Cereal', 'pack', 4.41, 421, 375, 'https://i5.walmartimages.com/asr/e2f61e05-0027-486b-b4fc-00803c433af2.a8aabb7106fa6aefdb88fbda713d3d74.jpeg');

INSERT INTO products
VALUES (21, 'Honey Nut O`s Oat Breakfast Cereal', 'Cereal', 'pack', 1.56, 347, 390, 'https://i5.walmartimages.com/asr/fb04f419-079f-4271-ae9a-f27f38879ea5.d9ccf154406888f93aeeaa4f63e3ee84.jpeg');

INSERT INTO products
VALUES (22, 'Complete Pancake Mix Buttermilk', 'Pancakes', 'pack', 3.44, 907, 355, 'https://i5.walmartimages.com/asr/7ffa9b7d-5e87-4205-bc0e-51c950632c5f.5972d5da4b406bc5022e0fe5644d9458.jpeg');

INSERT INTO products
VALUES (23, 'Complete Buttermilk Pancake and Waffle Mix', 'Pancakes', 'pack', 2.94, 907, 356, 'https://i5.walmartimages.com/asr/c560cf1f-ad28-41c2-90e2-7e1dcc1663b0.5e97c60638e47cef8dc42c5e38ce7dec.jpeg');

INSERT INTO products
VALUES (24, 'Eggs Large 18 Pack', 'Eggs', 'case', 5.90, 1350, 155, 'https://i5.walmartimages.com/asr/49bf5868-ea32-4e78-86a8-dff1a9a747c0.cd43f050a9f5ef262bd6ec054a233deb.jpeg');

INSERT INTO products
VALUES (25, 'Pasteurized Prepared Cheese Product', 'Cheese', 'pack', 2.48, 453, 263, 'https://i5.walmartimages.com/asr/0305f720-6c11-4656-a312-45c1d4008015.5b9d67d70d3db3d39dc7673a8d3613ab.jpeg');

INSERT INTO products
VALUES (26, 'Finely Shredded Mozzarella Cheese', 'Cheese', 'pack', 2.22, 226, 285, 'https://i5.walmartimages.com/asr/44660dd0-9402-4b99-89a7-effe4448d607.6804cfbc9e4e8abe7d4b5fd5ffc3c34b.jpeg');

INSERT INTO products
VALUES (27, '4% Milkfat Minimum Small Curd Cottage Cheese', 'Cheese', 'pack', 2.58, 680, 97, 'https://i5.walmartimages.com/asr/36a574bd-4af2-46f9-80f0-eedd98747328.28aa444c60742d0114720d8f3e0c8463.jpeg');

INSERT INTO products
VALUES (28, 'Philadelphia Original Cream Cheese', 'Cheese', 'pack', 2.73, 224, 357, 'https://i5.walmartimages.com/asr/1983d5fe-7031-4f20-ae9c-f11f23426f0e.80c687b595e7fc22d72c6fb0bef119e7.jpeg');

INSERT INTO products
VALUES (29, 'Whole Vitamin D Milk', 'Milk', 'gal', 3.05, 3780, 62.50, 'https://i5.walmartimages.com/asr/83f533c3-3234-4bea-80bf-a0f9a43cd279_2.9b223f40bab27c513ba64f9f0e3fc2d9.jpeg');

INSERT INTO products
VALUES (30, 'Extra Creamy Oatmilk', 'Milk', 'pack', 3.78, 1750, 48, 'https://i5.walmartimages.com/asr/c1d18ea8-005f-4002-8644-f28473c42246.9927c1e72a4636bb777d9d8f4afd17f9.jpeg');

INSERT INTO products
VALUES (31, '1% Low Fat Chocolate Milk', 'Milk', 'gal', 2.84, 3780, 58, 'https://i5.walmartimages.com/asr/0b2bba81-1172-4550-8143-7277398d2700_3.f4762f11cc6b9c6f1e40253951c533f8.jpeg');

INSERT INTO products
VALUES (32, 'Pack Of 6 Caramel Chocolate Candy Bar', 'Chocolate', 'pack', 1.18, 96, 500, 'https://i5.walmartimages.com/asr/03eb7f57-8a1a-4d4e-bd0a-a673c463dc57.e626a616263a484564c21de9333704dc.jpeg');

INSERT INTO products
VALUES (33, 'SNICKERS 6 Count', 'Chocolate', 'pack', 1.18, 96, 940, 'https://i5.walmartimages.com/asr/fe3f11b6-1721-4c9a-aeaa-7450657cc467.94b8a76243fb9591700198f2925390bb.jpeg');

INSERT INTO products
VALUES (34, 'M&M`s Milk Chocolate Candy Family Size', 'Chocolate', 'pack', 6.98, 532, 500, 'https://i5.walmartimages.com/asr/ef7daa0c-be56-40f1-9de0-9b6bdc07e211.ca9bb9fdd5a9166d6389f4196bb7ef46.jpeg');

INSERT INTO products
VALUES (35, 'Mints Life Savers', 'Mints', 'pack', 2.38, 78, 284.50, 'https://i5.walmartimages.com/asr/d1053276-04b0-4eab-bd32-8282d94821b7_2.4d0da071a89b1669fcc69f1e6db1c9d7.jpeg');

INSERT INTO products
VALUES (36, 'Junior Mints', 'Mints', 'pack', 1.24, 99, 447.50, 'https://i5.walmartimages.com/asr/9170f259-18fc-4b5e-a345-42460d107fef.9d8adad0c86fdb2dbb8c85763672c69c.jpeg');


CREATE TABLE `user` (
                        `id` int unsigned NOT NULL AUTO_INCREMENT,
                        `email` varchar(50) NOT NULL,
                        `password` char(128) NOT NULL,
                        `role` enum('USER','ADMIN') NOT NULL,
                        `active` int NOT NULL DEFAULT (1),
                        `name` varchar(50) NOT NULL,
                        `birth_date` date NOT NULL,
                        `height` int NOT NULL,
                        `weight` int NOT NULL,
                        `gender` char(1) NOT NULL,
                        `physical_activity` decimal(5,3) NOT NULL,
                        PRIMARY KEY (`id`),
                        UNIQUE KEY `email` (`email`),
                        CONSTRAINT `valid_user_email` CHECK (regexp_like(`email`,_utf8mb4'^[[:alnum:]]+@[[:alnum:]]+\\.[[:alpha:]]{2,6}$'))
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


CREATE TABLE `persistent_logins` (
                                     `username` varchar(64) NOT NULL,
                                     `series` varchar(64) NOT NULL,
                                     `token` varchar(64) NOT NULL,
                                     `last_used` timestamp NOT NULL,
                                     PRIMARY KEY (`series`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE orders (
    id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,

    order_number VARCHAR(36) NOT NULL UNIQUE,

    user_id INT UNSIGNED NOT NULL,

    customer_email VARCHAR(50) NOT NULL,

    status ENUM(
        'CREATED',
        'CONFIRMED',
        'PROCESSING',
        'COMPLETED',
        'CANCELLED'
    ) NOT NULL DEFAULT 'CREATED',

    total_amount DECIMAL(12, 2) NOT NULL,

    total_calories DECIMAL(12, 2) NOT NULL,

    estimated_days DECIMAL(8, 2),

    currency CHAR(1) NOT NULL DEFAULT '$',

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_orders_user
        FOREIGN KEY (user_id)
        REFERENCES `user`(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,

    INDEX idx_orders_user_created (user_id, created_at)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE order_items (
    id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,

    order_id BIGINT UNSIGNED NOT NULL,
    product_id INT UNSIGNED,

    product_name VARCHAR(255) NOT NULL,
    quantity INT UNSIGNED NOT NULL,

    unit_price DECIMAL(10, 2) NOT NULL,
    calories_per_unit DECIMAL(10, 2) NOT NULL,

    CONSTRAINT fk_order_items_order
        FOREIGN KEY (order_id)
        REFERENCES orders(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_order_items_product
        FOREIGN KEY (product_id)
        REFERENCES products(id)
        ON DELETE SET NULL,

    CHECK (quantity > 0),

    INDEX idx_order_items_order (order_id)
);