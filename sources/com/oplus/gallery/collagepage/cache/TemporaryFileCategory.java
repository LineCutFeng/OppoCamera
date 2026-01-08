package com.oplus.gallery.collagepage.cache;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CollageCacheManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/collagepage/cache/TemporaryFileCategory;", "", "(Ljava/lang/String;I)V", "Transcode", "Popout", "Extract", "Export", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class TemporaryFileCategory extends Enum<TemporaryFileCategory> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TemporaryFileCategory[] $VALUES;
    public static final TemporaryFileCategory Transcode = new TemporaryFileCategory("Transcode", 0);
    public static final TemporaryFileCategory Popout = new TemporaryFileCategory("Popout", 1);
    public static final TemporaryFileCategory Extract = new TemporaryFileCategory("Extract", 2);
    public static final TemporaryFileCategory Export = new TemporaryFileCategory("Export", 3);

    private static final /* synthetic */ TemporaryFileCategory[] $values() {
        return new TemporaryFileCategory[]{Transcode, Popout, Extract, Export};
    }

    static {
        TemporaryFileCategory[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TemporaryFileCategory(String str, int i) {
    }

    public static EnumEntries<TemporaryFileCategory> getEntries() {
        return $ENTRIES;
    }

    public static TemporaryFileCategory valueOf(String str) {
        return (TemporaryFileCategory) Enum.valueOf(TemporaryFileCategory.class, str);
    }

    public static TemporaryFileCategory[] values() {
        return (TemporaryFileCategory[]) $VALUES.clone();
    }
}
