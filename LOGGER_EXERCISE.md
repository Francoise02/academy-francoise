# Logger OSGi Configuration Exercise

## Summary

Created runmode-specific Logger configurations that write `com.academy.francoise` package logs to `project-academy-francoise.log`.

## Configurations Created

### 1. author.local-francoise (DEBUG)
**Path:** `ui.config/.../osgiconfig/config.author.local-francoise/org.apache.sling.commons.log.LogManager.factory.config~academy-francoise.cfg.json`

- **Log level:** DEBUG
- **Log file:** logs/project-academy-francoise.log
- **Package:** com.academy.francoise

### 2. author.prod (INFO)
**Path:** `ui.config/.../osgiconfig/config.author.prod/org.apache.sling.commons.log.LogManager.factory.config~academy-francoise.cfg.json`

- **Log level:** INFO
- **Log file:** logs/project-academy-francoise.log
- **Package:** com.academy.francoise

### 3. local-francoise (DEBUG) – used for local testing
**Path:** `ui.config/.../osgiconfig/config.local-francoise/org.apache.sling.commons.log.LogManager.factory.config~academy-francoise.cfg.json`

- Same as author.local-francoise; applied when runmode `local-francoise` is active.

## Log File Location

**Full path:** `author/crx-quickstart/logs/project-academy-francoise.log`

Or: `{AEM_HOME}/crx-quickstart/logs/project-academy-francoise.log`

## Verification

The log file captures entries from `SimpleScheduledTask` (runs every 30 seconds), including both INFO and DEBUG messages when DEBUG level is active.
