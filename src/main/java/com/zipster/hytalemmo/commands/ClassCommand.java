package com.zipster.hytalemmo.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.zipster.hytalemmo.playerclasses.ClassManager;
import com.zipster.hytalemmo.playerclasses.PlayerClass;
import javax.annotation.Nonnull;
import java.util.UUID;

public class ClassCommand extends AbstractCommandCollection {

    private final ClassManager classManager;

    public ClassCommand(ClassManager classManager) {
        super("class", "View or Manage your class");
        this.classManager = classManager;

        addSubCommand(new SetClassCommand());
        addSubCommand(new ClassInfoCommand());
        addSubCommand(new ClearClassCommand());
    }


    class SetClassCommand extends AbstractPlayerCommand {

        private final RequiredArg<String> setArg = this.withRequiredArg("newClass", "The desired player class", ArgTypes.STRING);

        public SetClassCommand() {
            super("set", "Set your player class");
        }

        @Override
        protected void execute(@Nonnull CommandContext context,
                               @Nonnull Store<EntityStore> store,
                               @Nonnull Ref<EntityStore> ref,
                               @Nonnull PlayerRef playerRef,
                               @Nonnull World world) {

            UUID playerID = playerRef.getUuid();
            String chosenClass = context.get(setArg).toLowerCase();
            PlayerClass parsedClass = switch (chosenClass) {
                case "warrior" -> PlayerClass.WARRIOR;
                case "mage" -> PlayerClass.MAGE;
                case "priest" -> PlayerClass.HEALER;
                case "rogue" -> PlayerClass.ROGUE;
                default -> null;
            };

            if (null != parsedClass){
                classManager.setClass(playerID, parsedClass);

                context.sendMessage(Message.raw("Set class to: " + classManager.getClass(playerID).getDisplayName()));
            }else{
                context.sendMessage(Message.raw("Invalid Class Name"));
            }
        }
    }

    class ClassInfoCommand extends AbstractPlayerCommand {

        public ClassInfoCommand() {
            super("info", "See your player class");
        }

        @Override
        protected void execute(@Nonnull CommandContext context,
                               @Nonnull Store<EntityStore> store,
                               @Nonnull Ref<EntityStore> ref,
                               @Nonnull PlayerRef playerRef,
                               @Nonnull World world) {

            UUID playerID = playerRef.getUuid();
            context.sendMessage(Message.raw("Your class is: " + classManager.getClass(playerID).getDisplayName()));
        }
    }

    class ClearClassCommand extends AbstractPlayerCommand {

        public ClearClassCommand() {
            super("clear", "Reset your player class");
        }

        @Override
        protected void execute(@Nonnull CommandContext context,
                               @Nonnull Store<EntityStore> store,
                               @Nonnull Ref<EntityStore> ref,
                               @Nonnull PlayerRef playerRef,
                               @Nonnull World world) {

            UUID playerID = playerRef.getUuid();
            classManager.clearClass(playerID);
            context.sendMessage(Message.raw("Your class has been reset to: " + classManager.getClass(playerID).getDisplayName()));
        }
    }
}
