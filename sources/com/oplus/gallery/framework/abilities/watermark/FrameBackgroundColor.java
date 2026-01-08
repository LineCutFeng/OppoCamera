package com.oplus.gallery.framework.abilities.watermark;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IWatermarkStyleOperator.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/FrameBackgroundColor;", "", "(Ljava/lang/String;I)V", "WHITE", "BLACK", "BLUR", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FrameBackgroundColor extends Enum<FrameBackgroundColor> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FrameBackgroundColor[] $VALUES;
    public static final FrameBackgroundColor WHITE = new FrameBackgroundColor("WHITE", 0);
    public static final FrameBackgroundColor BLACK = new FrameBackgroundColor("BLACK", 1);
    public static final FrameBackgroundColor BLUR = new FrameBackgroundColor("BLUR", 2);

    private static final /* synthetic */ FrameBackgroundColor[] $values() {
        return new FrameBackgroundColor[]{WHITE, BLACK, BLUR};
    }

    static {
        FrameBackgroundColor[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FrameBackgroundColor(String str, int i) {
    }

    public static EnumEntries<FrameBackgroundColor> getEntries() {
        return $ENTRIES;
    }

    public static FrameBackgroundColor valueOf(String str) {
        return (FrameBackgroundColor) Enum.valueOf(FrameBackgroundColor.class, str);
    }

    public static FrameBackgroundColor[] values() {
        return (FrameBackgroundColor[]) $VALUES.clone();
    }
}
