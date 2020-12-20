package ua.darkphantom1337.oldseasons;

import java.util.Calendar;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.weather.WeatherChangeEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;


public class Main extends JavaPlugin implements Listener {

	public ConfigFile cfg;
	public String current_season = "";
	public String current_weather = "";
	public BukkitRunnable shandler = null, whandler = null, dhandler = null;

	public void onEnable() {
		cfg = new ConfigFile(this);
		Bukkit.getPluginManager().registerEvents(this, this);
		getCommand("seasons").setExecutor(new RaCMD(this));
		startSeasonHandler();
		startWeatherHandler();
		startDisplayHandler();
	}

	public void onDisable() {

	}

	@EventHandler
	public void w(WeatherChangeEvent e) {
		if (e.getWorld().getName().equals(cfg.getName("World"))) {
			new BukkitRunnable() {

				@Override
				public void run() {
					startWeatherHandler();
				}
			}.runTaskLater(this, 20 * 3);
		}
	}

	public void startSeasonHandler() {
		shandler = new BukkitRunnable() {
			@Override
			public void run() {
				handleSeason();
			}
		};
		shandler.runTaskTimer(this, 20, (20 * 60) * 60);
	}

	public void handleSeason() {
		Integer Month = Calendar.getInstance().get(Calendar.MONTH);
		if (Month == 12 || Month == 1 || Month == 2)
			current_season = cfg.getName("Winter");
		if (Month == 3 || Month == 4 || Month == 5)
			current_season = cfg.getName("Spring");
		if (Month == 6 || Month == 7 || Month == 8)
			current_season = cfg.getName("Summer");
		if (Month == 9 || Month == 10 || Month == 11)
			current_season = cfg.getName("Autumn");
	}

	public void handleWeather() {
		World w = Bukkit.getWorld(cfg.getName("World"));
		if (w.hasStorm()) {
			current_weather = cfg.getName("Rainy");
			return;
		}
		if (w.isThundering()) {
			current_weather = cfg.getName("Shower");
			return;
		}
		Integer chance = (int) (Math.random() * 100);
		if (!current_season.equals(cfg.getName("Winter"))) {
			if (chance <= 33) {
				current_weather = cfg.getName("Sunny");
				return;
			}
			if (chance > 33 && chance <= 66) {
				current_weather = cfg.getName("Overcast");
				return;
			}
			if (chance > 66) {
				current_weather = cfg.getName("Windy");
				return;
			}
		} else {
			if (chance <= 17) {
				current_weather = cfg.getName("Sunny");
				return;
			}
			if (chance > 17 && chance <= 34) {
				current_weather = cfg.getName("Overcast");
				return;
			}
			if (chance > 34 && chance <= 50) {
				current_weather = cfg.getName("Windy");
				return;
			}
			if (chance > 50 && chance <= 70) {
				current_weather = cfg.getName("Snow");
				return;
			}
			if (chance > 70 && chance <= 85) {
				current_weather = cfg.getName("Snowfall");
				return;
			}
			if (chance > 85) {
				current_weather = cfg.getName("Frost");
				return;
			}
		}
	}

	public void startWeatherHandler() {
		Integer time = cfg.getWheaterUpdateTime();
		if (time != 0) {
			whandler = new BukkitRunnable() {

				@Override
				public void run() {
					handleWeather();

				}
			};
			whandler.runTaskTimer(this, 20, (20 * 60) * time);
		} else handleWeather();
	}

	public void startDisplayHandler() {
		dhandler = new BukkitRunnable() {

			@Override
			public void run() {
				for (Player p : Bukkit.getOnlinePlayers()) {
					if (p.getWorld().getName().equals(cfg.getName("World"))) {
						p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
								TextComponent
										.fromLegacyText(cfg.getName("ActionBar").replaceAll("%season%", current_season)
												.replaceAll("%weather%", current_weather)));
					}
				}

			}
		};
		dhandler.runTaskTimer(this, 20, 20);
	}

}
