package com.oplus.gallery.framework.abilities.watermark.file;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkInfo.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/file/SpringFestivalBgColor;", "", "(Ljava/lang/String;I)V", "RED", "GOLD", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class SpringFestivalBgColor extends Enum<SpringFestivalBgColor> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SpringFestivalBgColor[] $VALUES;
    public static final SpringFestivalBgColor RED = new SpringFestivalBgColor("RED", 0);
    public static final SpringFestivalBgColor GOLD = new SpringFestivalBgColor("GOLD", 1);

    private static final /* synthetic */ SpringFestivalBgColor[] $values() {
        return new SpringFestivalBgColor[]{RED, GOLD};
    }

    static {
        SpringFestivalBgColor[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SpringFestivalBgColor(String str, int i) {
    }

    public static EnumEntries<SpringFestivalBgColor> getEntries() {
        return $ENTRIES;
    }

    public static SpringFestivalBgColor valueOf(String str) {
        return (SpringFestivalBgColor) Enum.valueOf(SpringFestivalBgColor.class, str);
    }

    public static SpringFestivalBgColor[] values() {
        return (SpringFestivalBgColor[]) $VALUES.clone();
    }
}
