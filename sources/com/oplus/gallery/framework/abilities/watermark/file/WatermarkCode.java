package com.oplus.gallery.framework.abilities.watermark.file;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkInfo.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/file/WatermarkCode;", "", "(Ljava/lang/String;I)V", "DRAW_BACKGROUND", "DRAW_BACKGROUND_EXCEED_LIMIT", "DRAW_CONTENT", "REMOVE_WATERMARK", "ADD_WATERMARK", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class WatermarkCode extends Enum<WatermarkCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WatermarkCode[] $VALUES;
    public static final WatermarkCode DRAW_BACKGROUND = new WatermarkCode("DRAW_BACKGROUND", 0);
    public static final WatermarkCode DRAW_BACKGROUND_EXCEED_LIMIT = new WatermarkCode("DRAW_BACKGROUND_EXCEED_LIMIT", 1);
    public static final WatermarkCode DRAW_CONTENT = new WatermarkCode("DRAW_CONTENT", 2);
    public static final WatermarkCode REMOVE_WATERMARK = new WatermarkCode("REMOVE_WATERMARK", 3);
    public static final WatermarkCode ADD_WATERMARK = new WatermarkCode("ADD_WATERMARK", 4);

    private static final /* synthetic */ WatermarkCode[] $values() {
        return new WatermarkCode[]{DRAW_BACKGROUND, DRAW_BACKGROUND_EXCEED_LIMIT, DRAW_CONTENT, REMOVE_WATERMARK, ADD_WATERMARK};
    }

    static {
        WatermarkCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private WatermarkCode(String str, int i) {
    }

    public static EnumEntries<WatermarkCode> getEntries() {
        return $ENTRIES;
    }

    public static WatermarkCode valueOf(String str) {
        return (WatermarkCode) Enum.valueOf(WatermarkCode.class, str);
    }

    public static WatermarkCode[] values() {
        return (WatermarkCode[]) $VALUES.clone();
    }
}
