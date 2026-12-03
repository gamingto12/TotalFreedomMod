package me.totalfreedom.totalfreedommod.cmd;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

import me.totalfreedom.totalfreedommod.cmd.internal.annotation.*;

import java.util.Random;

@Command(name = "cleanchat", description = "Clears the chat.", usage = "/cleanchat", aliases = {"cc", "clearchat"})
@Permission(permission = "tfm.admin.cleanchat")
public class Command_cleanchat extends FCommand
{
    private final Random RANDOM = new Random();
    @Callback
    public void execute(final CommandSender sender)
    {
        sendBlankComponent();

        adminAction(sender, "<red>Cleared chat.");
    }

    private void sendBlankComponent()
    {
        for (int i = 0; i < 2000; i++)
        {
            // Randomized space and newlines to bypass anti-spam measures
            Component blank = Component.space();
            for (int f = 0; f < RANDOM.nextInt(0, 250); f++)
            {
                blank = blank.append(Component.newline());
            }

            final Component blankComponent = blank.color(TextColor.color(RANDOM.nextInt(0, 0xFFFFFF)));

            Bukkit.getOnlinePlayers().stream().filter(player -> !plugin().al.isAdmin(player))
                    .forEach(player -> player.sendMessage(blankComponent));
        }
    }
}