package yesman.epicfight.client.gui.datapack.screen;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/// Base of every Datapack Editor screen. Keeps the vanilla menu background texture but skips the
/// 1.21 background blur, which smeared the world (or the title panorama) behind each editor page.
public abstract class DatapackEditorScreen extends Screen {
	protected DatapackEditorScreen(Component title) {
		super(title);
	}
	
	@Override
	protected void renderBlurredBackground(float partialTick) {
	}
}
