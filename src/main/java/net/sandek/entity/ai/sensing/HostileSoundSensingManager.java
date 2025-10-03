package net.sandek.entity.ai.sensing;

import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import org.apache.commons.compress.utils.Lists;

import java.util.List;

public class HostileSoundSensingManager {
    private static final List<SoundEvent> LISTENING = Lists.newArrayList();

    public static List<SoundEvent> getListenEvents() {
        return LISTENING;
    }

    public static void init() {}

    static {
        Registries.SOUND_EVENT.forEach(soundEvent -> {
            if (soundEvent.getId().getPath().contains("block"));
        });
    }
}
