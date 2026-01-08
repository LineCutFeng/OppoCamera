package com.oplus.andes.photos.kit.search.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SegmentDataDateLocationType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/andes/photos/kit/search/data/SegmentDataDateLocationType;", "", "value", "", "(Ljava/lang/String;II)V", "NOT_ONLY_DATE_AND_LOCATION", "ONLY_DATE", "ONLY_LOCATION", "DATE_AND_LOCATION", "ONLY_LOCATION_SPECIAL_LABEL", "DATE_AND_LOCATION_SPECIAL_LABEL", "libsearch_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SegmentDataDateLocationType extends Enum<SegmentDataDateLocationType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SegmentDataDateLocationType[] $VALUES;
    public static final SegmentDataDateLocationType NOT_ONLY_DATE_AND_LOCATION = new SegmentDataDateLocationType("NOT_ONLY_DATE_AND_LOCATION", 0, -1);
    public static final SegmentDataDateLocationType ONLY_DATE = new SegmentDataDateLocationType("ONLY_DATE", 1, 0);
    public static final SegmentDataDateLocationType ONLY_LOCATION = new SegmentDataDateLocationType("ONLY_LOCATION", 2, 1);
    public static final SegmentDataDateLocationType DATE_AND_LOCATION = new SegmentDataDateLocationType("DATE_AND_LOCATION", 3, 2);
    public static final SegmentDataDateLocationType ONLY_LOCATION_SPECIAL_LABEL = new SegmentDataDateLocationType("ONLY_LOCATION_SPECIAL_LABEL", 4, 3);
    public static final SegmentDataDateLocationType DATE_AND_LOCATION_SPECIAL_LABEL = new SegmentDataDateLocationType("DATE_AND_LOCATION_SPECIAL_LABEL", 5, 4);

    private static final /* synthetic */ SegmentDataDateLocationType[] $values() {
        return new SegmentDataDateLocationType[]{NOT_ONLY_DATE_AND_LOCATION, ONLY_DATE, ONLY_LOCATION, DATE_AND_LOCATION, ONLY_LOCATION_SPECIAL_LABEL, DATE_AND_LOCATION_SPECIAL_LABEL};
    }

    static {
        SegmentDataDateLocationType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SegmentDataDateLocationType(String str, int i, int i2) {
    }

    public static EnumEntries<SegmentDataDateLocationType> getEntries() {
        return $ENTRIES;
    }

    public static SegmentDataDateLocationType valueOf(String str) {
        return (SegmentDataDateLocationType) Enum.valueOf(SegmentDataDateLocationType.class, str);
    }

    public static SegmentDataDateLocationType[] values() {
        return (SegmentDataDateLocationType[]) $VALUES.clone();
    }
}
