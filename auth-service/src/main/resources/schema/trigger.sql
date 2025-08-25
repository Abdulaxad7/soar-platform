-- create trigger event table
CREATE TABLE IF NOT EXISTS auth_outbox_event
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

-- create trigger procedure
CREATE OR REPLACE FUNCTION auth_outbox_trigger()
    RETURNS TRIGGER AS
$$
BEGIN
    INSERT INTO auth_outbox_event(aggregate_type, aggregate_id, event_type, payload)
    VALUES ('Customer',
            CASE TG_OP
                WHEN 'DELETE' THEN OLD.id
                ELSE NEW.id
                END,
            CASE TG_OP
                WHEN 'INSERT' THEN 'CUSTOMER_CREATED'
                WHEN 'UPDATE' THEN 'CUSTOMER_UPDATED'
                WHEN 'DELETE' THEN 'CUSTOMER_REMOVED'
                END,
            CASE TG_OP
                WHEN 'DELETE' THEN to_jsonb(OLD.*)
                ELSE to_jsonb(NEW.*)
                END);
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- attach trigger to customers table
CREATE TRIGGER auth_outbox
    AFTER INSERT OR UPDATE OR DELETE
    ON customers
    FOR EACH ROW
EXECUTE FUNCTION auth_outbox_trigger();

