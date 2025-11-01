package mom.wii.collartrinkets.client;

import io.wispforest.accessories.api.client.AccessoriesRendererRegistry;
import mom.wii.collartrinkets.CollarTrinkets;
import mom.wii.collartrinkets.CollarTrinketsItems;
import mom.wii.collartrinkets.item.CollarItem;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.component.type.DyedColorComponent;

public class CollarTrinketsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        CollarTrinkets.LOGGER.info("collar trinkets client");

        AccessoriesRendererRegistry.registerRenderer(CollarTrinketsItems.COLLAR, () -> new CollarItem.Renderer(false));
        AccessoriesRendererRegistry.registerRenderer(CollarTrinketsItems.COLLAR_WITH_BELL, () -> new CollarItem.Renderer(true));
        
        // i absolutely hate this thing here, glad i figured it out
		ColorProviderRegistry.ITEM.register((stack, tintIndex) -> tintIndex == 0 ? DyedColorComponent.getColor(stack, 0xffffff) : 0xFFFFFFFF, CollarTrinketsItems.COLLAR, CollarTrinketsItems.COLLAR_WITH_BELL);
    }

}