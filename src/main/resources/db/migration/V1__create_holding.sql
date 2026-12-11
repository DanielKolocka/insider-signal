CREATE TABLE holding (
    id BIGSERIAL PRIMARY KEY,
    ticker VARCHAR(8) NOT NULL UNIQUE,
    shares NUMERIC(20,8) NOT NULL CHECK ( shares != 0 )
);