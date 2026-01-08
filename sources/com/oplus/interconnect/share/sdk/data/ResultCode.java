package com.oplus.interconnect.share.sdk.data;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ResultCode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/ResultCode;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "ERROR_SHARE_UNKNOWN", "SUCCESS", "FAILURE", "PARAMETER_ERROR", "PERMISSION_ERROR", "UNAVAILABLE_ERROR", "IPC_ERROR", "CONNECT_ERROR", "INTERNAL_ERROR", "EXPIRED_ERROR", "USER_OPERATION_ERROR", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ResultCode extends Enum<ResultCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ResultCode[] $VALUES;
    private final int value;
    public static final ResultCode ERROR_SHARE_UNKNOWN = new ResultCode("ERROR_SHARE_UNKNOWN", 0, -1);
    public static final ResultCode SUCCESS = new ResultCode("SUCCESS", 1, 0);
    public static final ResultCode FAILURE = new ResultCode("FAILURE", 2, 99);
    public static final ResultCode PARAMETER_ERROR = new ResultCode("PARAMETER_ERROR", 3, 101);
    public static final ResultCode PERMISSION_ERROR = new ResultCode("PERMISSION_ERROR", 4, 102);
    public static final ResultCode UNAVAILABLE_ERROR = new ResultCode("UNAVAILABLE_ERROR", 5, 103);
    public static final ResultCode IPC_ERROR = new ResultCode("IPC_ERROR", 6, 104);
    public static final ResultCode CONNECT_ERROR = new ResultCode("CONNECT_ERROR", 7, 201);
    public static final ResultCode INTERNAL_ERROR = new ResultCode("INTERNAL_ERROR", 8, 202);
    public static final ResultCode EXPIRED_ERROR = new ResultCode("EXPIRED_ERROR", 9, EventType.SCENE_MODE_AUDIO_IN);
    public static final ResultCode USER_OPERATION_ERROR = new ResultCode("USER_OPERATION_ERROR", 10, EventType.SCENE_MODE_CAMERA);

    private static final /* synthetic */ ResultCode[] $values() {
        return new ResultCode[]{ERROR_SHARE_UNKNOWN, SUCCESS, FAILURE, PARAMETER_ERROR, PERMISSION_ERROR, UNAVAILABLE_ERROR, IPC_ERROR, CONNECT_ERROR, INTERNAL_ERROR, EXPIRED_ERROR, USER_OPERATION_ERROR};
    }

    static {
        ResultCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ResultCode(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<ResultCode> getEntries() {
        return $ENTRIES;
    }

    public static ResultCode valueOf(String str) {
        return (ResultCode) Enum.valueOf(ResultCode.class, str);
    }

    public static ResultCode[] values() {
        return (ResultCode[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
