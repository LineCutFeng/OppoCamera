package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.google.android.material.internal.ViewUtils;
import com.oplus.aiunit.vision.gfi;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSink;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;

/* compiled from: SqliteAbility.kt */
/* loaded from: classes9.dex */
public final class a5l implements pma {
    @Override // com.oplus.aiunit.vision.pma
    public final Cursor a(String str) {
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = str;
        aVar.h = new e93();
        return (Cursor) aVar.a().a();
    }

    public final LinkedHashMap b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(1, new u8j("local_media", "year", GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID, true));
        linkedHashMap.put(2, new u8j("local_media", "month", GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID, true));
        linkedHashMap.put(3, new u8j("local_media", "day", GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID, true));
        linkedHashMap.put(5, new u8j("local_media", "datetaken", GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID, true));
        linkedHashMap.put(9, new u8j("local_media", "datetaken", GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID, true));
        linkedHashMap.put(7, new u8j("local_media", "month", GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID, true));
        linkedHashMap.put(10, new u8j("festival", "festival_name", FFmpegMediaMetadataRetriever.METADATA_KEY_DATE, "day", false));
        linkedHashMap.put(16, new u8j("local_media", "bucket_id", GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID, true));
        linkedHashMap.put(144, new u8j("scan_face", "group_id", "_data", "_data", false));
        linkedHashMap.put(4096, new u8j("scan_label", "scene_id", "_data", "_data", false));
        linkedHashMap.put(160, new u8j("memories_setmap", "set_id", "_data", "_data", false));
        linkedHashMap.put(512, new u8j("geo_route", "country", "gps_key", "gps_key", false));
        linkedHashMap.put(Integer.valueOf((int) ViewUtils.EDGE_TO_EDGE_FLAGS), new u8j("geo_route", NearFieldEvent.BUNDLE_KEY_PROVINCE, "gps_key", "gps_key", false));
        linkedHashMap.put(1024, new u8j("geo_route", NearFieldEvent.BUNDLE_KEY_CITY, "gps_key", "gps_key", false));
        linkedHashMap.put(Integer.valueOf((int) VideoUtils.VIDEO_RESOLUTION_1280), new u8j("geo_route", "district", "gps_key", "gps_key", false));
        linkedHashMap.put(1536, new u8j("geo_route", "street", "gps_key", "gps_key", false));
        linkedHashMap.put(65536, new u8j("ocr_pages_v2", "content", "_data", "_data", false));
        linkedHashMap.put(131072, new u8j("local_media", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID, true));
        linkedHashMap.put(Integer.valueOf((int) CacheDataSink.DEFAULT_BUFFER_SIZE), new u8j("local_media", "mime_type", GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID, true));
        linkedHashMap.put(11, new u8j("local_media", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID, true));
        linkedHashMap.put(1792, new u8j("poi_grid_route", "poi_id", "gps_key", "gps_key", false));
        linkedHashMap.put(1048576, new u8j("scan_caption", CollectionsKt.listOf((Object[]) new String[]{"embedding_content0", "embedding_content1", "embedding_content2", "embedding_content3"}), false, "local_media_table_id", "_id"));
        linkedHashMap.put(3145728, new u8j("local_media", CollectionsKt.listOf((Object[]) new String[]{"media_type", "tagflags"}), true, GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID));
        linkedHashMap.put(2097152, new u8j("local_media", CollectionsKt.listOf((Object[]) new String[]{"width", "height"}), true, GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID));
        return linkedHashMap;
    }
}
