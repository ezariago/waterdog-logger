package me.apip.wdlogger

import dev.waterdog.waterdogpe.event.EventPriority
import dev.waterdog.waterdogpe.event.defaults.ServerConnectedEvent
import dev.waterdog.waterdogpe.network.protocol.handler.PluginPacketHandler
import dev.waterdog.waterdogpe.player.ProxiedPlayer
import dev.waterdog.waterdogpe.plugin.Plugin
import me.apip.wdlogger.packets.PacketLoggerHandler


class WaterdogLogger: Plugin() {
    override fun onEnable() {
        this.logger.info("PacketLogger enabled!")
        this.proxy.eventManager.subscribe(
            ServerConnectedEvent::class.java,
            { event -> registerPacketHandler(event.getPlayer()) },
            EventPriority.NORMAL
        )
    }

    override fun onDisable() {
        this.logger.info("PacketLogger disabled!")
    }

    private fun registerPacketHandler(player: ProxiedPlayer) {
        val handler: PluginPacketHandler = PacketLoggerHandler(player, this.logger)
        player.pluginPacketHandlers.add(handler)
        this.logger.info("Packet logger registered for player: {}", player.getName())
    }


}