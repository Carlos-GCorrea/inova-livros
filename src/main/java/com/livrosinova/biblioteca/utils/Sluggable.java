package com.livrosinova.biblioteca.utils;

public interface Sluggable {

    String getNameForSlug();

    default String generateSlug() {
        return SlugUtils.toSlug(getNameForSlug());
    }
}
