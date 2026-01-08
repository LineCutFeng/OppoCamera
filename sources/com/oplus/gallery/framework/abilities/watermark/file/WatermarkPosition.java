package com.oplus.gallery.framework.abilities.watermark.file;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkInfo.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/file/WatermarkPosition;", "", "(Ljava/lang/String;I)V", "LEFT_TOP", "LEFT_BOTTOM", "CENTER", "BOTTOM", "RIGHT_TOP", "RIGHT_BOTTOM", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class WatermarkPosition extends Enum<WatermarkPosition> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WatermarkPosition[] $VALUES;
    public static final WatermarkPosition LEFT_TOP = new WatermarkPosition("LEFT_TOP", 0);
    public static final WatermarkPosition LEFT_BOTTOM = new WatermarkPosition("LEFT_BOTTOM", 1);
    public static final WatermarkPosition CENTER = new WatermarkPosition("CENTER", 2);
    public static final WatermarkPosition BOTTOM = new WatermarkPosition("BOTTOM", 3);
    public static final WatermarkPosition RIGHT_TOP = new WatermarkPosition("RIGHT_TOP", 4);
    public static final WatermarkPosition RIGHT_BOTTOM = new WatermarkPosition("RIGHT_BOTTOM", 5);

    private static final /* synthetic */ WatermarkPosition[] $values() {
        return new WatermarkPosition[]{LEFT_TOP, LEFT_BOTTOM, CENTER, BOTTOM, RIGHT_TOP, RIGHT_BOTTOM};
    }

    static {
        WatermarkPosition[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private WatermarkPosition(String str, int i) {
    }

    public static EnumEntries<WatermarkPosition> getEntries() {
        return $ENTRIES;
    }

    public static WatermarkPosition valueOf(String str) {
        return (WatermarkPosition) Enum.valueOf(WatermarkPosition.class, str);
    }

    public static WatermarkPosition[] values() {
        return (WatermarkPosition[]) $VALUES.clone();
    }
}
