package dev.anye.mc.nekoui.event;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.permissions.PermissionCheck;

import java.util.List;

public class CommandData {
	public final List<String> command;
	public final Code code;

	public CommandData(PermissionCheck permission, Code code, String... command) {
		this.code = code;
		this.command = List.of(command);
	}

	public CommandData(Code code, String... command) {
		this.code = code;
		this.command = List.of(command);
	}

	public int code(CommandContext<CommandSourceStack> context) {
		return code.code(context);
	}

	public interface Code {
		int code(CommandContext<CommandSourceStack> context);
	}

	public static CommandData create( Code code, String... command) {
		return new CommandData(code, command);
	}
}
