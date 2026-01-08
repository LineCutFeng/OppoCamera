package com.oplus.gallery.photo_page.viewmodel.track.phototrack;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IPhotoTrackEvent.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/track/phototrack/PhotoTrackContentLoadingEvent;", "", "", "<init>", "(Ljava/lang/String;I)V", "REQUEST_LOAD", "FAIL_LOAD", "SUCCESS_LOAD", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PhotoTrackContentLoadingEvent extends Enum<PhotoTrackContentLoadingEvent> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhotoTrackContentLoadingEvent[] $VALUES;
    public static final PhotoTrackContentLoadingEvent REQUEST_LOAD = new PhotoTrackContentLoadingEvent("REQUEST_LOAD", 0);
    public static final PhotoTrackContentLoadingEvent FAIL_LOAD = new PhotoTrackContentLoadingEvent("FAIL_LOAD", 1);
    public static final PhotoTrackContentLoadingEvent SUCCESS_LOAD = new PhotoTrackContentLoadingEvent("SUCCESS_LOAD", 2);

    private static final /* synthetic */ PhotoTrackContentLoadingEvent[] $values() {
        return new PhotoTrackContentLoadingEvent[]{REQUEST_LOAD, FAIL_LOAD, SUCCESS_LOAD};
    }

    static {
        PhotoTrackContentLoadingEvent[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PhotoTrackContentLoadingEvent(String str, int i) {
    }

    public static EnumEntries<PhotoTrackContentLoadingEvent> getEntries() {
        return $ENTRIES;
    }

    public static PhotoTrackContentLoadingEvent valueOf(String str) {
        return (PhotoTrackContentLoadingEvent) Enum.valueOf(PhotoTrackContentLoadingEvent.class, str);
    }

    public static PhotoTrackContentLoadingEvent[] values() {
        return (PhotoTrackContentLoadingEvent[]) $VALUES.clone();
    }
}
