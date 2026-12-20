package com.daldon.snowyroofs;

final class RoofIds {
    private RoofIds() {}

    static boolean matches(String namespace, String path) {
        if ("mcwroofs".equals(namespace)) return path.contains("roof");
        // Every Compat prefixes the wood ID with module and mod directories.
        // Match the roof suffix so wood names containing "roof" don't affect other blocks.
        return "everycomp".equals(namespace) && path.endsWith("_roof");
    }
}
