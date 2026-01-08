package com.oplus.gallery.photoeditor.editingvvm.sticker;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: StickerUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/StickerUiEventId;", "", "(Ljava/lang/String;I)V", "NONE", "INIT", "ENTER_ADD_STICKER", "EXIT_CUSTOM_STICKER_BIN", "CLICK_STICKER_ITEM", "UPDATE_VIEWPAGER_CURRENT_POS", "CREATE_STICKER_FOCUS", "UPDATE_STICKER_MANAGE_STATE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class StickerUiEventId extends Enum<StickerUiEventId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StickerUiEventId[] $VALUES;
    public static final StickerUiEventId NONE = new StickerUiEventId("NONE", 0);
    public static final StickerUiEventId INIT = new StickerUiEventId("INIT", 1);
    public static final StickerUiEventId ENTER_ADD_STICKER = new StickerUiEventId("ENTER_ADD_STICKER", 2);
    public static final StickerUiEventId EXIT_CUSTOM_STICKER_BIN = new StickerUiEventId("EXIT_CUSTOM_STICKER_BIN", 3);
    public static final StickerUiEventId CLICK_STICKER_ITEM = new StickerUiEventId("CLICK_STICKER_ITEM", 4);
    public static final StickerUiEventId UPDATE_VIEWPAGER_CURRENT_POS = new StickerUiEventId("UPDATE_VIEWPAGER_CURRENT_POS", 5);
    public static final StickerUiEventId CREATE_STICKER_FOCUS = new StickerUiEventId("CREATE_STICKER_FOCUS", 6);
    public static final StickerUiEventId UPDATE_STICKER_MANAGE_STATE = new StickerUiEventId("UPDATE_STICKER_MANAGE_STATE", 7);

    private static final /* synthetic */ StickerUiEventId[] $values() {
        return new StickerUiEventId[]{NONE, INIT, ENTER_ADD_STICKER, EXIT_CUSTOM_STICKER_BIN, CLICK_STICKER_ITEM, UPDATE_VIEWPAGER_CURRENT_POS, CREATE_STICKER_FOCUS, UPDATE_STICKER_MANAGE_STATE};
    }

    static {
        StickerUiEventId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private StickerUiEventId(String str, int i) {
    }

    public static EnumEntries<StickerUiEventId> getEntries() {
        return $ENTRIES;
    }

    public static StickerUiEventId valueOf(String str) {
        return (StickerUiEventId) Enum.valueOf(StickerUiEventId.class, str);
    }

    public static StickerUiEventId[] values() {
        return (StickerUiEventId[]) $VALUES.clone();
    }
}
