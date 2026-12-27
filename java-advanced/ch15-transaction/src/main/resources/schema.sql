DROP TABLE IF EXISTS system_dict_data;
DROP TABLE IF EXISTS system_dict;

CREATE TABLE system_dict (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL
);

CREATE TABLE system_dict_data (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dict_id INT NOT NULL,
    label VARCHAR(50),
    data_value VARCHAR(50),
    created_at TIMESTAMP
);
