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

package me.moros.bending.fabric.platform.block;

import java.util.Optional;

import me.moros.bending.api.platform.sound.Sound;
import me.moros.bending.api.platform.sound.SoundGroup;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

public record FabricSoundGroup(BlockSoundSet blockSoundSet) implements SoundGroup {
  @Override
  public Optional<Sound> breakSound() {
    return blockSoundSet.breakSound().map(FabricSoundGroup::mapSound);
  }

  @Override
  public Optional<Sound> stepSound() {
    return blockSoundSet.stepSound().map(FabricSoundGroup::mapSound);
  }

  @Override
  public Optional<Sound> placeSound() {
    return blockSoundSet.placeSound().map(FabricSoundGroup::mapSound);
  }

  @Override

  public Optional<Sound> hitSound() {
    return blockSoundSet.hitSound().map(FabricSoundGroup::mapSound);
  }

  @Override
  public Optional<Sound> fallSound() {
    return blockSoundSet.fallSound().map(FabricSoundGroup::mapSound);
  }

  private static Sound mapSound(Holder<SoundEvent> sound) {
    return Sound.registry().getOrThrow(sound.value().location());
  }
}
