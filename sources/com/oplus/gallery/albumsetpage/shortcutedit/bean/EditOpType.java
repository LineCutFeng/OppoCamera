package com.oplus.gallery.albumsetpage.shortcutedit.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditShortcutUserOperationRecord.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/shortcutedit/bean/EditOpType;", "", "(Ljava/lang/String;I)V", "Add", "Remove", "Move", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class EditOpType extends Enum<EditOpType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EditOpType[] $VALUES;
    public static final EditOpType Add = new EditOpType("Add", 0);
    public static final EditOpType Remove = new EditOpType("Remove", 1);
    public static final EditOpType Move = new EditOpType("Move", 2);

    private static final /* synthetic */ EditOpType[] $values() {
        return new EditOpType[]{Add, Remove, Move};
    }

    static {
        EditOpType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EditOpType(String str, int i) {
    }

    public static EnumEntries<EditOpType> getEntries() {
        return $ENTRIES;
    }

    public static EditOpType valueOf(String str) {
        return (EditOpType) Enum.valueOf(EditOpType.class, str);
    }

    public static EditOpType[] values() {
        return (EditOpType[]) $VALUES.clone();
    }
}
