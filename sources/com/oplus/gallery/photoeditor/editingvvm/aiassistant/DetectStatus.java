package com.oplus.gallery.photoeditor.editingvvm.aiassistant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AiAssisStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aiassistant/DetectStatus;", "", "(Ljava/lang/String;I)V", "DETECT_COMPLETE", "DETECTING", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DetectStatus extends Enum<DetectStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DetectStatus[] $VALUES;
    public static final DetectStatus DETECT_COMPLETE = new DetectStatus("DETECT_COMPLETE", 0);
    public static final DetectStatus DETECTING = new DetectStatus("DETECTING", 1);

    private static final /* synthetic */ DetectStatus[] $values() {
        return new DetectStatus[]{DETECT_COMPLETE, DETECTING};
    }

    static {
        DetectStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DetectStatus(String str, int i) {
    }

    public static EnumEntries<DetectStatus> getEntries() {
        return $ENTRIES;
    }

    public static DetectStatus valueOf(String str) {
        return (DetectStatus) Enum.valueOf(DetectStatus.class, str);
    }

    public static DetectStatus[] values() {
        return (DetectStatus[]) $VALUES.clone();
    }
}
