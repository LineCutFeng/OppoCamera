package com.oplus.gallery.photoeditor.editingvvm.preview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PreviewGesture.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/preview/PreviewGesture;", "", "(Ljava/lang/String;I)V", "ScaleRotateStart", "ScaleRotateEnd", "ScaleRotate", "OnScroll", "OnUpOrCancel", "OnCancel", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PreviewGesture extends Enum<PreviewGesture> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PreviewGesture[] $VALUES;
    public static final PreviewGesture ScaleRotateStart = new PreviewGesture("ScaleRotateStart", 0);
    public static final PreviewGesture ScaleRotateEnd = new PreviewGesture("ScaleRotateEnd", 1);
    public static final PreviewGesture ScaleRotate = new PreviewGesture("ScaleRotate", 2);
    public static final PreviewGesture OnScroll = new PreviewGesture("OnScroll", 3);
    public static final PreviewGesture OnUpOrCancel = new PreviewGesture("OnUpOrCancel", 4);
    public static final PreviewGesture OnCancel = new PreviewGesture("OnCancel", 5);

    private static final /* synthetic */ PreviewGesture[] $values() {
        return new PreviewGesture[]{ScaleRotateStart, ScaleRotateEnd, ScaleRotate, OnScroll, OnUpOrCancel, OnCancel};
    }

    static {
        PreviewGesture[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PreviewGesture(String str, int i) {
    }

    public static EnumEntries<PreviewGesture> getEntries() {
        return $ENTRIES;
    }

    public static PreviewGesture valueOf(String str) {
        return (PreviewGesture) Enum.valueOf(PreviewGesture.class, str);
    }

    public static PreviewGesture[] values() {
        return (PreviewGesture[]) $VALUES.clone();
    }
}
