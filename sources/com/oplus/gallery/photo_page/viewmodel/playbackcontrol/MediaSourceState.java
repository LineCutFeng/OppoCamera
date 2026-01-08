package com.oplus.gallery.photo_page.viewmodel.playbackcontrol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PhotoPlaybackViewModel.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/playbackcontrol/MediaSourceState;", "", "(Ljava/lang/String;I)V", "isNotReady", "", "()Z", "isReady", "UNKNOWN", "READY", "NOT_READY", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class MediaSourceState extends Enum<MediaSourceState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MediaSourceState[] $VALUES;
    public static final MediaSourceState UNKNOWN = new MediaSourceState("UNKNOWN", 0);
    public static final MediaSourceState READY = new MediaSourceState("READY", 1);
    public static final MediaSourceState NOT_READY = new MediaSourceState("NOT_READY", 2);

    private static final /* synthetic */ MediaSourceState[] $values() {
        return new MediaSourceState[]{UNKNOWN, READY, NOT_READY};
    }

    static {
        MediaSourceState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MediaSourceState(String str, int i) {
    }

    public static EnumEntries<MediaSourceState> getEntries() {
        return $ENTRIES;
    }

    public static MediaSourceState valueOf(String str) {
        return (MediaSourceState) Enum.valueOf(MediaSourceState.class, str);
    }

    public static MediaSourceState[] values() {
        return (MediaSourceState[]) $VALUES.clone();
    }

    public final boolean isNotReady() {
        if (this == NOT_READY) {
            return true;
        }
        return false;
    }

    public final boolean isReady() {
        if (this == READY) {
            return true;
        }
        return false;
    }
}
