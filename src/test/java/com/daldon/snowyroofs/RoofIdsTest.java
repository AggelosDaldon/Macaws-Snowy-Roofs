package com.daldon.snowyroofs;

public final class RoofIdsTest {
    private static void require(boolean test,String message) {
        if(!test)throw new AssertionError(message);
    }
    public static void main(String[] args) {
        String[] shapes={"roof","attic_roof","top_roof","lower_roof","steep_roof","upper_lower_roof","upper_steep_roof"};
        String[] materials={"minecraft/granite","create/limestone","cozymasonry/alpine_rubble","other_mod/some_dark_stone"};
        int checks=0;
        for(String material:materials)for(String shape:shapes)for(String prefix:new String[]{"","bricks_"}) {
            String path="mcr/"+material+"_"+prefix+shape;
            require(RoofIds.matches("stonezone",path),path);
            require(RoofIds.isStoneZoneRoof("stonezone",path),path);
            checks+=2;
        }
        require(RoofIds.matches("mcwroofs","oak_steep_roof"),"native");
        require(RoofIds.matches("everycomp","mcr/northernbiomes/nordic_spruce_upper_steep_roof"),"wood good");
        require(!RoofIds.matches("stonezone","mcf/minecraft/granite_fence"),"fence");
        require(!RoofIds.matches("stonezone","mcb/minecraft/granite_roof"),"another module");
        require(!RoofIds.matches("stonezone","mcr/minecraft/granite_roof_something"),"not a roof");
        require(!RoofIds.matches("stonezone","mcr/granite_roof"),"missing material namespace");
        require(!RoofIds.matches("other","mcr/minecraft/granite_roof"),"namespace");
        System.out.println("Roof ID tests passed: "+(checks+7));
    }
}
