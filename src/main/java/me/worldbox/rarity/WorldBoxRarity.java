package me.worldbox.rarity;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.plugin.java.JavaPlugin;
public final class WorldBoxRarity extends JavaPlugin implements Listener {
 private RarityManager rarity;private DropManager drops;
 @Override public void onEnable(){saveDefaultConfig();rarity=new RarityManager(this);drops=new DropManager(this,rarity);getServer().getPluginManager().registerEvents(this,this);getLogger().info("WorldBoxRarity 2.0 enabled");}
 @Override public boolean onCommand(CommandSender s,Command c,String label,String[] a){
  if(!s.hasPermission("worldboxrarity.admin")){s.sendMessage(ChatColor.RED+"Нет прав.");return true;}
  if(a.length==0||a[0].equalsIgnoreCase("help")){s.sendMessage(ChatColor.GOLD+"WorldBoxRarity 2.0");s.sendMessage("/wbr test");s.sendMessage("/wbr drop near|far");s.sendMessage("/wbr tp near|far");s.sendMessage("/wbr reload");return true;}
  switch(a[0].toLowerCase()){
   case "test"->s.sendMessage(ChatColor.GOLD+"Редкость: "+rarity.roll().formatted());
   case "reload"->{reloadConfig();s.sendMessage(ChatColor.GREEN+"Конфиг обновлён.");}
   case "drop"->{if(!(s instanceof Player p)){s.sendMessage("Только игрок.");return true;}if(a.length<2){s.sendMessage("Используй /wbr drop near или far");return true;}if(a[1].equalsIgnoreCase("near"))drops.spawn(p.getLocation(),false);else if(a[1].equalsIgnoreCase("far"))drops.spawn(p.getLocation(),true);else s.sendMessage("Укажи near или far.");}
   case "tp"->{if(!(s instanceof Player p)){s.sendMessage("Только игрок.");return true;}if(a.length<2){s.sendMessage("Используй /wbr tp near или far");return true;}Location to=a[1].equalsIgnoreCase("near")?drops.nearest(p.getLocation()):a[1].equalsIgnoreCase("far")?drops.farthest(p.getLocation()):null;if(to==null){p.sendMessage(ChatColor.RED+"Аирдроп не найден в этом мире или сервер перезапускался.");return true;}to=to.clone().add(.5,1,.5);to.setYaw(p.getLocation().getYaw());to.setPitch(p.getLocation().getPitch());p.teleport(to);p.sendMessage(ChatColor.GREEN+"Телепортация к аирдропу.");}
   default->s.sendMessage(ChatColor.RED+"Неизвестная команда. /wbr help");
  }return true;
 }
 @EventHandler public void onBreak(BlockBreakEvent e){Block b=e.getBlock();if(drops.isProtected(b)){e.setCancelled(true);e.getPlayer().sendMessage(ChatColor.RED+"Ящик аирдропа защищён!");}}
}
