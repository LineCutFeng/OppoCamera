package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkPersonalizedEditUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/WatermarkPersonalizedEditUiBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "INIT_DATA", "INIT_COLORFUL_BG_BITMAP", "PICTURE_DELETE", "PICTURE_ADD", "RESET", "PERSONALIZED_EDIT_FINISH", "OPERATING_ANIMATOR_UPDATE", "CHANGE_STYLE_JSON", "UPDATE_TEXT_EDIT_DATA", "WATERMARK_CAMERA_GET_BITMAP", "WATERMARK_CAMERA_SEND_DATA_START", "WATERMARK_CAMERA_SEND_DATA_FINISH", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class WatermarkPersonalizedEditUiBeanId extends Enum<WatermarkPersonalizedEditUiBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WatermarkPersonalizedEditUiBeanId[] $VALUES;
    public static final WatermarkPersonalizedEditUiBeanId NONE = new WatermarkPersonalizedEditUiBeanId("NONE", 0);
    public static final WatermarkPersonalizedEditUiBeanId INIT_DATA = new WatermarkPersonalizedEditUiBeanId("INIT_DATA", 1);
    public static final WatermarkPersonalizedEditUiBeanId INIT_COLORFUL_BG_BITMAP = new WatermarkPersonalizedEditUiBeanId("INIT_COLORFUL_BG_BITMAP", 2);
    public static final WatermarkPersonalizedEditUiBeanId PICTURE_DELETE = new WatermarkPersonalizedEditUiBeanId("PICTURE_DELETE", 3);
    public static final WatermarkPersonalizedEditUiBeanId PICTURE_ADD = new WatermarkPersonalizedEditUiBeanId("PICTURE_ADD", 4);
    public static final WatermarkPersonalizedEditUiBeanId RESET = new WatermarkPersonalizedEditUiBeanId("RESET", 5);
    public static final WatermarkPersonalizedEditUiBeanId PERSONALIZED_EDIT_FINISH = new WatermarkPersonalizedEditUiBeanId("PERSONALIZED_EDIT_FINISH", 6);
    public static final WatermarkPersonalizedEditUiBeanId OPERATING_ANIMATOR_UPDATE = new WatermarkPersonalizedEditUiBeanId("OPERATING_ANIMATOR_UPDATE", 7);
    public static final WatermarkPersonalizedEditUiBeanId CHANGE_STYLE_JSON = new WatermarkPersonalizedEditUiBeanId("CHANGE_STYLE_JSON", 8);
    public static final WatermarkPersonalizedEditUiBeanId UPDATE_TEXT_EDIT_DATA = new WatermarkPersonalizedEditUiBeanId("UPDATE_TEXT_EDIT_DATA", 9);
    public static final WatermarkPersonalizedEditUiBeanId WATERMARK_CAMERA_GET_BITMAP = new WatermarkPersonalizedEditUiBeanId("WATERMARK_CAMERA_GET_BITMAP", 10);
    public static final WatermarkPersonalizedEditUiBeanId WATERMARK_CAMERA_SEND_DATA_START = new WatermarkPersonalizedEditUiBeanId("WATERMARK_CAMERA_SEND_DATA_START", 11);
    public static final WatermarkPersonalizedEditUiBeanId WATERMARK_CAMERA_SEND_DATA_FINISH = new WatermarkPersonalizedEditUiBeanId("WATERMARK_CAMERA_SEND_DATA_FINISH", 12);

    private static final /* synthetic */ WatermarkPersonalizedEditUiBeanId[] $values() {
        return new WatermarkPersonalizedEditUiBeanId[]{NONE, INIT_DATA, INIT_COLORFUL_BG_BITMAP, PICTURE_DELETE, PICTURE_ADD, RESET, PERSONALIZED_EDIT_FINISH, OPERATING_ANIMATOR_UPDATE, CHANGE_STYLE_JSON, UPDATE_TEXT_EDIT_DATA, WATERMARK_CAMERA_GET_BITMAP, WATERMARK_CAMERA_SEND_DATA_START, WATERMARK_CAMERA_SEND_DATA_FINISH};
    }

    static {
        WatermarkPersonalizedEditUiBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private WatermarkPersonalizedEditUiBeanId(String str, int i) {
    }

    public static EnumEntries<WatermarkPersonalizedEditUiBeanId> getEntries() {
        return $ENTRIES;
    }

    public static WatermarkPersonalizedEditUiBeanId valueOf(String str) {
        return (WatermarkPersonalizedEditUiBeanId) Enum.valueOf(WatermarkPersonalizedEditUiBeanId.class, str);
    }

    public static WatermarkPersonalizedEditUiBeanId[] values() {
        return (WatermarkPersonalizedEditUiBeanId[]) $VALUES.clone();
    }
}
