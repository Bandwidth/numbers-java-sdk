package com.bandwidth.sdk.numbers.serde;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.dataformat.xml.deser.FromXmlParser;
import com.fasterxml.jackson.datatype.guava.GuavaModule;

import static com.bandwidth.sdk.numbers.exception.ExceptionUtils.catchClientExceptions;


public class NumbersSerde {

   private NumbersSerde() {
      // utility class; no instances
   }

   public static final XmlMapper MAPPER = new XmlMapper();

   static {
      MAPPER.registerModule(new GuavaModule());
      // Jackson 2.12+ no longer reads empty elements as null by default; keep the 2.9 behaviour
      MAPPER.enable(FromXmlParser.Feature.EMPTY_ELEMENT_AS_NULL);
   }

   public static <T> T deserialize(String messageBody, Class<T> clazz) {
      return catchClientExceptions(() -> MAPPER.readValue(messageBody, clazz));
   }

   public static <T> String serialize(T objectToMap) {
      return catchClientExceptions(() -> MAPPER.writeValueAsString(objectToMap));
   }
}
