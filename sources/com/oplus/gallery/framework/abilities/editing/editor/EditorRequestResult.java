package com.oplus.gallery.framework.abilities.editing.editor;

import com.oplus.dmp.sdk.aiask.AIAskManager;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AvEditorConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/framework/abilities/editing/editor/EditorRequestResult;", "", AIAskManager.TRACE_EVENT_KEY_RESULT_CODE, "", "resultMsg", "", "isSuccess", "", "(Ljava/lang/String;IILjava/lang/String;Z)V", "()Z", "getResultCode", "()I", "getResultMsg", "()Ljava/lang/String;", "RESULT_REQUEST_PREPARED", "RESULT_SUCCESS", "RESULT_FAILURE", "RESULT_FAILURE_BY_NOT_SUPPORT_ASSET", "RESULT_FAILURE_BY_USER_CANCEL", "RESULT_FAILURE_BY_REQUEST_PARAM_INVALID", "RESULT_FAILURE_BY_LOAD_ALGO_SOURCE_ERROR", "RESULT_FAILURE_BY_DRIVE_ALGO_SOURCE_ERROR", "RESULT_FAILURE_BY_DRIVE_PREPARE_OUTPUT_FRAME_ERROR", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class EditorRequestResult extends Enum<EditorRequestResult> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EditorRequestResult[] $VALUES;
    private final boolean isSuccess;
    private final int resultCode;
    private final String resultMsg;
    public static final EditorRequestResult RESULT_REQUEST_PREPARED = new EditorRequestResult("RESULT_REQUEST_PREPARED", 0, 1, "edit request had prepared", true);
    public static final EditorRequestResult RESULT_SUCCESS = new EditorRequestResult("RESULT_SUCCESS", 1, 0, "edit success", true);
    public static final EditorRequestResult RESULT_FAILURE = new EditorRequestResult("RESULT_FAILURE", 2, -1, "edit failure", false);
    public static final EditorRequestResult RESULT_FAILURE_BY_NOT_SUPPORT_ASSET = new EditorRequestResult("RESULT_FAILURE_BY_NOT_SUPPORT_ASSET", 3, -2, "edit failure by not support asset", false);
    public static final EditorRequestResult RESULT_FAILURE_BY_USER_CANCEL = new EditorRequestResult("RESULT_FAILURE_BY_USER_CANCEL", 4, -3, "edit failure by not support asset", false);
    public static final EditorRequestResult RESULT_FAILURE_BY_REQUEST_PARAM_INVALID = new EditorRequestResult("RESULT_FAILURE_BY_REQUEST_PARAM_INVALID", 5, -4, "edit failure by request param invalid", false);
    public static final EditorRequestResult RESULT_FAILURE_BY_LOAD_ALGO_SOURCE_ERROR = new EditorRequestResult("RESULT_FAILURE_BY_LOAD_ALGO_SOURCE_ERROR", 6, -5, "edit failure by load algo source error", false);
    public static final EditorRequestResult RESULT_FAILURE_BY_DRIVE_ALGO_SOURCE_ERROR = new EditorRequestResult("RESULT_FAILURE_BY_DRIVE_ALGO_SOURCE_ERROR", 7, -6, "edit failure by drive algo source error", false);
    public static final EditorRequestResult RESULT_FAILURE_BY_DRIVE_PREPARE_OUTPUT_FRAME_ERROR = new EditorRequestResult("RESULT_FAILURE_BY_DRIVE_PREPARE_OUTPUT_FRAME_ERROR", 8, -7, "driver prepare output frame error", false);

    private static final /* synthetic */ EditorRequestResult[] $values() {
        return new EditorRequestResult[]{RESULT_REQUEST_PREPARED, RESULT_SUCCESS, RESULT_FAILURE, RESULT_FAILURE_BY_NOT_SUPPORT_ASSET, RESULT_FAILURE_BY_USER_CANCEL, RESULT_FAILURE_BY_REQUEST_PARAM_INVALID, RESULT_FAILURE_BY_LOAD_ALGO_SOURCE_ERROR, RESULT_FAILURE_BY_DRIVE_ALGO_SOURCE_ERROR, RESULT_FAILURE_BY_DRIVE_PREPARE_OUTPUT_FRAME_ERROR};
    }

    static {
        EditorRequestResult[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EditorRequestResult(String str, int i, int i2, String str2, boolean z) {
        this.resultCode = i2;
        this.resultMsg = str2;
        this.isSuccess = z;
    }

    public static EnumEntries<EditorRequestResult> getEntries() {
        return $ENTRIES;
    }

    public static EditorRequestResult valueOf(String str) {
        return (EditorRequestResult) Enum.valueOf(EditorRequestResult.class, str);
    }

    public static EditorRequestResult[] values() {
        return (EditorRequestResult[]) $VALUES.clone();
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public final String getResultMsg() {
        return this.resultMsg;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }
}
