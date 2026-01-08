package com.oplus.interconnect.share.sdk.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperationCode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/OperationCode;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "OPERATION_ERROR", "OPERATION_SENDER_AGREE", "OPERATION_SENDER_CANCEL", "OPERATION_SENDER_TIME_OUT", "OPERATION_RECEIVER_AGREE", "OPERATION_RECEIVER_REJECT", "OPERATION_RECEIVER_CANCEL", "OPERATION_RECEIVER_TIMEOUT", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class OperationCode extends Enum<OperationCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperationCode[] $VALUES;
    private final int value;
    public static final OperationCode OPERATION_ERROR = new OperationCode("OPERATION_ERROR", 0, -1);
    public static final OperationCode OPERATION_SENDER_AGREE = new OperationCode("OPERATION_SENDER_AGREE", 1, 301);
    public static final OperationCode OPERATION_SENDER_CANCEL = new OperationCode("OPERATION_SENDER_CANCEL", 2, 302);
    public static final OperationCode OPERATION_SENDER_TIME_OUT = new OperationCode("OPERATION_SENDER_TIME_OUT", 3, 303);
    public static final OperationCode OPERATION_RECEIVER_AGREE = new OperationCode("OPERATION_RECEIVER_AGREE", 4, 304);
    public static final OperationCode OPERATION_RECEIVER_REJECT = new OperationCode("OPERATION_RECEIVER_REJECT", 5, 305);
    public static final OperationCode OPERATION_RECEIVER_CANCEL = new OperationCode("OPERATION_RECEIVER_CANCEL", 6, 306);
    public static final OperationCode OPERATION_RECEIVER_TIMEOUT = new OperationCode("OPERATION_RECEIVER_TIMEOUT", 7, 307);

    private static final /* synthetic */ OperationCode[] $values() {
        return new OperationCode[]{OPERATION_ERROR, OPERATION_SENDER_AGREE, OPERATION_SENDER_CANCEL, OPERATION_SENDER_TIME_OUT, OPERATION_RECEIVER_AGREE, OPERATION_RECEIVER_REJECT, OPERATION_RECEIVER_CANCEL, OPERATION_RECEIVER_TIMEOUT};
    }

    static {
        OperationCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OperationCode(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<OperationCode> getEntries() {
        return $ENTRIES;
    }

    public static OperationCode valueOf(String str) {
        return (OperationCode) Enum.valueOf(OperationCode.class, str);
    }

    public static OperationCode[] values() {
        return (OperationCode[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
