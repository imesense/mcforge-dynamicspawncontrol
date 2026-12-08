package org.imesense.dynamicspawncontrol.command.gameplay;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.MathHelper;

import javax.annotation.Nonnull;

public class SetHungerCommand extends CommandBase
{
    @Nonnull
    @Override
    public String getName()
    {
        return "dsc_set_hunger";
    }

    @Nonnull
    @Override
    public String getUsage(@Nonnull ICommandSender iCommandSender)
    {
        return "/dsc_set_hunger <0-20> [player]";
    }

    @Override
    public int getRequiredPermissionLevel()
    {
        return 2;
    }

    @Override
    public void execute(@Nonnull MinecraftServer minecraftServer, @Nonnull ICommandSender iCommandSender, @Nonnull String... args) throws CommandException
    {
        if (args.length < 1)
        {
            throw new CommandException(getUsage(iCommandSender));
        }

        int hunger = MathHelper.clamp(parseInt(args[0]), 0, 20);

        EntityPlayer target;

        if (args.length >= 2)
        {
            target = getPlayer(minecraftServer, iCommandSender, args[1]);
        }
        else
        {
            target = getCommandSenderAsPlayer(iCommandSender);
        }

        target.getFoodStats().setFoodLevel(hunger);
        target.getFoodStats().setFoodSaturationLevel(0.0F);

        notifyCommandListener(iCommandSender, this,
                "Hunger of %s set to %s",
                target.getName(),
                hunger
        );
    }
}
