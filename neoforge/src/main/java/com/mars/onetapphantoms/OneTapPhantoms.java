package com.mars.onetapphantoms;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class OneTapPhantoms {
    public OneTapPhantoms(IEventBus eventBus) {
        CommonClass.init();
    }
}
