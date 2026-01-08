package com.oplus.gallery.foundation.tracing.constant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PictureDecodeTrackConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"com/oplus/gallery/foundation/tracing/constant/PictureDecodeTrackConstant$PictureDecodeStatus", "", "Lcom/oplus/gallery/foundation/tracing/constant/PictureDecodeTrackConstant$PictureDecodeStatus;", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "NORMAL", "DAMAGE", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PictureDecodeTrackConstant$PictureDecodeStatus extends Enum<PictureDecodeTrackConstant$PictureDecodeStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PictureDecodeTrackConstant$PictureDecodeStatus[] $VALUES;
    private final int value;
    public static final PictureDecodeTrackConstant$PictureDecodeStatus NORMAL = new PictureDecodeTrackConstant$PictureDecodeStatus("NORMAL", 0, 0);
    public static final PictureDecodeTrackConstant$PictureDecodeStatus DAMAGE = new PictureDecodeTrackConstant$PictureDecodeStatus("DAMAGE", 1, 1);

    private static final /* synthetic */ PictureDecodeTrackConstant$PictureDecodeStatus[] $values() {
        return new PictureDecodeTrackConstant$PictureDecodeStatus[]{NORMAL, DAMAGE};
    }

    static {
        PictureDecodeTrackConstant$PictureDecodeStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PictureDecodeTrackConstant$PictureDecodeStatus(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<PictureDecodeTrackConstant$PictureDecodeStatus> getEntries() {
        return $ENTRIES;
    }

    public static PictureDecodeTrackConstant$PictureDecodeStatus valueOf(String str) {
        return (PictureDecodeTrackConstant$PictureDecodeStatus) Enum.valueOf(PictureDecodeTrackConstant$PictureDecodeStatus.class, str);
    }

    public static PictureDecodeTrackConstant$PictureDecodeStatus[] values() {
        return (PictureDecodeTrackConstant$PictureDecodeStatus[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
