package com.oplus.gallery.photoeditor.editingvvm.blur;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: BlurUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/blur/BlurBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "SET_DEFAULT", "SELECTED_INDEX", "CIRCLE_PROGRESS", "LINEAR_PROGRESS", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class BlurBeanId extends Enum<BlurBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BlurBeanId[] $VALUES;
    public static final BlurBeanId NONE = new BlurBeanId("NONE", 0);
    public static final BlurBeanId SET_DEFAULT = new BlurBeanId("SET_DEFAULT", 1);
    public static final BlurBeanId SELECTED_INDEX = new BlurBeanId("SELECTED_INDEX", 2);
    public static final BlurBeanId CIRCLE_PROGRESS = new BlurBeanId("CIRCLE_PROGRESS", 3);
    public static final BlurBeanId LINEAR_PROGRESS = new BlurBeanId("LINEAR_PROGRESS", 4);

    private static final /* synthetic */ BlurBeanId[] $values() {
        return new BlurBeanId[]{NONE, SET_DEFAULT, SELECTED_INDEX, CIRCLE_PROGRESS, LINEAR_PROGRESS};
    }

    static {
        BlurBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private BlurBeanId(String str, int i) {
    }

    public static EnumEntries<BlurBeanId> getEntries() {
        return $ENTRIES;
    }

    public static BlurBeanId valueOf(String str) {
        return (BlurBeanId) Enum.valueOf(BlurBeanId.class, str);
    }

    public static BlurBeanId[] values() {
        return (BlurBeanId[]) $VALUES.clone();
    }
}
