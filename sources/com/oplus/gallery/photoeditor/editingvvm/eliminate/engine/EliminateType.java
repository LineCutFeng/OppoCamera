package com.oplus.gallery.photoeditor.editingvvm.eliminate.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EliminateType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/engine/EliminateType;", "", "(Ljava/lang/String;I)V", "AI", "MANUAL", "PASSERBY", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EliminateType extends Enum<EliminateType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EliminateType[] $VALUES;
    public static final EliminateType AI = new EliminateType("AI", 0);
    public static final EliminateType MANUAL = new EliminateType("MANUAL", 1);
    public static final EliminateType PASSERBY = new EliminateType("PASSERBY", 2);

    private static final /* synthetic */ EliminateType[] $values() {
        return new EliminateType[]{AI, MANUAL, PASSERBY};
    }

    static {
        EliminateType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EliminateType(String str, int i) {
    }

    public static EnumEntries<EliminateType> getEntries() {
        return $ENTRIES;
    }

    public static EliminateType valueOf(String str) {
        return (EliminateType) Enum.valueOf(EliminateType.class, str);
    }

    public static EliminateType[] values() {
        return (EliminateType[]) $VALUES.clone();
    }
}
