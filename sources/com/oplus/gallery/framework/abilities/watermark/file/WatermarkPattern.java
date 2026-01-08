package com.oplus.gallery.framework.abilities.watermark.file;

import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkInfo.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/file/WatermarkPattern;", "", "(Ljava/lang/String;I)V", Const.PATTERN_WATERMARK_NORMAL, Const.PATTERN_WATERMARK_FRAME, Const.PATTERN_WATERMARK_STREET, Const.PATTERN_WATERMARK_LONELY_PLANET, Const.PATTERN_WATERMARK_PRIVACY, Const.PATTERN_WATERMARK_NO_WATERMARK, Const.PATTERN_WATERMARK_COLOR, Const.PATTERN_WATERMARK_SPRING_FESTIVAL, "PATTERN_AI_MASTER", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class WatermarkPattern extends Enum<WatermarkPattern> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WatermarkPattern[] $VALUES;
    public static final WatermarkPattern PATTERN_NORMAL = new WatermarkPattern(Const.PATTERN_WATERMARK_NORMAL, 0);
    public static final WatermarkPattern PATTERN_FRAME = new WatermarkPattern(Const.PATTERN_WATERMARK_FRAME, 1);
    public static final WatermarkPattern PATTERN_STREET = new WatermarkPattern(Const.PATTERN_WATERMARK_STREET, 2);
    public static final WatermarkPattern PATTERN_LONELY_PLANET = new WatermarkPattern(Const.PATTERN_WATERMARK_LONELY_PLANET, 3);
    public static final WatermarkPattern PATTERN_PRIVACY = new WatermarkPattern(Const.PATTERN_WATERMARK_PRIVACY, 4);
    public static final WatermarkPattern PATTERN_NO_WATERMARK = new WatermarkPattern(Const.PATTERN_WATERMARK_NO_WATERMARK, 5);
    public static final WatermarkPattern PATTERN_COLOR = new WatermarkPattern(Const.PATTERN_WATERMARK_COLOR, 6);
    public static final WatermarkPattern PATTERN_SPRING_FESTIVAL = new WatermarkPattern(Const.PATTERN_WATERMARK_SPRING_FESTIVAL, 7);
    public static final WatermarkPattern PATTERN_AI_MASTER = new WatermarkPattern("PATTERN_AI_MASTER", 8);

    private static final /* synthetic */ WatermarkPattern[] $values() {
        return new WatermarkPattern[]{PATTERN_NORMAL, PATTERN_FRAME, PATTERN_STREET, PATTERN_LONELY_PLANET, PATTERN_PRIVACY, PATTERN_NO_WATERMARK, PATTERN_COLOR, PATTERN_SPRING_FESTIVAL, PATTERN_AI_MASTER};
    }

    static {
        WatermarkPattern[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private WatermarkPattern(String str, int i) {
    }

    public static EnumEntries<WatermarkPattern> getEntries() {
        return $ENTRIES;
    }

    public static WatermarkPattern valueOf(String str) {
        return (WatermarkPattern) Enum.valueOf(WatermarkPattern.class, str);
    }

    public static WatermarkPattern[] values() {
        return (WatermarkPattern[]) $VALUES.clone();
    }
}
