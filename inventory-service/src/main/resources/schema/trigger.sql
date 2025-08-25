CREATE TABLE IF NOT EXISTS inventory_outbox_event
(
    id             UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    aggregate_type TEXT  NOT NULL,
    aggregate_id   UUID  NOT NULL,
    event_type     TEXT  NOT NULL,
    payload        JSONB NOT NULL,
    created_at     TIMESTAMP        DEFAULT NOW(),
    processed      BOOLEAN          DEFAULT FALSE,
    processed_at   TIMESTAMP
);

CREATE OR REPLACE FUNCTION inventory_outbox_event()
    RETURNS TRIGGER AS
$$
BEGIN
    INSERT INTO inventory_outbox_event(aggregate_type, aggregate_id, event_type, payload)
    VALUES ('Product',
            CASE TG_OP
                WHEN 'DELETE' THEN OLD.id
                ELSE NEW.id
                END,
            CASE TG_OP
                WHEN 'INSERT' THEN 'PRODUCT_CREATED'
                WHEN 'UPDATE' THEN 'PRODUCT_UPDATED'
                WHEN 'DELETE' THEN 'PRODUCT_REMOVED'
                END,
            CASE TG_OP
                WHEN 'DELETE' THEN to_jsonb(OLD.*)
                ELSE to_jsonb(NEW.*)
                END);
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS inventory_outbox ON products;

CREATE TRIGGER inventory_outbox
    AFTER INSERT OR UPDATE OR DELETE
    ON products
    FOR EACH ROW
EXECUTE FUNCTION inventory_outbox_event();