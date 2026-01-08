package com.oplus.gallery.standard_lib.codec.videoframe;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: VideoThumbnailDecoderUtils.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/videoframe/DecoderVendor;", "", "(Ljava/lang/String;I)V", "SYSTEM", "TBL", "MEICAM", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DecoderVendor extends Enum<DecoderVendor> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DecoderVendor[] $VALUES;
    public static final DecoderVendor SYSTEM = new DecoderVendor("SYSTEM", 0);
    public static final DecoderVendor TBL = new DecoderVendor("TBL", 1);
    public static final DecoderVendor MEICAM = new DecoderVendor("MEICAM", 2);

    private static final /* synthetic */ DecoderVendor[] $values() {
        return new DecoderVendor[]{SYSTEM, TBL, MEICAM};
    }

    static {
        DecoderVendor[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DecoderVendor(String str, int i) {
    }

    public static EnumEntries<DecoderVendor> getEntries() {
        return $ENTRIES;
    }

    public static DecoderVendor valueOf(String str) {
        return (DecoderVendor) Enum.valueOf(DecoderVendor.class, str);
    }

    public static DecoderVendor[] values() {
        return (DecoderVendor[]) $VALUES.clone();
    }
}
