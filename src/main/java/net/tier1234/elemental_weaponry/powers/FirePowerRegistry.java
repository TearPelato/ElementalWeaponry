package net.tier1234.elemental_weaponry.powers;

import net.tier1234.elemental_weaponry.powers.core.ElementalPower;

import java.util.Collections;
import java.util.List;

public class FirePowerRegistry {

    private static List<ElementalPower> powers = Collections.emptyList();

    public static void register(ElementalPower p1, ElementalPower p2, ElementalPower p3) {
        powers = List.of(p1, p2, p3);
    }

    public static List<ElementalPower> getPowers() {
        return powers;
    }

    public static ElementalPower get(int index) {
        if (index < 0 || index >= powers.size()) return null;
        return powers.get(index);
    }
}