package com.oplus.gallery.framework.abilities.watermark.conifg;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: RestrictWatermarkResourceType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/conifg/RestrictWatermarkResourceType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "NONE", "JSON", "SMALL_THUMBNAIL", "LARGE_THUMBNAIL", "CAMERA_THUMBNAIL", "POPUP_IMAGE", "REVIEW_IMAGE", "FONT", "BACKGROUND_IMAGE", "ICON_IMAGE", "TRANS_FILE", "BUTTON_BACKGROUND_IMAGE", "BUTTON_SIDE_IMAGE", "BUTTON_FONT", "CORNER_IMAGE", "GREETING_TRANS_FILE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class RestrictWatermarkResourceType extends Enum<RestrictWatermarkResourceType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RestrictWatermarkResourceType[] $VALUES;
    public static final RestrictWatermarkResourceType BACKGROUND_IMAGE;
    public static final RestrictWatermarkResourceType BUTTON_BACKGROUND_IMAGE;
    public static final RestrictWatermarkResourceType BUTTON_FONT;
    public static final RestrictWatermarkResourceType BUTTON_SIDE_IMAGE;
    public static final RestrictWatermarkResourceType CAMERA_THUMBNAIL;
    public static final RestrictWatermarkResourceType CORNER_IMAGE;
    public static final RestrictWatermarkResourceType FONT;
    public static final RestrictWatermarkResourceType GREETING_TRANS_FILE;
    public static final RestrictWatermarkResourceType ICON_IMAGE;
    public static final RestrictWatermarkResourceType JSON;
    public static final RestrictWatermarkResourceType LARGE_THUMBNAIL;
    public static final RestrictWatermarkResourceType NONE;
    public static final RestrictWatermarkResourceType POPUP_IMAGE;
    public static final RestrictWatermarkResourceType REVIEW_IMAGE;
    public static final RestrictWatermarkResourceType SMALL_THUMBNAIL;
    public static final RestrictWatermarkResourceType TRANS_FILE;
    private final int value;

    private static final /* synthetic */ RestrictWatermarkResourceType[] $values() {
        return new RestrictWatermarkResourceType[]{NONE, JSON, SMALL_THUMBNAIL, LARGE_THUMBNAIL, CAMERA_THUMBNAIL, POPUP_IMAGE, REVIEW_IMAGE, FONT, BACKGROUND_IMAGE, ICON_IMAGE, TRANS_FILE, BUTTON_BACKGROUND_IMAGE, BUTTON_SIDE_IMAGE, BUTTON_FONT, CORNER_IMAGE, GREETING_TRANS_FILE};
    }

    static {
        RestrictWatermarkResourceType restrictWatermarkResourceType = new RestrictWatermarkResourceType("NONE", 0, 0);
        NONE = restrictWatermarkResourceType;
        RestrictWatermarkResourceType restrictWatermarkResourceType2 = new RestrictWatermarkResourceType("JSON", 1, restrictWatermarkResourceType.value + 1);
        JSON = restrictWatermarkResourceType2;
        RestrictWatermarkResourceType restrictWatermarkResourceType3 = new RestrictWatermarkResourceType("SMALL_THUMBNAIL", 2, restrictWatermarkResourceType2.value + 1);
        SMALL_THUMBNAIL = restrictWatermarkResourceType3;
        RestrictWatermarkResourceType restrictWatermarkResourceType4 = new RestrictWatermarkResourceType("LARGE_THUMBNAIL", 3, restrictWatermarkResourceType3.value + 1);
        LARGE_THUMBNAIL = restrictWatermarkResourceType4;
        RestrictWatermarkResourceType restrictWatermarkResourceType5 = new RestrictWatermarkResourceType("CAMERA_THUMBNAIL", 4, restrictWatermarkResourceType4.value + 1);
        CAMERA_THUMBNAIL = restrictWatermarkResourceType5;
        RestrictWatermarkResourceType restrictWatermarkResourceType6 = new RestrictWatermarkResourceType("POPUP_IMAGE", 5, restrictWatermarkResourceType5.value + 1);
        POPUP_IMAGE = restrictWatermarkResourceType6;
        RestrictWatermarkResourceType restrictWatermarkResourceType7 = new RestrictWatermarkResourceType("REVIEW_IMAGE", 6, restrictWatermarkResourceType6.value + 1);
        REVIEW_IMAGE = restrictWatermarkResourceType7;
        RestrictWatermarkResourceType restrictWatermarkResourceType8 = new RestrictWatermarkResourceType("FONT", 7, restrictWatermarkResourceType7.value + 1);
        FONT = restrictWatermarkResourceType8;
        RestrictWatermarkResourceType restrictWatermarkResourceType9 = new RestrictWatermarkResourceType("BACKGROUND_IMAGE", 8, restrictWatermarkResourceType8.value + 1);
        BACKGROUND_IMAGE = restrictWatermarkResourceType9;
        RestrictWatermarkResourceType restrictWatermarkResourceType10 = new RestrictWatermarkResourceType("ICON_IMAGE", 9, restrictWatermarkResourceType9.value + 1);
        ICON_IMAGE = restrictWatermarkResourceType10;
        RestrictWatermarkResourceType restrictWatermarkResourceType11 = new RestrictWatermarkResourceType("TRANS_FILE", 10, restrictWatermarkResourceType10.value + 1);
        TRANS_FILE = restrictWatermarkResourceType11;
        RestrictWatermarkResourceType restrictWatermarkResourceType12 = new RestrictWatermarkResourceType("BUTTON_BACKGROUND_IMAGE", 11, restrictWatermarkResourceType11.value + 1);
        BUTTON_BACKGROUND_IMAGE = restrictWatermarkResourceType12;
        RestrictWatermarkResourceType restrictWatermarkResourceType13 = new RestrictWatermarkResourceType("BUTTON_SIDE_IMAGE", 12, restrictWatermarkResourceType12.value + 1);
        BUTTON_SIDE_IMAGE = restrictWatermarkResourceType13;
        RestrictWatermarkResourceType restrictWatermarkResourceType14 = new RestrictWatermarkResourceType("BUTTON_FONT", 13, restrictWatermarkResourceType13.value + 1);
        BUTTON_FONT = restrictWatermarkResourceType14;
        RestrictWatermarkResourceType restrictWatermarkResourceType15 = new RestrictWatermarkResourceType("CORNER_IMAGE", 14, restrictWatermarkResourceType14.value + 1);
        CORNER_IMAGE = restrictWatermarkResourceType15;
        GREETING_TRANS_FILE = new RestrictWatermarkResourceType("GREETING_TRANS_FILE", 15, restrictWatermarkResourceType15.value + 1);
        RestrictWatermarkResourceType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RestrictWatermarkResourceType(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<RestrictWatermarkResourceType> getEntries() {
        return $ENTRIES;
    }

    public static RestrictWatermarkResourceType valueOf(String str) {
        return (RestrictWatermarkResourceType) Enum.valueOf(RestrictWatermarkResourceType.class, str);
    }

    public static RestrictWatermarkResourceType[] values() {
        return (RestrictWatermarkResourceType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
