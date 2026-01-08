package com.oplus.gallery.photoeditor.widget;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditorDownloadProgressButton.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/DownloadState;", "", "(Ljava/lang/String;I)V", "STATE_DOWNLOAD_WAIT", "STATE_DOWNLOADING", "STATE_DOWNLOAD_FINISH", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DownloadState extends Enum<DownloadState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DownloadState[] $VALUES;
    public static final DownloadState STATE_DOWNLOAD_WAIT = new DownloadState("STATE_DOWNLOAD_WAIT", 0);
    public static final DownloadState STATE_DOWNLOADING = new DownloadState("STATE_DOWNLOADING", 1);
    public static final DownloadState STATE_DOWNLOAD_FINISH = new DownloadState("STATE_DOWNLOAD_FINISH", 2);

    private static final /* synthetic */ DownloadState[] $values() {
        return new DownloadState[]{STATE_DOWNLOAD_WAIT, STATE_DOWNLOADING, STATE_DOWNLOAD_FINISH};
    }

    static {
        DownloadState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DownloadState(String str, int i) {
    }

    public static EnumEntries<DownloadState> getEntries() {
        return $ENTRIES;
    }

    public static DownloadState valueOf(String str) {
        return (DownloadState) Enum.valueOf(DownloadState.class, str);
    }

    public static DownloadState[] values() {
        return (DownloadState[]) $VALUES.clone();
    }
}
