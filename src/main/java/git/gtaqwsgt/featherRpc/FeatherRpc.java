package git.gtaqwsgt.featherRpc;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public final class FeatherRpc extends JavaPlugin {


    public static String prefix= "&7[&cFeatherRPC&7] &r&f";

    @Override
    public void onEnable() {
        // Plugin startup logic
        Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', prefix+"Start Up"));
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
