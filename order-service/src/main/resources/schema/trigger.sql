CREATE TABLE IF NOT EXISTS outbox_event
(
    id             UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    aggregate_type TEXT  NOT NULL,
    aggregate_id   UUID  NOT NULL,
    event_type     TEXT  NOT NULL,
    payload        JSONB NOT NULL,
    created_at     TIMESTAMP        DEFAULT now(),
    processed      BOOLEAN          DEFAULT false,
    processed_at   TIMESTAMP
);


CREATE OR REPLACE FUNCTION order_outbox_trigger()
       RETURNS TRIGGER AS $$
    BEGIN
        INSERT INTO outbox_event (aggregate_type, aggregate_id, event_type, payload)
        VALUES (
                'Order',
                NEW.id,
                CASE TG_OP
                    WHEN 'INSERT' THEN 'ORDER_CREATED'
                    WHEN 'UPDATE' THEN 'ORDER_UPDATED'
                    WHEN 'DELETE' THEN 'ORDER_DELETED'
                END,
                to_jsonb(NEW.*)
        );
        RETURN NEW;
    END;
$$ LANGUAGE plpgsql;


-- 3. Attach trigger to orders table
CREATE TRIGGER orders_outbox
    AFTER INSERT OR UPDATE OR DELETE ON orders
    FOR EACH ROW
    EXECUTE FUNCTION order_outbox_trigger();