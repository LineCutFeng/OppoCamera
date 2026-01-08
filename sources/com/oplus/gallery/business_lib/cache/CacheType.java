package com.oplus.gallery.business_lib.cache;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: MediaCacheKey.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Deprecated(message = "过时了，后续不对业务开放，仅业务内部使用，待改造", replaceWith = @ReplaceWith(expression = "使用缓存能力 ICachingAbility 替代", imports = {}))
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/business_lib/cache/CacheType;", "", "(Ljava/lang/String;I)V", "IMAGE_BLOB_CACHE", "SCREEN_NAIL_BLOB_CACHE", "FACE_BLOB_CACHE", "TILE_BLOB_CACHE", "TILE_YUV_BLOB_CACHE", "IMAGE_EXTEND_BLOB_CACHE", "LIFT_AND_SHIFT_BLOB_CACHE", "GROUP_PHOTO_FACE_BLOB_CACHE", "OLIVE_CONTENT_INFO_CACHE", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CacheType extends Enum<CacheType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CacheType[] $VALUES;
    public static final CacheType IMAGE_BLOB_CACHE = new CacheType("IMAGE_BLOB_CACHE", 0);
    public static final CacheType SCREEN_NAIL_BLOB_CACHE = new CacheType("SCREEN_NAIL_BLOB_CACHE", 1);
    public static final CacheType FACE_BLOB_CACHE = new CacheType("FACE_BLOB_CACHE", 2);
    public static final CacheType TILE_BLOB_CACHE = new CacheType("TILE_BLOB_CACHE", 3);
    public static final CacheType TILE_YUV_BLOB_CACHE = new CacheType("TILE_YUV_BLOB_CACHE", 4);
    public static final CacheType IMAGE_EXTEND_BLOB_CACHE = new CacheType("IMAGE_EXTEND_BLOB_CACHE", 5);
    public static final CacheType LIFT_AND_SHIFT_BLOB_CACHE = new CacheType("LIFT_AND_SHIFT_BLOB_CACHE", 6);
    public static final CacheType GROUP_PHOTO_FACE_BLOB_CACHE = new CacheType("GROUP_PHOTO_FACE_BLOB_CACHE", 7);
    public static final CacheType OLIVE_CONTENT_INFO_CACHE = new CacheType("OLIVE_CONTENT_INFO_CACHE", 8);

    private static final /* synthetic */ CacheType[] $values() {
        return new CacheType[]{IMAGE_BLOB_CACHE, SCREEN_NAIL_BLOB_CACHE, FACE_BLOB_CACHE, TILE_BLOB_CACHE, TILE_YUV_BLOB_CACHE, IMAGE_EXTEND_BLOB_CACHE, LIFT_AND_SHIFT_BLOB_CACHE, GROUP_PHOTO_FACE_BLOB_CACHE, OLIVE_CONTENT_INFO_CACHE};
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
