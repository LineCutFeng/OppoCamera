package com.oplus.gallery.photoeditor.track;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: FilterTracker.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/track/FilterType;", "", "(Ljava/lang/String;I)V", "NO_CHANGE_FILTER", "CHANGE_FILTER_TYPE", "CHANGE_FILTER_VALUE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FilterType extends Enum<FilterType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FilterType[] $VALUES;
    public static final FilterType NO_CHANGE_FILTER = new FilterType("NO_CHANGE_FILTER", 0);
    public static final FilterType CHANGE_FILTER_TYPE = new FilterType("CHANGE_FILTER_TYPE", 1);
    public static final FilterType CHANGE_FILTER_VALUE = new FilterType("CHANGE_FILTER_VALUE", 2);

    private static final /* synthetic */ FilterType[] $values() {
        return new FilterType[]{NO_CHANGE_FILTER, CHANGE_FILTER_TYPE, CHANGE_FILTER_VALUE};
    }

    static {
        FilterType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FilterType(String str, int i) {
    }

    public static EnumEntries<FilterType> getEntries() {
        return $ENTRIES;
    }

    public static FilterType valueOf(String str) {
        return (FilterType) Enum.valueOf(FilterType.class, str);
    }

    public static FilterType[] values() {
        return (FilterType[]) $VALUES.clone();
    }
}
