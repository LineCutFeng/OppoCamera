package com.oplus.gallery.photoeditor.editingvvm.sticker.adapter;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: StickerCategoryAdapter.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerCategoryAdapter$Companion$StickType", "", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/adapter/StickerCategoryAdapter$Companion$StickType;", "<init>", "(Ljava/lang/String;I)V", "STICK_HISTORY", "STICK_CUSTOM", "STICK_SMILE", "STICK_FLOWER", "STICK_FLOG", "STICK_LAUGH", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerCategoryAdapter$Companion$StickType extends Enum<StickerCategoryAdapter$Companion$StickType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StickerCategoryAdapter$Companion$StickType[] $VALUES;
    public static final StickerCategoryAdapter$Companion$StickType STICK_HISTORY = new StickerCategoryAdapter$Companion$StickType("STICK_HISTORY", 0);
    public static final StickerCategoryAdapter$Companion$StickType STICK_CUSTOM = new StickerCategoryAdapter$Companion$StickType("STICK_CUSTOM", 1);
    public static final StickerCategoryAdapter$Companion$StickType STICK_SMILE = new StickerCategoryAdapter$Companion$StickType("STICK_SMILE", 2);
    public static final StickerCategoryAdapter$Companion$StickType STICK_FLOWER = new StickerCategoryAdapter$Companion$StickType("STICK_FLOWER", 3);
    public static final StickerCategoryAdapter$Companion$StickType STICK_FLOG = new StickerCategoryAdapter$Companion$StickType("STICK_FLOG", 4);
    public static final StickerCategoryAdapter$Companion$StickType STICK_LAUGH = new StickerCategoryAdapter$Companion$StickType("STICK_LAUGH", 5);

    private static final /* synthetic */ StickerCategoryAdapter$Companion$StickType[] $values() {
        return new StickerCategoryAdapter$Companion$StickType[]{STICK_HISTORY, STICK_CUSTOM, STICK_SMILE, STICK_FLOWER, STICK_FLOG, STICK_LAUGH};
    }

    static {
        StickerCategoryAdapter$Companion$StickType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private StickerCategoryAdapter$Companion$StickType(String str, int i) {
    }

    public static EnumEntries<StickerCategoryAdapter$Companion$StickType> getEntries() {
        return $ENTRIES;
    }

    public static StickerCategoryAdapter$Companion$StickType valueOf(String str) {
        return (StickerCategoryAdapter$Companion$StickType) Enum.valueOf(StickerCategoryAdapter$Companion$StickType.class, str);
    }

    public static StickerCategoryAdapter$Companion$StickType[] values() {
        return (StickerCategoryAdapter$Companion$StickType[]) $VALUES.clone();
    }
}
