package com.oplus.gallery.standard_lib.codec.drawable;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IHdrMetadataPack.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/drawable/HdrImageType;", "", "tagFlag", "", "(Ljava/lang/String;IJ)V", "getTagFlag", "()J", "LHDR", "UHDR", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HdrImageType extends Enum<HdrImageType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HdrImageType[] $VALUES;
    public static final HdrImageType LHDR = new HdrImageType("LHDR", 0, 262144);
    public static final HdrImageType UHDR = new HdrImageType("UHDR", 1, 2097152);
    private final long tagFlag;

    private static final /* synthetic */ HdrImageType[] $values() {
        return new HdrImageType[]{LHDR, UHDR};
    }

    static {
        HdrImageType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private HdrImageType(String str, int i, long j) {
        this.tagFlag = j;
    }

    public static EnumEntries<HdrImageType> getEntries() {
        return $ENTRIES;
    }

    public static HdrImageType valueOf(String str) {
        return (HdrImageType) Enum.valueOf(HdrImageType.class, str);
    }

    public static HdrImageType[] values() {
        return (HdrImageType[]) $VALUES.clone();
    }

    public final long getTagFlag() {
        return this.tagFlag;
    }
}
