package me.apip.wdlogger.packets

import dev.waterdog.waterdogpe.network.protocol.handler.PluginPacketHandler
import dev.waterdog.waterdogpe.player.ProxiedPlayer
import org.apache.logging.log4j.Logger
import org.cloudburstmc.protocol.bedrock.PacketDirection
import org.cloudburstmc.protocol.bedrock.packet.BedrockPacket
import org.cloudburstmc.protocol.bedrock.packet.BedrockPacketType
import org.cloudburstmc.protocol.common.PacketSignal

class PacketLoggerHandler(private val player: ProxiedPlayer, private val logger: Logger) : PluginPacketHandler {
    override fun handlePacket(packet: BedrockPacket, direction: PacketDirection?): PacketSignal {
        when (packet.packetType) {
            BedrockPacketType.UNKNOWN,
//            BedrockPacketType.MOVE_ENTITY_DELTA,
//            BedrockPacketType.SET_ENTITY_MOTION,
//            BedrockPacketType.LEVEL_CHUNK
//            You can filter out packet here, :D
                 -> {
                return PacketSignal.UNHANDLED
            }
        }
        // You can also filter out packet direction here
        val directionStr = if (direction == PacketDirection.CLIENT_BOUND) "CLIENT_BOUND" else return PacketSignal.UNHANDLED
        this.logger.info(
            "[{}] {} - {}",
            this.player.name,
            directionStr,
            packet.javaClass.getSimpleName()
        )
        return PacketSignal.UNHANDLED
    }
}