package com.oplus.gallery.photo_page.viewmodel.playbackcontrol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PhotoPlaybackControlManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/playbackcontrol/PlaybackControlType;", "", "needUpdatePlaybackInfo", "", "(Ljava/lang/String;IZ)V", "getNeedUpdatePlaybackInfo", "()Z", "CASTING_PLAYBACK", "LOCAL_PLAYBACK", "OLIVEPHOTO_PLAYBACK", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PlaybackControlType extends Enum<PlaybackControlType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlaybackControlType[] $VALUES;
    public static final PlaybackControlType CASTING_PLAYBACK = new PlaybackControlType("CASTING_PLAYBACK", 0, false);
    public static final PlaybackControlType LOCAL_PLAYBACK = new PlaybackControlType("LOCAL_PLAYBACK", 1, true);
    public static final PlaybackControlType OLIVEPHOTO_PLAYBACK = new PlaybackControlType("OLIVEPHOTO_PLAYBACK", 2, false);
    private final boolean needUpdatePlaybackInfo;

    private static final /* synthetic */ PlaybackControlType[] $values() {
        return new PlaybackControlType[]{CASTING_PLAYBACK, LOCAL_PLAYBACK, OLIVEPHOTO_PLAYBACK};
    }

    static {
        PlaybackControlType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PlaybackControlType(String str, int i, boolean z) {
        this.needUpdatePlaybackInfo = z;
    }

    public static EnumEntries<PlaybackControlType> getEntries() {
        return $ENTRIES;
    }

    public static PlaybackControlType valueOf(String str) {
        return (PlaybackControlType) Enum.valueOf(PlaybackControlType.class, str);
    }

    public static PlaybackControlType[] values() {
        return (PlaybackControlType[]) $VALUES.clone();
    }

    public final boolean getNeedUpdatePlaybackInfo() {
        return this.needUpdatePlaybackInfo;
    }
}
