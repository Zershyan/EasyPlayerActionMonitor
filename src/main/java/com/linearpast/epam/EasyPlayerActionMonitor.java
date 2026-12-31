package com.linearpast.epam;

import com.linearpast.epam.config.ModConfigs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;


// The value here should match an entry in the META-INF/mods.toml file
@Mod("easy_player_action_monitor")
public class EasyPlayerActionMonitor {
	public static final String MODID = "easy_player_action_monitor";


	public EasyPlayerActionMonitor(FMLJavaModLoadingContext context) {
		context.registerConfig(ModConfig.Type.SERVER, ModConfigs.SPEC);
		CustomLog.init();
	}
}
