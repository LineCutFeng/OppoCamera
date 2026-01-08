package com.oplus.support.dmp.aiask.anima;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AnimationState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/support/dmp/aiask/anima/AnimType;", "", "(Ljava/lang/String;I)V", "HEIGHT", "ALPHA", "MARGIN_H", "CORNER_RADIUS", "aiaskui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class AnimType extends Enum<AnimType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AnimType[] $VALUES;
    public static final AnimType HEIGHT = new AnimType("HEIGHT", 0);
    public static final AnimType ALPHA = new AnimType("ALPHA", 1);
    public static final AnimType MARGIN_H = new AnimType("MARGIN_H", 2);
    public static final AnimType CORNER_RADIUS = new AnimType("CORNER_RADIUS", 3);

    private static final /* synthetic */ AnimType[] $values() {
        return new AnimType[]{HEIGHT, ALPHA, MARGIN_H, CORNER_RADIUS};
    }

    static {
        AnimType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AnimType(String str, int i) {
    }

    public static EnumEntries<AnimType> getEntries() {
        return $ENTRIES;
    }

    public static AnimType valueOf(String str) {
        return (AnimType) Enum.valueOf(AnimType.class, str);
    }

    public static AnimType[] values() {
        return (AnimType[]) $VALUES.clone();
    }
}
