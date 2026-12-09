/*
 * Copyright 2020-2026 Moros
 *
 * This file is part of Bending.
 *
 * Bending is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Bending is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with Bending. If not, see <https://www.gnu.org/licenses/>.
 */

package me.moros.bending.paper.platform.block;

import java.util.Optional;

import me.moros.bending.api.platform.sound.Sound;
import me.moros.bending.api.platform.sound.SoundGroup;

public record BukkitSoundGroup(org.bukkit.SoundGroup blockSoundSet) implements SoundGroup {
  @Override
  public Optional<Sound> breakSound() {
    return Optional.ofNullable(blockSoundSet.getBreakSound()).map(BukkitSoundGroup::mapSound);
  }

  @Override
  public Optional<Sound> stepSound() {
    return Optional.ofNullable(blockSoundSet.getStepSound()).map(BukkitSoundGroup::mapSound);
  }

  @Override
  public Optional<Sound> placeSound() {
    return Optional.ofNullable(blockSoundSet.getPlaceSound()).map(BukkitSoundGroup::mapSound);
  }

  @Override

  public Optional<Sound> hitSound() {
    return Optional.ofNullable(blockSoundSet.getHitSound()).map(BukkitSoundGroup::mapSound);
  }

  @Override
  public Optional<Sound> fallSound() {
    return Optional.ofNullable(blockSoundSet.getFallSound()).map(BukkitSoundGroup::mapSound);
  }

  private static Sound mapSound(org.bukkit.Sound sound) {
    return Sound.registry().getOrThrow(org.bukkit.Registry.SOUNDS.getKeyOrThrow(sound));
  }
}
