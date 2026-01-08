package com.oplus.gallery.standard_lib.codec.videoframe;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: VideoThumbnailDecoderUtils.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/videoframe/DecoderType;", "", "(Ljava/lang/String;I)V", "SOFT", "HARD", "HARD_WITH_DOLBY_GPU", "HARD_WITH_DOLBY_GPU_P010", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DecoderType extends Enum<DecoderType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DecoderType[] $VALUES;
    public static final DecoderType SOFT = new DecoderType("SOFT", 0);
    public static final DecoderType HARD = new DecoderType("HARD", 1);
    public static final DecoderType HARD_WITH_DOLBY_GPU = new DecoderType("HARD_WITH_DOLBY_GPU", 2);
    public static final DecoderType HARD_WITH_DOLBY_GPU_P010 = new DecoderType("HARD_WITH_DOLBY_GPU_P010", 3);

    private static final /* synthetic */ DecoderType[] $values() {
        return new DecoderType[]{SOFT, HARD, HARD_WITH_DOLBY_GPU, HARD_WITH_DOLBY_GPU_P010};
    }

    static {
        DecoderType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DecoderType(String str, int i) {
    }

    public static EnumEntries<DecoderType> getEntries() {
        return $ENTRIES;
    }

    public static DecoderType valueOf(String str) {
        return (DecoderType) Enum.valueOf(DecoderType.class, str);
    }

    public static DecoderType[] values() {
        return (DecoderType[]) $VALUES.clone();
    }
}
