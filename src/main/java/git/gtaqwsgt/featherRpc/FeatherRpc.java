package git.gtaqwsgt.featherRpc;

import net.digitalingot.feather.serverapi.api.FeatherAPI;
import net.digitalingot.feather.serverapi.api.event.player.PlayerHelloEvent;
import net.digitalingot.feather.serverapi.api.meta.DiscordActivity;
import net.digitalingot.feather.serverapi.api.player.FeatherPlayer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public final class FeatherRpc extends JavaPlugin {


    public static String prefix= "&7[&cFeatherRPC&7] &r&f";

    @Override
    public void onEnable() {
        // Plugin startup logic
        Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', prefix + " Start Up"));

        FeatherAPI.getEventService().subscribe(
                PlayerHelloEvent.class,
                event -> {
                    FeatherPlayer featherPlayer = event.getPlayer();
                    getLogger().info(featherPlayer.getName() + " is using Feather!");
                    getLogger().info("Platform: " + event.getPlatform());
                    getLogger().info("Enabled mods: " + event.getFeatherMods().size());

                    // Update Discord activity when player joins
                    DiscordActivity activity = DiscordActivity.builder()
                            .withImage("https://static.wikia.nocookie.net/minecraft_gamepedia/images/c/c7/Grass_Block.png/revision/latest?cb=20230226144250")
                            .withImageText("Minecraft")
                            .withState("Playing with Cubes")
                            .withDetails("Cubes")
                            .build();
                    FeatherAPI.getMetaService().updateDiscordActivity(featherPlayer, activity);
                }
        );
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
