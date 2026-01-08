package com.oplus.gallery.business.renderer.olive;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OLiveState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business/renderer/olive/OLiveStateRequest;", "", "(Ljava/lang/String;I)V", "COVER_TO_VIDEO", "VIDEO_TO_COVER", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OLiveStateRequest extends Enum<OLiveStateRequest> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OLiveStateRequest[] $VALUES;
    public static final OLiveStateRequest COVER_TO_VIDEO = new OLiveStateRequest("COVER_TO_VIDEO", 0);
    public static final OLiveStateRequest VIDEO_TO_COVER = new OLiveStateRequest("VIDEO_TO_COVER", 1);

    private static final /* synthetic */ OLiveStateRequest[] $values() {
        return new OLiveStateRequest[]{COVER_TO_VIDEO, VIDEO_TO_COVER};
    }

    static {
        OLiveStateRequest[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OLiveStateRequest(String str, int i) {
    }

    public static EnumEntries<OLiveStateRequest> getEntries() {
        return $ENTRIES;
    }

    public static OLiveStateRequest valueOf(String str) {
        return (OLiveStateRequest) Enum.valueOf(OLiveStateRequest.class, str);
    }

    public static OLiveStateRequest[] values() {
        return (OLiveStateRequest[]) $VALUES.clone();
    }
}
