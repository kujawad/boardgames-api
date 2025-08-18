CREATE OR REPLACE FUNCTION generate_boardgame_public_id()
    RETURNS text
    LANGUAGE plpgsql
AS $$
DECLARE
    version constant int := 1;
    random_digits text := '';
    i int;
    timestamp_ms bigint;
    short_timestamp text;
BEGIN
    -- Generate 6 random digits
    FOR i IN 1..6 LOOP
            random_digits := random_digits || floor(random() * 10)::int;
        END LOOP;

    -- Get current timestamp in milliseconds
    timestamp_ms := (extract(epoch from clock_timestamp()) * 1000)::bigint;

    -- Take last 6 digits of timestamp
    short_timestamp := right(timestamp_ms::text, 6);

    RETURN 'BG' || version || random_digits || short_timestamp;
END;
$$;