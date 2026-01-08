package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperatingStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/FileSaveType;", "", "(Ljava/lang/String;I)V", "NORMAL", "SPECIALIZED_TO_NORMAL", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FileSaveType extends Enum<FileSaveType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FileSaveType[] $VALUES;
    public static final FileSaveType NORMAL = new FileSaveType("NORMAL", 0);
    public static final FileSaveType SPECIALIZED_TO_NORMAL = new FileSaveType("SPECIALIZED_TO_NORMAL", 1);

    private static final /* synthetic */ FileSaveType[] $values() {
        return new FileSaveType[]{NORMAL, SPECIALIZED_TO_NORMAL};
    }

    static {
        FileSaveType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FileSaveType(String str, int i) {
    }

    public static EnumEntries<FileSaveType> getEntries() {
        return $ENTRIES;
    }

    public static FileSaveType valueOf(String str) {
        return (FileSaveType) Enum.valueOf(FileSaveType.class, str);
    }

    public static FileSaveType[] values() {
        return (FileSaveType[]) $VALUES.clone();
    }
}
