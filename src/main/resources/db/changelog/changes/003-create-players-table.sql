
CREATE TABLE IF NOT EXISTS players (
                                       id BIGSERIAL PRIMARY KEY,
                                       first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    age INTEGER NOT NULL,
    nationality VARCHAR(255) NOT NULL,
    jersey_number INTEGER NOT NULL,
    position VARCHAR(50) NOT NULL,
    team_id BIGINT REFERENCES teams(id)
    );