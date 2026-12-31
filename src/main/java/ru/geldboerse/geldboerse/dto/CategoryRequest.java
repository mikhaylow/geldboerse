package ru.geldboerse.geldboerse.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

/**
 * DTO for {@link ru.geldboerse.geldboerse.entity.Category}
 */
public record CategoryRequest(@NotBlank @Length String name) {
}