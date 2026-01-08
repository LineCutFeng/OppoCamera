package com.oplus.gallery.common.playbackcontrol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IPhotoPlaybackControl.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/common/playbackcontrol/PlaybackState;", "", "(Ljava/lang/String;I)V", "IDLE", "INITIALIZED", "PREPARING", "PREPARED", "PLAYING", "PAUSED", "STOP", "COMPLETED", "END", "ERROR", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PlaybackState extends Enum<PlaybackState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlaybackState[] $VALUES;
    public static final PlaybackState IDLE = new PlaybackState("IDLE", 0);
    public static final PlaybackState INITIALIZED = new PlaybackState("INITIALIZED", 1);
    public static final PlaybackState PREPARING = new PlaybackState("PREPARING", 2);
    public static final PlaybackState PREPARED = new PlaybackState("PREPARED", 3);
    public static final PlaybackState PLAYING = new PlaybackState("PLAYING", 4);
    public static final PlaybackState PAUSED = new PlaybackState("PAUSED", 5);
    public static final PlaybackState STOP = new PlaybackState("STOP", 6);
    public static final PlaybackState COMPLETED = new PlaybackState("COMPLETED", 7);
    public static final PlaybackState END = new PlaybackState("END", 8);
    public static final PlaybackState ERROR = new PlaybackState("ERROR", 9);

    private static final /* synthetic */ PlaybackState[] $values() {
        return new PlaybackState[]{IDLE, INITIALIZED, PREPARING, PREPARED, PLAYING, PAUSED, STOP, COMPLETED, END, ERROR};
    }

    static {
        PlaybackState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PlaybackState(String str, int i) {
    }

    public static EnumEntries<PlaybackState> getEntries() {
        return $ENTRIES;
    }

    public static PlaybackState valueOf(String str) {
        return (PlaybackState) Enum.valueOf(PlaybackState.class, str);
    }

    public static PlaybackState[] values() {
        return (PlaybackState[]) $VALUES.clone();
    }
}
