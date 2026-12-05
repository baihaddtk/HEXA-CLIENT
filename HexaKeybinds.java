
package br.hexaclient.client;

import br.hexaclient.HexaClient;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(
    modid = HexaClient.MOD_ID,
    bus = EventBusSubscriber.Bus.MOD,
    value = Dist.CLIENT
)
public final class HexaKeybinds {
    public static final KeyMapping OPEN_MENU = new KeyMapping(
        "key.hexaclient.open_menu",
        GLFW.GLFW_KEY_RIGHT_SHIFT,
        KeyMapping.Category.MISC
