package com.oplus.gallery.business_lib.timeline;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TimelineConfig.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/business_lib/timeline/Level;", "", "(Ljava/lang/String;I)V", "DAY_LESS_COL", "DAY", "DAY_MORE_COL", "MONTH", "YEAR", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class Level extends Enum<Level> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Level[] $VALUES;
    public static final Level DAY_LESS_COL = new Level("DAY_LESS_COL", 0);
    public static final Level DAY = new Level("DAY", 1);
    public static final Level DAY_MORE_COL = new Level("DAY_MORE_COL", 2);
    public static final Level MONTH = new Level("MONTH", 3);
    public static final Level YEAR = new Level("YEAR", 4);

    private static final /* synthetic */ Level[] $values() {
        return new Level[]{DAY_LESS_COL, DAY, DAY_MORE_COL, MONTH, YEAR};
    }

    static {
        Level[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Level(String str, int i) {
    }

    public static EnumEntries<Level> getEntries() {
        return $ENTRIES;
    }

    public static Level valueOf(String str) {
        return (Level) Enum.valueOf(Level.class, str);
    }

    public static Level[] values() {
        return (Level[]) $VALUES.clone();
    }
}
