package com.zielinsky.cobblestonedrop

import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.event.block.BlockBreakEvent
import org.bukkit.event.{EventHandler, EventPriority, Listener}
import org.bukkit.Bukkit
import org.bukkit.Material

import scala.jdk.CollectionConverters._

class Main extends JavaPlugin with Listener {

  private var itemsConfig: List[CobblestoneDrop.Item] = List()

  override def onEnable(): Unit = {
    getLogger.info("CobblestoneDrop has been enabled!")
    
    Bukkit.getPluginManager.registerEvents(this, this)
    
    saveDefaultConfig()

    val itemsSection = getConfig.getConfigurationSection("items")
    itemsConfig = itemsSection.getKeys(false).asScala.toList.map { key =>
        val material = Material.getMaterial(key.toUpperCase)
        val item = itemsSection.getConfigurationSection(key)
        CobblestoneDrop.Item(material, item.getInt("amount"), item.getDouble("chance"), item.getInt("maxY"))
      }
  }

  override def onDisable(): Unit = {
    getLogger.info("CobblestoneDrop has been disabled!")
  }

  @EventHandler(priority = EventPriority.HIGH)
  def onBlockBreak(event: BlockBreakEvent): Unit =
    CobblestoneDrop.dropCobblestone(event, itemsConfig)
} 