package ua.darkphantom1337.oldseasons;

import java.io.File;
import java.io.IOException;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class ConfigFile {

	private Main plugin;

	public ConfigFile(Main plugin) {
		this.plugin = plugin;
		setupCfgFile();
		if (getCfgFile().isSet("OLDSeasons"))
			saveCfgFile();
		else
			firstFill();
	}

	public FileConfiguration filecfg;
	public File file;

	public void setupCfgFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "config.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public FileConfiguration getCfgFile() {
		return filecfg;
	}

	public void saveCfgFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadCfgFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public void firstFill() {
		getCfgFile().set("OLDSeasons", " File: config.yml || Author: DarkPhantom1337");
		getCfgFile().set("ActionBar.Name", "%season% - %weather%");
		getCfgFile().set("Summer.Name", "§aЛето");
		getCfgFile().set("Autumn.Name", "§eОсень");
		getCfgFile().set("Winter.Name", "§bЗима");
		getCfgFile().set("Spring.Name", "§aВесна");
		getCfgFile().set("Sunny.Name", "§aСолнечно");
		getCfgFile().set("Overcast.Name", "§eПасмурно");
		getCfgFile().set("Rainy.Name", "§bДождливо");
		getCfgFile().set("Shower.Name", "§aЛивень");
		getCfgFile().set("Windy.Name", "§aВетрено");
		getCfgFile().set("Snow.Name", "§eСнег");
		getCfgFile().set("z.Name", "§bСнегопад");
		getCfgFile().set("Frost.Name", "§bМороз");
		getCfgFile().set("World.Name", "TestWorld");
		getCfgFile().set("WheatherUpdateTime", 2);
		saveCfgFile();
	}
	
	public String getName(String path) {
		return getCfgFile().getString(path + ".Name").replaceAll("&", "§");
	}
	public Integer getWheaterUpdateTime() {
		return getCfgFile().getInt("WheatherUpdateTime");
	}
	


}
