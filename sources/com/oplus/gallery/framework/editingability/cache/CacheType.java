package com.oplus.gallery.framework.editingability.cache;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IMediaCache.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/editingability/cache/CacheType;", "", "(Ljava/lang/String;I)V", "RAM", "DISK", "GPU", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CacheType extends Enum<CacheType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CacheType[] $VALUES;
    public static final CacheType RAM = new CacheType("RAM", 0);
    public static final CacheType DISK = new CacheType("DISK", 1);
    public static final CacheType GPU = new CacheType("GPU", 2);

    private static final /* synthetic */ CacheType[] $values() {
        return new CacheType[]{RAM, DISK, GPU};
    }

    static {
        CacheType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CacheType(String str, int i) {
    }

    public static EnumEntries<CacheType> getEntries() {
        return $ENTRIES;
    }

    public static CacheType valueOf(String str) {
        return (CacheType) Enum.valueOf(CacheType.class, str);
    }

    public static CacheType[] values() {
        return (CacheType[]) $VALUES.clone();
    }
}
