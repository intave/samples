/*
 * Copyright 2026 Intave
 *
 * This software is licensed under the PolyForm Perimeter License 1.0.0.
 * You may use this software for any purpose, except for providing to
 * others any product that competes with the software.
 *
 * A copy of the license is available at:
 *   https://polyformproject.org/licenses/perimeter/1.0.0/
 */

package ac.intave.samples.event;

import ac.intave.samples.share.HitboxSize;
import com.google.gson.annotations.SerializedName;

import java.util.Objects;

/** Replaces the entity's hitbox dimensions, initially given by {@link EntitySpawnEvent#size()}. */
public final class EntitySizeChangeEvent extends Event {
  @SerializedName("entityId")
  private int entityId;
  @SerializedName("size")
  private HitboxSize size;

  public EntitySizeChangeEvent() {
  }

  public EntitySizeChangeEvent(int entityId, HitboxSize size) {
    this.entityId = entityId;
    this.size = Objects.requireNonNull(size, "size");
  }

  public int entityId() {
    return entityId;
  }

  public HitboxSize size() {
    return size;
  }

  @Override
  public void accept(EventSink sink) {
    sink.visit(this);
  }
}
