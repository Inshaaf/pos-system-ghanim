ALTER TABLE pos.sales
    ADD COLUMN credit_paid DECIMAL(10,2) NOT NULL DEFAULT 0;

ALTER TABLE pos.quick_sales
    ADD COLUMN credit_paid DECIMAL(10,2) NOT NULL DEFAULT 0;

UPDATE pos.sales
SET credit_paid = total
WHERE payment_method = 'CREDIT' AND status = 'COMPLETED';

UPDATE pos.quick_sales
SET credit_paid = total
WHERE payment_method = 'CREDIT' AND status = 'COMPLETED';
