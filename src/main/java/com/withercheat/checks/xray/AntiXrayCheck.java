package com.withercheat.checks.xray;

import com.withercheat.manager.Check;
import com.withercheat.WitherCheat;
import org.bukkit.entity.Player;
import com.comphenix.protocol.events.PacketContainer;

public class AntiXrayCheck implements Check {
    private final WitherCheat plugin;
    public AntiXrayCheck(WitherCheat plugin) {this.plugin = plugin;}
    @Override public void handle(Player player, PacketContainer packet) {}
}
