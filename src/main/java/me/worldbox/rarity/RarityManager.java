package me.worldbox.rarity;
import java.util.concurrent.ThreadLocalRandom;
public final class RarityManager {
 private final WorldBoxRarity plugin;
 public RarityManager(WorldBoxRarity plugin){this.plugin=plugin;}
 public Rarity roll(){
  double total=0;
  for(Rarity r:Rarity.values()) total+=Math.max(0,plugin.getConfig().getDouble("rarity-chances."+r.name(),0));
  if(total<=0)return Rarity.COMMON;
  double n=ThreadLocalRandom.current().nextDouble(total);
  for(Rarity r:Rarity.values()){n-=Math.max(0,plugin.getConfig().getDouble("rarity-chances."+r.name(),0));if(n<0)return r;}
  return Rarity.COMMON;
 }
}
