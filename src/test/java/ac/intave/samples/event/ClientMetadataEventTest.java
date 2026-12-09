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

import ac.intave.samples.serial.JsonReader;
import ac.intave.samples.serial.JsonWriter;
import ac.intave.samples.share.ClientSettings;
import org.junit.jupiter.api.Test;

import java.io.EOFException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

final class ClientMetadataEventTest {
  @Test
  void fullAndUnknownSnapshotsRoundTripAndDispatch() throws Exception {
    ClientSettings settings = new ClientSettings("de_de", 8, ClientSettings.ChatVisibility.SYSTEM, false,
      0, ClientSettings.MainHand.LEFT, false, true, ClientSettings.ParticleStatus.MINIMAL);
    ClientMetadataEvent event = new ClientMetadataEvent(settings, "fabric", Arrays.asList("x:b", "x:a", "x:b"),
      "play.example.org", 25566);
    event.withOffset(13);
    StringWriter output = new StringWriter();
    try (JsonWriter writer = new JsonWriter(output)) {
      event.accept(writer);
      writer.visitSelect(new ClientMetadataEvent(null, null, null, null, null));
      writer.visitSelect(new ClientMetadataEvent(null, null, Collections.emptyList(), null, null));
    }
    try (JsonReader reader = new JsonReader(new StringReader(output.toString()))) {
      ClientMetadataEvent first = assertInstanceOf(ClientMetadataEvent.class, reader.nextEvent());
      assertEquals(13, first.offset());
      assertEquals(settings, first.settings());
      assertEquals("fabric", first.clientBrand());
      assertEquals(Arrays.asList("x:a", "x:b"), first.registeredChannels());
      assertThrows(UnsupportedOperationException.class, () -> first.registeredChannels().clear());
      assertEquals("play.example.org", first.handshakeHost());
      assertEquals(Integer.valueOf(25566), first.handshakePort());
      ClientMetadataEvent unknown = (ClientMetadataEvent) reader.nextEvent();
      assertNull(unknown.settings());
      assertNull(unknown.registeredChannels());
      assertNull(unknown.handshakePort());
      assertEquals(Collections.emptyList(), ((ClientMetadataEvent) reader.nextEvent()).registeredChannels());
      assertNull(reader.nextEvent());
    }
  }

  @Test
  void oversizedMetadataIsReadAsOneCompleteSnapshot() throws Exception {
    StringBuilder brand = new StringBuilder();
    for (int i = 0; i < 5000; i++) brand.append("<&😀>");
    List<String> channels = Arrays.asList("example:a", "example:b");
    ClientMetadataEvent event = new ClientMetadataEvent(null, brand.toString(), channels, null, null);
    event.withOffset(80);
    StringWriter output = new StringWriter();
    try (JsonWriter writer = new JsonWriter(output)) {
      event.accept(writer);
      new ClientTickEndEvent().accept(writer);
    }
    String json = output.toString();
    for (String line : json.split("\n")) assertTrue(line.length() <= JsonReader.MAX_EVENT_CHARACTERS);
    try (JsonReader reader = new JsonReader(new StringReader(json))) {
      ClientMetadataEvent decoded = (ClientMetadataEvent) reader.nextEvent();
      assertEquals(event.clientBrand(), decoded.clientBrand());
      assertEquals(channels, decoded.registeredChannels());
      assertEquals(80, decoded.offset());
      assertInstanceOf(ClientTickEndEvent.class, reader.nextEvent());
      assertNull(reader.nextEvent());
    }
    try (JsonReader reader = new JsonReader(new StringReader(json.substring(0, json.indexOf('\n'))))) {
      assertThrows(EOFException.class, reader::nextEvent);
    }
  }
}
