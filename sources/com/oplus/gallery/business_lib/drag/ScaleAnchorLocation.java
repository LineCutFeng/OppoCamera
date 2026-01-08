package com.oplus.gallery.business_lib.drag;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ScaleAnchorLocation.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business_lib/drag/ScaleAnchorLocation;", "", "(Ljava/lang/String;I)V", "TopCenter", "BottomCenter", "Center", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ScaleAnchorLocation extends Enum<ScaleAnchorLocation> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ScaleAnchorLocation[] $VALUES;
    public static final ScaleAnchorLocation TopCenter = new ScaleAnchorLocation("TopCenter", 0);
    public static final ScaleAnchorLocation BottomCenter = new ScaleAnchorLocation("BottomCenter", 1);
    public static final ScaleAnchorLocation Center = new ScaleAnchorLocation("Center", 2);

    private static final /* synthetic */ ScaleAnchorLocation[] $values() {
        return new ScaleAnchorLocation[]{TopCenter, BottomCenter, Center};
    }

    static {
        ScaleAnchorLocation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ScaleAnchorLocation(String str, int i) {
    }

    public static EnumEntries<ScaleAnchorLocation> getEntries() {
        return $ENTRIES;
    }

    public static ScaleAnchorLocation valueOf(String str) {
        return (ScaleAnchorLocation) Enum.valueOf(ScaleAnchorLocation.class, str);
    }

    public static ScaleAnchorLocation[] values() {
        return (ScaleAnchorLocation[]) $VALUES.clone();
    }
}
