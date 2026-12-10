package com.hwell.hwelladdon.modules;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import meteordevelopment.meteorclient.commands.Command;
import net.minecraft.class_2172;

/**
 * example — "Sends a message."
 *
 * Lệnh mẫu của template Meteor addon (giữ nguyên theo clean2/y.java):
 * /example in ra "hi" còn /example name <tên> in ra "hi, <tên>".
 * Meteor Command mặc định trả 1 (SINGLE_SUCCESS) sau khi thực thi.
 */
public class ExampleModule extends Command {
    public ExampleModule() {
        super("example", "Sends a message.");
    }

    @Override
    public void build(LiteralArgumentBuilder<class_2172> builder) {
        builder.executes(ctx -> {
            this.info("hi");
            return 1;
        });

        builder.then(literal("name").then(argument("nameArgument", StringArgumentType.word()).executes(ctx -> {
            String name = StringArgumentType.getString(ctx, "nameArgument");
            this.info("hi, " + name);
            return 1;
        })));
    }
}
