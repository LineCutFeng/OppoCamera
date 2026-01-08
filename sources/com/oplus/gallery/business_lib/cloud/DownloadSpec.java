package com.oplus.gallery.business_lib.cloud;

import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DownloadSpec.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u0004\u0018\u00010\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/business_lib/cloud/DownloadSpec;", "", "isOrigin", "", "thumbSize", "", "localFileStatus", "(Ljava/lang/String;IZII)V", "()Z", "getLocalFileStatus", "()I", "getThumbSize", "getNext", "THUMB", "COMPRESSED", "ORIGIN", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DownloadSpec extends Enum<DownloadSpec> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DownloadSpec[] $VALUES;
    private final boolean isOrigin;
    private final int localFileStatus;
    private final int thumbSize;
    public static final DownloadSpec THUMB = new DownloadSpec("THUMB", 0, false, 360, 2);
    public static final DownloadSpec COMPRESSED = new DownloadSpec("COMPRESSED", 1, false, VideoUtils.VIDEO_RESOLUTION_1440, 4);
    public static final DownloadSpec ORIGIN = new DownloadSpec("ORIGIN", 2, true, -1, 8);

    private static final /* synthetic */ DownloadSpec[] $values() {
        return new DownloadSpec[]{THUMB, COMPRESSED, ORIGIN};
    }

    static {
        DownloadSpec[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DownloadSpec(String str, int i, boolean z, int i2, int i3) {
        this.isOrigin = z;
        this.thumbSize = i2;
        this.localFileStatus = i3;
    }

    public static EnumEntries<DownloadSpec> getEntries() {
        return $ENTRIES;
    }

    public static DownloadSpec valueOf(String str) {
        return (DownloadSpec) Enum.valueOf(DownloadSpec.class, str);
    }

    public static DownloadSpec[] values() {
        return (DownloadSpec[]) $VALUES.clone();
    }

    public final int getLocalFileStatus() {
        return this.localFileStatus;
    }

    public final DownloadSpec getNext() {
        int ordinal = ordinal();
        DownloadSpec[] values = values();
        if (ordinal == values.length - 1) {
            return null;
        }
        return values[ordinal + 1];
    }

    public final int getThumbSize() {
        return this.thumbSize;
    }

    public final boolean isOrigin() {
        return this.isOrigin;
    }
}
