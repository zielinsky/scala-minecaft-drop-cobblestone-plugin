package com.zielinsky.cobblestonedrop

import org.bukkit.Material
import org.bukkit.block.Block
import org.bukkit.event.block.BlockBreakEvent
import org.bukkit.inventory.ItemStack

import scala.annotation.tailrec
import scala.util.Random

object CobblestoneDrop {
  case class Item(material: Material, amount: Int, chance: Double, maxY: Int)

  private val random = new Random()
  
  private def checkBlockY(blockY: Int, yMax: Int): Boolean =
    blockY <= yMax

  private def chooseDropItem(block: Block, items: List[Item]): Option[Item] =
    if (block.getType() != Material.STONE)
      return None

    val randomChance = random.nextDouble() * 100
    val blockY = block.getY()

    @tailrec
    def chooseItem(acc: Double, items: List[Item]): Option[Item] =
      items match 
        case (item @ Item(material, amount, chance, _)) :: tail if acc <= 100.0 =>

          val newAcc = acc + chance
          if (randomChance <= newAcc)
            Some(item)
          else
            chooseItem(newAcc, tail)
        case _ =>
          None
    
    val filteredItems = items.filter(item => checkBlockY(blockY, item.maxY))
    chooseItem(0.0, filteredItems)
    
  
  def dropCobblestone(event: BlockBreakEvent, items: List[Item]): Unit =
    val player = event.getPlayer()
    val block = event.getBlock()

    chooseDropItem(block, items) match
      case Some(Item(material, amount, _, _)) =>
        val stack = new ItemStack(material, amount)
        player.getWorld.dropItemNaturally(block.getLocation, stack)
      case _ => 
        ()

}
