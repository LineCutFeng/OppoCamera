package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PhotoPageManagementViewModel.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageAnimationEvent;", "", "(Ljava/lang/String;I)V", "ANIMATION_START", "ANIMATION_END", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PhotoPageAnimationEvent extends Enum<PhotoPageAnimationEvent> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhotoPageAnimationEvent[] $VALUES;
    public static final PhotoPageAnimationEvent ANIMATION_START = new PhotoPageAnimationEvent("ANIMATION_START", 0);
    public static final PhotoPageAnimationEvent ANIMATION_END = new PhotoPageAnimationEvent("ANIMATION_END", 1);

    private static final /* synthetic */ PhotoPageAnimationEvent[] $values() {
        return new PhotoPageAnimationEvent[]{ANIMATION_START, ANIMATION_END};
    }

    static {
        PhotoPageAnimationEvent[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PhotoPageAnimationEvent(String str, int i) {
    }

    public static EnumEntries<PhotoPageAnimationEvent> getEntries() {
        return $ENTRIES;
    }

    public static PhotoPageAnimationEvent valueOf(String str) {
        return (PhotoPageAnimationEvent) Enum.valueOf(PhotoPageAnimationEvent.class, str);
    }

    public static PhotoPageAnimationEvent[] values() {
        return (PhotoPageAnimationEvent[]) $VALUES.clone();
    }
}
