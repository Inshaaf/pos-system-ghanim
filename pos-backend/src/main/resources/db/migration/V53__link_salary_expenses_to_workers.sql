ALTER TABLE pos.expenses
    ADD COLUMN temp_worker_id BIGINT;

ALTER TABLE pos.expenses
    ADD CONSTRAINT fk_expenses_temp_worker
    FOREIGN KEY (temp_worker_id) REFERENCES pos.temp_workers(id);
