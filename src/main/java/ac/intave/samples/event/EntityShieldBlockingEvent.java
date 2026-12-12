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

import ac.intave.samples.share.Hand;
import com.google.gson.annotations.SerializedName;

/**
 * Shield use visible to the recording player. Entities start with their shield down.
 * If already blocking when first observed, this event immediately follows the spawn.
 */
public final class EntityShieldBlockingEvent extends Event {
  @SerializedName("entityId")
  private int entityId;
  @SerializedName("hand")
  private Hand hand;

  public EntityShieldBlockingEvent() {
  }

  public EntityShieldBlockingEvent(int entityId, Hand hand) {
    this.entityId = entityId;
    this.hand = hand;
  }

  public int entityId() {
    return entityId;
  }

  public boolean blocking() {
    return hand != null;
  }

  /** The hand raising the shield, or null when the shield is lowered. */
  public Hand hand() {
    return hand;
  }

  @Override
  public void accept(EventSink sink) {
    sink.visit(this);
  }
}
