package com.oplus.gallery.photoeditor.editingvvm.transform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransformUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transform/TransformBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "RECOVER_UI", "RECOVER_CLICKED", "ROTATE_ORIENTATION", "MIRROR_ORIENTATION", "RATIO_ENTRY", "UPDATE_CLIP_RECT", "OPEN_AUTO_CORRECTION", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TransformBeanId extends Enum<TransformBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransformBeanId[] $VALUES;
    public static final TransformBeanId NONE = new TransformBeanId("NONE", 0);
    public static final TransformBeanId RECOVER_UI = new TransformBeanId("RECOVER_UI", 1);
    public static final TransformBeanId RECOVER_CLICKED = new TransformBeanId("RECOVER_CLICKED", 2);
    public static final TransformBeanId ROTATE_ORIENTATION = new TransformBeanId("ROTATE_ORIENTATION", 3);
    public static final TransformBeanId MIRROR_ORIENTATION = new TransformBeanId("MIRROR_ORIENTATION", 4);
    public static final TransformBeanId RATIO_ENTRY = new TransformBeanId("RATIO_ENTRY", 5);
    public static final TransformBeanId UPDATE_CLIP_RECT = new TransformBeanId("UPDATE_CLIP_RECT", 6);
    public static final TransformBeanId OPEN_AUTO_CORRECTION = new TransformBeanId("OPEN_AUTO_CORRECTION", 7);

    private static final /* synthetic */ TransformBeanId[] $values() {
        return new TransformBeanId[]{NONE, RECOVER_UI, RECOVER_CLICKED, ROTATE_ORIENTATION, MIRROR_ORIENTATION, RATIO_ENTRY, UPDATE_CLIP_RECT, OPEN_AUTO_CORRECTION};
    }

    static {
        TransformBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TransformBeanId(String str, int i) {
    }

    public static EnumEntries<TransformBeanId> getEntries() {
        return $ENTRIES;
    }

    public static TransformBeanId valueOf(String str) {
        return (TransformBeanId) Enum.valueOf(TransformBeanId.class, str);
    }

    public static TransformBeanId[] values() {
        return (TransformBeanId[]) $VALUES.clone();
    }
}
