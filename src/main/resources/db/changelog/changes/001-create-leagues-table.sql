CREATE TABLE IF NOT EXISTS leagues (
                                       id BIGSERIAL PRIMARY KEY,
                                       name VARCHAR(255) NOT NULL,
    country VARCHAR(255) NOT NULL,
    season VARCHAR(255) NOT NULL,
    number_of_teams INTEGER NOT NULL
    );