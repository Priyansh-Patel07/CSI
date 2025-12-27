CREATE TABLE contest_problem (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    contest_id BIGINT,
    problem_id VARCHAR(50),

    FOREIGN KEY (contest_id) REFERENCES contest(id)
);