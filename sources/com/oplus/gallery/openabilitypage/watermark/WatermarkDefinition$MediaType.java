package com.oplus.gallery.openabilitypage.watermark;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkDefinition.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"com/oplus/gallery/openabilitypage/watermark/WatermarkDefinition$MediaType", "", "Lcom/oplus/gallery/openabilitypage/watermark/WatermarkDefinition$MediaType;", "<init>", "(Ljava/lang/String;I)V", "IMAGE", "VIDEO", "OLIVE", "UNKNOWN", "openabilitypage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class WatermarkDefinition$MediaType extends Enum<WatermarkDefinition$MediaType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WatermarkDefinition$MediaType[] $VALUES;
    public static final WatermarkDefinition$MediaType IMAGE = new WatermarkDefinition$MediaType("IMAGE", 0);
    public static final WatermarkDefinition$MediaType VIDEO = new WatermarkDefinition$MediaType("VIDEO", 1);
    public static final WatermarkDefinition$MediaType OLIVE = new WatermarkDefinition$MediaType("OLIVE", 2);
    public static final WatermarkDefinition$MediaType UNKNOWN = new WatermarkDefinition$MediaType("UNKNOWN", 3);

    private static final /* synthetic */ WatermarkDefinition$MediaType[] $values() {
        return new WatermarkDefinition$MediaType[]{IMAGE, VIDEO, OLIVE, UNKNOWN};
    }

    static {
        WatermarkDefinition$MediaType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private WatermarkDefinition$MediaType(String str, int i) {
    }

    public static EnumEntries<WatermarkDefinition$MediaType> getEntries() {
        return $ENTRIES;
    }

    public static WatermarkDefinition$MediaType valueOf(String str) {
        return (WatermarkDefinition$MediaType) Enum.valueOf(WatermarkDefinition$MediaType.class, str);
    }

    public static WatermarkDefinition$MediaType[] values() {
        return (WatermarkDefinition$MediaType[]) $VALUES.clone();
    }
}
