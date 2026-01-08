package com.oplus.gallery.foundation.ui.split;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ISelfSplitter.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/foundation/ui/split/SplitPosition;", "", "(Ljava/lang/String;I)V", "LEFT_TOP", "RIGHT_BOTTOM", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class SplitPosition extends Enum<SplitPosition> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SplitPosition[] $VALUES;
    public static final SplitPosition LEFT_TOP = new SplitPosition("LEFT_TOP", 0);
    public static final SplitPosition RIGHT_BOTTOM = new SplitPosition("RIGHT_BOTTOM", 1);

    private static final /* synthetic */ SplitPosition[] $values() {
        return new SplitPosition[]{LEFT_TOP, RIGHT_BOTTOM};
    }

    static {
        SplitPosition[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SplitPosition(String str, int i) {
    }

    public static EnumEntries<SplitPosition> getEntries() {
        return $ENTRIES;
    }

    public static SplitPosition valueOf(String str) {
        return (SplitPosition) Enum.valueOf(SplitPosition.class, str);
    }

    public static SplitPosition[] values() {
        return (SplitPosition[]) $VALUES.clone();
    }
}
