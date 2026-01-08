package com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OnScrollingListener.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/abilities/editengine/interfaces/ScrollMode;", "", "(Ljava/lang/String;I)V", "NONE", "MOVE", "SCALE", "FLING", "PLAY", "SMOOTH", "INVOCATION", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ScrollMode extends Enum<ScrollMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ScrollMode[] $VALUES;
    public static final ScrollMode NONE = new ScrollMode("NONE", 0);
    public static final ScrollMode MOVE = new ScrollMode("MOVE", 1);
    public static final ScrollMode SCALE = new ScrollMode("SCALE", 2);
    public static final ScrollMode FLING = new ScrollMode("FLING", 3);
    public static final ScrollMode PLAY = new ScrollMode("PLAY", 4);
    public static final ScrollMode SMOOTH = new ScrollMode("SMOOTH", 5);
    public static final ScrollMode INVOCATION = new ScrollMode("INVOCATION", 6);

    private static final /* synthetic */ ScrollMode[] $values() {
        return new ScrollMode[]{NONE, MOVE, SCALE, FLING, PLAY, SMOOTH, INVOCATION};
    }

    static {
        ScrollMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ScrollMode(String str, int i) {
    }

    public static EnumEntries<ScrollMode> getEntries() {
        return $ENTRIES;
    }

    public static ScrollMode valueOf(String str) {
        return (ScrollMode) Enum.valueOf(ScrollMode.class, str);
    }

    public static ScrollMode[] values() {
        return (ScrollMode[]) $VALUES.clone();
    }
}
