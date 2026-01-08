package com.oplus.gallery.foundation.tracing.helper;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LaunchExitPopupTrackHelper.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/foundation/tracing/helper/HdrType;", "", "(Ljava/lang/String;I)V", "HLG", "DOLBY", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class HdrType extends Enum<HdrType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HdrType[] $VALUES;
    public static final HdrType HLG = new HdrType("HLG", 0);
    public static final HdrType DOLBY = new HdrType("DOLBY", 1);

    private static final /* synthetic */ HdrType[] $values() {
        return new HdrType[]{HLG, DOLBY};
    }

    static {
        HdrType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private HdrType(String str, int i) {
    }

    public static EnumEntries<HdrType> getEntries() {
        return $ENTRIES;
    }

    public static HdrType valueOf(String str) {
        return (HdrType) Enum.valueOf(HdrType.class, str);
    }

    public static HdrType[] values() {
        return (HdrType[]) $VALUES.clone();
    }
}
