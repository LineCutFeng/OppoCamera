package com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CapsuleStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/capsuleview/CapsuleStatus;", "", "(Ljava/lang/String;I)V", "STATUS_GONE", "STATUS_INIT_BTN", "STATUS_ENHANCING", "STATUS_ENHANCING_WITH_CANCEL_BTN", "STATUS_GENERATING", "STATUS_GENERATING_WITH_CANCEL_BTN", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CapsuleStatus extends Enum<CapsuleStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CapsuleStatus[] $VALUES;
    public static final CapsuleStatus STATUS_GONE = new CapsuleStatus("STATUS_GONE", 0);
    public static final CapsuleStatus STATUS_INIT_BTN = new CapsuleStatus("STATUS_INIT_BTN", 1);
    public static final CapsuleStatus STATUS_ENHANCING = new CapsuleStatus("STATUS_ENHANCING", 2);
    public static final CapsuleStatus STATUS_ENHANCING_WITH_CANCEL_BTN = new CapsuleStatus("STATUS_ENHANCING_WITH_CANCEL_BTN", 3);
    public static final CapsuleStatus STATUS_GENERATING = new CapsuleStatus("STATUS_GENERATING", 4);
    public static final CapsuleStatus STATUS_GENERATING_WITH_CANCEL_BTN = new CapsuleStatus("STATUS_GENERATING_WITH_CANCEL_BTN", 5);

    private static final /* synthetic */ CapsuleStatus[] $values() {
        return new CapsuleStatus[]{STATUS_GONE, STATUS_INIT_BTN, STATUS_ENHANCING, STATUS_ENHANCING_WITH_CANCEL_BTN, STATUS_GENERATING, STATUS_GENERATING_WITH_CANCEL_BTN};
    }

    static {
        CapsuleStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CapsuleStatus(String str, int i) {
    }

    public static EnumEntries<CapsuleStatus> getEntries() {
        return $ENTRIES;
    }

    public static CapsuleStatus valueOf(String str) {
        return (CapsuleStatus) Enum.valueOf(CapsuleStatus.class, str);
    }

    public static CapsuleStatus[] values() {
        return (CapsuleStatus[]) $VALUES.clone();
    }
}
