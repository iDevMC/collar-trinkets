package mom.wii.collartrinkets;

import java.util.stream.Collectors;

import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import eu.pb4.placeholders.api.PlaceholderResult;
import eu.pb4.placeholders.api.Placeholders;
import io.wispforest.accessories.api.slot.SlotEntryReference;
import net.fabricmc.api.ModInitializer;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class CollarTrinkets implements ModInitializer {
    public static final String MOD_ID = "collartrinkets";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final TagKey<Item> COLLARS = TagKey.of(RegistryKeys.ITEM, id("collars"));

    public static boolean isCollar(ItemStack stack) {
        return stack.streamTags().collect(Collectors.toUnmodifiableSet()).contains(COLLARS);
    }

    @Override
    public void onInitialize() {
        LOGGER.info("collar trinkets common");

        CollarTrinketsItems.initialize();
        CollarTrinketsSounds.initialize();

        Placeholders.register(id("name"), (ctx, arg) -> {
            if (!ctx.hasEntity() || !(ctx.entity() instanceof LivingEntity)) {
                return PlaceholderResult.invalid("Not a living entity!");
            }
            LivingEntity entity = (LivingEntity) ctx.entity();
            if (entity.accessoriesCapability() == null || !entity.accessoriesCapability().isEquipped(CollarTrinkets::isCollar)) {
                return PlaceholderResult.value(entity.getDisplayName());
            }
            SlotEntryReference collar = entity.accessoriesCapability().getFirstEquipped(CollarTrinkets::isCollar);
            
            // real talk, i hate this component system... :(
            @Nullable Text text = collar.stack().get(DataComponentTypes.CUSTOM_NAME);
            
            if (text != null) {
                return PlaceholderResult.value(collar.stack().getName());
            } else {
                return PlaceholderResult.value(entity.getDisplayName());
            }
        });
    }

    public static Identifier id(String id) {
        return Identifier.of(MOD_ID, id);
    }
}
