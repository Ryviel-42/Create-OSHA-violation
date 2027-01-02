package com.livia.oshaviolations.infrastructure.data;

import com.livia.oshaviolations.AllEnchantments;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class OSHAEnchantmentProvider {
    public static RegistrySetBuilder createBuilder(){
        return new RegistrySetBuilder().add(
                Registries.ENCHANTMENT, AllEnchantments::bootstrap);
    }
}
