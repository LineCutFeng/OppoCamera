package com.oplus.gallery.photoeditor.editingvvm.transform.autocorrection.proxy;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AutoCorrectionProxyImpl.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transform/autocorrection/proxy/AutoCorrectionErrorType;", "", "(Ljava/lang/String;I)V", "ERROR_NETWORK", "ERROR_CORRECTION_FAIL", "ERROR_SENSITIVE_CONTENT", "ERROR_SERVICE_BUSY", "ERROR_REACH_DAY_LIMIT", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AutoCorrectionErrorType extends Enum<AutoCorrectionErrorType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AutoCorrectionErrorType[] $VALUES;
    public static final AutoCorrectionErrorType ERROR_NETWORK = new AutoCorrectionErrorType("ERROR_NETWORK", 0);
    public static final AutoCorrectionErrorType ERROR_CORRECTION_FAIL = new AutoCorrectionErrorType("ERROR_CORRECTION_FAIL", 1);
    public static final AutoCorrectionErrorType ERROR_SENSITIVE_CONTENT = new AutoCorrectionErrorType("ERROR_SENSITIVE_CONTENT", 2);
    public static final AutoCorrectionErrorType ERROR_SERVICE_BUSY = new AutoCorrectionErrorType("ERROR_SERVICE_BUSY", 3);
    public static final AutoCorrectionErrorType ERROR_REACH_DAY_LIMIT = new AutoCorrectionErrorType("ERROR_REACH_DAY_LIMIT", 4);

    private static final /* synthetic */ AutoCorrectionErrorType[] $values() {
        return new AutoCorrectionErrorType[]{ERROR_NETWORK, ERROR_CORRECTION_FAIL, ERROR_SENSITIVE_CONTENT, ERROR_SERVICE_BUSY, ERROR_REACH_DAY_LIMIT};
    }

    static {
        AutoCorrectionErrorType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AutoCorrectionErrorType(String str, int i) {
    }

    public static EnumEntries<AutoCorrectionErrorType> getEntries() {
        return $ENTRIES;
    }

    public static AutoCorrectionErrorType valueOf(String str) {
        return (AutoCorrectionErrorType) Enum.valueOf(AutoCorrectionErrorType.class, str);
    }

    public static AutoCorrectionErrorType[] values() {
        return (AutoCorrectionErrorType[]) $VALUES.clone();
    }
}
