package pl.tompearl.cheats;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TomPearlScreen extends Screen {
    private static final int BG = 0xD90A0B12;
    private static final int PANEL = 0xE8171924;
    private static final int PANEL_HOVER = 0xF0222432;
    private static final int PURPLE = 0xFF9B78FF;
    private static final int TEXT = 0xFFF2F0FA;
    private static final int MUTED = 0xFF88899B;
    private static final String[] TABS = {"All", "Combat", "Movement", "Player", "Render", "World", "Misc"};
    private final List<ModuleEntry> modules = new ArrayList<>();
    private String selectedTab = "All";
    private TextFieldWidget search;
    private float openAnim = 0;
    private boolean closing = false;
    private int scroll = 0;
    private int panelX, panelY, panelW = 520, panelH = 330;

    public TomPearlScreen() {
        super(Text.literal("TomPearlCheats"));
        for (ModuleRegistry.ModuleInfo info : ModuleRegistry.all()) {
            modules.add(new ModuleEntry(info.name(), info.category(), info.description(), false, true));
        }
    }

    @Override
    protected void init() {
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
        search = new TextFieldWidget(textRenderer, panelX + 174, panelY + 47, 190, 22, Text.literal("Search modules"));
        search.setPlaceholder(Text.literal("Search modules..."));
        search.setDrawsBackground(false);
        addDrawableChild(search);
    }

    @Override
    public void tick() {
        if (closing) {
            openAnim = Math.max(0f, openAnim - 0.14f);
            if (openAnim <= 0f && client != null) client.setScreen(null);
        } else if (openAnim < 1f) {
            openAnim = Math.min(1f, openAnim + 0.09f);
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        float a = ease(openAnim);
        int yOffset = (int) ((1f - a) * 18);
        ctx.fill(0, 0, width, height, 0x65000000);
        int x = panelX, y = panelY + yOffset;
        rounded(ctx, x, y, panelW, panelH, 14, BG);
        roundedOutline(ctx, x, y, panelW, panelH, 14, 0x55FFFFFF);
        rounded(ctx, x + 1, y + 1, 150, panelH - 2, 13, 0xE910111A);
        // Header brand
        ctx.fill(x + 150, y + 1, x + 151, y + panelH - 1, 0x332D2A3D);
        ctx.fill(x + 18, y + 20, x + 21, y + 39, PURPLE);
        ctx.drawText(textRenderer, "TomPearl", x + 30, y + 20, TEXT, false);
        ctx.drawText(textRenderer, "Cheats", x + 30 + textRenderer.getWidth("TomPearl"), y + 20, PURPLE, false);
        ctx.drawText(textRenderer, "CLIENT  /  1.21.11", x + 18, y + 42, MUTED, false);
        ctx.drawText(textRenderer, "MODULES", x + 18, y + 76, 0xFF666879, false);
        for (int i = 0; i < TABS.length; i++) {
            int ty = y + 91 + i * 27;
            boolean active = selectedTab.equals(TABS[i]);
            if (active) rounded(ctx, x + 10, ty - 5, 130, 25, 7, 0x443F315E);
            ctx.drawText(textRenderer, TABS[i], x + 23, ty + 2, active ? PURPLE : MUTED, false);
            if (active) rounded(ctx, x + 10, ty - 5, 3, 25, 2, PURPLE);
        }
        ctx.drawText(textRenderer, "RIGHT SHIFT", x + 18, y + panelH - 27, 0xFF77788A, false);
        ctx.drawText(textRenderer, "to open / close", x + 18, y + panelH - 16, 0xFF555666, false);
        // Main header and search
        ctx.drawText(textRenderer, selectedTab.equals("All") ? "All modules" : selectedTab, x + 174, y + 20, TEXT, false);
        ctx.drawText(textRenderer, "Manage your client features", x + 174, y + 32, MUTED, false);
        rounded(ctx, x + 168, y + 45, 205, 26, 7, 0xCC0D0E16);
        roundedOutline(ctx, x + 168, y + 45, 205, 26, 7, 0x33FFFFFF);
        search.setX(x + 178); search.setY(y + 50); search.setWidth(185);
        ctx.drawText(textRenderer, "ACTIVE", x + 390, y + 53, MUTED, false);
        int activeCount = (int) modules.stream().filter(m -> m.enabled).count();
        ctx.drawText(textRenderer, String.valueOf(activeCount), x + 435, y + 53, PURPLE, false);
        // Module cards
        int cy = y + 86;
        String q = search.getText().toLowerCase(Locale.ROOT);
        int shown = 0;
        for (ModuleEntry module : modules) {
            if (!selectedTab.equals("All") && !module.category.equals(selectedTab)) continue;
            if (!q.isBlank() && !module.name.toLowerCase(Locale.ROOT).contains(q)) continue;
            int rowY = cy + shown * 55 - scroll;
            if (rowY < y + 78 || rowY > y + panelH - 43) { shown++; continue; }
            boolean hover = mouseX >= x + 168 && mouseX <= x + panelW - 18 && mouseY >= rowY && mouseY <= rowY + 47;
            rounded(ctx, x + 168, rowY, 330, 47, 8, hover ? PANEL_HOVER : PANEL);
            roundedOutline(ctx, x + 168, rowY, 330, 47, 8, 0x22FFFFFF);
            rounded(ctx, x + 180, rowY + 12, 22, 22, 6, module.enabled ? 0x553F315E : 0xFF252633);
            ctx.drawText(textRenderer, module.name.substring(0, 1), x + 188, rowY + 19, module.enabled ? PURPLE : MUTED, false);
            ctx.drawText(textRenderer, module.name, x + 212, rowY + 9, TEXT, false);
            ctx.drawText(textRenderer, module.description, x + 212, rowY + 23, MUTED, false);
            int sx = x + 458, sy = rowY + 15;
            if (module.toggleable) {
                rounded(ctx, sx, sy, 27, 15, 8, module.enabled ? 0xFF7657D8 : 0xFF343542);
                rounded(ctx, sx + (module.enabled ? 14 : 2), sy + 2, 11, 11, 6, 0xFFF8F6FF);
            } else {
                ctx.drawText(textRenderer, "CONFIG", sx - 13, sy + 4, PURPLE, false);
            }
            shown++;
        }
        if (shown == 0) {
            ctx.drawText(textRenderer, "No modules found", x + 280 - textRenderer.getWidth("No modules found") / 2, y + 165, MUTED, false);
            ctx.drawText(textRenderer, "Try another category or search", x + 280 - textRenderer.getWidth("Try another category or search") / 2, y + 180, 0xFF626374, false);
        }
        ctx.drawText(textRenderer, "TOMPEARLCHEATS  •  CLIENT BUILD", x + 174, y + panelH - 22, 0xFF5C5D6D, false);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x(), mouseY = click.y();
        int button = click.button();
        if (button == 0) {
            int y = panelY + (int)((1f - ease(openAnim)) * 18);
            for (int i = 0; i < TABS.length; i++) {
                int ty = y + 91 + i * 27;
                if (mouseX >= panelX + 8 && mouseX <= panelX + 145 && mouseY >= ty - 7 && mouseY <= ty + 23) {
                    selectedTab = TABS[i]; scroll = 0; return true;
                }
            }
            String q = search == null ? "" : search.getText().toLowerCase(Locale.ROOT);
            int cy = y + 86, shown = 0;
            for (ModuleEntry module : modules) {
                if (!selectedTab.equals("All") && !module.category.equals(selectedTab)) continue;
                if (!q.isBlank() && !module.name.toLowerCase(Locale.ROOT).contains(q)) continue;
                int rowY = cy + shown * 55 - scroll;
                if (mouseX >= panelX + 168 && mouseX <= panelX + 498 && mouseY >= rowY && mouseY <= rowY + 47) {
                    if (mouseX >= panelX + 445) {
                        module.enabled = !module.enabled;
                    }
                    return true;
                }
                shown++;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override public boolean mouseScrolled(double mouseX, double mouseY, double h, double v) {
        scroll = MathHelper.clamp(scroll - (int)(v * 28), 0, 220);
        return true;
    }
    @Override public boolean keyPressed(KeyInput input) {
        int keyCode = input.key();
        if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) { closing = true; return true; }
        return super.keyPressed(input);
    }
    @Override public boolean shouldPause() { return false; }

    private static float ease(float t) { return 1f - (float)Math.pow(1f - t, 3); }
    private static void rounded(DrawContext c, int x, int y, int w, int h, int r, int color) {
        c.fill(x + r, y, x + w - r, y + h, color);
        c.fill(x, y + r, x + w, y + h - r, color);
        for (int dy = 0; dy < r; dy++) {
            int dx = (int)Math.ceil(r - Math.sqrt(r * r - (r - dy - 1) * (r - dy - 1)));
            c.fill(x + dx, y + dy, x + w - dx, y + dy + 1, color);
            c.fill(x + dx, y + h - dy - 1, x + w - dx, y + h - dy, color);
        }
    }
    private static void roundedOutline(DrawContext c, int x, int y, int w, int h, int r, int color) {
        c.fill(x + r, y, x + w - r, y + 1, color); c.fill(x + r, y + h - 1, x + w - r, y + h, color);
        c.fill(x, y + r, x + 1, y + h - r, color); c.fill(x + w - 1, y + r, x + w, y + h - r, color);
    }
    private static final class ModuleEntry {
        final String name, category, description; final boolean toggleable; boolean enabled;
        ModuleEntry(String name, String category, String description, boolean enabled, boolean toggleable) {
            this.name = name; this.category = category; this.description = description; this.enabled = enabled; this.toggleable = toggleable;
        }
    }
}
