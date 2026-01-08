package com.oplus.gallery.photoeditor.editingvvm.transform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransformProcessType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transform/TransformProcessType;", "", "(Ljava/lang/String;I)V", "ADD", "REMOVE", "NONE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TransformProcessType extends Enum<TransformProcessType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransformProcessType[] $VALUES;
    public static final TransformProcessType ADD = new TransformProcessType("ADD", 0);
    public static final TransformProcessType REMOVE = new TransformProcessType("REMOVE", 1);
    public static final TransformProcessType NONE = new TransformProcessType("NONE", 2);

    private static final /* synthetic */ TransformProcessType[] $values() {
        return new TransformProcessType[]{ADD, REMOVE, NONE};
    }

    static {
        TransformProcessType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TransformProcessType(String str, int i) {
    }

    public static EnumEntries<TransformProcessType> getEntries() {
        return $ENTRIES;
    }

    public static TransformProcessType valueOf(String str) {
        return (TransformProcessType) Enum.valueOf(TransformProcessType.class, str);
    }

    public static TransformProcessType[] values() {
        return (TransformProcessType[]) $VALUES.clone();
    }
}
