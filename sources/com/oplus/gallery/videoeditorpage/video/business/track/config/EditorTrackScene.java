package com.oplus.gallery.videoeditorpage.video.business.track.config;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditorTrackScene.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/track/config/EditorTrackScene;", "", "(Ljava/lang/String;I)V", "TRIM", "TRANSITION", "SPEED", "ADJUST", "FILTER", "MUSIC", "CAPTION", "OLIVE", "COVER", "REPLACE", "NONE", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class EditorTrackScene extends Enum<EditorTrackScene> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EditorTrackScene[] $VALUES;
    public static final EditorTrackScene TRIM = new EditorTrackScene("TRIM", 0);
    public static final EditorTrackScene TRANSITION = new EditorTrackScene("TRANSITION", 1);
    public static final EditorTrackScene SPEED = new EditorTrackScene("SPEED", 2);
    public static final EditorTrackScene ADJUST = new EditorTrackScene("ADJUST", 3);
    public static final EditorTrackScene FILTER = new EditorTrackScene("FILTER", 4);
    public static final EditorTrackScene MUSIC = new EditorTrackScene("MUSIC", 5);
    public static final EditorTrackScene CAPTION = new EditorTrackScene("CAPTION", 6);
    public static final EditorTrackScene OLIVE = new EditorTrackScene("OLIVE", 7);
    public static final EditorTrackScene COVER = new EditorTrackScene("COVER", 8);
    public static final EditorTrackScene REPLACE = new EditorTrackScene("REPLACE", 9);
    public static final EditorTrackScene NONE = new EditorTrackScene("NONE", 10);

    private static final /* synthetic */ EditorTrackScene[] $values() {
        return new EditorTrackScene[]{TRIM, TRANSITION, SPEED, ADJUST, FILTER, MUSIC, CAPTION, OLIVE, COVER, REPLACE, NONE};
    }

    static {
        EditorTrackScene[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EditorTrackScene(String str, int i) {
    }

    public static EnumEntries<EditorTrackScene> getEntries() {
        return $ENTRIES;
    }

    public static EditorTrackScene valueOf(String str) {
        return (EditorTrackScene) Enum.valueOf(EditorTrackScene.class, str);
    }

    public static EditorTrackScene[] values() {
        return (EditorTrackScene[]) $VALUES.clone();
    }
}
