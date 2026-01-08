package com.oplus.aiunit.vision;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AIBestTakeSection.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes10.dex */
public final class um7 extends Enum<um7> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ um7[] $VALUES;
    public static final um7 LeftTop = new um7("LeftTop", 0);
    public static final um7 RightTop = new um7("RightTop", 1);
    public static final um7 RightBottom = new um7("RightBottom", 2);
    public static final um7 LeftBottom = new um7("LeftBottom", 3);
    public static final um7 Central = new um7("Central", 4);

    private static final /* synthetic */ um7[] $values() {
        return new um7[]{LeftTop, RightTop, RightBottom, LeftBottom, Central};
    }

    static {
        um7[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private um7(String str, int i) {
    }

    public static EnumEntries<um7> getEntries() {
        return $ENTRIES;
    }

    public static um7 valueOf(String str) {
        return (um7) Enum.valueOf(um7.class, str);
    }

    public static um7[] values() {
        return (um7[]) $VALUES.clone();
    }
}
