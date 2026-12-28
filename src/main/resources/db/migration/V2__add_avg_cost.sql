ALTER TABLE holding
    ADD COLUMN avg_cost NUMERIC(20,8);

UPDATE holding SET avg_cost = 0;

ALTER TABLE holding
    ALTER COLUMN avg_cost SET NOT NULL,
    ADD CONSTRAINT avg_cost_not_negative CHECK (avg_cost >= 0);
