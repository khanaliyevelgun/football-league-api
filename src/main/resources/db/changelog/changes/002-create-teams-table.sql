
CREATE TABLE IF NOT EXISTS teams (
                                     id BIGSERIAL PRIMARY KEY,
                                     name VARCHAR(255) NOT NULL,
    city VARCHAR(255) NOT NULL,
    stadium VARCHAR(255) NOT NULL,
    found_year INTEGER NOT NULL,
    league_id BIGINT REFERENCES leagues(id)
    );