package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: FindRecordParams.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/RecordFindType;", "", "(Ljava/lang/String;I)V", "FIND_LAST", "FIND_LAST_UNTIL_NON_PARAMETRIC", "FIND_FIRST", "FIND_ALL", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class RecordFindType extends Enum<RecordFindType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RecordFindType[] $VALUES;
    public static final RecordFindType FIND_LAST = new RecordFindType("FIND_LAST", 0);
    public static final RecordFindType FIND_LAST_UNTIL_NON_PARAMETRIC = new RecordFindType("FIND_LAST_UNTIL_NON_PARAMETRIC", 1);
    public static final RecordFindType FIND_FIRST = new RecordFindType("FIND_FIRST", 2);
    public static final RecordFindType FIND_ALL = new RecordFindType("FIND_ALL", 3);

    private static final /* synthetic */ RecordFindType[] $values() {
        return new RecordFindType[]{FIND_LAST, FIND_LAST_UNTIL_NON_PARAMETRIC, FIND_FIRST, FIND_ALL};
    }

    static {
        RecordFindType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RecordFindType(String str, int i) {
    }

    public static EnumEntries<RecordFindType> getEntries() {
        return $ENTRIES;
    }

    public static RecordFindType valueOf(String str) {
        return (RecordFindType) Enum.valueOf(RecordFindType.class, str);
    }

    public static RecordFindType[] values() {
        return (RecordFindType[]) $VALUES.clone();
    }
}
