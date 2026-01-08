package com.oplus.gallery.photoeditor.editingvvm.olive;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OLiveSlowMotionState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/OLiveSlowMotionState;", "", "(Ljava/lang/String;I)V", "CLOSED", "OPENING", "OPEN", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OLiveSlowMotionState extends Enum<OLiveSlowMotionState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OLiveSlowMotionState[] $VALUES;
    public static final OLiveSlowMotionState CLOSED = new OLiveSlowMotionState("CLOSED", 0);
    public static final OLiveSlowMotionState OPENING = new OLiveSlowMotionState("OPENING", 1);
    public static final OLiveSlowMotionState OPEN = new OLiveSlowMotionState("OPEN", 2);

    private static final /* synthetic */ OLiveSlowMotionState[] $values() {
        return new OLiveSlowMotionState[]{CLOSED, OPENING, OPEN};
    }

    static {
        OLiveSlowMotionState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OLiveSlowMotionState(String str, int i) {
    }

    public static EnumEntries<OLiveSlowMotionState> getEntries() {
        return $ENTRIES;
    }

    public static OLiveSlowMotionState valueOf(String str) {
        return (OLiveSlowMotionState) Enum.valueOf(OLiveSlowMotionState.class, str);
    }

    public static OLiveSlowMotionState[] values() {
        return (OLiveSlowMotionState[]) $VALUES.clone();
    }
}
