package com.oplus.gallery.photoeditor.editingvvm.watermark;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermark/PrivacyDataStatus;", "", "(Ljava/lang/String;I)V", "LOADING", "READY", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PrivacyDataStatus extends Enum<PrivacyDataStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PrivacyDataStatus[] $VALUES;
    public static final PrivacyDataStatus LOADING = new PrivacyDataStatus("LOADING", 0);
    public static final PrivacyDataStatus READY = new PrivacyDataStatus("READY", 1);

    private static final /* synthetic */ PrivacyDataStatus[] $values() {
        return new PrivacyDataStatus[]{LOADING, READY};
    }

    static {
        PrivacyDataStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PrivacyDataStatus(String str, int i) {
    }

    public static EnumEntries<PrivacyDataStatus> getEntries() {
        return $ENTRIES;
    }

    public static PrivacyDataStatus valueOf(String str) {
        return (PrivacyDataStatus) Enum.valueOf(PrivacyDataStatus.class, str);
    }

    public static PrivacyDataStatus[] values() {
        return (PrivacyDataStatus[]) $VALUES.clone();
    }
}
