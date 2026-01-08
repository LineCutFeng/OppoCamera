package com.oplus.supertext.interfaces;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SelectTextType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/supertext/interfaces/SelectTextType;", "", "(Ljava/lang/String;I)V", "SWIPE", "LONG_PRESS", "DOUBLE_CLICK", "CLICK_LINK", "ostatic_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SelectTextType extends Enum<SelectTextType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SelectTextType[] $VALUES;
    public static final SelectTextType SWIPE = new SelectTextType("SWIPE", 0);
    public static final SelectTextType LONG_PRESS = new SelectTextType("LONG_PRESS", 1);
    public static final SelectTextType DOUBLE_CLICK = new SelectTextType("DOUBLE_CLICK", 2);
    public static final SelectTextType CLICK_LINK = new SelectTextType("CLICK_LINK", 3);

    private static final /* synthetic */ SelectTextType[] $values() {
        return new SelectTextType[]{SWIPE, LONG_PRESS, DOUBLE_CLICK, CLICK_LINK};
    }

    static {
        SelectTextType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SelectTextType(String str, int i) {
    }

    public static EnumEntries<SelectTextType> getEntries() {
        return $ENTRIES;
    }

    public static SelectTextType valueOf(String str) {
        return (SelectTextType) Enum.valueOf(SelectTextType.class, str);
    }

    public static SelectTextType[] values() {
        return (SelectTextType[]) $VALUES.clone();
    }
}
