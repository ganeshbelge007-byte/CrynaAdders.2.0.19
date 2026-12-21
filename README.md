# CrynaAdders

Original custom-content plugin foundation for Paper 26.3 / Java 25.

## Build
Run `mvn clean package` with JDK 25. The output JAR is in `target/CrynaAdders-1.0.0.jar`.

## Install
1. Put the JAR in the Paper server's `plugins` folder.
2. Start the server once.
3. Edit `plugins/CrynaAdders/config.yml`.
4. Run `/ca reload`.

## Commands
- `/ca` or `/ca menu`
- `/ca help`
- `/ca list`
- `/ca give <player> <item>`
- `/ca reload` (admin permission)

## Add an item
Add an entry under `items:` in config.yml. Example:

```yml
items:
  moon_shard:
    material: AMETHYST_SHARD
    name: "<gradient:#8b5cf6:#38bdf8><bold>Moon Shard</bold></gradient>"
    lore:
      - "<gray>A custom item."
    amount: 1
```

This starter provides configurable custom item identities, a menu, commands, MiniMessage text and a GitHub Actions build workflow. Custom block placement, model/resource-pack generation, armor systems and recipes are planned as subsequent modules; they are not claimed as implemented in this starter.
