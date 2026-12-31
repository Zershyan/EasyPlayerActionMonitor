package com.linearpast.epam.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class ModConfigs {
	public enum ConfigName{
		logBreakBlock("logBreakBlock"),
		logLogin("logLogin"),
		logLogout("logLogout"),
		logInteractBlock("logInteractBlock"),
		logAttackEntity("logAttackEntity"),
		logInteractWithEntity("logInteractWithEntity"),
		logPlaceBlock("logPlaceBlock"),
		logContainerOpen("logContainerOpen"),
		logContainerClose("logContainerClose"),
		logDropItem("logDropItem"),
		logPickUpItem("logPickUpItem"),
		logEntityKilledByPlayer("logEntityKilledByPlayer"),

		logBreakBlockLimit("logBreakBlockLimit"),
		logPickUpLimit("logPickUpLimit"),
		;
		private final String name;
		ConfigName(String name){
			this.name = name;
		}
	}

	public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
	public static final ForgeConfigSpec SPEC;
	public static final String PATH = "General";
	public static final String LIMIT = "Limit";

	public static ForgeConfigSpec.ConfigValue<Boolean> logBreakBlock;
	public static ForgeConfigSpec.ConfigValue<Boolean> logLogin;
	public static ForgeConfigSpec.ConfigValue<Boolean> logLogout;
	public static ForgeConfigSpec.ConfigValue<Boolean> logInteractBlock;
	public static ForgeConfigSpec.ConfigValue<Boolean> logAttackEntity;
	public static ForgeConfigSpec.ConfigValue<Boolean> logInteractWithEntity;
	public static ForgeConfigSpec.ConfigValue<Boolean> logPlaceBlock;
	public static ForgeConfigSpec.ConfigValue<Boolean> logContainerOpen;
	public static ForgeConfigSpec.ConfigValue<Boolean> logContainerClose;
	public static ForgeConfigSpec.ConfigValue<Boolean> logDropItem;
	public static ForgeConfigSpec.ConfigValue<Boolean> logPickUpItem;
	public static ForgeConfigSpec.ConfigValue<Boolean> logEntityKilledByPlayer;

	public static ForgeConfigSpec.ConfigValue<Boolean> logBreakBlockLimit;
	public static ForgeConfigSpec.ConfigValue<Boolean> logPickUpItemLimit;

	static {
		BUILDER.push(PATH);
		logBreakBlock = BUILDER.comment("Log Break Block").define(ConfigName.logBreakBlock.name, true);
		logLogin = BUILDER.comment("Log Login").define(ConfigName.logLogin.name, true);
		logLogout = BUILDER.comment("Log Logout").define(ConfigName.logLogout.name, true);
		logInteractBlock = BUILDER.comment("Log Interact Block").define(ConfigName.logInteractBlock.name, true);
		logAttackEntity = BUILDER.comment("Log Attack Entity").define(ConfigName.logAttackEntity.name, true);
		logInteractWithEntity = BUILDER.comment("Log Interact With Entity").define(ConfigName.logInteractWithEntity.name, true);
		logPlaceBlock = BUILDER.comment("Log Place Block").define(ConfigName.logPlaceBlock.name, true);
		logContainerOpen = BUILDER.comment("Log Container Open").define(ConfigName.logContainerOpen.name, true);
		logContainerClose = BUILDER.comment("Log Container Close").define(ConfigName.logContainerClose.name, true);
		logDropItem = BUILDER.comment("Log Drop Item").define(ConfigName.logDropItem.name, true);
		logPickUpItem = BUILDER.comment("Log Pick Up Item").define(ConfigName.logPickUpItem.name, true);
		logEntityKilledByPlayer = BUILDER.comment("Log Entity Killed By Player").define(ConfigName.logPickUpItem.name, true);
		BUILDER.pop();

		BUILDER.push(LIMIT);
		logBreakBlockLimit = BUILDER.comment("Log Break Block.A large number of the same kind of logs are not recorded in a short period of time.")
				.define(ConfigName.logBreakBlockLimit.name, true);
		logPickUpItemLimit = BUILDER.comment("Log Pick Up Item.A large number of the same kind of logs are not recorded in a short period of time.")
				.define(ConfigName.logPickUpLimit.name, true);
		BUILDER.pop();

		SPEC = BUILDER.build();
	}


}
