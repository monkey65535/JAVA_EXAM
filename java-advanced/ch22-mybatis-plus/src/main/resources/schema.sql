DROP TABLE IF EXISTS system_dict_data;
DROP TABLE IF EXISTS system_dict;

CREATE TABLE system_dict (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    code VARCHAR(50),
    scopes VARCHAR(20),
    remark VARCHAR(200),
    created_by INT,
    created_at DATETIME,
    updated_by INT,
    updated_at DATETIME,
    deleted TINYINT DEFAULT 0
);

CREATE TABLE system_dict_data (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dict_id INT NOT NULL,
    label VARCHAR(50),
    data_value VARCHAR(50),
    sort_no INT,
    created_at DATETIME
);
