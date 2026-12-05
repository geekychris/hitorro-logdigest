package com.hitorro.logdigest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class HttpMethodEnumTest {
  @Test
  void lookupByNameIsCaseInsensitive() {
    for (HttpMethodEnum m : HttpMethodEnum.values()) {
      assertSame(m, HttpMethodEnum.getFilterByName(m.name()));
      assertSame(m, HttpMethodEnum.getFilterByName(m.name().toLowerCase()));
    }
  }

  @Test
  void ordinalRoundTrips() {
    for (HttpMethodEnum m : HttpMethodEnum.values()) {
      assertSame(m, HttpMethodEnum.getFilterByOrdinal(m.getOrdinal()));
    }
    assertEquals(0, HttpMethodEnum.GET.getOrdinal());
    assertEquals(5, HttpMethodEnum.TRACE.getOrdinal());
  }

  @Test
  void sizeAndUnknownName() {
    assertEquals(6, HttpMethodEnum.size());
    assertNull(HttpMethodEnum.getFilterByName("patch"));
  }
}
