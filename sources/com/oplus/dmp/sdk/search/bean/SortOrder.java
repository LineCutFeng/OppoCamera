package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Keep
/* loaded from: classes5.dex */
public final class SortOrder extends Enum<SortOrder> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SortOrder[] $VALUES;
    @SerializedName("desc")
    public static final SortOrder DESC = new SortOrder("DESC", 0);
    @SerializedName("asc")
    public static final SortOrder ASC = new SortOrder("ASC", 1);

    private static final /* synthetic */ SortOrder[] $values() {
        return new SortOrder[]{DESC, ASC};
    }

    static {
        SortOrder[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SortOrder(String str, int i) {
    }

    public static EnumEntries<SortOrder> getEntries() {
        return $ENTRIES;
    }

    public static SortOrder valueOf(String str) {
        return (SortOrder) Enum.valueOf(SortOrder.class, str);
    }

    public static SortOrder[] values() {
        return (SortOrder[]) $VALUES.clone();
    }
}
