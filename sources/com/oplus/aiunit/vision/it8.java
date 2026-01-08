package com.oplus.aiunit.vision;

import android.provider.BaseColumns;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.HashSet;
import kotlin.collections.SetsKt;

/* compiled from: GalleryStore.java */
/* loaded from: classes9.dex */
public class it8 {

    /* compiled from: GalleryStore.java */
    /* loaded from: classes9.dex */
    public static class a extends b {
        public static final HashSet<String> b = SetsKt.hashSetOf("_global_id", "_file_id", "cloud_size", "cloud_width", "cloud_height", "_file_md5_changed", "_upload_data", "_file_download_status", "_file_upload_status", "_operation", "_start_sync_time", "_sync_percent", "_latest_file_usage_time", "local_file_status", "_is_support_compressed", "_auto_download_origin", "_sys_version", "_file_check_payload");
    }

    /* compiled from: GalleryStore.java */
    /* loaded from: classes9.dex */
    public static class b implements BaseColumns {

        /* renamed from: a  reason: collision with root package name */
        public static final HashSet<String> f5627a = SetsKt.hashSetOf(GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "datetaken", "mime_type", "title", "description", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, "orientation", "latitude", "longitude", "bucket_id", GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, "duration", "resolution", "media_type", "width", "height", "is_pending", "primary_directory", "secondary_directory", "relative_path", GalleryOpenProvider.COLUMN_VOLUME_NAME, "cshot_id", "is_trashed", "date_recycled", "_original_data");
    }

    /* compiled from: GalleryStore.java */
    /* loaded from: classes9.dex */
    public static class c extends b {
        public static final HashSet<String> b = SetsKt.hashSetOf("invalid", "tagflags", "sync_status", "is_favorite", "gps_key", "media_score", "year", "month", "day", "bit_format", "scan_error", "card_case_type", "quality_score", "quality_version", "crop_rect", "crop_rect_version", "codec_type", "operation_time", "ext_tag_flags", "scan_state", "is_recycle_data_updated", "extra_msg");
    }
}
