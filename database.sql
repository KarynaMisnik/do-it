-- Create application database
CREATE DATABASE IF NOT EXISTS todo;

-- Create dedicated database user
CREATE USER IF NOT EXISTS 'todo_user'@'localhost'
IDENTIFIED BY 'REPLACE_WITH_YOUR_PASSWORD';

-- Grant database permissions
GRANT ALL PRIVILEGES ON todo.* TO 'todo_user'@'localhost';