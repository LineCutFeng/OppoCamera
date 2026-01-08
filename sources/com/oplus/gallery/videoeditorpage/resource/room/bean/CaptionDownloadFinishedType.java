package com.oplus.gallery.videoeditorpage.resource.room.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CaptionStyleItem.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionDownloadFinishedType;", "", "(Ljava/lang/String;I)V", "STYLE_DOWNLOAD_FINISHED", "FONT_DOWNLOAD_FINISHED", "NOT_DOWNLOAD", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CaptionDownloadFinishedType extends Enum<CaptionDownloadFinishedType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CaptionDownloadFinishedType[] $VALUES;
    public static final CaptionDownloadFinishedType STYLE_DOWNLOAD_FINISHED = new CaptionDownloadFinishedType("STYLE_DOWNLOAD_FINISHED", 0);
    public static final CaptionDownloadFinishedType FONT_DOWNLOAD_FINISHED = new CaptionDownloadFinishedType("FONT_DOWNLOAD_FINISHED", 1);
    public static final CaptionDownloadFinishedType NOT_DOWNLOAD = new CaptionDownloadFinishedType("NOT_DOWNLOAD", 2);

    private static final /* synthetic */ CaptionDownloadFinishedType[] $values() {
        return new CaptionDownloadFinishedType[]{STYLE_DOWNLOAD_FINISHED, FONT_DOWNLOAD_FINISHED, NOT_DOWNLOAD};
    }

    static {
        CaptionDownloadFinishedType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CaptionDownloadFinishedType(String str, int i) {
    }

    public static EnumEntries<CaptionDownloadFinishedType> getEntries() {
        return $ENTRIES;
    }

    public static CaptionDownloadFinishedType valueOf(String str) {
        return (CaptionDownloadFinishedType) Enum.valueOf(CaptionDownloadFinishedType.class, str);
    }

    public static CaptionDownloadFinishedType[] values() {
        return (CaptionDownloadFinishedType[]) $VALUES.clone();
    }
}
