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

import ac.intave.samples.share.ClientSettings;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

/** Full connection snapshot. Missing fields are unknown. An empty channel list is a known empty set. */
public final class ClientMetadataEvent extends Event {
  @SerializedName("settings")
  private final ClientSettings settings;
  @SerializedName("clientBrand")
  private final String clientBrand;
  @SerializedName("registeredChannels")
  private final List<String> registeredChannels;
  @SerializedName("handshakeHost")
  private final String handshakeHost;
  @SerializedName("handshakePort")
  private final Integer handshakePort;

  public ClientMetadataEvent(ClientSettings settings, String clientBrand, Collection<String> registeredChannels,
                             String handshakeHost, Integer handshakePort) {
    this.settings = settings;
    this.clientBrand = clientBrand;
    this.registeredChannels = registeredChannels == null ? null : new ArrayList<>(new TreeSet<>(registeredChannels));
    this.handshakeHost = handshakeHost;
    this.handshakePort = handshakePort;
  }

  public ClientSettings settings() {
    return settings;
  }

  public String clientBrand() {
    return clientBrand;
  }

  public List<String> registeredChannels() {
    return registeredChannels == null ? null : Collections.unmodifiableList(registeredChannels);
  }

  public String handshakeHost() {
    return handshakeHost;
  }

  public Integer handshakePort() {
    return handshakePort;
  }

  @Override
  public void accept(EventSink sink) {
    sink.visit(this);
  }
}
