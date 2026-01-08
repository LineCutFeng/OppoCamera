package com.oplus.gallery.videoeditorpage.video.business.caption;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CaptionOperationListener.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/CaptionDialogState;", "", "(Ljava/lang/String;I)V", "FINISHED", "DISMISSED", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CaptionDialogState extends Enum<CaptionDialogState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CaptionDialogState[] $VALUES;
    public static final CaptionDialogState FINISHED = new CaptionDialogState("FINISHED", 0);
    public static final CaptionDialogState DISMISSED = new CaptionDialogState("DISMISSED", 1);

    private static final /* synthetic */ CaptionDialogState[] $values() {
        return new CaptionDialogState[]{FINISHED, DISMISSED};
    }

    static {
        CaptionDialogState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CaptionDialogState(String str, int i) {
    }

    public static EnumEntries<CaptionDialogState> getEntries() {
        return $ENTRIES;
    }

    public static CaptionDialogState valueOf(String str) {
        return (CaptionDialogState) Enum.valueOf(CaptionDialogState.class, str);
    }

    public static CaptionDialogState[] values() {
        return (CaptionDialogState[]) $VALUES.clone();
    }
}
