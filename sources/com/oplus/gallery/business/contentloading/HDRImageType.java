package com.oplus.gallery.business.contentloading;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ContentLoader.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business/contentloading/HDRImageType;", "", "(Ljava/lang/String;I)V", "LHDR", "UHDR", "NONE", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class HDRImageType extends Enum<HDRImageType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HDRImageType[] $VALUES;
    public static final HDRImageType LHDR = new HDRImageType("LHDR", 0);
    public static final HDRImageType UHDR = new HDRImageType("UHDR", 1);
    public static final HDRImageType NONE = new HDRImageType("NONE", 2);

    private static final /* synthetic */ HDRImageType[] $values() {
        return new HDRImageType[]{LHDR, UHDR, NONE};
    }

    static {
        HDRImageType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private HDRImageType(String str, int i) {
    }

    public static EnumEntries<HDRImageType> getEntries() {
        return $ENTRIES;
    }

    public static HDRImageType valueOf(String str) {
        return (HDRImageType) Enum.valueOf(HDRImageType.class, str);
    }

    public static HDRImageType[] values() {
        return (HDRImageType[]) $VALUES.clone();
    }
}
