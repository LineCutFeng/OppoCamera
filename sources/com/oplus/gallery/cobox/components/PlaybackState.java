package com.oplus.gallery.cobox.components;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Playback.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/cobox/components/PlaybackState;", "", "(Ljava/lang/String;I)V", "Start", "Resume", "Pause", "Stop", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PlaybackState extends Enum<PlaybackState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlaybackState[] $VALUES;
    @Deprecated(message = "应该是不需要这么多对外状态的")
    public static final PlaybackState Start = new PlaybackState("Start", 0);
    public static final PlaybackState Resume = new PlaybackState("Resume", 1);
    public static final PlaybackState Pause = new PlaybackState("Pause", 2);
    @Deprecated(message = "应该是不需要这么多对外状态的")
    public static final PlaybackState Stop = new PlaybackState("Stop", 3);

    private static final /* synthetic */ PlaybackState[] $values() {
        return new PlaybackState[]{Start, Resume, Pause, Stop};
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
