package com.zipster.hytalemmo.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.zipster.hytalemmo.playerclasses.ClassManager;
import com.zipster.hytalemmo.playerclasses.PlayerClass;
import javax.annotation.Nonnull;
import java.util.UUID;

public class ClassCommand extends AbstractPlayerCommand {

    private final ClassManager classManager;

    public ClassCommand(ClassManager classManager){
        super("class","View or Manage your class");
        this.classManager = classManager;
    }

    @Override
    protected void execute(@Nonnull CommandContext context,
                          @Nonnull Store<EntityStore> store,
                          @Nonnull Ref<EntityStore> ref,
                          @Nonnull PlayerRef playerRef,
                          @Nonnull World world) {

        UUID playerID = playerRef.getUuid();
        PlayerClass currentClass = classManager.getClass(playerID);

        context.sendMessage(Message.raw("Your current class is: " + currentClass.getDisplayName()));
    }
}
