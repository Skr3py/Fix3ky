package ru.fixiki.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.MultiLineTextWidget;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Экран Фиксифона: чат с Ноликом, Симкой и Дедусом + камера, через которую Дедус объясняет блоки. */
public class FixiphoneScreen extends Screen {
    private static final String[] CONTACTS = {"Нолик", "Симка", "Дедус"};
    private static final Map<String, List<String>> HISTORY = new HashMap<>();
    private static String current = "Нолик";

    private final String targetPath;
    private final String targetName;
    private EditBox input;
    private MultiLineTextWidget log;

    public static void open() {
        Minecraft mc = Minecraft.getInstance();
        String path = null;
        String name = null;
        if (mc.level != null && mc.hitResult instanceof BlockHitResult hit && hit.getType() == HitResult.Type.BLOCK) {
            Block block = mc.level.getBlockState(hit.getBlockPos()).getBlock();
            path = BuiltInRegistries.BLOCK.getKey(block).getPath();
            name = block.getName().getString();
        }
        mc.gui.setScreen(new FixiphoneScreen(path, name));
    }

    private FixiphoneScreen(String targetPath, String targetName) {
        super(Component.literal("Фиксифон"));
        this.targetPath = targetPath;
        this.targetName = targetName;
    }

    @Override
    protected void init() {
        int panelW = Math.min(this.width - 20, 320);
        int left = this.width / 2 - panelW / 2;

        StringWidget title = new StringWidget(Component.literal("Фиксифон"), this.font);
        title.setPosition(this.width / 2 - title.getWidth() / 2, 6);
        addRenderableWidget(title);

        int bw = panelW / CONTACTS.length;
        for (int i = 0; i < CONTACTS.length; i++) {
            final String name = CONTACTS[i];
            addRenderableWidget(Button.builder(Component.literal(name), b -> {
                current = name;
                refresh();
            }).bounds(left + i * bw, 20, bw - 4, 20).build());
        }

        log = new MultiLineTextWidget(Component.empty(), this.font);
        log.setMaxWidth(panelW);
        log.setPosition(left, 48);
        addRenderableWidget(log);

        input = new EditBox(this.font, left, this.height - 40, panelW - 128, 20, Component.literal("Сообщение"));
        input.setMaxLength(120);
        addRenderableWidget(input);
        setInitialFocus(input);

        addRenderableWidget(Button.builder(Component.literal("Отправить"), b -> send())
                .bounds(left + panelW - 124, this.height - 40, 62, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Камера"), b -> camera())
                .bounds(left + panelW - 58, this.height - 40, 58, 20).build());

        refresh();
    }

    private List<String> history() {
        return HISTORY.computeIfAbsent(current, k -> new ArrayList<>());
    }

    private void refresh() {
        List<String> h = history();
        if (h.isEmpty()) {
            h.add(current + ": " + FixiphoneBrain.reply(current, "привет"));
        }
        int from = Math.max(0, h.size() - 4);
        StringBuilder sb = new StringBuilder();
        for (int i = from; i < h.size(); i++) {
            if (i > from) sb.append("\n\n");
            sb.append(h.get(i));
        }
        log.setMessage(Component.literal(sb.toString()));
    }

    private void send() {
        String text = input.getValue().trim();
        if (text.isEmpty()) return;
        List<String> h = history();
        h.add("Ты: " + text);
        h.add(current + ": " + FixiphoneBrain.reply(current, text));
        input.setValue("");
        refresh();
    }

    private void camera() {
        current = "Дедус";
        List<String> h = history();
        if (targetPath == null) {
            h.add("Дедус: Наведи Фиксифон на блок (например, на поршень), затем открой телефон и нажми «Камера».");
        } else {
            h.add("Ты: [снимок: " + targetName + "]");
            h.add("Дедус: " + DedusKnowledge.explain(targetPath, targetName));
        }
        refresh();
    }
}
