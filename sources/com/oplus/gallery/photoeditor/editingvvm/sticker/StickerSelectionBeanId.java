package com.oplus.gallery.photoeditor.editingvvm.sticker;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: StickerSelectionBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/StickerSelectionBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "RECENT_STICKER_ITEMS", "CUSTOM_STICKER_ITEMS", "DELETE_RECENT_STICKERS", "DELETE_RECENT_STICKER", "CLICK_RECENT_SELECT_ALL", "CLEAR_RECENT_SELECT_STATE", "CLICK_RECENT_STICKER_SINGLE", "CLICK_CUSTOM_SELECT_ALL", "CHANGE_SELECT_ITEM_VISIBLE", "DELETE_CUSTOM_STICKERS", "DELETE_CUSTOM_STICKER", "CLEAR_CUSTOM_SELECT_STATE", "CLICK_CUSTOM_STICKER_SINGLE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class StickerSelectionBeanId extends Enum<StickerSelectionBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StickerSelectionBeanId[] $VALUES;
    public static final StickerSelectionBeanId NONE = new StickerSelectionBeanId("NONE", 0);
    public static final StickerSelectionBeanId RECENT_STICKER_ITEMS = new StickerSelectionBeanId("RECENT_STICKER_ITEMS", 1);
    public static final StickerSelectionBeanId CUSTOM_STICKER_ITEMS = new StickerSelectionBeanId("CUSTOM_STICKER_ITEMS", 2);
    public static final StickerSelectionBeanId DELETE_RECENT_STICKERS = new StickerSelectionBeanId("DELETE_RECENT_STICKERS", 3);
    public static final StickerSelectionBeanId DELETE_RECENT_STICKER = new StickerSelectionBeanId("DELETE_RECENT_STICKER", 4);
    public static final StickerSelectionBeanId CLICK_RECENT_SELECT_ALL = new StickerSelectionBeanId("CLICK_RECENT_SELECT_ALL", 5);
    public static final StickerSelectionBeanId CLEAR_RECENT_SELECT_STATE = new StickerSelectionBeanId("CLEAR_RECENT_SELECT_STATE", 6);
    public static final StickerSelectionBeanId CLICK_RECENT_STICKER_SINGLE = new StickerSelectionBeanId("CLICK_RECENT_STICKER_SINGLE", 7);
    public static final StickerSelectionBeanId CLICK_CUSTOM_SELECT_ALL = new StickerSelectionBeanId("CLICK_CUSTOM_SELECT_ALL", 8);
    public static final StickerSelectionBeanId CHANGE_SELECT_ITEM_VISIBLE = new StickerSelectionBeanId("CHANGE_SELECT_ITEM_VISIBLE", 9);
    public static final StickerSelectionBeanId DELETE_CUSTOM_STICKERS = new StickerSelectionBeanId("DELETE_CUSTOM_STICKERS", 10);
    public static final StickerSelectionBeanId DELETE_CUSTOM_STICKER = new StickerSelectionBeanId("DELETE_CUSTOM_STICKER", 11);
    public static final StickerSelectionBeanId CLEAR_CUSTOM_SELECT_STATE = new StickerSelectionBeanId("CLEAR_CUSTOM_SELECT_STATE", 12);
    public static final StickerSelectionBeanId CLICK_CUSTOM_STICKER_SINGLE = new StickerSelectionBeanId("CLICK_CUSTOM_STICKER_SINGLE", 13);

    private static final /* synthetic */ StickerSelectionBeanId[] $values() {
        return new StickerSelectionBeanId[]{NONE, RECENT_STICKER_ITEMS, CUSTOM_STICKER_ITEMS, DELETE_RECENT_STICKERS, DELETE_RECENT_STICKER, CLICK_RECENT_SELECT_ALL, CLEAR_RECENT_SELECT_STATE, CLICK_RECENT_STICKER_SINGLE, CLICK_CUSTOM_SELECT_ALL, CHANGE_SELECT_ITEM_VISIBLE, DELETE_CUSTOM_STICKERS, DELETE_CUSTOM_STICKER, CLEAR_CUSTOM_SELECT_STATE, CLICK_CUSTOM_STICKER_SINGLE};
    }

    static {
        StickerSelectionBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private StickerSelectionBeanId(String str, int i) {
    }

    public static EnumEntries<StickerSelectionBeanId> getEntries() {
        return $ENTRIES;
    }

    public static StickerSelectionBeanId valueOf(String str) {
        return (StickerSelectionBeanId) Enum.valueOf(StickerSelectionBeanId.class, str);
    }

    public static StickerSelectionBeanId[] values() {
        return (StickerSelectionBeanId[]) $VALUES.clone();
    }
}
