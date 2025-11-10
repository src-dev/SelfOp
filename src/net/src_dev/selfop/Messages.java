/**
 * Copyright 2016 src-dev.net
 * All rights reserved.
 */
package net.src_dev.selfop;

import org.bukkit.configuration.file.FileConfiguration;

import net.src_dev.selfop.library.messageapi.MessageHandler;
import net.src_dev.selfop.library.messageapi.MultiMessage;
import net.src_dev.selfop.library.messageapi.Message;

public class Messages extends MessageHandler {
	public Messages(FileConfiguration config) {
		super(config);
	}
	
	public static MultiMessage enabled = new MultiMessage(new String[]{
			"[SelfOp] Version " + SelfOp.version,
			"[SelfOp] Successfully enabled."
			}); 
	public static Message disabled = new Message("[SelfOp] Disabled.");
	
	public static MultiMessage info = new MultiMessage(new String[]{
			"&6[SelfOp] &7Version &c" + SelfOp.version,
			"&6[SelfOp] &7By &cS_Ryan"
			}).color();
	public static Message noPermission = new Message("&cYou do not have permission for that command.").color();
	public static Message oped = new Message("&6[SelfOp] &7You opped yourself.").color();
	public static Message deoped = new Message("&6[SelfOp] &cYou deoped yourself.").color();
	public static Message cannotBeRunOnAnotherPlayer = new Message("&6[SelfOp] &cYou cannot op nor deop another player. This can be done from the console.").color();
}
