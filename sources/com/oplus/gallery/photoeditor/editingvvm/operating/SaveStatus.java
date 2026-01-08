package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperatingStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/SaveStatus;", "", "(Ljava/lang/String;I)V", "SAVE_BEGIN", "SAVE_COMPLETE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SaveStatus extends Enum<SaveStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SaveStatus[] $VALUES;
    public static final SaveStatus SAVE_BEGIN = new SaveStatus("SAVE_BEGIN", 0);
    public static final SaveStatus SAVE_COMPLETE = new SaveStatus("SAVE_COMPLETE", 1);

    private static final /* synthetic */ SaveStatus[] $values() {
        return new SaveStatus[]{SAVE_BEGIN, SAVE_COMPLETE};
    }

    static {
        SaveStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SaveStatus(String str, int i) {
    }

    public static EnumEntries<SaveStatus> getEntries() {
        return $ENTRIES;
    }

    public static SaveStatus valueOf(String str) {
        return (SaveStatus) Enum.valueOf(SaveStatus.class, str);
    }

    public static SaveStatus[] values() {
        return (SaveStatus[]) $VALUES.clone();
    }
}
