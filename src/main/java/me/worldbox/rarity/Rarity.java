package me.worldbox.rarity;
import org.bukkit.ChatColor;
public enum Rarity {
 COMMON("Обычная",ChatColor.WHITE), UNCOMMON("Необычная",ChatColor.GREEN),
 RARE("Редкая",ChatColor.AQUA), EPIC("Эпическая",ChatColor.LIGHT_PURPLE),
 LEGENDARY("Легендарная",ChatColor.GOLD), MYTHIC("Мифическая",ChatColor.RED),
 DIVINE("Божественная",ChatColor.YELLOW), COSMIC("Космическая",ChatColor.DARK_PURPLE);
 private final String name; private final ChatColor color;
 Rarity(String name,ChatColor color){this.name=name;this.color=color;}
 public String formatted(){return color+name+ChatColor.RESET;}
}
