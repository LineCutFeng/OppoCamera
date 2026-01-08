package com.oplus.gallery.photoeditor.editingvvm.beauty;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: BeautyFeatureType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/beauty/BeautyFeatureType;", "", "(Ljava/lang/String;I)V", "LOCAL", "IPU", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class BeautyFeatureType extends Enum<BeautyFeatureType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BeautyFeatureType[] $VALUES;
    public static final BeautyFeatureType LOCAL = new BeautyFeatureType("LOCAL", 0);
    public static final BeautyFeatureType IPU = new BeautyFeatureType("IPU", 1);

    private static final /* synthetic */ BeautyFeatureType[] $values() {
        return new BeautyFeatureType[]{LOCAL, IPU};
    }

    static {
        BeautyFeatureType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private BeautyFeatureType(String str, int i) {
    }

    public static EnumEntries<BeautyFeatureType> getEntries() {
        return $ENTRIES;
    }

    public static BeautyFeatureType valueOf(String str) {
        return (BeautyFeatureType) Enum.valueOf(BeautyFeatureType.class, str);
    }

    public static BeautyFeatureType[] values() {
        return (BeautyFeatureType[]) $VALUES.clone();
    }
}
