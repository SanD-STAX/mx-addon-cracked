/*
 * [去混淆] 原类: a.a.a.b.b.a
 * [去混淆] 新类: mx.addon.command.Command
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.manager.CommandManager;
import mx.addon.MxAddon;
import java.util.List;
import java.util.Objects;

public abstract class Command implements mx.addon.render.MinecraftHolder {

    protected final String fy;

    protected final String Pl;

    public abstract void J(String[] var1);

    public abstract String[] K(int var1, List var2);

    public void EF(String message) {
        CommandManager.bm(message);
    }

    public Command(String name, String syntax) {
        this.fy = Objects.requireNonNull(name);
        this.Pl = Objects.requireNonNull(syntax);
    }

    public String gR() {
        return this.fy;
    }

    public String ED() {
        return this.Pl;
    }

    public void EE() {
        this.EF("§4Parameter error §r" + MxAddon.a() + this.gR() + " §7" + this.ED());
    }
}
