package me.totalfreedom.totalfreedommod.cmd;

import me.totalfreedom.api.cmd.FCommand;
import me.totalfreedom.api.cmd.SourceType;
import me.totalfreedom.api.cmd.annotation.Callback;
import me.totalfreedom.api.cmd.annotation.Command;
import me.totalfreedom.api.cmd.annotation.Permission;
import org.bukkit.command.CommandSender;

@Command(name = "discord", description = "Send a link to the server's Discord", usage = "/discord")
@Permission(permission = "tfm.player.discord", source = SourceType.BOTH)
public class Command_discord extends FCommand
{
    @Callback
    public void showInvite(final CommandSender sender)
    {
        msg(sender,
                """
                <dark_aqua>Use this link to join our Discord server:
                <aqua><discord_invite>
                <dark_aqua>You must be 13 years or older to use Discord, their ToS says so!
                """,
                MessageUtils.unparsed("discord_invite", getConfigEntry("DISCORD_INVITE").getString()));
    }
}
