package com.oplus.gallery.framework.editingability.pipeline;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LayerRequestHdrType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/editingability/pipeline/ExpectedDisplayMode;", "", "(Ljava/lang/String;I)V", "DISPLAY_SDR", "DISPLAY_COMBINE_HDR", "DISPLAY_INDEPENDENT_HDR", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ExpectedDisplayMode extends Enum<ExpectedDisplayMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExpectedDisplayMode[] $VALUES;
    public static final ExpectedDisplayMode DISPLAY_SDR = new ExpectedDisplayMode("DISPLAY_SDR", 0);
    public static final ExpectedDisplayMode DISPLAY_COMBINE_HDR = new ExpectedDisplayMode("DISPLAY_COMBINE_HDR", 1);
    public static final ExpectedDisplayMode DISPLAY_INDEPENDENT_HDR = new ExpectedDisplayMode("DISPLAY_INDEPENDENT_HDR", 2);

    private static final /* synthetic */ ExpectedDisplayMode[] $values() {
        return new ExpectedDisplayMode[]{DISPLAY_SDR, DISPLAY_COMBINE_HDR, DISPLAY_INDEPENDENT_HDR};
    }

    static {
        ExpectedDisplayMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ExpectedDisplayMode(String str, int i) {
    }

    public static EnumEntries<ExpectedDisplayMode> getEntries() {
        return $ENTRIES;
    }

    public static ExpectedDisplayMode valueOf(String str) {
        return (ExpectedDisplayMode) Enum.valueOf(ExpectedDisplayMode.class, str);
    }

    public static ExpectedDisplayMode[] values() {
        return (ExpectedDisplayMode[]) $VALUES.clone();
    }
}
