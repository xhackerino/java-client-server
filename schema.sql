-- Tables the server expects. The server reads some columns by position, so keep the order.
CREATE TABLE users (
    login TEXT PRIMARY KEY,
    pass  TEXT NOT NULL
);

CREATE TABLE studygroups (
    id               SERIAL PRIMARY KEY,
    owner            TEXT NOT NULL,
    name             TEXT NOT NULL,
    x                INTEGER NOT NULL,
    y                DOUBLE PRECISION NOT NULL,
    date             TEXT NOT NULL,
    studentscount    INTEGER NOT NULL,
    expelledstudents INTEGER,
    formofeducation  TEXT,
    semester         TEXT NOT NULL,
    adminname        TEXT NOT NULL,
    adminpassid      TEXT NOT NULL,
    admineyecolor    TEXT NOT NULL,
    adminnationality TEXT
);
