package com.oplus.gallery.photoeditor.editingvvm.filter;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: FilterUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/filter/FilterUIBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "RECOVER_RECORD", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FilterUIBeanId extends Enum<FilterUIBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FilterUIBeanId[] $VALUES;
    public static final FilterUIBeanId NONE = new FilterUIBeanId("NONE", 0);
    public static final FilterUIBeanId RECOVER_RECORD = new FilterUIBeanId("RECOVER_RECORD", 1);

    private static final /* synthetic */ FilterUIBeanId[] $values() {
        return new FilterUIBeanId[]{NONE, RECOVER_RECORD};
    }

    static {
        FilterUIBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FilterUIBeanId(String str, int i) {
    }

    public static EnumEntries<FilterUIBeanId> getEntries() {
        return $ENTRIES;
    }

    public static FilterUIBeanId valueOf(String str) {
        return (FilterUIBeanId) Enum.valueOf(FilterUIBeanId.class, str);
    }

    public static FilterUIBeanId[] values() {
        return (FilterUIBeanId[]) $VALUES.clone();
    }
}
