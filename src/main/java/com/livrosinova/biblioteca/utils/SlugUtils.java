package com.livrosinova.biblioteca.utils;

import java.text.Normalizer;

public final class SlugUtils {

    private SlugUtils() {}

    public static String toSlug(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("Entrada não pode nula ou vazia");
        }

        return Normalizer.normalize(input.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{InCOMBININGDIACRITICALMARKS}", "")
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-{2,}", "-")
                .replaceAll("^-|-$", "");
    }
}
