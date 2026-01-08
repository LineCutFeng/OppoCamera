package com.oplus.gallery.pictureeditorpage.app.watermark;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkOperationRecord.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/watermark/OperationType;", "", "(Ljava/lang/String;I)V", "WATERMARK_OPERATION_NONE", "WATERMARK_OPERATION_ADD", "WATERMARK_OPERATION_REMOVE", "WATERMARK_OPERATION_CHANGE", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OperationType extends Enum<OperationType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperationType[] $VALUES;
    public static final OperationType WATERMARK_OPERATION_NONE = new OperationType("WATERMARK_OPERATION_NONE", 0);
    public static final OperationType WATERMARK_OPERATION_ADD = new OperationType("WATERMARK_OPERATION_ADD", 1);
    public static final OperationType WATERMARK_OPERATION_REMOVE = new OperationType("WATERMARK_OPERATION_REMOVE", 2);
    public static final OperationType WATERMARK_OPERATION_CHANGE = new OperationType("WATERMARK_OPERATION_CHANGE", 3);

    private static final /* synthetic */ OperationType[] $values() {
        return new OperationType[]{WATERMARK_OPERATION_NONE, WATERMARK_OPERATION_ADD, WATERMARK_OPERATION_REMOVE, WATERMARK_OPERATION_CHANGE};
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
