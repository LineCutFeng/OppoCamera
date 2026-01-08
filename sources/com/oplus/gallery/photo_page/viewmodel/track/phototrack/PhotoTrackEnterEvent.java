package com.oplus.gallery.photo_page.viewmodel.track.phototrack;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IPhotoTrackEvent.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/track/phototrack/PhotoTrackEnterEvent;", "", "", "", "trackName", "Ljava/lang/String;", "getTrackName", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ON_ATTACH", "ON_CREATE", "INFLATE_START", "INFLATE_FINISH", "VIEW_CREATED", "LAYOUT_FINISH", "RELOAD_START", "RELOAD_FINISH", "BIND_DATA_START", "BIND_DATA_FINISH", "PREPARE_THUMBNAIL_START", "PREPARE_THUMBNAIL_FINISH", "PREPARE_CONTENT_RENDERER_START", "PREPARE_CONTENT_RENDERER_FINISH", "PREPARE_CONTENT_START", "PREPARE_CONTENT_FINISH", "START_PRESENTATION", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PhotoTrackEnterEvent extends Enum<PhotoTrackEnterEvent> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhotoTrackEnterEvent[] $VALUES;
    private final String trackName;
    public static final PhotoTrackEnterEvent ON_ATTACH = new PhotoTrackEnterEvent("ON_ATTACH", 0, "on_attach");
    public static final PhotoTrackEnterEvent ON_CREATE = new PhotoTrackEnterEvent("ON_CREATE", 1, "on_create");
    public static final PhotoTrackEnterEvent INFLATE_START = new PhotoTrackEnterEvent("INFLATE_START", 2, "inflate_start");
    public static final PhotoTrackEnterEvent INFLATE_FINISH = new PhotoTrackEnterEvent("INFLATE_FINISH", 3, "inflate_finish");
    public static final PhotoTrackEnterEvent VIEW_CREATED = new PhotoTrackEnterEvent("VIEW_CREATED", 4, "view_created");
    public static final PhotoTrackEnterEvent LAYOUT_FINISH = new PhotoTrackEnterEvent("LAYOUT_FINISH", 5, "layout_finish");
    public static final PhotoTrackEnterEvent RELOAD_START = new PhotoTrackEnterEvent("RELOAD_START", 6, "reload_start");
    public static final PhotoTrackEnterEvent RELOAD_FINISH = new PhotoTrackEnterEvent("RELOAD_FINISH", 7, "reload_finish");
    public static final PhotoTrackEnterEvent BIND_DATA_START = new PhotoTrackEnterEvent("BIND_DATA_START", 8, "bind_data_start");
    public static final PhotoTrackEnterEvent BIND_DATA_FINISH = new PhotoTrackEnterEvent("BIND_DATA_FINISH", 9, "bind_data_finish");
    public static final PhotoTrackEnterEvent PREPARE_THUMBNAIL_START = new PhotoTrackEnterEvent("PREPARE_THUMBNAIL_START", 10, "prepare_thumbnail_start");
    public static final PhotoTrackEnterEvent PREPARE_THUMBNAIL_FINISH = new PhotoTrackEnterEvent("PREPARE_THUMBNAIL_FINISH", 11, "prepare_thumbnail_finish");
    public static final PhotoTrackEnterEvent PREPARE_CONTENT_RENDERER_START = new PhotoTrackEnterEvent("PREPARE_CONTENT_RENDERER_START", 12, "prepare_content_renderer_start");
    public static final PhotoTrackEnterEvent PREPARE_CONTENT_RENDERER_FINISH = new PhotoTrackEnterEvent("PREPARE_CONTENT_RENDERER_FINISH", 13, "prepare_content_renderer_finish");
    public static final PhotoTrackEnterEvent PREPARE_CONTENT_START = new PhotoTrackEnterEvent("PREPARE_CONTENT_START", 14, "prepare_content_start");
    public static final PhotoTrackEnterEvent PREPARE_CONTENT_FINISH = new PhotoTrackEnterEvent("PREPARE_CONTENT_FINISH", 15, "prepare_content_finish");
    public static final PhotoTrackEnterEvent START_PRESENTATION = new PhotoTrackEnterEvent("START_PRESENTATION", 16, "start_presentation");

    private static final /* synthetic */ PhotoTrackEnterEvent[] $values() {
        return new PhotoTrackEnterEvent[]{ON_ATTACH, ON_CREATE, INFLATE_START, INFLATE_FINISH, VIEW_CREATED, LAYOUT_FINISH, RELOAD_START, RELOAD_FINISH, BIND_DATA_START, BIND_DATA_FINISH, PREPARE_THUMBNAIL_START, PREPARE_THUMBNAIL_FINISH, PREPARE_CONTENT_RENDERER_START, PREPARE_CONTENT_RENDERER_FINISH, PREPARE_CONTENT_START, PREPARE_CONTENT_FINISH, START_PRESENTATION};
    }

    static {
        PhotoTrackEnterEvent[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PhotoTrackEnterEvent(String str, int i, String str2) {
        this.trackName = str2;
    }

    public static EnumEntries<PhotoTrackEnterEvent> getEntries() {
        return $ENTRIES;
    }

    public static PhotoTrackEnterEvent valueOf(String str) {
        return (PhotoTrackEnterEvent) Enum.valueOf(PhotoTrackEnterEvent.class, str);
    }

    public static PhotoTrackEnterEvent[] values() {
        return (PhotoTrackEnterEvent[]) $VALUES.clone();
    }

    public final String getTrackName() {
        return this.trackName;
    }
}
