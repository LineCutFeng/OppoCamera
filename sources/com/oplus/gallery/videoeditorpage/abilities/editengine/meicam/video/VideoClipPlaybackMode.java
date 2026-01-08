package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: VideoClipPlaybackMode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/video/VideoClipPlaybackMode;", "", "(Ljava/lang/String;I)V", "MULTI_VIDEO_CLIPS", "SINGLE_VIDEO_CLIP", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class VideoClipPlaybackMode extends Enum<VideoClipPlaybackMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VideoClipPlaybackMode[] $VALUES;
    public static final VideoClipPlaybackMode MULTI_VIDEO_CLIPS = new VideoClipPlaybackMode("MULTI_VIDEO_CLIPS", 0);
    public static final VideoClipPlaybackMode SINGLE_VIDEO_CLIP = new VideoClipPlaybackMode("SINGLE_VIDEO_CLIP", 1);

    private static final /* synthetic */ VideoClipPlaybackMode[] $values() {
        return new VideoClipPlaybackMode[]{MULTI_VIDEO_CLIPS, SINGLE_VIDEO_CLIP};
    }

    static {
        VideoClipPlaybackMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private VideoClipPlaybackMode(String str, int i) {
    }

    public static EnumEntries<VideoClipPlaybackMode> getEntries() {
        return $ENTRIES;
    }

    public static VideoClipPlaybackMode valueOf(String str) {
        return (VideoClipPlaybackMode) Enum.valueOf(VideoClipPlaybackMode.class, str);
    }

    public static VideoClipPlaybackMode[] values() {
        return (VideoClipPlaybackMode[]) $VALUES.clone();
    }
}
