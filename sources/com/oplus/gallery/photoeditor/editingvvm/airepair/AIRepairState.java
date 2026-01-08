package com.oplus.gallery.photoeditor.editingvvm.airepair;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AIRepairStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairState;", "", "(Ljava/lang/String;I)V", "INITIAL", "START", LanUtils.US.CANCEL, "RESULT_OK", "EFFECT_END", "REACH_DAY_LIMIT", "ERROR_TIMEOUT", "ERROR_NETWORK", "ERROR_SERVICE_BUSY", "ERROR_CONTENT_NOT_SUPPORT", "ERROR_REPAIR_BAN", "ERROR_UNKNOWN", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AIRepairState extends Enum<AIRepairState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AIRepairState[] $VALUES;
    public static final AIRepairState INITIAL = new AIRepairState("INITIAL", 0);
    public static final AIRepairState START = new AIRepairState("START", 1);
    public static final AIRepairState CANCEL = new AIRepairState(LanUtils.US.CANCEL, 2);
    public static final AIRepairState RESULT_OK = new AIRepairState("RESULT_OK", 3);
    public static final AIRepairState EFFECT_END = new AIRepairState("EFFECT_END", 4);
    public static final AIRepairState REACH_DAY_LIMIT = new AIRepairState("REACH_DAY_LIMIT", 5);
    public static final AIRepairState ERROR_TIMEOUT = new AIRepairState("ERROR_TIMEOUT", 6);
    public static final AIRepairState ERROR_NETWORK = new AIRepairState("ERROR_NETWORK", 7);
    public static final AIRepairState ERROR_SERVICE_BUSY = new AIRepairState("ERROR_SERVICE_BUSY", 8);
    public static final AIRepairState ERROR_CONTENT_NOT_SUPPORT = new AIRepairState("ERROR_CONTENT_NOT_SUPPORT", 9);
    public static final AIRepairState ERROR_REPAIR_BAN = new AIRepairState("ERROR_REPAIR_BAN", 10);
    public static final AIRepairState ERROR_UNKNOWN = new AIRepairState("ERROR_UNKNOWN", 11);

    private static final /* synthetic */ AIRepairState[] $values() {
        return new AIRepairState[]{INITIAL, START, CANCEL, RESULT_OK, EFFECT_END, REACH_DAY_LIMIT, ERROR_TIMEOUT, ERROR_NETWORK, ERROR_SERVICE_BUSY, ERROR_CONTENT_NOT_SUPPORT, ERROR_REPAIR_BAN, ERROR_UNKNOWN};
    }

    static {
        AIRepairState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AIRepairState(String str, int i) {
    }

    public static EnumEntries<AIRepairState> getEntries() {
        return $ENTRIES;
    }

    public static AIRepairState valueOf(String str) {
        return (AIRepairState) Enum.valueOf(AIRepairState.class, str);
    }

    public static AIRepairState[] values() {
        return (AIRepairState[]) $VALUES.clone();
    }
}
