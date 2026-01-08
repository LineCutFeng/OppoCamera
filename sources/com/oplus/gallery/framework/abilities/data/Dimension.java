package com.oplus.gallery.framework.abilities.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Params.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/abilities/data/Dimension;", "", "(Ljava/lang/String;I)V", "DateTaken", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class Dimension extends Enum<Dimension> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Dimension[] $VALUES;
    public static final Dimension DateTaken = new Dimension("DateTaken", 0);

    private static final /* synthetic */ Dimension[] $values() {
        return new Dimension[]{DateTaken};
    }

    static {
        Dimension[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Dimension(String str, int i) {
    }

    public static EnumEntries<Dimension> getEntries() {
        return $ENTRIES;
    }

    public static Dimension valueOf(String str) {
        return (Dimension) Enum.valueOf(Dimension.class, str);
    }

    public static Dimension[] values() {
        return (Dimension[]) $VALUES.clone();
    }
}
