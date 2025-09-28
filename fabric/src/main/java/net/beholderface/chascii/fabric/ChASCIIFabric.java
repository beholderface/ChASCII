package net.beholderface.chascii.fabric;

import net.fabricmc.api.ModInitializer;

import net.beholderface.chascii.ChASCII;

public final class ChASCIIFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        ChASCII.init();
    }
}
