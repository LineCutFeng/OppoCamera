package com.oplus.gallery.framework.editingability.track;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: RenderMode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/editingability/track/RenderMode;", "", "(Ljava/lang/String;I)V", "MANUAL_RENDER", "AUTOMATIC_RENDER", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class RenderMode extends Enum<RenderMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RenderMode[] $VALUES;
    public static final RenderMode MANUAL_RENDER = new RenderMode("MANUAL_RENDER", 0);
    public static final RenderMode AUTOMATIC_RENDER = new RenderMode("AUTOMATIC_RENDER", 1);

    private static final /* synthetic */ RenderMode[] $values() {
        return new RenderMode[]{MANUAL_RENDER, AUTOMATIC_RENDER};
    }

    static {
        RenderMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RenderMode(String str, int i) {
    }

    public static EnumEntries<RenderMode> getEntries() {
        return $ENTRIES;
    }

    public static RenderMode valueOf(String str) {
        return (RenderMode) Enum.valueOf(RenderMode.class, str);
    }

    public static RenderMode[] values() {
        return (RenderMode[]) $VALUES.clone();
    }
}
