package com.oplus.gallery.business_lib.template.editor.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditorMenuItemViewData.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/business_lib/template/editor/data/ItemStatus;", "", "(Ljava/lang/String;I)V", "DEFAULT", "READY_LOAD", "LOADING", "SCANNING", "INSTALLING", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ItemStatus extends Enum<ItemStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ItemStatus[] $VALUES;
    public static final ItemStatus DEFAULT = new ItemStatus("DEFAULT", 0);
    public static final ItemStatus READY_LOAD = new ItemStatus("READY_LOAD", 1);
    public static final ItemStatus LOADING = new ItemStatus("LOADING", 2);
    public static final ItemStatus SCANNING = new ItemStatus("SCANNING", 3);
    public static final ItemStatus INSTALLING = new ItemStatus("INSTALLING", 4);

    private static final /* synthetic */ ItemStatus[] $values() {
        return new ItemStatus[]{DEFAULT, READY_LOAD, LOADING, SCANNING, INSTALLING};
    }

    static {
        ItemStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ItemStatus(String str, int i) {
    }

    public static EnumEntries<ItemStatus> getEntries() {
        return $ENTRIES;
    }

    public static ItemStatus valueOf(String str) {
        return (ItemStatus) Enum.valueOf(ItemStatus.class, str);
    }

    public static ItemStatus[] values() {
        return (ItemStatus[]) $VALUES.clone();
    }
}
