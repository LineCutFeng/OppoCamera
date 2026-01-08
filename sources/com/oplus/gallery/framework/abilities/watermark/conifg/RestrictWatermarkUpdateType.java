package com.oplus.gallery.framework.abilities.watermark.conifg;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: RestrictWatermarkUpdateType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/conifg/RestrictWatermarkUpdateType;", "", "(Ljava/lang/String;I)V", "NONE", "SERIES", "STYLE", "GUIDE_POP", "CORNER", "TYPE_BUTTON", "GREETING", "ALL", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class RestrictWatermarkUpdateType extends Enum<RestrictWatermarkUpdateType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RestrictWatermarkUpdateType[] $VALUES;
    public static final RestrictWatermarkUpdateType NONE = new RestrictWatermarkUpdateType("NONE", 0);
    public static final RestrictWatermarkUpdateType SERIES = new RestrictWatermarkUpdateType("SERIES", 1);
    public static final RestrictWatermarkUpdateType STYLE = new RestrictWatermarkUpdateType("STYLE", 2);
    public static final RestrictWatermarkUpdateType GUIDE_POP = new RestrictWatermarkUpdateType("GUIDE_POP", 3);
    public static final RestrictWatermarkUpdateType CORNER = new RestrictWatermarkUpdateType("CORNER", 4);
    public static final RestrictWatermarkUpdateType TYPE_BUTTON = new RestrictWatermarkUpdateType("TYPE_BUTTON", 5);
    public static final RestrictWatermarkUpdateType GREETING = new RestrictWatermarkUpdateType("GREETING", 6);
    public static final RestrictWatermarkUpdateType ALL = new RestrictWatermarkUpdateType("ALL", 7);

    private static final /* synthetic */ RestrictWatermarkUpdateType[] $values() {
        return new RestrictWatermarkUpdateType[]{NONE, SERIES, STYLE, GUIDE_POP, CORNER, TYPE_BUTTON, GREETING, ALL};
    }

    static {
        RestrictWatermarkUpdateType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RestrictWatermarkUpdateType(String str, int i) {
    }

    public static EnumEntries<RestrictWatermarkUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static RestrictWatermarkUpdateType valueOf(String str) {
        return (RestrictWatermarkUpdateType) Enum.valueOf(RestrictWatermarkUpdateType.class, str);
    }

    public static RestrictWatermarkUpdateType[] values() {
        return (RestrictWatermarkUpdateType[]) $VALUES.clone();
    }
}
