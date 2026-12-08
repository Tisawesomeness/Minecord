package com.tisawesomeness.minecord.command.player;

import com.tisawesomeness.minecord.command.OptionTypes;
import com.tisawesomeness.minecord.util.UuidUtils;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;

import java.util.UUID;

public class OfflineUuidCommand extends AbstractPlayerCommand {

    @Override
    public CommandInfo getInfo() {
        return new CommandInfo(
                "offlineuuid",
                "Generates a username's offline-mode UUID",
                "<username>",
                0,
                false,
                false
        );
    }

    @Override
    public SlashCommandData addCommandSyntax(SlashCommandData builder) {
        return builder.addOptions(
                new OptionData(OptionType.STRING, "username", "The username.", true)
                        .setMaxLength(MAX_INPUT_LENGTH)
        );
    }

    @Override
    public String getHelp() {
        return "`{&}offlineuuid <username>` - Generates a username's offline-mode UUID.\n" +
                "- `<username>` can be any username, including usernames that do not belong to a player\n" +
                "Use `{&}help usernameInput` for more help.\n" +
                "\n" +
                "Examples:\n" +
                "- `{&}offlineuuid Tis_awesomeness`\n" +
                "- `{&}offlineuuid LadyAgnes`\n";
    }

    @Override
    public Result run(SlashCommandInteractionEvent e) throws Exception {
        String username = getOption(e, "username", OptionTypes.STRING);
        if (username == null) {
            return Result.SLASH_COMMAND_FAIL;
        }
        UUID offlineUuid = UuidUtils.generateOfflineUUID(username);
        EmbedBuilder eb = new EmbedBuilder()
                .setTitle("Offline UUID for " + username)
                .setDescription(UuidCommand.constructDescription(offlineUuid));
        return new Result(Outcome.SUCCESS, eb.build());
    }

}
