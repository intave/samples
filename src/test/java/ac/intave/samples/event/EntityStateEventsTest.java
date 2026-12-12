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
import ac.intave.samples.share.Hand;
import ac.intave.samples.share.HitboxSize;
import org.junit.jupiter.api.Test;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

final class EntityStateEventsTest {
  @Test
  void roundTripsBothShieldHandsReleaseAndAbsoluteSize() throws Exception {
    StringWriter output = new StringWriter();
    HitboxSize size = HitboxSize.of(0.6F, 1.5F);
    try (JsonWriter writer = new JsonWriter(output)) {
      for (Hand hand : new Hand[]{Hand.MAIN_HAND, Hand.OFF_HAND, null}) {
        EntityShieldBlockingEvent shield = new EntityShieldBlockingEvent(42, hand);
        shield.withOffset(12);
        shield.accept(writer);
      }
      EntitySizeChangeEvent resize = new EntitySizeChangeEvent(7, size);
      resize.withOffset(22);
      resize.accept(writer);
    }

    try (JsonReader reader = new JsonReader(new StringReader(output.toString()))) {
      for (Hand hand : new Hand[]{Hand.MAIN_HAND, Hand.OFF_HAND, null}) {
        EntityShieldBlockingEvent shield = assertInstanceOf(EntityShieldBlockingEvent.class, reader.nextEvent());
        assertEquals("entity.shield_blocking", EventRegistry.typeOf(shield).name());
        assertEquals(42, shield.entityId());
        assertEquals(hand, shield.hand());
        assertEquals(hand != null, shield.blocking());
        assertEquals(12, shield.offset());
      }
      EntitySizeChangeEvent resize = assertInstanceOf(EntitySizeChangeEvent.class, reader.nextEvent());
      assertEquals("entity.size_change", EventRegistry.typeOf(resize).name());
      assertEquals(7, resize.entityId());
      assertEquals(size, resize.size());
      assertEquals(22, resize.offset());
      assertNull(reader.nextEvent());
    }
  }

  @Test
  void dispatchesBothEventsThroughTypedVisitors() {
    List<Event> received = new ArrayList<>();
    EventSink sink = new EventSink() {
      @Override
      public void visit(EntityShieldBlockingEvent event) {
        received.add(event);
      }

      @Override
      public void visit(EntitySizeChangeEvent event) {
        received.add(event);
      }

      @Override
      public String name() {
        return "test";
      }
    };
    Event shield = new EntityShieldBlockingEvent(7, Hand.OFF_HAND);
    Event resize = new EntitySizeChangeEvent(7, HitboxSize.zero());
    shield.accept(sink);
    resize.accept(sink);
    sink.visitSelect(shield);
    sink.visitSelect(resize);
    assertEquals(Arrays.asList(shield, resize, shield, resize), received);
  }
}
