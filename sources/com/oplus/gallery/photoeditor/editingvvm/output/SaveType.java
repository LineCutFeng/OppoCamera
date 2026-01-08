package com.oplus.gallery.photoeditor.editingvvm.output;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SaveData.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/output/SaveType;", "", "(Ljava/lang/String;I)V", "NORMAL", "OLIVE", "OLIVE_PARAMETRIC", "PARAMETRIC", "RECOVERY", "OLIVE_EXPORT_IMAGE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SaveType extends Enum<SaveType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SaveType[] $VALUES;
    public static final SaveType NORMAL = new SaveType("NORMAL", 0);
    public static final SaveType OLIVE = new SaveType("OLIVE", 1);
    public static final SaveType OLIVE_PARAMETRIC = new SaveType("OLIVE_PARAMETRIC", 2);
    public static final SaveType PARAMETRIC = new SaveType("PARAMETRIC", 3);
    public static final SaveType RECOVERY = new SaveType("RECOVERY", 4);
    public static final SaveType OLIVE_EXPORT_IMAGE = new SaveType("OLIVE_EXPORT_IMAGE", 5);

    private static final /* synthetic */ SaveType[] $values() {
        return new SaveType[]{NORMAL, OLIVE, OLIVE_PARAMETRIC, PARAMETRIC, RECOVERY, OLIVE_EXPORT_IMAGE};
    }

    static {
        SaveType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SaveType(String str, int i) {
    }

    public static EnumEntries<SaveType> getEntries() {
        return $ENTRIES;
    }

    public static SaveType valueOf(String str) {
        return (SaveType) Enum.valueOf(SaveType.class, str);
    }

    public static SaveType[] values() {
        return (SaveType[]) $VALUES.clone();
    }
}
