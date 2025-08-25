DROP FUNCTION IF EXISTS fetch_and_mark_outbox_events(integer);

CREATE OR REPLACE FUNCTION fetch_and_mark_outbox_events(batch_size INT)
RETURNS TABLE(id UUID, payload JSONB) AS $$
BEGIN
RETURN QUERY
    WITH selected AS (
        SELECT e.id, e.payload
        FROM outbox_event e
        WHERE e.processed = false
        ORDER BY e.created_at
        LIMIT batch_size
        FOR UPDATE SKIP LOCKED
    )
UPDATE outbox_event e
SET processed = true,
    processed_at = now()
    FROM selected s
WHERE e.id = s.id
    RETURNING s.id, s.payload;
END;
$$ LANGUAGE plpgsql;
