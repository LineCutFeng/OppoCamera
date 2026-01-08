package com.oplus.gallery.photoeditor.editingvvm.output;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SaveData.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/output/OriginFileProcessType;", "", "(Ljava/lang/String;I)V", "NONE", "DELETE", "RECYCLE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OriginFileProcessType extends Enum<OriginFileProcessType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OriginFileProcessType[] $VALUES;
    public static final OriginFileProcessType NONE = new OriginFileProcessType("NONE", 0);
    public static final OriginFileProcessType DELETE = new OriginFileProcessType("DELETE", 1);
    public static final OriginFileProcessType RECYCLE = new OriginFileProcessType("RECYCLE", 2);

    private static final /* synthetic */ OriginFileProcessType[] $values() {
        return new OriginFileProcessType[]{NONE, DELETE, RECYCLE};
    }

    static {
        OriginFileProcessType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OriginFileProcessType(String str, int i) {
    }

    public static EnumEntries<OriginFileProcessType> getEntries() {
        return $ENTRIES;
    }

    public static OriginFileProcessType valueOf(String str) {
        return (OriginFileProcessType) Enum.valueOf(OriginFileProcessType.class, str);
    }

    public static OriginFileProcessType[] values() {
        return (OriginFileProcessType[]) $VALUES.clone();
    }
}
