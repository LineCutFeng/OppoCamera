package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkPersonalizedEditTextItem.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/bean/ItemType;", "", "(Ljava/lang/String;I)V", "NONE", "NORMAL", "SIMPLE", "LOADING", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ItemType extends Enum<ItemType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ItemType[] $VALUES;
    public static final ItemType NONE = new ItemType("NONE", 0);
    public static final ItemType NORMAL = new ItemType("NORMAL", 1);
    public static final ItemType SIMPLE = new ItemType("SIMPLE", 2);
    public static final ItemType LOADING = new ItemType("LOADING", 3);

    private static final /* synthetic */ ItemType[] $values() {
        return new ItemType[]{NONE, NORMAL, SIMPLE, LOADING};
    }

    static {
        ItemType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ItemType(String str, int i) {
    }

    public static EnumEntries<ItemType> getEntries() {
        return $ENTRIES;
    }

    public static ItemType valueOf(String str) {
        return (ItemType) Enum.valueOf(ItemType.class, str);
    }

    public static ItemType[] values() {
        return (ItemType[]) $VALUES.clone();
    }
}
