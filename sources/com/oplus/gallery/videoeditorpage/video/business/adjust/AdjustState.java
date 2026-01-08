package com.oplus.gallery.videoeditorpage.video.business.adjust;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AdjustAttr.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/adjust/AdjustState;", "", "(Ljava/lang/String;I)V", "DISABLE", "ENABLE", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AdjustState extends Enum<AdjustState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdjustState[] $VALUES;
    public static final AdjustState DISABLE = new AdjustState("DISABLE", 0);
    public static final AdjustState ENABLE = new AdjustState("ENABLE", 1);

    private static final /* synthetic */ AdjustState[] $values() {
        return new AdjustState[]{DISABLE, ENABLE};
    }

    static {
        AdjustState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AdjustState(String str, int i) {
    }

    public static EnumEntries<AdjustState> getEntries() {
        return $ENTRIES;
    }

    public static AdjustState valueOf(String str) {
        return (AdjustState) Enum.valueOf(AdjustState.class, str);
    }

    public static AdjustState[] values() {
        return (AdjustState[]) $VALUES.clone();
    }
}
