package com.oplus.gallery.foundation.tracing.constant;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PictureTrackConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"com/oplus/gallery/foundation/tracing/constant/PictureTrackConstant$Value$MenuOperationResult", "", "Lcom/oplus/gallery/foundation/tracing/constant/PictureTrackConstant$Value$MenuOperationResult;", "", AIAskManager.TRACE_EVENT_KEY_RESULT_CODE, "Ljava/lang/String;", "getResultCode", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "FAIL", "SUCCESS", LanUtils.US.CANCEL, "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PictureTrackConstant$Value$MenuOperationResult extends Enum<PictureTrackConstant$Value$MenuOperationResult> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PictureTrackConstant$Value$MenuOperationResult[] $VALUES;
    private final String resultCode;
    public static final PictureTrackConstant$Value$MenuOperationResult FAIL = new PictureTrackConstant$Value$MenuOperationResult("FAIL", 0, "0");
    public static final PictureTrackConstant$Value$MenuOperationResult SUCCESS = new PictureTrackConstant$Value$MenuOperationResult("SUCCESS", 1, "1");
    public static final PictureTrackConstant$Value$MenuOperationResult CANCEL = new PictureTrackConstant$Value$MenuOperationResult(LanUtils.US.CANCEL, 2, "2");

    private static final /* synthetic */ PictureTrackConstant$Value$MenuOperationResult[] $values() {
        return new PictureTrackConstant$Value$MenuOperationResult[]{FAIL, SUCCESS, CANCEL};
    }

    static {
        PictureTrackConstant$Value$MenuOperationResult[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PictureTrackConstant$Value$MenuOperationResult(String str, int i, String str2) {
        this.resultCode = str2;
    }

    public static EnumEntries<PictureTrackConstant$Value$MenuOperationResult> getEntries() {
        return $ENTRIES;
    }

    public static PictureTrackConstant$Value$MenuOperationResult valueOf(String str) {
        return (PictureTrackConstant$Value$MenuOperationResult) Enum.valueOf(PictureTrackConstant$Value$MenuOperationResult.class, str);
    }

    public static PictureTrackConstant$Value$MenuOperationResult[] values() {
        return (PictureTrackConstant$Value$MenuOperationResult[]) $VALUES.clone();
    }

    public final String getResultCode() {
        return this.resultCode;
    }
}
