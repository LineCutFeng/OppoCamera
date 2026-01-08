package com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OliveProductTracker.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/OLiveFileStatus;", "", "status", "", "(Ljava/lang/String;II)V", "getStatus", "()I", "LOCAL_FILE", "SLIM_FILE", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OLiveFileStatus extends Enum<OLiveFileStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OLiveFileStatus[] $VALUES;
    public static final OLiveFileStatus LOCAL_FILE = new OLiveFileStatus("LOCAL_FILE", 0, 0);
    public static final OLiveFileStatus SLIM_FILE = new OLiveFileStatus("SLIM_FILE", 1, 1);
    private final int status;

    private static final /* synthetic */ OLiveFileStatus[] $values() {
        return new OLiveFileStatus[]{LOCAL_FILE, SLIM_FILE};
    }

    static {
        OLiveFileStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OLiveFileStatus(String str, int i, int i2) {
        this.status = i2;
    }

    public static EnumEntries<OLiveFileStatus> getEntries() {
        return $ENTRIES;
    }

    public static OLiveFileStatus valueOf(String str) {
        return (OLiveFileStatus) Enum.valueOf(OLiveFileStatus.class, str);
    }

    public static OLiveFileStatus[] values() {
        return (OLiveFileStatus[]) $VALUES.clone();
    }

    public final int getStatus() {
        return this.status;
    }
}
