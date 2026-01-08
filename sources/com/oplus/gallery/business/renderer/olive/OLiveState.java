package com.oplus.gallery.business.renderer.olive;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OLiveState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business/renderer/olive/OLiveState;", "", "(Ljava/lang/String;I)V", "COVER", "VIDEO", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OLiveState extends Enum<OLiveState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OLiveState[] $VALUES;
    public static final OLiveState COVER = new OLiveState("COVER", 0);
    public static final OLiveState VIDEO = new OLiveState("VIDEO", 1);

    private static final /* synthetic */ OLiveState[] $values() {
        return new OLiveState[]{COVER, VIDEO};
    }

    static {
        OLiveState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OLiveState(String str, int i) {
    }

    public static EnumEntries<OLiveState> getEntries() {
        return $ENTRIES;
    }

    public static OLiveState valueOf(String str) {
        return (OLiveState) Enum.valueOf(OLiveState.class, str);
    }

    public static OLiveState[] values() {
        return (OLiveState[]) $VALUES.clone();
    }
}
