# Changelog

## 1.0.2

- Fixed a crash while breeding food and attractant defaults were generated. Temporary entities created for detection are now discarded defensively instead of inside an unprotected `finally` block.
- Default detection no longer instantiates entity types registered by other mods; only vanilla entities are scanned, so mods that register many or heavily initialised entities (Cobblemon, trainer add-ons such as Radical Trainers) are no longer slowed down or crashed at startup.
- Attractants now only replace `TemptGoal` for animals that actually have an attractant rule. Animals without a rule keep all of their own goals, so modded mobs keep the AI their own mod gave them.

## 1.0.1

- Fixed an interaction handler issue that prevented untamed tameable animals from being tamed.
- Preserved vanilla taming interactions while retaining configurable breeding food handling for tamed animals.
- Generated default food configs now use an exact matching item tag when the vanilla food predicate is tag-based, instead of listing every item ID.
