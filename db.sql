

CREATE TABLE "orders" (
  "id" bigint NOT NULL AUTO_INCREMENT,
  "customer_name" varchar(120) NOT NULL,
  "total_amount" decimal(12,2) NOT NULL,
  "status" varchar(20) NOT NULL,
  "order_time" datetime NOT NULL,
  "created_at" timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  "updated_at" timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY ("id"),
  KEY "idx_orders_status" ("status"),
  KEY "idx_orders_order_time" ("order_time")
);




CREATE TABLE "order_items" (
  "id" bigint NOT NULL AUTO_INCREMENT,
  "order_id" bigint NOT NULL,
  "name" varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  "quantity" int DEFAULT NULL,
  "price" decimal(12,2) DEFAULT NULL,
  "item" varchar(255) DEFAULT NULL,
  PRIMARY KEY ("id"),
  KEY "order_items_orders_FK" ("order_id"),
  CONSTRAINT "order_items_orders_FK" FOREIGN KEY ("order_id") REFERENCES "orders" ("id") ON DELETE CASCADE
);