package com.oplus.gallery.standard_lib.file;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: UriType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/standard_lib/file/UriType;", "", "(Ljava/lang/String;I)V", "MEDIA_URI", "CONTENT_URI", "FILE_URI", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class UriType extends Enum<UriType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UriType[] $VALUES;
    public static final UriType MEDIA_URI = new UriType("MEDIA_URI", 0);
    public static final UriType CONTENT_URI = new UriType("CONTENT_URI", 1);
    public static final UriType FILE_URI = new UriType("FILE_URI", 2);

    private static final /* synthetic */ UriType[] $values() {
        return new UriType[]{MEDIA_URI, CONTENT_URI, FILE_URI};
    }

    static {
        UriType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private UriType(String str, int i) {
    }

    public static EnumEntries<UriType> getEntries() {
        return $ENTRIES;
    }

    public static UriType valueOf(String str) {
        return (UriType) Enum.valueOf(UriType.class, str);
    }

    public static UriType[] values() {
        return (UriType[]) $VALUES.clone();
    }
}
