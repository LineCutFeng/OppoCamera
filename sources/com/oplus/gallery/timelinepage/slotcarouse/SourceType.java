package com.oplus.gallery.timelinepage.slotcarouse;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SlotCarouselView.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/timelinepage/slotcarouse/SourceType;", "", "(Ljava/lang/String;I)V", "IMAGE", "VIDEO", "OLIVE", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SourceType extends Enum<SourceType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SourceType[] $VALUES;
    public static final SourceType IMAGE = new SourceType("IMAGE", 0);
    public static final SourceType VIDEO = new SourceType("VIDEO", 1);
    public static final SourceType OLIVE = new SourceType("OLIVE", 2);

    private static final /* synthetic */ SourceType[] $values() {
        return new SourceType[]{IMAGE, VIDEO, OLIVE};
    }

    static {
        SourceType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SourceType(String str, int i) {
    }

    public static EnumEntries<SourceType> getEntries() {
        return $ENTRIES;
    }

    public static SourceType valueOf(String str) {
        return (SourceType) Enum.valueOf(SourceType.class, str);
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }
}
