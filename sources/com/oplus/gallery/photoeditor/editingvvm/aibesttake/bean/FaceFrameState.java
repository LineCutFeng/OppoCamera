package com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AIBestTakeState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aibesttake/bean/FaceFrameState;", "", "(Ljava/lang/String;I)V", "ANIMATING", "HIGHLIGHT", "NORMAL", "INVISIBLE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FaceFrameState extends Enum<FaceFrameState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FaceFrameState[] $VALUES;
    public static final FaceFrameState ANIMATING = new FaceFrameState("ANIMATING", 0);
    public static final FaceFrameState HIGHLIGHT = new FaceFrameState("HIGHLIGHT", 1);
    public static final FaceFrameState NORMAL = new FaceFrameState("NORMAL", 2);
    public static final FaceFrameState INVISIBLE = new FaceFrameState("INVISIBLE", 3);

    private static final /* synthetic */ FaceFrameState[] $values() {
        return new FaceFrameState[]{ANIMATING, HIGHLIGHT, NORMAL, INVISIBLE};
    }

    static {
        FaceFrameState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FaceFrameState(String str, int i) {
    }

    public static EnumEntries<FaceFrameState> getEntries() {
        return $ENTRIES;
    }

    public static FaceFrameState valueOf(String str) {
        return (FaceFrameState) Enum.valueOf(FaceFrameState.class, str);
    }

    public static FaceFrameState[] values() {
        return (FaceFrameState[]) $VALUES.clone();
    }
}
