package com.oplus.gallery.photoeditor.editingvvm.airepair;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AIRepairStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairType;", "", "(Ljava/lang/String;I)V", "DEREFLECTION", "DEBLURING", "DEGLARE", "DEFOG", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AIRepairType extends Enum<AIRepairType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AIRepairType[] $VALUES;
    public static final AIRepairType DEREFLECTION = new AIRepairType("DEREFLECTION", 0);
    public static final AIRepairType DEBLURING = new AIRepairType("DEBLURING", 1);
    public static final AIRepairType DEGLARE = new AIRepairType("DEGLARE", 2);
    public static final AIRepairType DEFOG = new AIRepairType("DEFOG", 3);

    private static final /* synthetic */ AIRepairType[] $values() {
        return new AIRepairType[]{DEREFLECTION, DEBLURING, DEGLARE, DEFOG};
    }

    static {
        AIRepairType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AIRepairType(String str, int i) {
    }

    public static EnumEntries<AIRepairType> getEntries() {
        return $ENTRIES;
    }

    public static AIRepairType valueOf(String str) {
        return (AIRepairType) Enum.valueOf(AIRepairType.class, str);
    }

    public static AIRepairType[] values() {
        return (AIRepairType[]) $VALUES.clone();
    }
}
