package pl.upsanok.tablab1excercise.controllers.dto;

import lombok.Builder;

public record Flower(
        Integer id,
        String name
) {
    @Builder public Flower {}
}
