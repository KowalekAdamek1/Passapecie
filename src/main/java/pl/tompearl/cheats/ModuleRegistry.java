package pl.tompearl.cheats;

import java.util.ArrayList;
import java.util.List;

/** Central catalogue for every module shown in TomPearlCheats. */
public final class ModuleRegistry {
    private ModuleRegistry() {}

    public record ModuleInfo(String name, String category, String description, boolean hasSettings) {}

    private static final List<ModuleInfo> MODULES = List.of(
        // Combat
        m("KillAura", "Combat", "Combat target automation", true),
        m("TriggerBot", "Combat", "Attack when the crosshair is on a target", true),
        m("AutoClicker", "Combat", "Configurable click helper", true),
        m("AimAssist", "Combat", "Camera assistance", true),
        m("Reach", "Combat", "Reach diagnostics and local testing", true),
        m("Velocity", "Combat", "Knockback test controls", true),
        m("AntiKnockback", "Combat", "Knockback test controls", true),
        m("Criticals", "Combat", "Critical-hit timing helper", true),
        m("AutoTotem", "Combat", "Totem inventory helper", true),
        m("AutoArmor", "Combat", "Armor equip helper", true),
        m("AutoSoup", "Combat", "Soup use helper", true),
        m("AutoPot", "Combat", "Potion use helper", true),
        m("AutoEat", "Combat", "Food use helper", true),
        m("AutoWeapon", "Combat", "Weapon selection helper", true),
        m("Hitboxes", "Combat", "Entity hitbox visualization", true),
        m("BowAimbot", "Combat", "Bow aiming practice helper", true),
        m("FastBow", "Combat", "Bow draw diagnostics", true),
        m("CrystalAura", "Combat", "Crystal combat test module", true),
        m("Surround", "Combat", "Local block placement helper", true),
        m("Web", "Combat", "Web placement helper for private test worlds", true),
        m("BowCart", "Combat", "BowCart integration", true),

        // Movement
        m("Fly", "Movement", "Flight controls for private worlds", true),
        m("NoFall", "Movement", "Fall-damage test helper", true),
        m("Speed", "Movement", "Movement speed controls", true),
        m("Bhop", "Movement", "Bunny-hop movement helper", true),
        m("Jesus", "Movement", "Water movement helper", true),
        m("WaterWalk", "Movement", "Water surface test helper", true),
        m("Spider", "Movement", "Wall-climb test helper", true),
        m("Step", "Movement", "Step-height controls", true),
        m("Phase", "Movement", "Collision test helper", true),
        m("VClip", "Movement", "Vertical clip test helper", true),
        m("Freecam", "Movement", "Detached camera for exploration", true),
        m("Blink", "Movement", "Movement packet diagnostics", true),
        m("Timer", "Movement", "Client tick-rate test control", true),
        m("ElytraFly", "Movement", "Elytra flight helper", true),
        m("BoatFly", "Movement", "Boat movement test helper", true),
        m("Scaffold", "Movement", "Block placement helper", true),
        m("SafeWalk", "Movement", "Edge-sneak helper", true),

        // Player
        m("AutoMine", "Player", "Mining helper", true),
        m("AutoTool", "Player", "Select the best tool", true),
        m("AntiAFK", "Player", "AFK activity helper", true),
        m("AutoFish", "Player", "Fishing helper", true),
        m("AutoReconnect", "Player", "Reconnect preferences", true),
        m("Baritone", "Player", "Pathfinding integration", true),
        m("AutoRespawn", "Player", "Respawn helper", true),
        m("FastPlace", "Player", "Placement speed helper", true),
        m("InventoryMove", "Player", "Movement while inventory is open", true),
        m("NoSlow", "Player", "Item-use movement diagnostics", true),
        m("AutoClickGUI", "Player", "Inventory interaction helper", true),
        m("ChestStealer", "Player", "Container transfer helper", true),

        // Render
        m("X-Ray", "Render", "Ore visibility for local testing", true),
        m("ESP", "Render", "Entity outlines", true),
        m("Tracers", "Render", "Entity direction lines", true),
        m("ChestESP", "Render", "Chest highlighting", true),
        m("StorageESP", "Render", "Storage highlighting", true),
        m("Nametags", "Render", "Enhanced name labels", true),
        m("Fullbright", "Render", "Maximum world brightness", true),
        m("NoRender", "Render", "Disable selected visual effects", true),
        m("ItemESP", "Render", "Dropped item highlighting", true),
        m("PlayerESP", "Render", "Player highlighting", true),
        m("CaveFinder", "Render", "Cave visibility diagnostics", true),

        // World
        m("Nuker", "World", "Area mining for private test worlds", true),
        m("SpeedMine", "World", "Mining speed controls", true),
        m("FastBreak", "World", "Block break diagnostics", true),
        m("AutoBuild", "World", "Blueprint placement helper", true),
        m("ScaffoldWalk", "World", "Temporary bridge helper", true),
        m("BlockESP", "World", "Block highlighting", true),
        m("SeedOverlay", "World", "World seed and map diagnostics", true),

        // Misc
        m("Notifications", "Misc", "Client event notifications", true),
        m("AutoGG", "Misc", "Post-match chat helper", true),
        m("ChatTweaks", "Misc", "Chat formatting and filters", true),
        m("Coordinates", "Misc", "Coordinate overlay", true),
        m("ModuleList", "Misc", "Enabled module HUD", true)
    );

    private static ModuleInfo m(String n, String c, String d, boolean s) { return new ModuleInfo(n, c, d, s); }
    public static List<ModuleInfo> all() { return new ArrayList<>(MODULES); }
}
