package com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OliveProductTracker.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/OLiveFileFormat;", "", "format", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getFormat", "()Ljava/lang/String;", "JPEG", "HEIF", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OLiveFileFormat extends Enum<OLiveFileFormat> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OLiveFileFormat[] $VALUES;
    private final String format;
    public static final OLiveFileFormat JPEG = new OLiveFileFormat("JPEG", 0, "JPEG");
    public static final OLiveFileFormat HEIF = new OLiveFileFormat("HEIF", 1, "HEIF");

    private static final /* synthetic */ OLiveFileFormat[] $values() {
        return new OLiveFileFormat[]{JPEG, HEIF};
    }

    static {
        OLiveFileFormat[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OLiveFileFormat(String str, int i, String str2) {
        this.format = str2;
    }

    public static EnumEntries<OLiveFileFormat> getEntries() {
        return $ENTRIES;
    }

    public static OLiveFileFormat valueOf(String str) {
        return (OLiveFileFormat) Enum.valueOf(OLiveFileFormat.class, str);
    }

    public static OLiveFileFormat[] values() {
        return (OLiveFileFormat[]) $VALUES.clone();
    }

    public final String getFormat() {
        return this.format;
    }
}
