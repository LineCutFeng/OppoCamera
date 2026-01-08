package com.oplus.gallery.videoeditorpage.video.business.output;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperationTipsConfig.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b#\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006$"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/output/OperationType;", "", "(Ljava/lang/String;I)V", "IMPORT_CLIP", "SORT", "TRANSITION_SETTING", "VIDEO_ADJUSTMENT", "SILENCE", "ORIGINAL_AUDIO", "COVER", "CLIP_REPLACE", "ROTATION", "CLIP_SEGMENT", "DELETE_MATERIAL", "TAILOR", "CANVAS_DRAG", "CANVAS_ROTATE_ZOOM", "TRANSFORM", "SPEEDER", "MUSIC_ADD", "MUSIC_DELETE", "MUSIC_CUT", "MUSIC_VOLUME", "MUSIC_TRIM", "MUSIC_FADE", "MUSIC_BEAT", "CAPTION_ADD", "CAPTION_UPDATE", "ADJUST", "FILTER_ADD", "FILTER_EDIT", "FILTER_DELETE", "FILTER_COPY", "CANVAS_ADJUST", "REPLACE", "APPLY_ALL", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class OperationType extends Enum<OperationType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperationType[] $VALUES;
    public static final OperationType IMPORT_CLIP = new OperationType("IMPORT_CLIP", 0);
    public static final OperationType SORT = new OperationType("SORT", 1);
    public static final OperationType TRANSITION_SETTING = new OperationType("TRANSITION_SETTING", 2);
    public static final OperationType VIDEO_ADJUSTMENT = new OperationType("VIDEO_ADJUSTMENT", 3);
    public static final OperationType SILENCE = new OperationType("SILENCE", 4);
    public static final OperationType ORIGINAL_AUDIO = new OperationType("ORIGINAL_AUDIO", 5);
    public static final OperationType COVER = new OperationType("COVER", 6);
    public static final OperationType CLIP_REPLACE = new OperationType("CLIP_REPLACE", 7);
    public static final OperationType ROTATION = new OperationType("ROTATION", 8);
    public static final OperationType CLIP_SEGMENT = new OperationType("CLIP_SEGMENT", 9);
    public static final OperationType DELETE_MATERIAL = new OperationType("DELETE_MATERIAL", 10);
    public static final OperationType TAILOR = new OperationType("TAILOR", 11);
    public static final OperationType CANVAS_DRAG = new OperationType("CANVAS_DRAG", 12);
    public static final OperationType CANVAS_ROTATE_ZOOM = new OperationType("CANVAS_ROTATE_ZOOM", 13);
    public static final OperationType TRANSFORM = new OperationType("TRANSFORM", 14);
    public static final OperationType SPEEDER = new OperationType("SPEEDER", 15);
    public static final OperationType MUSIC_ADD = new OperationType("MUSIC_ADD", 16);
    public static final OperationType MUSIC_DELETE = new OperationType("MUSIC_DELETE", 17);
    public static final OperationType MUSIC_CUT = new OperationType("MUSIC_CUT", 18);
    public static final OperationType MUSIC_VOLUME = new OperationType("MUSIC_VOLUME", 19);
    public static final OperationType MUSIC_TRIM = new OperationType("MUSIC_TRIM", 20);
    public static final OperationType MUSIC_FADE = new OperationType("MUSIC_FADE", 21);
    public static final OperationType MUSIC_BEAT = new OperationType("MUSIC_BEAT", 22);
    public static final OperationType CAPTION_ADD = new OperationType("CAPTION_ADD", 23);
    public static final OperationType CAPTION_UPDATE = new OperationType("CAPTION_UPDATE", 24);
    public static final OperationType ADJUST = new OperationType("ADJUST", 25);
    public static final OperationType FILTER_ADD = new OperationType("FILTER_ADD", 26);
    public static final OperationType FILTER_EDIT = new OperationType("FILTER_EDIT", 27);
    public static final OperationType FILTER_DELETE = new OperationType("FILTER_DELETE", 28);
    public static final OperationType FILTER_COPY = new OperationType("FILTER_COPY", 29);
    public static final OperationType CANVAS_ADJUST = new OperationType("CANVAS_ADJUST", 30);
    public static final OperationType REPLACE = new OperationType("REPLACE", 31);
    public static final OperationType APPLY_ALL = new OperationType("APPLY_ALL", 32);

    private static final /* synthetic */ OperationType[] $values() {
        return new OperationType[]{IMPORT_CLIP, SORT, TRANSITION_SETTING, VIDEO_ADJUSTMENT, SILENCE, ORIGINAL_AUDIO, COVER, CLIP_REPLACE, ROTATION, CLIP_SEGMENT, DELETE_MATERIAL, TAILOR, CANVAS_DRAG, CANVAS_ROTATE_ZOOM, TRANSFORM, SPEEDER, MUSIC_ADD, MUSIC_DELETE, MUSIC_CUT, MUSIC_VOLUME, MUSIC_TRIM, MUSIC_FADE, MUSIC_BEAT, CAPTION_ADD, CAPTION_UPDATE, ADJUST, FILTER_ADD, FILTER_EDIT, FILTER_DELETE, FILTER_COPY, CANVAS_ADJUST, REPLACE, APPLY_ALL};
    }

    static {
        OperationType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OperationType(String str, int i) {
    }

    public static EnumEntries<OperationType> getEntries() {
        return $ENTRIES;
    }

    public static OperationType valueOf(String str) {
        return (OperationType) Enum.valueOf(OperationType.class, str);
    }

    public static OperationType[] values() {
        return (OperationType[]) $VALUES.clone();
    }
}
