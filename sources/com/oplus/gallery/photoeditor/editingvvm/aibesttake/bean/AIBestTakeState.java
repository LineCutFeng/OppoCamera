package com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AIBestTakeState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0014\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aibesttake/bean/AIBestTakeState;", "", "(Ljava/lang/String;I)V", "IDLE", "RECOGNIZING", "REPLACING", "COMPLETE", "RECOGNIZING_SUCCESS", "RECOGNIZING_FAIL", "RECOGNIZING_FAIL_FACE_SMALL", "RECOGNIZING_FAIL_FACE_INCOMPLETE", "RECOGNIZING_FAIL_EXCEED_LIMIT", "OPTIMIZING_SUCCESS", "OPTIMIZING_FAIL", "OPTIMIZING_FAIL_SENSITIVE_CONTENT", "OPTIMIZING_FAIL_TIMEOUT", "OPTIMIZING_FAIL_NETWORK_ERROR", "OPTIMIZING_FAIL_NO_NETWORK", "OPTIMIZING_FAIL_BUSY", "OPTIMIZING_FAIL_DAILY_REQUEST_LIMIT", "OPTIMIZING_FAIL_BAN", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AIBestTakeState extends Enum<AIBestTakeState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AIBestTakeState[] $VALUES;
    public static final AIBestTakeState IDLE = new AIBestTakeState("IDLE", 0);
    public static final AIBestTakeState RECOGNIZING = new AIBestTakeState("RECOGNIZING", 1);
    public static final AIBestTakeState REPLACING = new AIBestTakeState("REPLACING", 2);
    public static final AIBestTakeState COMPLETE = new AIBestTakeState("COMPLETE", 3);
    public static final AIBestTakeState RECOGNIZING_SUCCESS = new AIBestTakeState("RECOGNIZING_SUCCESS", 4);
    public static final AIBestTakeState RECOGNIZING_FAIL = new AIBestTakeState("RECOGNIZING_FAIL", 5);
    public static final AIBestTakeState RECOGNIZING_FAIL_FACE_SMALL = new AIBestTakeState("RECOGNIZING_FAIL_FACE_SMALL", 6);
    public static final AIBestTakeState RECOGNIZING_FAIL_FACE_INCOMPLETE = new AIBestTakeState("RECOGNIZING_FAIL_FACE_INCOMPLETE", 7);
    public static final AIBestTakeState RECOGNIZING_FAIL_EXCEED_LIMIT = new AIBestTakeState("RECOGNIZING_FAIL_EXCEED_LIMIT", 8);
    public static final AIBestTakeState OPTIMIZING_SUCCESS = new AIBestTakeState("OPTIMIZING_SUCCESS", 9);
    public static final AIBestTakeState OPTIMIZING_FAIL = new AIBestTakeState("OPTIMIZING_FAIL", 10);
    public static final AIBestTakeState OPTIMIZING_FAIL_SENSITIVE_CONTENT = new AIBestTakeState("OPTIMIZING_FAIL_SENSITIVE_CONTENT", 11);
    public static final AIBestTakeState OPTIMIZING_FAIL_TIMEOUT = new AIBestTakeState("OPTIMIZING_FAIL_TIMEOUT", 12);
    public static final AIBestTakeState OPTIMIZING_FAIL_NETWORK_ERROR = new AIBestTakeState("OPTIMIZING_FAIL_NETWORK_ERROR", 13);
    public static final AIBestTakeState OPTIMIZING_FAIL_NO_NETWORK = new AIBestTakeState("OPTIMIZING_FAIL_NO_NETWORK", 14);
    public static final AIBestTakeState OPTIMIZING_FAIL_BUSY = new AIBestTakeState("OPTIMIZING_FAIL_BUSY", 15);
    public static final AIBestTakeState OPTIMIZING_FAIL_DAILY_REQUEST_LIMIT = new AIBestTakeState("OPTIMIZING_FAIL_DAILY_REQUEST_LIMIT", 16);
    public static final AIBestTakeState OPTIMIZING_FAIL_BAN = new AIBestTakeState("OPTIMIZING_FAIL_BAN", 17);

    private static final /* synthetic */ AIBestTakeState[] $values() {
        return new AIBestTakeState[]{IDLE, RECOGNIZING, REPLACING, COMPLETE, RECOGNIZING_SUCCESS, RECOGNIZING_FAIL, RECOGNIZING_FAIL_FACE_SMALL, RECOGNIZING_FAIL_FACE_INCOMPLETE, RECOGNIZING_FAIL_EXCEED_LIMIT, OPTIMIZING_SUCCESS, OPTIMIZING_FAIL, OPTIMIZING_FAIL_SENSITIVE_CONTENT, OPTIMIZING_FAIL_TIMEOUT, OPTIMIZING_FAIL_NETWORK_ERROR, OPTIMIZING_FAIL_NO_NETWORK, OPTIMIZING_FAIL_BUSY, OPTIMIZING_FAIL_DAILY_REQUEST_LIMIT, OPTIMIZING_FAIL_BAN};
    }

    static {
        AIBestTakeState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AIBestTakeState(String str, int i) {
    }

    public static EnumEntries<AIBestTakeState> getEntries() {
        return $ENTRIES;
    }

    public static AIBestTakeState valueOf(String str) {
        return (AIBestTakeState) Enum.valueOf(AIBestTakeState.class, str);
    }

    public static AIBestTakeState[] values() {
        return (AIBestTakeState[]) $VALUES.clone();
    }
}
