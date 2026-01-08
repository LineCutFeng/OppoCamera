package com.oplus.gallery.photoeditor.editingvvm.menu;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: MenuVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/menu/DataStatus;", "", "(Ljava/lang/String;I)V", "READY", "NOT_READY", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DataStatus extends Enum<DataStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DataStatus[] $VALUES;
    public static final DataStatus READY = new DataStatus("READY", 0);
    public static final DataStatus NOT_READY = new DataStatus("NOT_READY", 1);

    private static final /* synthetic */ DataStatus[] $values() {
        return new DataStatus[]{READY, NOT_READY};
    }

    static {
        DataStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DataStatus(String str, int i) {
    }

    public static EnumEntries<DataStatus> getEntries() {
        return $ENTRIES;
    }

    public static DataStatus valueOf(String str) {
        return (DataStatus) Enum.valueOf(DataStatus.class, str);
    }

    public static DataStatus[] values() {
        return (DataStatus[]) $VALUES.clone();
    }
}
