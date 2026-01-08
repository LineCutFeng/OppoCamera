package com.oplus.aiunit.vision;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LnSEffectImpl.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes9.dex */
public final class fqb extends Enum<fqb> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ fqb[] $VALUES;
    public static final fqb HAND_UP = new fqb("HAND_UP", 0);
    public static final fqb LONG_PRESS = new fqb("LONG_PRESS", 1);
    public static final fqb PRE_DRAG = new fqb("PRE_DRAG", 2);
    public static final fqb DRAG_CANCEL = new fqb("DRAG_CANCEL", 3);

    private static final /* synthetic */ fqb[] $values() {
        return new fqb[]{HAND_UP, LONG_PRESS, PRE_DRAG, DRAG_CANCEL};
    }

    static {
        fqb[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private fqb(String str, int i) {
    }

    public static EnumEntries<fqb> getEntries() {
        return $ENTRIES;
    }

    public static fqb valueOf(String str) {
        return (fqb) Enum.valueOf(fqb.class, str);
    }

    public static fqb[] values() {
        return (fqb[]) $VALUES.clone();
    }
}
