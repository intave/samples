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

package ac.intave.samples.share;

import com.google.gson.annotations.SerializedName;

import java.util.Objects;

/** Client-reported preferences. Version-dependent fields are null when unavailable. */
public final class ClientSettings {
  public enum ChatVisibility { FULL, SYSTEM, HIDDEN }
  public enum MainHand { LEFT, RIGHT }
  public enum ParticleStatus { ALL, DECREASED, MINIMAL }

  @SerializedName("language")
  private final String language;
  @SerializedName("viewDistance")
  private final int viewDistance;
  @SerializedName("chatVisibility")
  private final ChatVisibility chatVisibility;
  @SerializedName("chatColors")
  private final boolean chatColors;
  @SerializedName("skinParts")
  private final int skinParts;
  @SerializedName("mainHand")
  private final MainHand mainHand;
  @SerializedName("textFilteringEnabled")
  private final Boolean textFilteringEnabled;
  @SerializedName("allowsListing")
  private final Boolean allowsListing;
  @SerializedName("particleStatus")
  private final ParticleStatus particleStatus;

  public ClientSettings(String language, int viewDistance, ChatVisibility chatVisibility, boolean chatColors,
                        int skinParts, MainHand mainHand, Boolean textFilteringEnabled, Boolean allowsListing,
                        ParticleStatus particleStatus) {
    this.language = language;
    this.viewDistance = viewDistance;
    this.chatVisibility = chatVisibility;
    this.chatColors = chatColors;
    this.skinParts = skinParts;
    this.mainHand = mainHand;
    this.textFilteringEnabled = textFilteringEnabled;
    this.allowsListing = allowsListing;
    this.particleStatus = particleStatus;
  }

  public String language() {
    return language;
  }

  public int viewDistance() {
    return viewDistance;
  }

  public ChatVisibility chatVisibility() {
    return chatVisibility;
  }

  public boolean chatColors() {
    return chatColors;
  }

  public int skinParts() {
    return skinParts;
  }

  public MainHand mainHand() {
    return mainHand;
  }

  public Boolean textFilteringEnabled() {
    return textFilteringEnabled;
  }

  public Boolean allowsListing() {
    return allowsListing;
  }

  public ParticleStatus particleStatus() {
    return particleStatus;
  }

  @Override
  public boolean equals(Object other) {
    if (!(other instanceof ClientSettings)) return false;
    ClientSettings that = (ClientSettings) other;
    return viewDistance == that.viewDistance && chatColors == that.chatColors && skinParts == that.skinParts
      && Objects.equals(language, that.language) && chatVisibility == that.chatVisibility && mainHand == that.mainHand
      && Objects.equals(textFilteringEnabled, that.textFilteringEnabled) && Objects.equals(allowsListing, that.allowsListing)
      && particleStatus == that.particleStatus;
  }

  @Override
  public int hashCode() {
    return Objects.hash(language, viewDistance, chatVisibility, chatColors, skinParts, mainHand,
      textFilteringEnabled, allowsListing, particleStatus);
  }
}
