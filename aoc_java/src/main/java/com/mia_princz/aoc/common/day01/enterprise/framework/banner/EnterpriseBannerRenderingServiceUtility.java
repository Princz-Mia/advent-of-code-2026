package com.mia_princz.aoc.common.day01.enterprise.framework.banner;

public class EnterpriseBannerRenderingServiceUtility {

    private EnterpriseBannerRenderingServiceUtility() {}

    public static void renderCorporateBannerToStandardErrorStream() {
        System.err.println("""
                +============================================================+
                | NORTH POLE SUPPLY CHAIN SOLUTIONS(TM) - Dusty Shed Edition |
                | Enterprise Container Identifier Frequency Analytics v26.12 |
                | Leveraging Synergistic Paradigms Since 1843                |
                +============================================================+
                """
        );
    }
}
