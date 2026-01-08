package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperatingRecord.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/RecordType;", "", "(Ljava/lang/String;I)V", "IMAGE", "VIDEO", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class RecordType extends Enum<RecordType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RecordType[] $VALUES;
    public static final RecordType IMAGE = new RecordType("IMAGE", 0);
    public static final RecordType VIDEO = new RecordType("VIDEO", 1);

    private static final /* synthetic */ RecordType[] $values() {
        return new RecordType[]{IMAGE, VIDEO};
    }

    static {
        RecordType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RecordType(String str, int i) {
    }

    public static EnumEntries<RecordType> getEntries() {
        return $ENTRIES;
    }

    public static RecordType valueOf(String str) {
        return (RecordType) Enum.valueOf(RecordType.class, str);
    }

    public static RecordType[] values() {
        return (RecordType[]) $VALUES.clone();
    }
}
