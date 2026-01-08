package com.oplus.gallery.basebiz.dfm;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PluginName.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/basebiz/dfm/PluginName;", "", "pluginName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getPluginName", "()Ljava/lang/String;", "PICTURE_EDITOR", "VIDEO_EDITOR", "COLLAGE", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PluginName extends Enum<PluginName> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PluginName[] $VALUES;
    private final String pluginName;
    public static final PluginName PICTURE_EDITOR = new PluginName("PICTURE_EDITOR", 0, "pictureeditorpage");
    public static final PluginName VIDEO_EDITOR = new PluginName("VIDEO_EDITOR", 1, "videoeditorpage");
    public static final PluginName COLLAGE = new PluginName("COLLAGE", 2, "collagepage");

    private static final /* synthetic */ PluginName[] $values() {
        return new PluginName[]{PICTURE_EDITOR, VIDEO_EDITOR, COLLAGE};
    }

    static {
        PluginName[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PluginName(String str, int i, String str2) {
        this.pluginName = str2;
    }

    public static EnumEntries<PluginName> getEntries() {
        return $ENTRIES;
    }

    public static PluginName valueOf(String str) {
        return (PluginName) Enum.valueOf(PluginName.class, str);
    }

    public static PluginName[] values() {
        return (PluginName[]) $VALUES.clone();
    }

    public final String getPluginName() {
        return this.pluginName;
    }
}
