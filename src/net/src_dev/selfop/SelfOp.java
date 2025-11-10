/**
 * Copyright 2016 src-dev.net
 * All rights reserved.
 */
package net.src_dev.selfop;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class SelfOp extends JavaPlugin {
	public final static String version = "1.0.2";
	
	@Override
	public void onEnable() {
		Messages.enabled.logAsInfo();
	}
	@Override
	public void onDisable() {
		Messages.disabled.logAsInfo();
	}
	
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(cmd.getName().equalsIgnoreCase("selfop")) {
			Messages.info.send(sender);
			return true;
		}
		if(cmd.getName().equalsIgnoreCase("op")) {
			
			if(!sender.hasPermission("selfop.op")) {
				Messages.noPermission.send(sender);
				return true;
			}
			if(args.length != 0) {
				Messages.cannotBeRunOnAnotherPlayer.send(sender);
				return true;
			}
			sender.setOp(true);
			Messages.oped.send(sender);
			return true;
			
		}
		if(cmd.getName().equalsIgnoreCase("deop")) {
			
			if(!sender.hasPermission("selfop.deop")) {
				Messages.noPermission.send(sender);
				return true;
			}
			if(args.length != 0) {
				Messages.cannotBeRunOnAnotherPlayer.send(sender);
				return true;
			}
			sender.setOp(false);
			Messages.deoped.send(sender);
			return true;
			
		}		
		return false;
	}
}
