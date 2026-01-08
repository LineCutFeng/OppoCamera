package com.oplus.gallery.basebiz.sidepane;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SidePaneState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/basebiz/sidepane/SidePaneState;", "", "(Ljava/lang/String;I)V", "isClose", "", "isFlat", "isOpen", "isVisible", "FLAT_CLOSE", "FLAT_OPEN", "GONE", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SidePaneState extends Enum<SidePaneState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SidePaneState[] $VALUES;
    public static final SidePaneState FLAT_CLOSE = new SidePaneState("FLAT_CLOSE", 0);
    public static final SidePaneState FLAT_OPEN = new SidePaneState("FLAT_OPEN", 1);
    public static final SidePaneState GONE = new SidePaneState("GONE", 2);

    private static final /* synthetic */ SidePaneState[] $values() {
        return new SidePaneState[]{FLAT_CLOSE, FLAT_OPEN, GONE};
    }

    static {
        SidePaneState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SidePaneState(String str, int i) {
    }

    public static EnumEntries<SidePaneState> getEntries() {
        return $ENTRIES;
    }

    public static SidePaneState valueOf(String str) {
        return (SidePaneState) Enum.valueOf(SidePaneState.class, str);
    }

    public static SidePaneState[] values() {
        return (SidePaneState[]) $VALUES.clone();
    }

    public final boolean isClose() {
        if (this == FLAT_CLOSE) {
            return true;
        }
        return false;
    }

    public final boolean isFlat() {
        if (this == FLAT_CLOSE || this == FLAT_OPEN) {
            return true;
        }
        return false;
    }

    public final boolean isOpen() {
        if (this == FLAT_OPEN) {
            return true;
        }
        return false;
    }

    public final boolean isVisible() {
        if (this != GONE) {
            return true;
        }
        return false;
    }
}
