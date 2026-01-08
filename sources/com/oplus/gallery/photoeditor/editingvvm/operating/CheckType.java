package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperatingExtendDataChecker.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/CheckType;", "", "(Ljava/lang/String;I)V", "SUB_EFFECT_CHECK", "ALL_CHECK", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CheckType extends Enum<CheckType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CheckType[] $VALUES;
    public static final CheckType SUB_EFFECT_CHECK = new CheckType("SUB_EFFECT_CHECK", 0);
    public static final CheckType ALL_CHECK = new CheckType("ALL_CHECK", 1);

    private static final /* synthetic */ CheckType[] $values() {
        return new CheckType[]{SUB_EFFECT_CHECK, ALL_CHECK};
    }

    static {
        CheckType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CheckType(String str, int i) {
    }

    public static EnumEntries<CheckType> getEntries() {
        return $ENTRIES;
    }

    public static CheckType valueOf(String str) {
        return (CheckType) Enum.valueOf(CheckType.class, str);
    }

    public static CheckType[] values() {
        return (CheckType[]) $VALUES.clone();
    }
}
