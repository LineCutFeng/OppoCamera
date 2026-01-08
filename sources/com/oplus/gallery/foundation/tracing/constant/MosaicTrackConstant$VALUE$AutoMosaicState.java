package com.oplus.gallery.foundation.tracing.constant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MosaicTrackConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"com/oplus/gallery/foundation/tracing/constant/MosaicTrackConstant$VALUE$AutoMosaicState", "", "Lcom/oplus/gallery/foundation/tracing/constant/MosaicTrackConstant$VALUE$AutoMosaicState;", "", "state", "Ljava/lang/String;", "getState", "()Ljava/lang/String;", "setState", "(Ljava/lang/String;)V", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "STATE_INVISIBLE", "STATE_VISIBLE_AND_SELECTED", "STATE_VISIBLE_AND_UNSELECTED", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MosaicTrackConstant$VALUE$AutoMosaicState extends Enum<MosaicTrackConstant$VALUE$AutoMosaicState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MosaicTrackConstant$VALUE$AutoMosaicState[] $VALUES;
    public static final MosaicTrackConstant$VALUE$AutoMosaicState STATE_INVISIBLE = new MosaicTrackConstant$VALUE$AutoMosaicState("STATE_INVISIBLE", 0, "1");
    public static final MosaicTrackConstant$VALUE$AutoMosaicState STATE_VISIBLE_AND_SELECTED = new MosaicTrackConstant$VALUE$AutoMosaicState("STATE_VISIBLE_AND_SELECTED", 1, "2");
    public static final MosaicTrackConstant$VALUE$AutoMosaicState STATE_VISIBLE_AND_UNSELECTED = new MosaicTrackConstant$VALUE$AutoMosaicState("STATE_VISIBLE_AND_UNSELECTED", 2, "3");
    private String state;

    private static final /* synthetic */ MosaicTrackConstant$VALUE$AutoMosaicState[] $values() {
        return new MosaicTrackConstant$VALUE$AutoMosaicState[]{STATE_INVISIBLE, STATE_VISIBLE_AND_SELECTED, STATE_VISIBLE_AND_UNSELECTED};
    }

    static {
        MosaicTrackConstant$VALUE$AutoMosaicState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MosaicTrackConstant$VALUE$AutoMosaicState(String str, int i, String str2) {
        this.state = str2;
    }

    public static EnumEntries<MosaicTrackConstant$VALUE$AutoMosaicState> getEntries() {
        return $ENTRIES;
    }

    public static MosaicTrackConstant$VALUE$AutoMosaicState valueOf(String str) {
        return (MosaicTrackConstant$VALUE$AutoMosaicState) Enum.valueOf(MosaicTrackConstant$VALUE$AutoMosaicState.class, str);
    }

    public static MosaicTrackConstant$VALUE$AutoMosaicState[] values() {
        return (MosaicTrackConstant$VALUE$AutoMosaicState[]) $VALUES.clone();
    }

    public final String getState() {
        return this.state;
    }

    public final void setState(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.state = str;
    }
}
