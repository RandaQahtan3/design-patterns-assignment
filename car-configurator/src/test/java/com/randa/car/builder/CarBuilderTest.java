package com.randa.car.builder;

import com.randa.car.Car;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarBuilderTest {

    @Test
    void shouldBuildCompleteCarSuccessfully() {
        Car car = new CarBuilder()
                .model("SUV")
                .engine("V8")
                .transmission("Automatic")
                .addInterior("Leather Seats")
                .addInterior("GPS")
                .addExterior("Sunroof")
                .addSafety("ABS")
                .addSafety("Airbags")
                .build();

        assertNotNull(car);
        assertEquals("SUV", car.getModel());
        assertEquals("V8", car.getEngine());
        assertEquals("Automatic", car.getTransmission());
        assertEquals(2, car.getInteriorFeatures().size());
        assertEquals(1, car.getExteriorOptions().size());
        assertEquals(2, car.getSafetyFeatures().size());
        assertTrue(car.toString().contains("SUV"));
    }

    @Test
    void shouldThrowExceptionWhenRequiredFieldsMissing() {
        CarBuilder builder = new CarBuilder();
        assertThrows(IllegalStateException.class, builder::build);
    }

    @Test
    void builtCarShouldNotChangeWhenBuilderIsReused() {
        CarBuilder builder = new CarBuilder()
                .model("Sedan")
                .engine("V6")
                .transmission("Manual")
                .addInterior("GPS");

        Car car = builder.build();
        builder.addInterior("Sound System");

        assertEquals(1, car.getInteriorFeatures().size());
        assertThrows(UnsupportedOperationException.class,
                () -> car.getInteriorFeatures().add("Leather Seats"));
    }
}
