package com.heishandashu.breedingwatch.net;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

/**
 * 发送端抽象。
 *
 * <p>Fabric 发送一个 payload 需要 canSend + 静态 send。把这一处细节抽成接口，
 * 服务端逻辑（{@code WatchServer}）就不必为了一行发送而耦合网络实现。</p>
 *
 * <p>实现方在各自的入口里注入，见 {@link VbwNetworking#SENDER}。</p>
 */
public interface PacketSender {

    /** 尽力发送：对端没装模组时静默降级，绝不抛异常。 */
    void send(ServerPlayer player, CustomPacketPayload payload);

    /** 未注入时的兜底实现（专用服务端早期阶段可能还没就绪）。 */
    PacketSender NOOP = (player, payload) -> {
        // 什么也不做：宁可让这一轮没有输出，也不能在 tick 线程里炸掉
    };
}
