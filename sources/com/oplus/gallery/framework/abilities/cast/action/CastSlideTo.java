package com.oplus.gallery.framework.abilities.cast.action;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: UpdateContentAction.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/cast/action/CastSlideTo;", "", "(Ljava/lang/String;I)V", "SLIDE_TO_NONE", "SLIDE_TO_LEFT", "SLIDE_TO_RIGHT", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CastSlideTo extends Enum<CastSlideTo> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CastSlideTo[] $VALUES;
    public static final CastSlideTo SLIDE_TO_NONE = new CastSlideTo("SLIDE_TO_NONE", 0);
    public static final CastSlideTo SLIDE_TO_LEFT = new CastSlideTo("SLIDE_TO_LEFT", 1);
    public static final CastSlideTo SLIDE_TO_RIGHT = new CastSlideTo("SLIDE_TO_RIGHT", 2);

    private static final /* synthetic */ CastSlideTo[] $values() {
        return new CastSlideTo[]{SLIDE_TO_NONE, SLIDE_TO_LEFT, SLIDE_TO_RIGHT};
    }

    static {
        CastSlideTo[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CastSlideTo(String str, int i) {
    }

    public static EnumEntries<CastSlideTo> getEntries() {
        return $ENTRIES;
    }

    public static CastSlideTo valueOf(String str) {
        return (CastSlideTo) Enum.valueOf(CastSlideTo.class, str);
    }

    public static CastSlideTo[] values() {
        return (CastSlideTo[]) $VALUES.clone();
    }
}
