package ua.darkphantom1337.oldseasons;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class RaCMD implements CommandExecutor {

	private Main plugin;

	public RaCMD(Main plugin) {
		this.plugin = plugin;
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (sender.hasPermission("oldseasos.commands") == false) {
			sender.sendMessage("§cУ вас нет права на использование данной команды!");
			return false;
		}
		if (args.length == 1) {
			if (args[0].equalsIgnoreCase("reload")) {
				try {
					plugin.cfg.reloadCfgFile();
					sender.sendMessage("§aФайл конфигурации перезагружен!");
					plugin.shandler.cancel();
					plugin.whandler.cancel();
					plugin.dhandler.cancel();
					sender.sendMessage("§cОбработчики [§eSeason,Weather,Display§c] выключены!");
					plugin.startSeasonHandler();
					plugin.startWeatherHandler();
					plugin.startDisplayHandler();
					sender.sendMessage("§aОбработчики [§eSeason[ID=" + plugin.shandler.getTaskId() + "],Weather[ID="
							+ plugin.whandler.getTaskId() + "],Display[ID=" + plugin.dhandler.getTaskId()
							+ "]§a] включены!!");
					return true;
				} catch (Exception e) {
					sender.sendMessage("§cОшибка при перезагрузке плагина! Обратитесь к DarkPhantom1337!\n§eОшибка:"
							+ e.getLocalizedMessage());
					return false;
				}
			}
			if (args[0].equalsIgnoreCase("weather")) {
				sender.sendMessage("§aИспользуйте /seasons weather ИмяПогоды");
				return true;
			}
			return false;
		}
		if (args.length == 2) {
			if (args[0].equalsIgnoreCase("weather")) {
				try {
					plugin.current_weather = plugin.cfg.getName(args[1]);
					sender.sendMessage("§aУстановлена погода: " + plugin.cfg.getName(args[1]));
					return true;
				} catch (Exception e) {
					sender.sendMessage("§cПри выполнении команды возникла ошибка!Проверьте правильность ввода.\n§eОшибка:"
							+ e.getLocalizedMessage());
					return false;
				}
			}
		}
		sender.sendMessage("§cДанной команды не существует или она указана неверно!");
		return false;
	}

}
