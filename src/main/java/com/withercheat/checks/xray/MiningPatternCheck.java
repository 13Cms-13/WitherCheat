package com.withercheat.checks.xray;

import com.withercheat.manager.Check;
import com.withercheat.WitherCheat;
import org.bukkit.entity.Player;
import com.comphenix.protocol.events.PacketContainer;

public class MiningPatternCheck implements Check {
    private final WitherCheat plugin;
    public MiningPatternCheck(WitherCheat plugin) {this.plugin = plugin;}
    @Override public void handle(Player player, PacketContainer packet) {}
}
