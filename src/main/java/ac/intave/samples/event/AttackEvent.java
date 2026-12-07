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

import com.google.gson.annotations.SerializedName;

public final class AttackEvent extends Event {
  @SerializedName("source")
  private int source;
  @SerializedName("target")
  private int target;
  @SerializedName("attackStrength")
  private Float attackStrength;
  @SerializedName("cooldown")
  private Cooldown cooldown;

  public AttackEvent() {
  }

  public AttackEvent(int source, int target) {
    this(source, target, null);
  }

  public AttackEvent(int source, int target, Float attackStrength) {
    this(source, target, attackStrength, null);
  }

  public AttackEvent(int source, int target, Float attackStrength, Cooldown cooldown) {
    this.source = source;
    this.target = target;
    this.attackStrength = attackStrength;
    this.cooldown = cooldown;
  }

  @Override
  public void accept(EventSink sink) {
    sink.visit(this);
  }

  public int source() {
    return source;
  }

  public int target() {
    return target;
  }

  public static AttackEvent create(int source, int target) {
    return new AttackEvent(source, target);
  }

  /** Server-observed charge from 0 to 1 before attack processing; null when unknown. */
  public Float attackStrength() {
    return attackStrength;
  }

  public static AttackEvent create(int source, int target, Float attackStrength) {
    return new AttackEvent(source, target, attackStrength);
  }

  /** Client cooldown immediately before the attack, or null if unavailable. */
  public Cooldown cooldown() {
    return cooldown;
  }

  public static AttackEvent create(int source, int target, Float attackStrength, Cooldown cooldown) {
    return new AttackEvent(source, target, attackStrength, cooldown);
  }

  public static final class Cooldown {
    @SerializedName("minTicks")
    private final int minTicks;
    @SerializedName("maxTicks")
    private final Integer maxTicks;
    @SerializedName("attackSpeed")
    private final Double attackSpeed;
    @SerializedName("minStrength")
    private final Float minStrength;
    @SerializedName("maxStrength")
    private final Float maxStrength;

    public Cooldown(int minTicks, Integer maxTicks, Double attackSpeed, Float minStrength, Float maxStrength) {
      this.minTicks = minTicks;
      this.maxTicks = maxTicks;
      this.attackSpeed = attackSpeed;
      this.minStrength = minStrength;
      this.maxStrength = maxStrength;
    }

    /** Minimum elapsed client ticks since a cooldown reset. */
    public int minTicks() {
      return minTicks;
    }

    /** Maximum elapsed client ticks since a cooldown reset, or null when idle ticks can go unreported. */
    public Integer maxTicks() {
      return maxTicks;
    }

    /** Client attack speed in attacks per second, or null when unknown. */
    public Double attackSpeed() {
      return attackSpeed;
    }

    /** Lower bound on client charge from 0 to 1, or null when attack speed is unknown. */
    public Float minStrength() {
      return minStrength;
    }

    /** Upper bound on client charge from 0 to 1, or null when attack speed is unknown. */
    public Float maxStrength() {
      return maxStrength;
    }
  }
}
