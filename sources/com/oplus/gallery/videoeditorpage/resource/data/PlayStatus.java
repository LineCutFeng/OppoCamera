package com.oplus.gallery.videoeditorpage.resource.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PlayStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/data/PlayStatus;", "", "(Ljava/lang/String;I)V", "PLAYING", "PAUSED", "STOPPED", "PREPARE", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class PlayStatus extends Enum<PlayStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayStatus[] $VALUES;
    public static final PlayStatus PLAYING = new PlayStatus("PLAYING", 0);
    public static final PlayStatus PAUSED = new PlayStatus("PAUSED", 1);
    public static final PlayStatus STOPPED = new PlayStatus("STOPPED", 2);
    public static final PlayStatus PREPARE = new PlayStatus("PREPARE", 3);

    private static final /* synthetic */ PlayStatus[] $values() {
        return new PlayStatus[]{PLAYING, PAUSED, STOPPED, PREPARE};
    }

    static {
        PlayStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PlayStatus(String str, int i) {
    }

    public static EnumEntries<PlayStatus> getEntries() {
        return $ENTRIES;
    }

    public static PlayStatus valueOf(String str) {
        return (PlayStatus) Enum.valueOf(PlayStatus.class, str);
    }

    public static PlayStatus[] values() {
        return (PlayStatus[]) $VALUES.clone();
    }
}
