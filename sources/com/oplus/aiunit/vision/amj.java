package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import com.videoeditor.requestconverter.utils.UriUtils;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchSuggestionProviderUtil.kt */
/* loaded from: classes8.dex */
public final class amj {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f1993a = Uri.parse(UriUtils.CONTENT_PREFIX + GalleryOpenProvider.SUGGESTION_PROVIDER_AUTHORITY);
    @JvmField
    public static final Uri b = qt8.a();
    @JvmField
    public static final Uri c = ot8.a();
    @JvmField
    public static final Uri d = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    @JvmField
    public static final Uri e = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
    @JvmField
    public static final Uri f = Uri.parse("content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider/suggestions");
    @JvmField
    public static final Uri g = Uri.parse("content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider/backgroundcollect");
    @JvmField
    public static final Uri h = kt8.a();
    @JvmField
    public static final Uri i = wq4.a();
    @JvmField
    public static final Uri j = Uri.parse("content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider/backgroundcollectcomplete");
    @JvmField
    public static final Uri k = Uri.parse("content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider/recommendcacheupdatecomplete");
    @JvmField
    public static final Uri l = Uri.parse("content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider/recommendcaching/sdmount");
    @JvmField
    public static final Uri m = Uri.parse("content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider/downloadwhitelist");
    @JvmField
    public static final Uri n = Uri.parse("content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider/recommendcaching/locale");
    @JvmField
    public static final Uri o = Uri.parse(UriUtils.CONTENT_PREFIX + SmartOpenProvider.AUTHORITY + "/keywordcache/external");
    @JvmField
    public static final String p = GalleryOpenProvider.QUERY_RECOMMEND_YEAR;
    @JvmField
    public static final String q = GalleryOpenProvider.QUERY_RECOMMEND_FESTIVAL;
    @JvmField
    public static final String r = GalleryOpenProvider.QUERY_RECOMMEND_MONTH;
    @JvmField
    public static final String s = "recommend/filter/time";
    @JvmField
    public static final String t = "recommend/location";
    @JvmField
    public static final String u = "recommend/filter/location";
    @JvmField
    public static final String v = "recommend/memories";
    @JvmField
    public static final String w = "recommend/person";
    @JvmField
    public static final String x = "recommend/label";
    @JvmField
    public static final String y = "recommend/filter/label";
    @JvmField
    public static final String z = "recommend/filter/guidelabel";
    @JvmField
    public static final String A = "recommend/filter/person";
    @JvmField
    public static final String B = "recommend/filter/ocr";
    @JvmField
    public static final String C = "recommend/filter/filename";
    @JvmField
    public static final String D = "recommend/filter/album";
    @JvmField
    public static final String E = "recommend/filter/memories";
    @JvmField
    public static final String F = GalleryOpenProvider.QUERY_RECOMMEND_RECENTLY_ADDED;
    @JvmField
    public static final String G = "recommend/filter/multilabel";
    @JvmField
    public static final String H = "recommend/cache";
    @JvmField
    public static final String I = "all/dimensions";
    @JvmField
    public static final String J = "scene_id";
    @JvmField
    public static final String K = GalleryOpenProvider.COLUMN_COUNT;
    @JvmField
    public static final String L = "name";
    @JvmField
    public static final String M = GalleryOpenProvider.COLUMN_MEMORIES_ID;
    @JvmField
    public static final String N = GalleryOpenProvider.COLUMN_MEMORIES_SUB_TITLE;
    @JvmField
    public static final String O = "datetaken";
    @JvmField
    public static final String P = "_id";
    @JvmField
    public static final String Q = GalleryOpenProvider.COLUMN_EXTRA_NAMES;
    @JvmField
    public static final String R = "cache";
    @JvmField
    public static final String S = "media_type";
    @JvmField
    public static final String T = "input";
    @JvmField
    public static final String U = "keyword";
    @JvmField
    public static final String V = "label_id";
    @JvmField
    public static final String W = "ocr";
    @JvmField
    public static final String X = GalleryOpenProvider.FORCE_QUERY;
    @JvmField
    public static final String Y = "keyword";
    @JvmField
    public static final String Z = "slot-filter";
    @JvmField
    public static final String a0 = "locationType";
    @JvmField
    public static final String b0 = "groupId";
    @JvmField
    public static final String c0 = "bucketId";
    @JvmField
    public static final String d0 = GalleryOpenProvider.MEMORY_ID;
    @JvmField
    public static final String e0 = "_id";
    @JvmField
    public static final String f0 = GalleryOpenProvider.COLUMN_COVER_ID;
    @JvmField
    public static final String g0 = "cover_gallery_id";
    @JvmField
    public static final String h0 = "cover_memories_id";
    @JvmField
    public static final String i0 = "cover_person_id";
    @JvmField
    public static final String j0 = "name";
    @JvmField
    public static final String k0 = "result_list";
    @JvmField
    public static final String l0 = GalleryOpenProvider.COLUMN_COUNT;
    @JvmField
    public static final String m0 = "gallery_count";
    @JvmField
    public static final String n0 = GalleryOpenProvider.COLUMN_ID_LIST;
    @JvmField
    public static final String o0 = "gallery_id_list";
    @JvmField
    public static final String p0 = "type";
    @JvmField
    public static final String q0 = "album_type";
    @JvmField
    public static final String r0 = "datetaken";
    @JvmField
    public static final String s0 = "keyword_entries";
    @JvmField
    public static final int t0 = 1;

    @JvmStatic
    public static final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            yfa.a(context.getContentResolver().query(Uri.withAppendedPath(f, t), null, U, new String[]{"recommend/location?force=true"}, null));
        } catch (Exception e2) {
            kg8.o("SearchSuggestionProviderUtil", "updateLocationAlbumSet, exception:", e2);
        }
    }
}
