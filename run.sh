#!/usr/bin/env bash

set -e

read -rp "Database username: " DB_USERNAME
read -rsp "Database password: " DB_PASSWORD
echo

export DB_USERNAME DB_PASSWORD

mvn clean compile exec:java