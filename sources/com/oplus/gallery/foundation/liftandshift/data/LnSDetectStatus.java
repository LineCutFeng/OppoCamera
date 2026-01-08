package com.oplus.gallery.foundation.liftandshift.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LnSDetectStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/foundation/liftandshift/data/LnSDetectStatus;", "", "(Ljava/lang/String;I)V", "isSucceed", "", "DETECT_RESET", "DETECT_FAILED", "DETECTING", "DETECT_SUCCESS", "libliftandshift_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class LnSDetectStatus extends Enum<LnSDetectStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LnSDetectStatus[] $VALUES;
    public static final LnSDetectStatus DETECT_RESET = new LnSDetectStatus("DETECT_RESET", 0);
    public static final LnSDetectStatus DETECT_FAILED = new LnSDetectStatus("DETECT_FAILED", 1);
    public static final LnSDetectStatus DETECTING = new LnSDetectStatus("DETECTING", 2);
    public static final LnSDetectStatus DETECT_SUCCESS = new LnSDetectStatus("DETECT_SUCCESS", 3);

    private static final /* synthetic */ LnSDetectStatus[] $values() {
        return new LnSDetectStatus[]{DETECT_RESET, DETECT_FAILED, DETECTING, DETECT_SUCCESS};
    }

    static {
        LnSDetectStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LnSDetectStatus(String str, int i) {
    }

    public static EnumEntries<LnSDetectStatus> getEntries() {
        return $ENTRIES;
    }

    public static LnSDetectStatus valueOf(String str) {
        return (LnSDetectStatus) Enum.valueOf(LnSDetectStatus.class, str);
    }

    public static LnSDetectStatus[] values() {
        return (LnSDetectStatus[]) $VALUES.clone();
    }

    public final boolean isSucceed() {
        if (this == DETECT_SUCCESS) {
            return true;
        }
        return false;
    }
}
