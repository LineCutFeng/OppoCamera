package com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AiCompositionResult.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/bean/AiCompositionErrorType;", "", "(Ljava/lang/String;I)V", "ERROR_NETWORK", "ERROR_COMPOSITION_FAIL", "ERROR_SENSITIVE_CONTENT", "ERROR_SERVICE_BUSY", "ERROR_REACH_DAY_LIMIT", "COMPOSITION_OFFLINE", "CONTENT_REFUSE_PUNISH", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AiCompositionErrorType extends Enum<AiCompositionErrorType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AiCompositionErrorType[] $VALUES;
    public static final AiCompositionErrorType ERROR_NETWORK = new AiCompositionErrorType("ERROR_NETWORK", 0);
    public static final AiCompositionErrorType ERROR_COMPOSITION_FAIL = new AiCompositionErrorType("ERROR_COMPOSITION_FAIL", 1);
    public static final AiCompositionErrorType ERROR_SENSITIVE_CONTENT = new AiCompositionErrorType("ERROR_SENSITIVE_CONTENT", 2);
    public static final AiCompositionErrorType ERROR_SERVICE_BUSY = new AiCompositionErrorType("ERROR_SERVICE_BUSY", 3);
    public static final AiCompositionErrorType ERROR_REACH_DAY_LIMIT = new AiCompositionErrorType("ERROR_REACH_DAY_LIMIT", 4);
    public static final AiCompositionErrorType COMPOSITION_OFFLINE = new AiCompositionErrorType("COMPOSITION_OFFLINE", 5);
    public static final AiCompositionErrorType CONTENT_REFUSE_PUNISH = new AiCompositionErrorType("CONTENT_REFUSE_PUNISH", 6);

    private static final /* synthetic */ AiCompositionErrorType[] $values() {
        return new AiCompositionErrorType[]{ERROR_NETWORK, ERROR_COMPOSITION_FAIL, ERROR_SENSITIVE_CONTENT, ERROR_SERVICE_BUSY, ERROR_REACH_DAY_LIMIT, COMPOSITION_OFFLINE, CONTENT_REFUSE_PUNISH};
    }

    static {
        AiCompositionErrorType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AiCompositionErrorType(String str, int i) {
    }

    public static EnumEntries<AiCompositionErrorType> getEntries() {
        return $ENTRIES;
    }

    public static AiCompositionErrorType valueOf(String str) {
        return (AiCompositionErrorType) Enum.valueOf(AiCompositionErrorType.class, str);
    }

    public static AiCompositionErrorType[] values() {
        return (AiCompositionErrorType[]) $VALUES.clone();
    }
}
