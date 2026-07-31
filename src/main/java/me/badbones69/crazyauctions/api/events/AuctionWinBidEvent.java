package me.badbones69.crazyauctions.api.events;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

/**
 *
 * @author BadBones69
 *
 * This event is fired when a bidding item's time has run out and so a player wins the item.
 *
 */
public class AuctionWinBidEvent extends Event {
	
	private static final HandlerList handlers = new HandlerList();
	private Player player;
	private String seller;
	private long bid;
	private ItemStack item;
	private UUID playerUuid;
	
	/**
	 *
	 * @param player
	 * @param item
	 * @param bid
	 */
	public AuctionWinBidEvent(Player player, ItemStack item, long bid, String sellerName) {
		this(player, player == null ? null : player.getUniqueId(), item, bid, sellerName);
	}

	public AuctionWinBidEvent(Player player, UUID playerUuid, ItemStack item, long bid, String sellerName) {
		this.player = player;
		this.playerUuid = playerUuid;
		this.item = item;
		this.bid = bid;
		this.seller = sellerName;
	}
	
	public static HandlerList getHandlerList() {
		return handlers;
	}
	
	public HandlerList getHandlers() {
		return handlers;
	}
	
	public Player getPlayer() {
		return player;
	}

	/**
	 * @return the winning bidder's UUID, including when they are offline.
	 */
	public UUID getPlayerUuid() {
		return playerUuid;
	}
	
	public ItemStack getItem() {
		return item;
	}
	
	public long getBid() {
		return bid;
	}
	
	public String getSellerName() {
		return seller;
	}
	
}
