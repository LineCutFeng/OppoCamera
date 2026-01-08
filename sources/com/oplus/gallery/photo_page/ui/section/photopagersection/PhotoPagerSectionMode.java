package com.oplus.gallery.photo_page.ui.section.photopagersection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PhotoPagerSectionModeManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoPagerSectionMode;", "", "(Ljava/lang/String;I)V", "SINGLE", "MULTIPLE", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PhotoPagerSectionMode extends Enum<PhotoPagerSectionMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhotoPagerSectionMode[] $VALUES;
    public static final PhotoPagerSectionMode SINGLE = new PhotoPagerSectionMode("SINGLE", 0);
    public static final PhotoPagerSectionMode MULTIPLE = new PhotoPagerSectionMode("MULTIPLE", 1);

    private static final /* synthetic */ PhotoPagerSectionMode[] $values() {
        return new PhotoPagerSectionMode[]{SINGLE, MULTIPLE};
    }

    static {
        PhotoPagerSectionMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PhotoPagerSectionMode(String str, int i) {
    }

    public static EnumEntries<PhotoPagerSectionMode> getEntries() {
        return $ENTRIES;
    }

    public static PhotoPagerSectionMode valueOf(String str) {
        return (PhotoPagerSectionMode) Enum.valueOf(PhotoPagerSectionMode.class, str);
    }

    public static PhotoPagerSectionMode[] values() {
        return (PhotoPagerSectionMode[]) $VALUES.clone();
    }
}
