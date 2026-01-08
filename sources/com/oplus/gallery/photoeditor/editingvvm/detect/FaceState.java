package com.oplus.gallery.photoeditor.editingvvm.detect;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DetectingVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/detect/FaceState;", "", "(Ljava/lang/String;I)V", "UNKNOWN", "FACE", "NO_FACE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FaceState extends Enum<FaceState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FaceState[] $VALUES;
    public static final FaceState UNKNOWN = new FaceState("UNKNOWN", 0);
    public static final FaceState FACE = new FaceState("FACE", 1);
    public static final FaceState NO_FACE = new FaceState("NO_FACE", 2);

    private static final /* synthetic */ FaceState[] $values() {
        return new FaceState[]{UNKNOWN, FACE, NO_FACE};
    }

    static {
        FaceState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FaceState(String str, int i) {
    }

    public static EnumEntries<FaceState> getEntries() {
        return $ENTRIES;
    }

    public static FaceState valueOf(String str) {
        return (FaceState) Enum.valueOf(FaceState.class, str);
    }

    public static FaceState[] values() {
        return (FaceState[]) $VALUES.clone();
    }
}
