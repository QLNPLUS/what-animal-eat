package com.what_animals_eat;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.ai.goal.TemptGoal;

final class AttractantHandler {
    private AttractantHandler() {
    }

    /**
     * Only animals that actually have an attractant rule are taken over. Animals without a rule keep every goal they
     * were given, including the TemptGoals of other mods, so modded mobs that use TemptGoal for their own logic keep
     * working. When a rule disappears (for example after /reload), only this mod's own goal is removed.
     */
    static void configure(Animal animal) {
        if (animal.level().isClientSide) {
            return;
        }

        AttractantRules.FoodRule rule = AttractantRules.forAnimal(animal);
        if (rule == null || rule.isEmpty()) {
            if (hasAttractantGoal(animal)) {
                animal.goalSelector.removeAllGoals(goal -> goal instanceof AttractantGoal);
            }
            return;
        }

        boolean alreadyManaged = hasAttractantGoal(animal) && !hasTemptGoal(animal);
        if (alreadyManaged) {
            return;
        }

        animal.goalSelector.removeAllGoals(goal -> goal instanceof TemptGoal || goal instanceof AttractantGoal);
        animal.goalSelector.addGoal(3, new AttractantGoal(animal, 1.25D));
    }

    private static boolean hasAttractantGoal(Animal animal) {
        return animal.goalSelector.getAvailableGoals().stream()
                .anyMatch(wrapped -> wrapped.getGoal() instanceof AttractantGoal);
    }

    private static boolean hasTemptGoal(Animal animal) {
        return animal.goalSelector.getAvailableGoals().stream()
                .anyMatch(wrapped -> wrapped.getGoal() instanceof TemptGoal);
    }

    static void configureExisting(MinecraftServer server) {
        for (ServerLevel level : server.getAllLevels()) {
            for (Entity entity : level.getAllEntities()) {
                if (entity instanceof Animal animal) {
                    configure(animal);
                }
            }
        }
    }
}
