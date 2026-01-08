package com.oplus.gallery.foundation.codec;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CompressQuality.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/codec/CompressQuality;", "", "(Ljava/lang/String;I)V", "LOSSLESS", "HIGH_QUALITY", "MIDDLE_QUALITY", "LOW_QUALITY", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CompressQuality extends Enum<CompressQuality> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CompressQuality[] $VALUES;
    public static final CompressQuality LOSSLESS = new CompressQuality("LOSSLESS", 0);
    public static final CompressQuality HIGH_QUALITY = new CompressQuality("HIGH_QUALITY", 1);
    public static final CompressQuality MIDDLE_QUALITY = new CompressQuality("MIDDLE_QUALITY", 2);
    public static final CompressQuality LOW_QUALITY = new CompressQuality("LOW_QUALITY", 3);

    private static final /* synthetic */ CompressQuality[] $values() {
        return new CompressQuality[]{LOSSLESS, HIGH_QUALITY, MIDDLE_QUALITY, LOW_QUALITY};
    }

    static {
        CompressQuality[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CompressQuality(String str, int i) {
    }

    public static EnumEntries<CompressQuality> getEntries() {
        return $ENTRIES;
    }

    public static CompressQuality valueOf(String str) {
        return (CompressQuality) Enum.valueOf(CompressQuality.class, str);
    }

    public static CompressQuality[] values() {
        return (CompressQuality[]) $VALUES.clone();
    }
}
