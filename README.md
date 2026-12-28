# InmisAddon (NeoForge 1.21.1 port)
InmisAddon is an addon for the [Inmis](https://github.com/Draylar/inmis) mod that renders backpacks as 3D models on the player's back.

This branch is a **NeoForge 1.21.1** port of the Fabric original. It targets the NeoForge Inmis `2.8.1-2.9.4-1.21.1`.

### Differences from the Fabric version
- Backpacks worn in a **Curios** slot get the 3D model (replaces the Trinkets renderer mixin). Curios is optional.
- The LibZ inventory tab is not ported.

### Building
Copy `inmis-2.8.1-2.9.4-1.21.1.jar` into `libs/` (it is not on any Maven repository), then run `./gradlew build`.

### License
InmisAddon is licensed under MIT.
