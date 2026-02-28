CREATE INDEX idx_productos_jsonb_atributos ON productos_jsonb USING GIN (atributos);
