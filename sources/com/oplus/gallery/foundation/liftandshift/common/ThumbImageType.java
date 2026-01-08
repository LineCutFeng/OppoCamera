package com.oplus.gallery.foundation.liftandshift.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ThumbImageType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/foundation/liftandshift/common/ThumbImageType;", "", "(Ljava/lang/String;I)V", "STANDARD_DEFINITION", "HIGH_DEFINITION", "libliftandshift_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ThumbImageType extends Enum<ThumbImageType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ThumbImageType[] $VALUES;
    public static final ThumbImageType STANDARD_DEFINITION = new ThumbImageType("STANDARD_DEFINITION", 0);
    public static final ThumbImageType HIGH_DEFINITION = new ThumbImageType("HIGH_DEFINITION", 1);

    private static final /* synthetic */ ThumbImageType[] $values() {
        return new ThumbImageType[]{STANDARD_DEFINITION, HIGH_DEFINITION};
    }

    static {
        ThumbImageType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ThumbImageType(String str, int i) {
    }

    public static EnumEntries<ThumbImageType> getEntries() {
        return $ENTRIES;
    }

    public static ThumbImageType valueOf(String str) {
        return (ThumbImageType) Enum.valueOf(ThumbImageType.class, str);
    }

    public static ThumbImageType[] values() {
        return (ThumbImageType[]) $VALUES.clone();
    }
}
