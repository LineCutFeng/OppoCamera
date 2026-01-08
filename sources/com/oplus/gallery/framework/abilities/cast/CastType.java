package com.oplus.gallery.framework.abilities.cast;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CastType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/cast/CastType;", "", "(Ljava/lang/String;I)V", "HEY_CAST_OAF", "DLNA", "PRESENTATION", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CastType extends Enum<CastType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CastType[] $VALUES;
    public static final CastType HEY_CAST_OAF = new CastType("HEY_CAST_OAF", 0);
    public static final CastType DLNA = new CastType("DLNA", 1);
    public static final CastType PRESENTATION = new CastType("PRESENTATION", 2);

    private static final /* synthetic */ CastType[] $values() {
        return new CastType[]{HEY_CAST_OAF, DLNA, PRESENTATION};
    }

    static {
        CastType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CastType(String str, int i) {
    }

    public static EnumEntries<CastType> getEntries() {
        return $ENTRIES;
    }

    public static CastType valueOf(String str) {
        return (CastType) Enum.valueOf(CastType.class, str);
    }

    public static CastType[] values() {
        return (CastType[]) $VALUES.clone();
    }
}
