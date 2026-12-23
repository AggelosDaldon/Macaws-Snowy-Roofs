package com.daldon.snowyroofs;

final class RoofIds {
    private RoofIds() {}

    static boolean isStoneZoneRoof(String namespace, String path) {
        // Stone Zone's Forge MacawRoofsModule uses the short module ID "mcr".
        // Generated paths are mcr/<stone source namespace>/<stone type>_<roof variant>.
        if (!"stonezone".equals(namespace) || !path.startsWith("mcr/") || !path.endsWith("_roof")) return false;
        int sourceEnd=path.indexOf('/',4);
        return sourceEnd>4 && sourceEnd<path.length()-6;
    }

    static boolean matches(String namespace, String path) {
        if ("mcwroofs".equals(namespace)) return path.contains("roof");
        // Preserve the existing Wood Good support.
        if ("everycomp".equals(namespace)) return path.endsWith("_roof");
        return isStoneZoneRoof(namespace,path);
    }
}
