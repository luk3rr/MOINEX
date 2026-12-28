-- Migration: V040__create_mcp_call.sql
-- Created on: December 28, 2026

CREATE TABLE IF NOT EXISTS mcp_call (
    id           INTEGER PRIMARY KEY AUTOINCREMENT,
    created_at   VARCHAR(255) NOT NULL,
    tool         VARCHAR(100) NOT NULL,
    outcome      VARCHAR(10)  NOT NULL,
    is_write     BOOLEAN      NOT NULL DEFAULT 0,
    dry_run      BOOLEAN      NOT NULL DEFAULT 0,
    message      TEXT,
    changes_json TEXT
);

CREATE INDEX IF NOT EXISTS idx_mcp_call_created_at ON mcp_call (created_at);
