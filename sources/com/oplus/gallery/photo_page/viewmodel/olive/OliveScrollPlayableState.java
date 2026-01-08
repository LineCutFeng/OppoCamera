package com.oplus.gallery.photo_page.viewmodel.olive;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OliveScrollPlayableState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/olive/OliveScrollPlayableState;", "", "(Ljava/lang/String;I)V", "NONE", "CAN_PLAY", "CANNOT_PLAY", "PLAYED", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OliveScrollPlayableState extends Enum<OliveScrollPlayableState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OliveScrollPlayableState[] $VALUES;
    public static final OliveScrollPlayableState NONE = new OliveScrollPlayableState("NONE", 0);
    public static final OliveScrollPlayableState CAN_PLAY = new OliveScrollPlayableState("CAN_PLAY", 1);
    public static final OliveScrollPlayableState CANNOT_PLAY = new OliveScrollPlayableState("CANNOT_PLAY", 2);
    public static final OliveScrollPlayableState PLAYED = new OliveScrollPlayableState("PLAYED", 3);

    private static final /* synthetic */ OliveScrollPlayableState[] $values() {
        return new OliveScrollPlayableState[]{NONE, CAN_PLAY, CANNOT_PLAY, PLAYED};
    }

    static {
        OliveScrollPlayableState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OliveScrollPlayableState(String str, int i) {
    }

    public static EnumEntries<OliveScrollPlayableState> getEntries() {
        return $ENTRIES;
    }

    public static OliveScrollPlayableState valueOf(String str) {
        return (OliveScrollPlayableState) Enum.valueOf(OliveScrollPlayableState.class, str);
    }

    public static OliveScrollPlayableState[] values() {
        return (OliveScrollPlayableState[]) $VALUES.clone();
    }
}
