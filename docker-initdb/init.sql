-- init script to create separate databases for each service in local Postgres container
CREATE DATABASE profiledb;
CREATE DATABASE skilldb;
-- create a simple user (app) already exists; grants are default in this setup
