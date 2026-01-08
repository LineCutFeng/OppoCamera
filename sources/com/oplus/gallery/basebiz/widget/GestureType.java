package com.oplus.gallery.basebiz.widget;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: GestureTypeDetector.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/GestureType;", "", "(Ljava/lang/String;I)V", "NULL", "TAP", "SINGLE_TAP", "LONG_PRESS", "DOUBLE_TAP", "SCROLL", "FLING", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class GestureType extends Enum<GestureType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GestureType[] $VALUES;
    public static final GestureType NULL = new GestureType("NULL", 0);
    public static final GestureType TAP = new GestureType("TAP", 1);
    public static final GestureType SINGLE_TAP = new GestureType("SINGLE_TAP", 2);
    public static final GestureType LONG_PRESS = new GestureType("LONG_PRESS", 3);
    public static final GestureType DOUBLE_TAP = new GestureType("DOUBLE_TAP", 4);
    public static final GestureType SCROLL = new GestureType("SCROLL", 5);
    public static final GestureType FLING = new GestureType("FLING", 6);

    private static final /* synthetic */ GestureType[] $values() {
        return new GestureType[]{NULL, TAP, SINGLE_TAP, LONG_PRESS, DOUBLE_TAP, SCROLL, FLING};
    }

    static {
        GestureType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private GestureType(String str, int i) {
    }

    public static EnumEntries<GestureType> getEntries() {
        return $ENTRIES;
    }

    public static GestureType valueOf(String str) {
        return (GestureType) Enum.valueOf(GestureType.class, str);
    }

    public static GestureType[] values() {
        return (GestureType[]) $VALUES.clone();
    }
}
