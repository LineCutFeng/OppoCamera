package com.oplus.gallery.framework.abilities.watermark.file;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkInfo.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/file/SpringFestivalStyle;", "", "(Ljava/lang/String;I)V", "GREETING", "LOTS", "CUSTOM", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class SpringFestivalStyle extends Enum<SpringFestivalStyle> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SpringFestivalStyle[] $VALUES;
    public static final SpringFestivalStyle GREETING = new SpringFestivalStyle("GREETING", 0);
    public static final SpringFestivalStyle LOTS = new SpringFestivalStyle("LOTS", 1);
    public static final SpringFestivalStyle CUSTOM = new SpringFestivalStyle("CUSTOM", 2);

    private static final /* synthetic */ SpringFestivalStyle[] $values() {
        return new SpringFestivalStyle[]{GREETING, LOTS, CUSTOM};
    }

    static {
        SpringFestivalStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SpringFestivalStyle(String str, int i) {
    }

    public static EnumEntries<SpringFestivalStyle> getEntries() {
        return $ENTRIES;
    }

    public static SpringFestivalStyle valueOf(String str) {
        return (SpringFestivalStyle) Enum.valueOf(SpringFestivalStyle.class, str);
    }

    public static SpringFestivalStyle[] values() {
        return (SpringFestivalStyle[]) $VALUES.clone();
    }
}
