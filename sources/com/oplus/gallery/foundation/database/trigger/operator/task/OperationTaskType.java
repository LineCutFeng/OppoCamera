package com.oplus.gallery.foundation.database.trigger.operator.task;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IOperationTask.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/foundation/database/trigger/operator/task/OperationTaskType;", "", "(Ljava/lang/String;I)V", "ALBUM_SET_SYNC", "RENAME_SYNC", "libdbaccess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class OperationTaskType extends Enum<OperationTaskType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperationTaskType[] $VALUES;
    public static final OperationTaskType ALBUM_SET_SYNC = new OperationTaskType("ALBUM_SET_SYNC", 0);
    public static final OperationTaskType RENAME_SYNC = new OperationTaskType("RENAME_SYNC", 1);

    private static final /* synthetic */ OperationTaskType[] $values() {
        return new OperationTaskType[]{ALBUM_SET_SYNC, RENAME_SYNC};
    }

    static {
        OperationTaskType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OperationTaskType(String str, int i) {
    }

    public static EnumEntries<OperationTaskType> getEntries() {
        return $ENTRIES;
    }

    public static OperationTaskType valueOf(String str) {
        return (OperationTaskType) Enum.valueOf(OperationTaskType.class, str);
    }

    public static OperationTaskType[] values() {
        return (OperationTaskType[]) $VALUES.clone();
    }
}
