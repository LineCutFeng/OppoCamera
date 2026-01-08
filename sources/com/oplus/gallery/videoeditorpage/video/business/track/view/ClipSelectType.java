package com.oplus.gallery.videoeditorpage.video.business.track.view;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ClipSelectType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/track/view/ClipSelectType;", "", "(Ljava/lang/String;I)V", "NONE", "WEAK", "STRONG", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ClipSelectType extends Enum<ClipSelectType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClipSelectType[] $VALUES;
    public static final ClipSelectType NONE = new ClipSelectType("NONE", 0);
    public static final ClipSelectType WEAK = new ClipSelectType("WEAK", 1);
    public static final ClipSelectType STRONG = new ClipSelectType("STRONG", 2);

    private static final /* synthetic */ ClipSelectType[] $values() {
        return new ClipSelectType[]{NONE, WEAK, STRONG};
    }

    static {
        ClipSelectType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ClipSelectType(String str, int i) {
    }

    public static EnumEntries<ClipSelectType> getEntries() {
        return $ENTRIES;
    }

    public static ClipSelectType valueOf(String str) {
        return (ClipSelectType) Enum.valueOf(ClipSelectType.class, str);
    }

    public static ClipSelectType[] values() {
        return (ClipSelectType[]) $VALUES.clone();
    }
}
