package com.oplus.gallery.foundation.database.trigger.operator;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ITableOperationProcessor.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/database/trigger/operator/OperationType;", "", "(Ljava/lang/String;I)V", "INSERT_LOCAL", "DELETE_LOCAL", "UPDATE_LOCAL", "libdbaccess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class OperationType extends Enum<OperationType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperationType[] $VALUES;
    public static final OperationType INSERT_LOCAL = new OperationType("INSERT_LOCAL", 0);
    public static final OperationType DELETE_LOCAL = new OperationType("DELETE_LOCAL", 1);
    public static final OperationType UPDATE_LOCAL = new OperationType("UPDATE_LOCAL", 2);

    private static final /* synthetic */ OperationType[] $values() {
        return new OperationType[]{INSERT_LOCAL, DELETE_LOCAL, UPDATE_LOCAL};
    }

    static {
        OperationType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OperationType(String str, int i) {
    }

    public static EnumEntries<OperationType> getEntries() {
        return $ENTRIES;
    }

    public static OperationType valueOf(String str) {
        return (OperationType) Enum.valueOf(OperationType.class, str);
    }

    public static OperationType[] values() {
        return (OperationType[]) $VALUES.clone();
    }
}
