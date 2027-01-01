package me.worldbox.rarity;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.block.Container;
import org.bukkit.inventory.Inventory;
import org.bukkit.persistence.PersistentDataType;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
public final class DropManager {
 private final WorldBoxRarity plugin; private final RarityManager rarities; private final RewardManager rewards=new RewardManager();
 private final NamespacedKey key; private final List<Location> drops=new ArrayList<>();
 public DropManager(WorldBoxRarity p,RarityManager r){plugin=p;rarities=r;key=new NamespacedKey(p,"airdrop");}
 public void spawn(Location origin,boolean far){
  World w=origin.getWorld();if(w==null)return;
  String type=far?"far":"near",prefix="airdrop."+type+"-";
  int min=plugin.getConfig().getInt(prefix+"min-distance",far?500:30),max=plugin.getConfig().getInt(prefix+"max-distance",far?1200:80);
  if(max<min)max=min;
  double a=ThreadLocalRandom.current().nextDouble(Math.PI*2);int d=ThreadLocalRandom.current().nextInt(min,max+1);
  int x=origin.getBlockX()+(int)Math.round(Math.cos(a)*d),z=origin.getBlockZ()+(int)Math.round(Math.sin(a)*d);
  int y=w.getHighestBlockYAt(x,z)+1;Block b=w.getBlockAt(x,y,z);
  if(!b.getType().isAir()){b=w.getBlockAt(x,y+1,z);if(!b.getType().isAir()){Bukkit.broadcastMessage(ChatColor.RED+"Не удалось найти место для аирдропа.");return;}}
  b.setType(Material.CHEST);if(!(b.getState() instanceof Container c))return;
  Rarity rarity=rarities.roll();c.getPersistentDataContainer().set(key,PersistentDataType.BYTE,(byte)1);c.update();
  Inventory inv=c.getInventory();rewards.fill(inv,rarity);Location loc=b.getLocation();drops.add(loc);
  w.spawnParticle(Particle.END_ROD,loc.clone().add(.5,1.2,.5),45,.5,.8,.5,.03);
  w.playSound(loc,Sound.UI_TOAST_CHALLENGE_COMPLETE,1f,1f);
  if(plugin.getConfig().getBoolean("airdrop.announce",true))Bukkit.broadcastMessage(ChatColor.GOLD+"[WorldBox] "+ChatColor.YELLOW+"Аирдроп "+type+": "+rarity.formatted()+ChatColor.GRAY+" — "+x+", "+y+", "+z);
 }
 public Location nearest(Location from){return select(from,false);}
 public Location farthest(Location from){return select(from,true);}
 private Location select(Location from,boolean far){var stream=drops.stream().filter(l->l.getWorld()!=null&&l.getWorld().equals(from.getWorld()));var cmp=Comparator.comparingDouble(from::distanceSquared);return far?stream.max(cmp).orElse(null):stream.min(cmp).orElse(null);}
 public boolean isProtected(Block b){
  if(!plugin.getConfig().getBoolean("airdrop.protect-container",true)||!(b.getState() instanceof Container c))return false;
  return c.getPersistentDataContainer().has(key,PersistentDataType.BYTE);
 }
}
