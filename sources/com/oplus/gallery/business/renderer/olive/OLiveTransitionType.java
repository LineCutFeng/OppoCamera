package com.oplus.gallery.business.renderer.olive;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OLiveState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business/renderer/olive/OLiveTransitionType;", "", "(Ljava/lang/String;I)V", "NORMAL", "DEFAULT_ANIMATION", "FOV_ANIMATION", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OLiveTransitionType extends Enum<OLiveTransitionType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OLiveTransitionType[] $VALUES;
    public static final OLiveTransitionType NORMAL = new OLiveTransitionType("NORMAL", 0);
    public static final OLiveTransitionType DEFAULT_ANIMATION = new OLiveTransitionType("DEFAULT_ANIMATION", 1);
    public static final OLiveTransitionType FOV_ANIMATION = new OLiveTransitionType("FOV_ANIMATION", 2);

    private static final /* synthetic */ OLiveTransitionType[] $values() {
        return new OLiveTransitionType[]{NORMAL, DEFAULT_ANIMATION, FOV_ANIMATION};
    }

    static {
        OLiveTransitionType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OLiveTransitionType(String str, int i) {
    }

    public static EnumEntries<OLiveTransitionType> getEntries() {
        return $ENTRIES;
    }

    public static OLiveTransitionType valueOf(String str) {
        return (OLiveTransitionType) Enum.valueOf(OLiveTransitionType.class, str);
    }

    public static OLiveTransitionType[] values() {
        return (OLiveTransitionType[]) $VALUES.clone();
    }
}
