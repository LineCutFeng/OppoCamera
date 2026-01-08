package com.oplus.gallery.photoeditor.editingvvm.detect;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DetectingVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/detect/DetectAlgo;", "", "(Ljava/lang/String;I)V", "DETECT_SCANNING", "DETECT_BEAUTY", "DETECT_PERSON", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DetectAlgo extends Enum<DetectAlgo> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DetectAlgo[] $VALUES;
    public static final DetectAlgo DETECT_SCANNING = new DetectAlgo("DETECT_SCANNING", 0);
    public static final DetectAlgo DETECT_BEAUTY = new DetectAlgo("DETECT_BEAUTY", 1);
    public static final DetectAlgo DETECT_PERSON = new DetectAlgo("DETECT_PERSON", 2);

    private static final /* synthetic */ DetectAlgo[] $values() {
        return new DetectAlgo[]{DETECT_SCANNING, DETECT_BEAUTY, DETECT_PERSON};
    }

    static {
        DetectAlgo[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DetectAlgo(String str, int i) {
    }

    public static EnumEntries<DetectAlgo> getEntries() {
        return $ENTRIES;
    }

    public static DetectAlgo valueOf(String str) {
        return (DetectAlgo) Enum.valueOf(DetectAlgo.class, str);
    }

    public static DetectAlgo[] values() {
        return (DetectAlgo[]) $VALUES.clone();
    }
}
