package com.oplus.gallery.foundation.database.trigger.operator.entry;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperationEntry.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/database/trigger/operator/entry/UseType;", "", "(Ljava/lang/String;I)V", "UNKNOWN", "INSERT", "DELETE", "UPDATE", "libdbaccess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class UseType extends Enum<UseType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UseType[] $VALUES;
    public static final UseType UNKNOWN = new UseType("UNKNOWN", 0);
    public static final UseType INSERT = new UseType("INSERT", 1);
    public static final UseType DELETE = new UseType("DELETE", 2);
    public static final UseType UPDATE = new UseType("UPDATE", 3);

    private static final /* synthetic */ UseType[] $values() {
        return new UseType[]{UNKNOWN, INSERT, DELETE, UPDATE};
    }

    static {
        UseType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private UseType(String str, int i) {
    }

    public static EnumEntries<UseType> getEntries() {
        return $ENTRIES;
    }

    public static UseType valueOf(String str) {
        return (UseType) Enum.valueOf(UseType.class, str);
    }

    public static UseType[] values() {
        return (UseType[]) $VALUES.clone();
    }
}
