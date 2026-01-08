package com.oplus.gallery.framework.abilities.cast.action;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PageSnapbackAction.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/framework/abilities/cast/action/SnapbackFrom;", "", "(Ljava/lang/String;I)V", "ROTATE", "SCALE", "TRANSLATE", "TRANSFORM", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class SnapbackFrom extends Enum<SnapbackFrom> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SnapbackFrom[] $VALUES;
    public static final SnapbackFrom ROTATE = new SnapbackFrom("ROTATE", 0);
    public static final SnapbackFrom SCALE = new SnapbackFrom("SCALE", 1);
    public static final SnapbackFrom TRANSLATE = new SnapbackFrom("TRANSLATE", 2);
    public static final SnapbackFrom TRANSFORM = new SnapbackFrom("TRANSFORM", 3);

    private static final /* synthetic */ SnapbackFrom[] $values() {
        return new SnapbackFrom[]{ROTATE, SCALE, TRANSLATE, TRANSFORM};
    }

    static {
        SnapbackFrom[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SnapbackFrom(String str, int i) {
    }

    public static EnumEntries<SnapbackFrom> getEntries() {
        return $ENTRIES;
    }

    public static SnapbackFrom valueOf(String str) {
        return (SnapbackFrom) Enum.valueOf(SnapbackFrom.class, str);
    }

    public static SnapbackFrom[] values() {
        return (SnapbackFrom[]) $VALUES.clone();
    }
}
