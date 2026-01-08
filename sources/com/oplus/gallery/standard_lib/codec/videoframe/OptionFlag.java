package com.oplus.gallery.standard_lib.codec.videoframe;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: VideoThumbnailDecoder.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/videoframe/OptionFlag;", "", "(Ljava/lang/String;I)V", "OPTION_PREVIOUS_SYNC", "OPTION_NEXT_SYNC", "OPTION_CLOSEST_SYNC", "OPTION_CLOSEST", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OptionFlag extends Enum<OptionFlag> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OptionFlag[] $VALUES;
    public static final OptionFlag OPTION_PREVIOUS_SYNC = new OptionFlag("OPTION_PREVIOUS_SYNC", 0);
    public static final OptionFlag OPTION_NEXT_SYNC = new OptionFlag("OPTION_NEXT_SYNC", 1);
    public static final OptionFlag OPTION_CLOSEST_SYNC = new OptionFlag("OPTION_CLOSEST_SYNC", 2);
    public static final OptionFlag OPTION_CLOSEST = new OptionFlag("OPTION_CLOSEST", 3);

    private static final /* synthetic */ OptionFlag[] $values() {
        return new OptionFlag[]{OPTION_PREVIOUS_SYNC, OPTION_NEXT_SYNC, OPTION_CLOSEST_SYNC, OPTION_CLOSEST};
    }

    static {
        OptionFlag[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OptionFlag(String str, int i) {
    }

    public static EnumEntries<OptionFlag> getEntries() {
        return $ENTRIES;
    }

    public static OptionFlag valueOf(String str) {
        return (OptionFlag) Enum.valueOf(OptionFlag.class, str);
    }

    public static OptionFlag[] values() {
        return (OptionFlag[]) $VALUES.clone();
    }
}
