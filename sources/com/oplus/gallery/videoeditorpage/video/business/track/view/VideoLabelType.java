package com.oplus.gallery.videoeditorpage.video.business.track.view;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: VideoLabelType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/track/view/VideoLabelType;", "", "(Ljava/lang/String;I)V", "DURATION", "CURVE_SPEED_TEMPLATE", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class VideoLabelType extends Enum<VideoLabelType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VideoLabelType[] $VALUES;
    public static final VideoLabelType DURATION = new VideoLabelType("DURATION", 0);
    public static final VideoLabelType CURVE_SPEED_TEMPLATE = new VideoLabelType("CURVE_SPEED_TEMPLATE", 1);

    private static final /* synthetic */ VideoLabelType[] $values() {
        return new VideoLabelType[]{DURATION, CURVE_SPEED_TEMPLATE};
    }

    static {
        VideoLabelType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private VideoLabelType(String str, int i) {
    }

    public static EnumEntries<VideoLabelType> getEntries() {
        return $ENTRIES;
    }

    public static VideoLabelType valueOf(String str) {
        return (VideoLabelType) Enum.valueOf(VideoLabelType.class, str);
    }

    public static VideoLabelType[] values() {
        return (VideoLabelType[]) $VALUES.clone();
    }
}
