package com.oplus.gallery.common.playbackcontrol;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IPhotoPlaybackControl.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/common/playbackcontrol/PlaybackRequest;", "", "(Ljava/lang/String;I)V", "INITIALIZE", "PLAY", LanUtils.US.PAUSE, "STOP", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PlaybackRequest extends Enum<PlaybackRequest> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlaybackRequest[] $VALUES;
    public static final PlaybackRequest INITIALIZE = new PlaybackRequest("INITIALIZE", 0);
    public static final PlaybackRequest PLAY = new PlaybackRequest("PLAY", 1);
    public static final PlaybackRequest PAUSE = new PlaybackRequest(LanUtils.US.PAUSE, 2);
    public static final PlaybackRequest STOP = new PlaybackRequest("STOP", 3);

    private static final /* synthetic */ PlaybackRequest[] $values() {
        return new PlaybackRequest[]{INITIALIZE, PLAY, PAUSE, STOP};
    }

    static {
        PlaybackRequest[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PlaybackRequest(String str, int i) {
    }

    public static EnumEntries<PlaybackRequest> getEntries() {
        return $ENTRIES;
    }

    public static PlaybackRequest valueOf(String str) {
        return (PlaybackRequest) Enum.valueOf(PlaybackRequest.class, str);
    }

    public static PlaybackRequest[] values() {
        return (PlaybackRequest[]) $VALUES.clone();
    }
}
