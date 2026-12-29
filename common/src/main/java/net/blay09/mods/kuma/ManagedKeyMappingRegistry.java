package net.blay09.mods.kuma;

import com.mojang.blaze3d.platform.InputConstants;
import net.blay09.mods.kuma.api.ManagedKeyMapping;
import net.blay09.mods.kuma.api.WorldInputEvent;
import net.minecraft.client.input.KeyEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ManagedKeyMappingRegistry {
    public static final Comparator<ManagedKeyMapping> COMPARATOR = Comparator.comparingInt((ManagedKeyMapping it) -> it.getBinding().modifiers().size())
            .reversed();

    private static final List<ManagedKeyMapping> keyMappings = Collections.synchronizedList(new ArrayList<>());

    public static void register(ManagedKeyMapping keyMapping) {
        keyMappings.add(keyMapping);
        keyMappings.sort(COMPARATOR);
    }

    public static List<ManagedKeyMapping> getKeyMappings() {
        synchronized (keyMappings) {
            return keyMappings.stream().sorted(COMPARATOR).toList();
        }
    }

    public static boolean handleWorldKey(int action, KeyEvent event) {
        if (action != InputConstants.PRESS && action != InputConstants.REPEAT) {
            return false;
        }

        for (final var keyMapping : getKeyMappings()) {
            if (action == InputConstants.REPEAT && !keyMapping.isKeyRepeatEnabled()) {
                continue;
            }

            if (keyMapping.isActiveAndMatchesKey(event)) {
                return keyMapping.handleWorldInput(new WorldInputEvent(event, keyMapping));
            }
        }
        return false;
    }
}
