package com.oplus.gallery.openabilitypage;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.aiunit.vision.al8;
import com.oplus.aiunit.vision.amj;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.bl8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cg2;
import com.oplus.aiunit.vision.cjj;
import com.oplus.aiunit.vision.cl8;
import com.oplus.aiunit.vision.ctc;
import com.oplus.aiunit.vision.dc5;
import com.oplus.aiunit.vision.dfc;
import com.oplus.aiunit.vision.dgh;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.ek8;
import com.oplus.aiunit.vision.el8;
import com.oplus.aiunit.vision.f87;
import com.oplus.aiunit.vision.fk8;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.gl8;
import com.oplus.aiunit.vision.gll;
import com.oplus.aiunit.vision.hs;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.izb;
import com.oplus.aiunit.vision.j21;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jl8;
import com.oplus.aiunit.vision.k03;
import com.oplus.aiunit.vision.kde;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lk8;
import com.oplus.aiunit.vision.ll8;
import com.oplus.aiunit.vision.lz1;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.mu4;
import com.oplus.aiunit.vision.o64;
import com.oplus.aiunit.vision.odc;
import com.oplus.aiunit.vision.ok8;
import com.oplus.aiunit.vision.pfh;
import com.oplus.aiunit.vision.po0;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.q62;
import com.oplus.aiunit.vision.qci;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qk8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.ro0;
import com.oplus.aiunit.vision.sgb;
import com.oplus.aiunit.vision.sk8;
import com.oplus.aiunit.vision.ssc;
import com.oplus.aiunit.vision.sw4;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.tad;
import com.oplus.aiunit.vision.tce;
import com.oplus.aiunit.vision.tk8;
import com.oplus.aiunit.vision.tx8;
import com.oplus.aiunit.vision.tza;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.udc;
import com.oplus.aiunit.vision.uic;
import com.oplus.aiunit.vision.umj;
import com.oplus.aiunit.vision.uvb;
import com.oplus.aiunit.vision.v54;
import com.oplus.aiunit.vision.w07;
import com.oplus.aiunit.vision.wce;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.wgb;
import com.oplus.aiunit.vision.wk8;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.wsl;
import com.oplus.aiunit.vision.x54;
import com.oplus.aiunit.vision.xfh;
import com.oplus.aiunit.vision.xgb;
import com.oplus.aiunit.vision.xk8;
import com.oplus.aiunit.vision.xn;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ydo;
import com.oplus.aiunit.vision.yec;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.yge;
import com.oplus.aiunit.vision.yj3;
import com.oplus.aiunit.vision.yk8;
import com.oplus.aiunit.vision.yq7;
import com.oplus.aiunit.vision.zfh;
import com.oplus.aiunit.vision.zn5;
import com.oplus.aiunit.vision.zt4;
import com.oplus.andes.photos.kit.search.data.CompositeData;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.data.local.set.t;
import com.oplus.gallery.foundation.gstartup.a;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Function;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class GalleryOpenProvider extends ContentProvider {
    private static final int AI_SEARCH = 17;
    private static final int AI_SEARCH_ALBUM_DETAIL_RESULT_MAX_ROW = -1;
    public static final int ALBUM_CROP_TYPE = 1;
    public static final String ALBUM_TAG_BOTTOM = "bottom";
    public static final String ALBUM_TAG_COVERTYPE = "coverType";
    public static final String ALBUM_TAG_CROPAREA = "cropArea";
    public static final String ALBUM_TAG_CROPTYPE = "cropType";
    public static final String ALBUM_TAG_FAVORITE = "favorite";
    public static final String ALBUM_TAG_LEFT = "left";
    public static final String ALBUM_TAG_OCR = "ocr";
    public static final String ALBUM_TAG_RIGHT = "right";
    public static final String ALBUM_TAG_TOP = "top";
    public static final String ALBUM_TYPE = "album_type";
    public static final String ALBUM_TYPES = "albumTypes";
    public static final String AUTHORITY = "com.oppo.gallery3d.open.provider";
    public static final String CATEGORY_ID = "categoryID";
    public static final String CATEGORY_NAME = "categoryName";
    public static final String COLUMN_ALBUM_TAG = "albumTag";
    public static final String COLUMN_ALBUM_TYPE = "album_type";
    public static final String COLUMN_DATE_TAKEN = "datetaken";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_EXTRA_NAMES = "extra_names";
    public static final String COLUMN_HEALTH_IS_DESC = "isDesc";
    public static final String COLUMN_HEALTH_TYPE = "healthType";
    public static final String COLUMN_HEIGHT = "height";
    public static final String COLUMN_ITEM_DATA = "_data";
    public static final String COLUMN_ITEM_DATETAKEN = "datetaken";
    public static final String COLUMN_ITEM_DURATION = "duration";
    public static final String COLUMN_ITEM_ID = "_id";
    public static final String COLUMN_ITEM_MIME = "mime_type";
    public static final String COLUMN_ITEM_OPEN_DATA = "_data";
    public static final String COLUMN_KEY = "key";
    public static final String COLUMN_MIME_TYPE = "mime_type";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_OCR = "ocr";
    public static final String COLUMN_PATH = "path";
    public static final String COLUMN_SCENE_ID = "scene_id";
    public static final String COLUMN_SENIOR_SCORE = "senior_score";
    public static final String COLUMN_SIZE = "size";
    public static final String COLUMN_TYPE = "type";
    public static final String COLUMN_URI = "uri";
    public static final String COLUMN_WIDTH = "width";
    private static final String ERROR_CODE = "error_code";
    private static final String ERROR_CODE_NO_PERMISSION = "1";
    private static final String ERROR_MSG = "error_msg";
    private static final String ERROR_MSG_NO_QUERY_PERMISSION = "no query permission";
    private static final int FAST_CAPTURES = 11;
    public static final String FILTER_OLIVE = "isOlive";
    public static final String FILTER_OLIVE_PICTURES = "filterOlivePictures";
    public static final String FORCE_QUERY = "force";
    public static final String FROM_OCS = "from_ocs";
    private static final int GET_ALBUMS = 4;
    private static final int GET_FAVORITE_ALBUMS = 5;
    public static final String GET_LABEL_IDS_SENIOR_SCORE = "getLabelIdsAndSeniorScore";
    public static final String GET_OPEN_CAPABILITY_SERVICE = "getOpenAbilityService";
    public static final String GET_PROTECTED_DIRS = "getProtectedDirs";
    public static final String GET_RESOURCE_VERSION_LIST = "getResourceVersionList";
    private static final int GET_SUPPORT_CATEGORIES = 6;
    public static final String GET_THUMBNAIL = "getThumbnail";
    public static final String GET_TRUSTED_PACKAGE_NAMES = "getTrustedPackageNames";
    private static final int HEALTH_INFO = 18;
    public static final String IGNORE_SEARCH_RECYCLE = "IgnoreSearchRecycle";
    private static final String IMAGE_URI = "imageUri";
    private static final int INDEX_NOT_FOUND = -1;
    public static final String INSERT_RECYCLE_BIN = "insertRecycleBin";
    protected static final int INVALID_COUNT = -1;
    protected static final int INVALID_START_INDEX = -1;
    public static final String IS_NEED_VIRTUAL = "isNeedVirtual";
    public static final String IS_SMART_GALLERY_AVAILABLE = "isSmartGalleryAvailable";
    public static final String IS_VIRTUAL = "isVirtual";
    private static final int LOCKED_PICTURES = 9;
    public static final String MEMORY_ID = "memoryId";
    public static final String OCS_WRITE_PERMIT = "OcsWritePermit";
    private static final String OLIVE_URIS = "oliveUris";
    private static final int PHOTO_PICKER_SEARCH = 19;
    private static final String QUERY_AI_SEARCH = "aisearch";
    private static final String QUERY_ALBUMS_PATH = "getAlbums";
    private static final String QUERY_ALBUM_DETAIL_PATH = "albumInfo";
    private static final String QUERY_FAST_CAPTURES_PATH = "fast_captures";
    private static final String QUERY_FAVORITES_ALBUM_PATH = "getFavoritesAlbum";
    private static final String QUERY_HEALTH_INFO = "healthInfo";
    private static final String QUERY_LOCKED_PICTURES_PATH = "locked_pictures";
    private static final String QUERY_PHOTO_PICKER_SEARCH = "photopickersearch";
    private static final String QUERY_RECOMMEND_ALBUMS_PATH = "recommendAlbums";
    public static final String QUERY_RECOMMEND_ALL = "recommend/all";
    public static final String QUERY_RECOMMEND_DATE = "recommend/time/date";
    public static final String QUERY_RECOMMEND_FESTIVAL = "recommend/time/festival";
    public static final String QUERY_RECOMMEND_FESTIVAL_FORCE = "recommend/time/festival?force=";
    public static final String QUERY_RECOMMEND_LABEL = "recommend/label";
    public static final String QUERY_RECOMMEND_LABEL_FORCE = "recommend/label?force=";
    public static final String QUERY_RECOMMEND_LOCATION = "recommend/location";
    public static final String QUERY_RECOMMEND_LOCATION_FORCE = "recommend/location?force=";
    public static final String QUERY_RECOMMEND_MEMORIES = "recommend/memories";
    public static final String QUERY_RECOMMEND_MEMORIES_FORCE = "recommend/memories?force=";
    public static final String QUERY_RECOMMEND_MONTH = "recommend/time/month";
    public static final String QUERY_RECOMMEND_MONTH_FORCE = "recommend/time/month?force=";
    public static final String QUERY_RECOMMEND_PERSON = "recommend/person";
    public static final String QUERY_RECOMMEND_PERSON_FORCE = "recommend/person?force=";
    public static final String QUERY_RECOMMEND_RECENTLY_ADDED = "recommend/recently/added";
    public static final String QUERY_RECOMMEND_YEAR = "recommend/time/year";
    public static final String QUERY_RECOMMEND_YEAR_FORCE = "recommend/time/year?force=";
    private static final String QUERY_RECYCLE_FILES_PATH = "recyclefiles";
    private static final String QUERY_SEARCH_ALBUMS_DETAIL = "searchAlbumsDetail";
    private static final String QUERY_SEARCH_INFO_PATH = "searchInfo";
    public static final String QUERY_SEARCH_MEDIA_ITEMS = "searchMediaItems";
    private static final String QUERY_SHARE_PATH = "share/*";
    private static final String QUERY_SUPPORT_CATEGORIES_PATH = "supportCategories";
    private static final String QUERY_SUPPORT_QUERY = "supportQuery";
    private static final String QUERY_TIMELINE_PATH = "timeline";
    private static final String QUERY_VIRTUAL_ALBUMS_PATH = "virtualAlbums";
    private static final int RECOMMEND_ALBUMS = 3;
    public static final String RECOMMEND_FESTIVAL = "RecommendFestival";
    public static final String RECOMMEND_LABEL = "RecommendLabel";
    public static final String RECOMMEND_LOCATION = "RecommendLocation";
    public static final String RECOMMEND_MEMORIES = "RecommendMemories";
    public static final String RECOMMEND_MONTH = "RecommendMonth";
    public static final String RECOMMEND_PERSON = "RecommendPerson";
    public static final String RECOMMEND_YEAR = "RecommendYear";
    private static final int RECYCLE_FILES = 10;
    private static final int SEARCH_ALBUMS = 1;
    private static final String SEARCH_ALBUMS_PATH = "searchAlbums";
    private static final int SEARCH_ALBUM_DETAIL = 15;
    private static final int SEARCH_ALBUM_DETAIL_RESULT_MAX_ROW = 12;
    public static final String SEARCH_ALBUM_DETAIL_RESULT_ROW_LIMIT = "row_limit";
    private static final int SEARCH_ALBUM_INFO = 2;
    private static final int SEARCH_INFO = 13;
    private static final int SEARCH_MEDIA_ITEMS_BY_DB = 16;
    public static final String SEARCH_RESULT_TYPE = "search_result_type";
    public static final String SET_PATH = "set_path";
    private static final int SHARE = 12;
    public static final String START_INDEX = "startIndex";
    public static final String STRING_FALSE = "false";
    public static final String STRING_TRUE = "true";
    public static final String SUGGESTION_PROVIDER_AUTHORITY = "com.oplus.gallery.searchpage.provider.searchsuggestionprovider";
    private static final int SUPPORT_QUERY = 14;
    public static final String TAG = "GalleryOpenProvider";
    public static final String TAG_FAST_CAPTURES = "FastCaptures";
    public static final String TAG_GET_THUMBNAIL = "GetThumbnail";
    public static final String TAG_LOCKED_PICTURES = "LockedPictures";
    public static final String TAG_QUERY_HEALTH_INFO = "QueryHealthInfo";
    public static final String TAG_RECYCLE_FILES = "RecycleFiles";
    public static final String TAG_SEARCH_INFO = "SearchInfo";
    public static final String TAG_SEARCH_INFO_VERSION = "SearchInfoVersion";
    public static final String TAG_SELL_MODE = "SellMode";
    public static final String TAG_TIMELINE_DATA = "TimelineCount";
    private static final int TIMELINE_DATA = 8;
    private static final int TYPE_ALL = 0;
    private static final int TYPE_IMAGE = 1;
    public static final int TYPE_RECOMMEND_ALL = 4095;
    public static final int TYPE_RECOMMEND_DATA = 224;
    public static final int TYPE_RECOMMEND_FESTIVAL = 128;
    public static final int TYPE_RECOMMEND_LABEL = 4;
    public static final int TYPE_RECOMMEND_LOCATION = 2;
    public static final int TYPE_RECOMMEND_MEMORIES = 16;
    public static final int TYPE_RECOMMEND_MONTH = 32;
    public static final int TYPE_RECOMMEND_PERSON = 1;
    public static final int TYPE_RECOMMEND_RECENTLY = 8;
    public static final int TYPE_RECOMMEND_YEAR = 64;
    private static final int TYPE_VIDEO = 2;
    private static final UriMatcher URI_MATCHER;
    private static final String USER_SELECT_URIS = "userSelectUris";
    private static final int VIRTUAL_ALBUMS = 7;
    public static final String VIRTUAL_ALL_PIC = "VirtualAllPicture";
    public static final String VIRTUAL_CSHOT = "VirtualCshot";
    public static final String VIRTUAL_FASTVIDEO = "VirtualFastVideo";
    public static final String VIRTUAL_FAVORIES = "VirtualFavorites";
    public static final String VIRTUAL_GIF = "VirtualGif";
    public static final String VIRTUAL_OLIVE = "VirtualOlive";
    public static final String VIRTUAL_PANORAMA = "VirtualPanorama";
    public static final String VIRTUAL_PORTRAIT_BLUR = "VirtualPortraitBlur";
    public static final String VIRTUAL_SLOW_MOTION = "VirtualSlowMotion";
    public static final String VIRTUAL_VIDEO = "VirtualVideo";
    public static final Uri BASE_URI = Uri.parse("content://com.oppo.gallery3d.open.provider");
    public static final Uri URI_SUGGESTION = Uri.parse("content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider");
    public static final String COLUMN_MEDIA_ID = "media_id";
    private static final String[] ITEM_PROJECTION = {COLUMN_MEDIA_ID, "path", "datetaken"};
    public static final String COLUMN_DATE_ADD = "date_added";
    public static final String COLUMN_DISPLAY_NAME = "display_name";
    private static final String[] MEMORIES_ITEM_PROJECTION = {COLUMN_MEDIA_ID, "path", "datetaken", "size", "width", "height", "mime_type", COLUMN_DATE_ADD, COLUMN_DISPLAY_NAME};
    public static final String COLUMN_IS_CSHOT = "is_cshot";
    private static final String[] LOCAL_ITEM_PROJECTION = {COLUMN_MEDIA_ID, "path", "datetaken", COLUMN_IS_CSHOT};
    private static final String[] FAVORITE_ITEM_PROJECTION = {COLUMN_MEDIA_ID, "path", "name", "datetaken"};
    public static final String CATEGORY_CAPACITY = "categoryCapacity";
    private static final String[] CATEGORY_PROJECTION = {"categoryID", "categoryName", CATEGORY_CAPACITY};
    public static final String IS_SUPPORT = "isSupport";
    private static final String[] SUPPORT_QUERY_PROJECTION = {IS_SUPPORT};
    public static final String COLUMN_RESULT_ID = "result_id";
    public static final String COLUMN_ID_LIST = "id_list";
    public static final String COLUMN_COVER_ID = "cover_id";
    public static final String COLUMN_COVER_URI = "cover_Uri";
    public static final String COLUMN_COUNT = "count";
    private static final String[] GROUP_PROJECTION = {COLUMN_RESULT_ID, "type", "album_type", "name", COLUMN_ID_LIST, COLUMN_COVER_ID, COLUMN_COVER_URI, COLUMN_COUNT};
    public static final String COLUMN_MEMORIES_SUB_TITLE = "memory_sub_title";
    public static final String COLUMN_MEMORIES_ID = "memory_id";
    private static final String[] RECOMMEND_COLUMN_GROUP = {"type", "name", "key", COLUMN_COVER_ID, COLUMN_COVER_URI, COLUMN_COUNT, "albumTag", COLUMN_MEMORIES_SUB_TITLE, COLUMN_MEMORIES_ID, "scene_id"};
    private static final String[] COLUMN_GROUP = {"type", "name", "key", COLUMN_COVER_ID, COLUMN_COVER_URI, COLUMN_COUNT, "albumTag"};
    public static final String COLUMN_IS_HIDDEN = "is_hidden";
    private static final String[] LOCAL_COLUMN_GROUP = {"type", "name", "key", COLUMN_COVER_ID, COLUMN_COVER_URI, COLUMN_COUNT, COLUMN_IS_HIDDEN};
    public static final String COLUMN_ITEM_MODIFIED = "date_modified";
    private static final String[] ALBUM_ITEM_COLUMN = {"_id", "_data", "mime_type", "datetaken", COLUMN_ITEM_MODIFIED, "duration", "width", "height"};
    private static final String[] SEARCH_ITEM_COLUMN = {COLUMN_MEDIA_ID, "_data", "mime_type", "datetaken", COLUMN_ITEM_MODIFIED, "duration", "width", "height"};
    public static final String COLUMN_ITEM_OPEN_SIZE = "_size";
    private static final String[] TIMELINE_COUNT_COLUMN = {"media_type", COLUMN_ITEM_OPEN_SIZE};
    private static final String[] RECYCLE_FILES_COLUMN = {"media_type", "_data", COLUMN_ITEM_OPEN_SIZE, COLUMN_DATE_ADD, "title", "duration"};
    public static final String COLUMN_ITEM_OPEN_DISPLAY_NAME = "_display_name";
    private static final String[] OPEN_SHARE_ITEM_COLUMN = {"_data", COLUMN_ITEM_OPEN_DISPLAY_NAME, COLUMN_ITEM_OPEN_SIZE};
    public static final String COLUMN_ADDRESS = "address";
    public static final String COLUMN_BUCKET_DISPLAY_NAME = "bucket_display_name";
    public static final String COLUMN_TAGS = "tags";
    private static final String[] AI_SEARCH_CURSOR = {COLUMN_MEDIA_ID, "uri", "name", "datetaken", COLUMN_ADDRESS, "mime_type", "path", COLUMN_BUCKET_DISPLAY_NAME, "description", "ocr", COLUMN_TAGS, "type", COLUMN_ITEM_MODIFIED, COLUMN_ITEM_OPEN_SIZE};
    public static final String COLUMN_BUCKET_NAME = "bucket_name";
    private static final String[] AI_SEARCH_DMP_PROJECTION = {"_id", COLUMN_ITEM_OPEN_DISPLAY_NAME, "datetaken", COLUMN_ADDRESS, "mime_type", "path", COLUMN_BUCKET_NAME, "ocr", COLUMN_TAGS, COLUMN_ITEM_MODIFIED, COLUMN_ITEM_OPEN_SIZE};
    public static final String COLUMN_VOLUME_NAME = "volume_name";
    private static final String[] AI_SEARCH_LOCAL_MEDIA_PROJECTION = {"_id", COLUMN_MEDIA_ID, COLUMN_VOLUME_NAME, "description"};
    private final Object mOpenListConfigFutureInitLock = new Object();
    private volatile Deferred<Boolean> mOpenListConfigFuture = null;
    private ek8 mOpenListConfig = null;
    private ArrayList<CompositeData> mCompositeDataList = new ArrayList<>();

    /* loaded from: classes9.dex */
    public class a implements Comparator<HashMap<String, Object>> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(HashMap<String, Object> hashMap, HashMap<String, Object> hashMap2) {
            String str = amj.l0;
            return ((Integer) hashMap2.get(str)).intValue() - ((Integer) hashMap.get(str)).intValue();
        }
    }

    /* loaded from: classes9.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public int f14302a;
        public String b;
        public String c;
        public long d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public long m;
        public long n;

        public final void a(int i) {
            if (i == 131072) {
                i = 1;
            }
            String str = this.l;
            if (str == null) {
                this.l = String.valueOf(i);
            } else if (!str.contains(String.valueOf(i))) {
                this.l += "," + i;
            }
        }
    }

    /* loaded from: classes9.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final long f14303a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final float f;
        public final float g;
        public final int h;

        public c(long j, float f, float f2, float f3, float f4, float f5, float f6, int i) {
            this.f14303a = j;
            this.b = f;
            this.c = f2;
            this.d = f3;
            this.e = f4;
            this.f = f5;
            this.g = f6;
            this.h = i;
        }
    }

    /* loaded from: classes9.dex */
    public class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f14304a;

        public d(int i) {
            this.f14304a = -1;
            this.f14304a = i;
        }

        public static void b(Uri uri, MatrixCursor matrixCursor, boolean z, StringBuilder sb) {
            String str = BuildHeader.CONNECT_CHAR;
            try {
                Cursor query = zt4.f13129a.getContentResolver().query(uri, null, null, new String[]{GalleryOpenProvider.QUERY_RECOMMEND_MEMORIES_FORCE + z}, null);
                if (query != null) {
                    int columnIndex = query.getColumnIndex(amj.P);
                    int columnIndex2 = query.getColumnIndex(amj.L);
                    int columnIndex3 = query.getColumnIndex(amj.K);
                    int columnIndex4 = query.getColumnIndex(amj.M);
                    int columnIndex5 = query.getColumnIndex(amj.N);
                    while (query.moveToNext()) {
                        int i = query.getInt(columnIndex);
                        String string = query.getString(columnIndex2);
                        int i2 = query.getInt(columnIndex3);
                        int i3 = query.getInt(columnIndex4);
                        String str2 = Constants.STRING_VALUE_UNSET + "type=1024" + str + GalleryOpenProvider.COLUMN_EXTRA_NAMES + "=" + str + GalleryOpenProvider.MEMORY_ID + "=" + i3;
                        matrixCursor.addRow(new Object[]{1024, string, str2, Integer.valueOf(i), GalleryOpenProvider.getUriById(Long.valueOf((long) i)), Integer.valueOf(i2), "", query.getString(columnIndex5), Integer.valueOf(i3), null});
                        kg8.e(GalleryOpenProvider.TAG, String.format(Locale.ENGLISH, "queryRecommendMemories: name=%s, coverId=%d, count=%d, key=%s, albumTag=%s", string, Integer.valueOf(i), Integer.valueOf(i2), str2, ""), null);
                        columnIndex = columnIndex;
                        columnIndex2 = columnIndex2;
                        columnIndex3 = columnIndex3;
                        str = str;
                    }
                    sb.append("memory");
                    sb.append(ProxyConfig.MATCH_ALL_SCHEMES);
                    sb.append(query.getCount());
                    sb.append("|");
                }
                if (query != null) {
                    query.close();
                }
            } catch (Exception e) {
                kg8.o(GalleryOpenProvider.TAG, "queryRecommendMemories exception:", e);
            }
        }

        public final void a(Uri uri, MatrixCursor matrixCursor, boolean z, StringBuilder sb) {
            String str = BuildHeader.CONNECT_CHAR;
            String str2 = "=";
            try {
                Cursor query = zt4.f13129a.getContentResolver().query(uri, null, null, new String[]{GalleryOpenProvider.QUERY_RECOMMEND_LABEL_FORCE + z}, null);
                if (query != null) {
                    int columnIndex = query.getColumnIndex(amj.P);
                    int columnIndex2 = query.getColumnIndex(amj.L);
                    int columnIndex3 = query.getColumnIndex(amj.K);
                    int columnIndex4 = query.getColumnIndex(amj.S);
                    int columnIndex5 = query.getColumnIndex(amj.J);
                    while (query.moveToNext()) {
                        int i = query.getInt(columnIndex);
                        String string = query.getString(columnIndex2);
                        int i2 = query.getInt(columnIndex3);
                        int i3 = query.getInt(columnIndex4);
                        int i4 = query.getInt(columnIndex5);
                        Object obj = Constants.STRING_VALUE_UNSET + "type" + str2 + 8 + str + "name" + str2 + string + str + GalleryOpenProvider.COLUMN_EXTRA_NAMES + "=null";
                        Object uriById = GalleryOpenProvider.getUriById(Long.valueOf((long) i));
                        Object createAlbumTagJson = GalleryOpenProvider.this.createAlbumTagJson(false, i3);
                        matrixCursor.addRow(new Object[]{8, string, obj, Integer.valueOf(i), uriById, Integer.valueOf(i2), createAlbumTagJson, null, null, Integer.valueOf(i4)});
                        kg8.e(GalleryOpenProvider.TAG, String.format(Locale.ENGLISH, "queryRecommendLabel: name=%s, coverId=%d, count=%d, key=%s, albumTag=%s", string, Integer.valueOf(i), Integer.valueOf(i2), obj, createAlbumTagJson), null);
                        str = str;
                        str2 = str2;
                        columnIndex = columnIndex;
                    }
                    sb.append("label");
                    sb.append(ProxyConfig.MATCH_ALL_SCHEMES);
                    sb.append(query.getCount());
                    sb.append("|");
                }
                if (query != null) {
                    query.close();
                }
            } catch (Exception e) {
                kg8.o(GalleryOpenProvider.TAG, "queryRecommendLabel exception:", e);
            }
        }

        public final void c(Uri uri, MatrixCursor matrixCursor, boolean z, StringBuilder sb) {
            String str = BuildHeader.CONNECT_CHAR;
            String str2 = "=";
            try {
                Cursor query = zt4.f13129a.getContentResolver().query(uri, null, null, new String[]{GalleryOpenProvider.QUERY_RECOMMEND_PERSON_FORCE + z}, null);
                if (query != null) {
                    int columnIndex = query.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                    int columnIndex2 = query.getColumnIndex("group_id");
                    int columnIndex3 = query.getColumnIndex("group_name");
                    int columnIndex4 = query.getColumnIndex(GalleryOpenProvider.COLUMN_COUNT);
                    int columnIndex5 = query.getColumnIndex("rect_left");
                    int columnIndex6 = query.getColumnIndex("rect_top");
                    int columnIndex7 = query.getColumnIndex("rect_right");
                    int columnIndex8 = query.getColumnIndex("rect_bottom");
                    int columnIndex9 = query.getColumnIndex("thumb_width");
                    int columnIndex10 = query.getColumnIndex("thumb_height");
                    int columnIndex11 = query.getColumnIndex("media_type");
                    while (query.moveToNext()) {
                        long j = query.getLong(columnIndex);
                        String string = query.getString(columnIndex2);
                        String string2 = query.getString(columnIndex3);
                        int i = query.getInt(columnIndex4);
                        c cVar = new c(j, query.getFloat(columnIndex5), query.getFloat(columnIndex6), query.getFloat(columnIndex7), query.getFloat(columnIndex8), query.getFloat(columnIndex9), query.getFloat(columnIndex10), query.getInt(columnIndex11));
                        Uri uriById = GalleryOpenProvider.getUriById(Long.valueOf(j));
                        String createAlbumTagJson = GalleryOpenProvider.this.createAlbumTagJson(cVar);
                        String str3 = Constants.STRING_VALUE_UNSET + "type" + str2 + 2 + str + "name" + str2 + string + str + GalleryOpenProvider.COLUMN_EXTRA_NAMES + "=null";
                        matrixCursor.addRow(new Object[]{2, string2, str3, Long.valueOf(j), uriById, Integer.valueOf(i), createAlbumTagJson, null, null, null});
                        kg8.e(GalleryOpenProvider.TAG, String.format(Locale.ENGLISH, "queryRecommendPerson: name=%s, coverId=%d, count=%d, key=%s, albumTag=%s", string2, Long.valueOf(j), Integer.valueOf(i), str3, createAlbumTagJson), null);
                        columnIndex = columnIndex;
                        columnIndex2 = columnIndex2;
                        columnIndex3 = columnIndex3;
                        str = str;
                        str2 = str2;
                        columnIndex10 = columnIndex10;
                    }
                    sb.append("person");
                    sb.append(ProxyConfig.MATCH_ALL_SCHEMES);
                    sb.append(query.getCount());
                    sb.append("|");
                }
                if (query != null) {
                    query.close();
                }
            } catch (Exception e) {
                kg8.o(GalleryOpenProvider.TAG, "queryRecommendPerson exception:", e);
            }
        }
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        URI_MATCHER = uriMatcher;
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_FAVORITES_ALBUM_PATH, 5);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", "getAlbums", 4);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", "searchAlbums", 1);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", "albumInfo", 2);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", "recommendAlbums", 3);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_SUPPORT_CATEGORIES_PATH, 6);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", "virtualAlbums", 7);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_TIMELINE_PATH, 8);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_LOCKED_PICTURES_PATH, 9);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_RECYCLE_FILES_PATH, 10);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_FAST_CAPTURES_PATH, 11);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_SHARE_PATH, 12);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_SEARCH_INFO_PATH, 13);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_SUPPORT_QUERY, 14);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_SEARCH_ALBUMS_DETAIL, 15);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_SEARCH_MEDIA_ITEMS, 16);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", "aisearch", 17);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_HEALTH_INFO, 18);
        uriMatcher.addURI("com.oppo.gallery3d.open.provider", QUERY_PHOTO_PICKER_SEARCH, 19);
    }

    private ArrayList<Integer> addAlbumTypes(ek8.a aVar) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        Iterator it = aVar.b.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            str.getClass();
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1563133342:
                    if (str.equals(VIRTUAL_SLOW_MOTION)) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1119213868:
                    if (str.equals(VIRTUAL_FASTVIDEO)) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -527899214:
                    if (str.equals(VIRTUAL_CSHOT)) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -517024336:
                    if (str.equals(VIRTUAL_OLIVE)) {
                        c2 = 3;
                        break;
                    }
                    break;
                case -510654384:
                    if (str.equals(VIRTUAL_VIDEO)) {
                        c2 = 4;
                        break;
                    }
                    break;
                case -393841447:
                    if (str.equals(VIRTUAL_GIF)) {
                        c2 = 5;
                        break;
                    }
                    break;
                case -211900800:
                    if (str.equals(VIRTUAL_PANORAMA)) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 335355181:
                    if (str.equals(VIRTUAL_PORTRAIT_BLUR)) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1426025388:
                    if (str.equals(VIRTUAL_FAVORIES)) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1578286440:
                    if (str.equals(VIRTUAL_ALL_PIC)) {
                        c2 = '\t';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    arrayList.add(256);
                    break;
                case 1:
                    arrayList.add(128);
                    break;
                case 2:
                    arrayList.add(32);
                    break;
                case 3:
                    arrayList.add(1024);
                    break;
                case 4:
                    arrayList.add(8);
                    break;
                case 5:
                    arrayList.add(16);
                    break;
                case 6:
                    arrayList.add(64);
                    break;
                case 7:
                    arrayList.add(512);
                    break;
                case '\b':
                    arrayList.add(4);
                    break;
                case '\t':
                    arrayList.add(1);
                    break;
            }
        }
        return arrayList;
    }

    private void addOtherVirtualFail(String str, long j, ArrayList<Integer> arrayList, String str2) {
        StringBuilder sb = new StringBuilder();
        Iterator<Integer> it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append("*0|");
        }
        if (-1 != sb.lastIndexOf("|")) {
            sb.deleteCharAt(sb.lastIndexOf("|"));
        }
        String str3 = umj.b;
        kg8 kg8 = kg8.f6299a;
        wce.d(wce.a("QueryAlbums", str, str3, "0", str2, String.valueOf(System.currentTimeMillis() - j)), wce.c(sb.toString()));
    }

    private MatrixCursor albumsToCursor(int i, int i2, List<wmc> list) {
        qlc qlc;
        int i3;
        int i4;
        int i5 = i;
        MatrixCursor matrixCursor = new MatrixCursor(LOCAL_COLUMN_GROUP);
        if (list == null || list.isEmpty()) {
            kg8.I(TAG, "albumsToCursor is null or empty!");
            return matrixCursor;
        }
        int size = list.size();
        int i6 = -1;
        int i7 = 0;
        if (i2 == -1 || i5 == -1) {
            i5 = 0;
        } else {
            int i8 = i2 + i5;
            if (i5 > size) {
                i5 = size;
            }
            if (i8 <= size) {
                size = i8;
            }
        }
        while (i5 < size) {
            wmc wmc = list.get(i5);
            long currentTimeMillis = System.currentTimeMillis();
            int q = wmc.q();
            kg8 kg8 = kg8.f6299a;
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            long currentTimeMillis3 = System.currentTimeMillis();
            List<qlc> s = wmc.s();
            if (s.isEmpty()) {
                qlc = null;
            } else {
                qlc = s.get(i7);
            }
            long currentTimeMillis4 = System.currentTimeMillis() - currentTimeMillis3;
            String E = wmc.E();
            fue fue = wmc.b;
            if (qlc == null) {
                i3 = i7;
            } else {
                i3 = qlc.F();
            }
            String str = "?set_path=" + fue + "&type=4";
            matrixCursor.addRow(new Object[]{4, E, str, Integer.valueOf(i3), getUriById(Long.valueOf((long) i3)), Integer.valueOf(q), 0});
            if (bi8.f2380a) {
                i4 = 0;
                kg8.d(TAG, String.format(Locale.ENGLISH, "albumsToCursor: name=%s, coverId=%d, count=%d, key=%s, getCountTime=%d, getCoverItemTime=%d, isVirtualAlbum=%s", E, Integer.valueOf(i3), Integer.valueOf(q), str, Long.valueOf(currentTimeMillis2), Long.valueOf(currentTimeMillis4), STRING_FALSE));
            } else {
                i4 = 0;
            }
            i5++;
            i7 = i4;
            i6 = -1;
        }
        matrixCursor.moveToPosition(i6);
        return matrixCursor;
    }

    private static void buildCursorAccordingToProjection(@NonNull String[] strArr, List<Integer> list, Map<Integer, Map<String, Object>> map, MatrixCursor matrixCursor) {
        if (!(list == null || list.isEmpty() || map == null || map.isEmpty())) {
            for (Integer num : list) {
                Map<String, Object> map2 = map.get(num);
                if (map2 != null) {
                    Object[] objArr = new Object[strArr.length];
                    for (int i = 0; i < strArr.length; i++) {
                        objArr[i] = map2.get(strArr[i]);
                    }
                    matrixCursor.addRow(objArr);
                }
            }
        }
    }

    private String buildPagingClause(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String offsetFromArgs = getOffsetFromArgs(str);
        String limitFromArgs = getLimitFromArgs(str);
        if (!TextUtils.isEmpty(offsetFromArgs) && !TextUtils.isEmpty(limitFromArgs)) {
            ydo.a(sb, " LIMIT ", limitFromArgs, " OFFSET ", offsetFromArgs);
        }
        return sb.toString();
    }

    private String buildWhereClause(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String mimeTypeFromArgs = getMimeTypeFromArgs(str);
        if (!TextUtils.isEmpty(mimeTypeFromArgs)) {
            mu4.c(sb, " AND mime_type LIKE '%", mimeTypeFromArgs, "%'");
        }
        String dateTakenFromArgs = getDateTakenFromArgs(str);
        if (!TextUtils.isEmpty(dateTakenFromArgs)) {
            long parseLong = Long.parseLong(dateTakenFromArgs);
            sb.append(" AND datetaken > ");
            sb.append(parseLong);
        }
        String dataModifiedFromArgs = getDataModifiedFromArgs(str);
        if (!TextUtils.isEmpty(dataModifiedFromArgs)) {
            long parseLong2 = Long.parseLong(dataModifiedFromArgs);
            sb.append(" AND date_modified > ");
            sb.append(parseLong2);
        }
        if (shouldFilterOlive(str)) {
            sb.append(" AND (tagflags&8388608=8388608)");
        }
        return sb.toString();
    }

    private ek8.a checkPackageBean(String str, int i) {
        if (!((Boolean) dc5.a(getFuture())).booleanValue()) {
            kg8.e(TAG, "[checkPackageBean] open list config init failed!", null);
            return null;
        }
        ek8.a o = this.mOpenListConfig.o(i, str);
        if (o == null) {
            kg8.e(TAG, "[checkPackageBean] callPackage:" + str + " isNotAllow", null);
            return null;
        }
        if3.b("[checkPackageBean] callPackage:", str, TAG, null);
        if (o.b != null) {
            return o;
        }
        kg8.e(TAG, "[checkPackageBean] packageBean.getTags() is null", null);
        return null;
    }

    private ek8.a checkQueryPermission(String str, int i, int i2) {
        if (!noNeedDetectPermission(i2) && CTAHelper.e(getContext(), TAG)) {
            return null;
        }
        if (!((Boolean) dc5.a(getFuture())).booleanValue()) {
            kg8.d(TAG, "checkQueryPermission, open list config init failed!");
            return null;
        }
        ek8.a o = this.mOpenListConfig.o(i, str);
        if (o == null) {
            kg8.d(TAG, "checkQueryPermission, callPackage:" + str + " isNotAllow");
            return null;
        }
        kg8.d(TAG, "checkQueryPermission, callPackage:" + str);
        hs.a(str);
        return o;
    }

    public static synchronized boolean checkReadExternalPermission(Context context, String str) {
        synchronized (GalleryOpenProvider.class) {
            if (!TextUtils.isEmpty(str)) {
                if (!CTAHelper.c(context, "android.permission.MANAGE_EXTERNAL_STORAGE", str) && !CTAHelper.c(context, "android.permission.READ_MEDIA_IMAGES", str) && !CTAHelper.c(context, "android.permission.READ_MEDIA_VIDEO", str)) {
                    if (CTAHelper.c(context, "android.permission.MANAGE_EXTERNAL_STORAGE", str) || CTAHelper.c(context, "android.permission.READ_EXTERNAL_STORAGE", str)) {
                        return true;
                    }
                }
                return true;
            }
            kg8.I(TAG, "checkReadExternalPermission, " + str + " has no read external storage permission");
            return false;
        }
    }

    public static boolean checkReadPermission(Context context, String str, Bundle bundle) {
        if (checkReadExternalPermission(context, str) || isAllowAccessUri(context, str, bundle)) {
            return true;
        }
        return false;
    }

    private List<Integer> convertGalleryIdsToMediaIds(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            return arrayList;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String[] strArr = {"_id", COLUMN_MEDIA_ID};
        HashMap hashMap = new HashMap();
        List asList = Arrays.asList((String[]) list.stream().map(new yec(3)).toArray(new qk8()));
        bl8 bl8 = new Function1(strArr, hashMap) { // from class: com.oplus.aiunit.vision.bl8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String[] f2420a;
            public final /* synthetic */ Map b;

            {
                this.f2420a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GalleryOpenProvider.d(this.f2420a, this.b, (List) obj);
            }
        };
        Intrinsics.checkNotNullParameter(asList, "list");
        Intrinsics.checkNotNullParameter(bl8, "onBatch");
        new lz1(asList, 999, bl8).a();
        for (Integer num : list) {
            Integer num2 = (Integer) hashMap.get(num);
            if (num2 != null) {
                arrayList.add(num2);
            } else {
                kg8.H(TAG, 3, new tx8(num, 1));
            }
        }
        kg8.c(TAG, 3, new Function0(list, arrayList, currentTimeMillis) { // from class: com.oplus.aiunit.vision.il8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ List f5541a;
            public final /* synthetic */ List b;
            public final /* synthetic */ long c;

            {
                this.f5541a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GalleryOpenProvider.e(this.c, this.f5541a, this.b);
            }
        });
        return arrayList;
    }

    private String[] copyOf(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    /* access modifiers changed from: private */
    public String createAlbumTagJson(c cVar) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject = new JSONObject();
        } catch (JSONException e) {
            kg8.o(TAG, "createAlbumTagJson", e);
        }
        if (cVar == null) {
            return jSONObject2.toString();
        }
        int i = cVar.h;
        if (i == 1) {
            jSONObject.put(ALBUM_TAG_CROPTYPE, 1);
            float f = cVar.f;
            if (f > 0.0f) {
                float f2 = cVar.g;
                if (f2 > 0.0f) {
                    Rect b2 = sw4.b(new Rect((int) cVar.b, (int) cVar.c, (int) cVar.d, (int) cVar.e), (int) f, (int) f2);
                    jSONObject.put("left", (double) (((float) b2.left) / f));
                    jSONObject.put(ALBUM_TAG_TOP, (double) (((float) b2.top) / f2));
                    jSONObject.put("right", (double) (((float) b2.right) / f));
                    jSONObject.put(ALBUM_TAG_BOTTOM, (double) (((float) b2.bottom) / f2));
                    jSONObject2.put(ALBUM_TAG_COVERTYPE, i);
                }
            }
            return jSONObject2.toString();
        } else if (i == 3) {
            jSONObject.put(ALBUM_TAG_CROPTYPE, 0);
            jSONObject2.put(ALBUM_TAG_COVERTYPE, i);
        }
        jSONObject2.put(ALBUM_TAG_CROPAREA, jSONObject);
        return jSONObject2.toString();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:108:0x02e6 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:125:0x0129 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:74:0x023e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:75:0x0240 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.io.Closeable, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.util.Collection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r8v32, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v28, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r15v38 */
    /* JADX WARN: Type inference failed for: r15v39 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARNING: Can't wrap try/catch for region: R(16:2|(7:127|3|4|113|5|123|6)|(3:131|8|(19:10|11|119|12|13|(8:16|121|17|(1:19)(2:20|(1:22))|23|24|129|14)|133|27|43|115|44|45|125|(7:50|(7:55|117|56|(1:58)(1:60)|61|106|107)|66|67|68|72|73)|69|70|71|72|73))|42|43|115|44|45|125|(8:47|50|(8:52|55|117|56|(0)(0)|61|106|107)|66|67|68|72|73)|69|70|71|72|73|(1:(0))) */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x023e, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0240, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0242, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0243, code lost:
        r8 = com.oplus.gallery.openabilitypage.GalleryOpenProvider.TAG;
        r7 = ", deleteMediaStoreCount: ";
        r10 = r20;
        r15 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x024b, code lost:
        r21 = r4;
        r22 = r5;
        r7 = r7;
        r8 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0259, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x025a, code lost:
        r8 = com.oplus.gallery.openabilitypage.GalleryOpenProvider.TAG;
        r7 = ", deleteMediaStoreCount: ";
        r10 = r20;
        r15 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0262, code lost:
        r21 = r4;
        r22 = r5;
        r7 = r7;
        r8 = r8;
        r15 = r15;
     */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0171 A[Catch: Exception -> 0x01c9, all -> 0x01d4, TRY_LEAVE, TryCatch #19 {Exception -> 0x01c9, all -> 0x01d4, blocks: (B:56:0x0149, B:58:0x0171), top: B:117:0x0149 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0195  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int deleteRecycleFiles(java.lang.String r28, java.lang.String r29, java.lang.String[] r30) {
        /*
        // Method dump skipped, instructions count: 797
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.deleteRecycleFiles(java.lang.String, java.lang.String, java.lang.String[]):int");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:54:0x0014 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    private Map<Integer, b> doAndesSearch(@Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2, @Nullable int i, ek8.a aVar) {
        Cursor cursor;
        long currentTimeMillis;
        int i2;
        Map<Integer, b> hashMap = new HashMap<>();
        int i3 = 3;
        if (aVar == null || (cursor = aVar.b) == 0) {
            kg8.c(TAG, 3, new po0(2));
            return hashMap;
        }
        try {
            currentTimeMillis = System.currentTimeMillis();
            Uri parse = Uri.parse("content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider");
            String b2 = kde.b(strArr2);
            int i4 = 1;
            kg8.c(TAG, 3, new Function0(getQueryWord(b2.toLowerCase(), true), b2) { // from class: com.oplus.aiunit.vision.kl8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f6370a;
                public final /* synthetic */ String b;

                {
                    this.f6370a = r1;
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GalleryOpenProvider.l(this.f6370a, this.b);
                }
            });
            cursor = 0;
            cursor = zt4.f13129a.getContentResolver().query(parse, strArr, str, strArr2, str2);
            if (cursor != null) {
                int columnIndex = cursor.getColumnIndex(amj.p0);
                int columnIndex2 = cursor.getColumnIndex(amj.m0);
                int columnIndex3 = cursor.getColumnIndex(amj.o0);
                int columnIndex4 = cursor.getColumnIndex(amj.q0);
                if (!(columnIndex2 == -1 || columnIndex3 == -1 || columnIndex == -1 || columnIndex4 == -1)) {
                    hashMap = getAndesSearchFusionData(cursor, i);
                    if (hashMap.isEmpty()) {
                        kg8.H(TAG, 3, new ll8());
                        return hashMap;
                    }
                    while (cursor.moveToNext()) {
                        int i5 = cursor.getInt(columnIndex);
                        int i6 = cursor.getInt(columnIndex2);
                        String string = cursor.getString(columnIndex3);
                        int i7 = cursor.getInt(columnIndex4);
                        kg8.c(TAG, i3, new Function0(i5, i6, i7) { // from class: com.oplus.aiunit.vision.ml8

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ int f7223a;
                            public final /* synthetic */ int b;
                            public final /* synthetic */ int c;

                            {
                                this.f7223a = r1;
                                this.b = r2;
                                this.c = r3;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GalleryOpenProvider.O(this.f7223a, this.b, this.c);
                            }
                        });
                        if (i7 != 4 && !string.isEmpty()) {
                            String[] split = string.trim().split(",");
                            int length = split.length;
                            int i8 = 0;
                            while (i8 < length) {
                                try {
                                    Integer valueOf = Integer.valueOf(Integer.parseInt(split[i8]));
                                    if (hashMap.containsKey(valueOf)) {
                                        b bVar = hashMap.get(valueOf);
                                        Objects.requireNonNull(bVar);
                                        bVar.a(i5);
                                    }
                                } catch (NumberFormatException e) {
                                    kg8.m(TAG, 3, e, new v54(i4));
                                }
                                i8++;
                                i3 = 3;
                                i4 = 1;
                            }
                        }
                    }
                }
                kg8.H(TAG, 3, new zfh(1));
                return hashMap;
            }
            yfa.a(cursor);
            i2 = 3;
        } catch (Exception e2) {
            i2 = 3;
            kg8.m(TAG, 3, e2, new dgh(2));
        } finally {
            yfa.a(cursor);
        }
        kg8.c(TAG, i2, new Function0(hashMap.size(), currentTimeMillis) { // from class: com.oplus.aiunit.vision.nl8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f7641a;
            public final /* synthetic */ long b;

            {
                this.f7641a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GalleryOpenProvider.w(this.f7641a, this.b);
            }
        });
        return hashMap;
    }

    private List<Integer> extractGalleryIdsFromAndesSearch(Cursor cursor, int i) {
        int i2;
        ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayList = cursor.getExtras().getParcelableArrayList("search_composite_result_entries");
        if (parcelableArrayList == null) {
            kg8.H(TAG, 3, new pfh(3));
            return arrayList;
        }
        int size = parcelableArrayList.size();
        if (i != -1) {
            i2 = Math.min(i, size);
        } else {
            i2 = size;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList2.add(Integer.valueOf(((CompositeData) parcelableArrayList.get(i3)).galleryId));
            if (bi8.V()) {
                CompositeData compositeData = (CompositeData) parcelableArrayList.get(i3);
                kg8.b(TAG, 3, "[extractMediaIdsFromAndesSearch], galleryId:" + compositeData.galleryId + ", score:" + compositeData.rrfScore);
            }
        }
        kg8.c(TAG, 3, new Function0(arrayList2, i, size) { // from class: com.oplus.aiunit.vision.ik8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ List f5533a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.f5533a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GalleryOpenProvider.Q(this.b, this.c, this.f5533a);
            }
        });
        return arrayList2;
    }

    private List<Integer> extractIdsFromTraditionSearch(Cursor cursor, int i, String str) {
        int i2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int columnIndex = cursor.getColumnIndex(amj.p0);
        int columnIndex2 = cursor.getColumnIndex(amj.j0);
        int columnIndex3 = cursor.getColumnIndex(amj.m0);
        int columnIndex4 = cursor.getColumnIndex(str);
        int i3 = 3;
        int i4 = -1;
        if (columnIndex4 == -1) {
            kg8.c(TAG, 3, new x54(1));
            return arrayList;
        }
        while (cursor.moveToNext() && (i == i4 || (i != i4 && arrayList.size() < i))) {
            String string = cursor.getString(columnIndex2);
            String string2 = cursor.getString(columnIndex4);
            kg8.c(TAG, i3, new Function0(cursor.getInt(columnIndex), cursor.getInt(columnIndex3), string) { // from class: com.oplus.aiunit.vision.ol8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f8102a;
                public final /* synthetic */ int b;
                public final /* synthetic */ String c;

                {
                    this.f8102a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GalleryOpenProvider.H(this.f8102a, this.b, this.c);
                }
            });
            if (string2 == null || string2.isEmpty()) {
                kg8.I(TAG, "[extractMediaIdsFromTraditionSearch] mediaIdString is null or empty");
                return arrayList;
            }
            String[] split = string2.split(",");
            if (i == i4) {
                i2 = Integer.MAX_VALUE;
            } else {
                i2 = i;
            }
            for (String str2 : split) {
                if (arrayList.size() >= i2) {
                    break;
                }
                try {
                    int parseInt = Integer.parseInt(str2);
                    if (hashSet.add(Integer.valueOf(parseInt))) {
                        arrayList.add(Integer.valueOf(parseInt));
                        if (bi8.V()) {
                            kg8.c(TAG, 3, new Function0(str2) { // from class: com.oplus.aiunit.vision.gk8

                                /* renamed from: a  reason: collision with root package name */
                                public final /* synthetic */ String f4616a;

                                {
                                    this.f4616a = r1;
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return GalleryOpenProvider.E(this.f4616a);
                                }
                            });
                        }
                    } else if (bi8.V()) {
                        kg8.c(TAG, 3, new Function0(str2) { // from class: com.oplus.aiunit.vision.hk8

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ String f5120a;

                            {
                                this.f5120a = r1;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GalleryOpenProvider.C(this.f5120a);
                            }
                        });
                    }
                } catch (NumberFormatException e) {
                    kg8.l(TAG, 3, "[extractMediaIdsFromTraditionSearch] parse id error", e);
                }
            }
            i3 = 3;
            i4 = -1;
        }
        kg8.b(TAG, 3, "[extractMediaIdsFromTraditionSearch], unique mediaIdList size:" + arrayList.size() + ", limit:" + i);
        return arrayList;
    }

    private List<Integer> extractMediaIdsFromAndesSearch(Cursor cursor, int i) {
        int i2;
        ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayList = cursor.getExtras().getParcelableArrayList("search_composite_result_entries");
        if (parcelableArrayList == null) {
            kg8.H(TAG, 3, new cl8(0));
            return arrayList;
        }
        int size = parcelableArrayList.size();
        if (i != -1) {
            i2 = Math.min(i, size);
        } else {
            i2 = size;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList2.add(Integer.valueOf(((CompositeData) parcelableArrayList.get(i3)).galleryId));
            if (bi8.V()) {
                kg8.c(TAG, 3, new sgb((CompositeData) parcelableArrayList.get(i3), 1));
            }
        }
        List<Integer> convertGalleryIdsToMediaIds = convertGalleryIdsToMediaIds(arrayList2);
        kg8.c(TAG, 3, new Function0(arrayList2, convertGalleryIdsToMediaIds, i, size) { // from class: com.oplus.aiunit.vision.dl8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ List f3321a;
            public final /* synthetic */ List b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;

            {
                this.f3321a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GalleryOpenProvider.r(this.f3321a, this.b, this.c, this.d);
            }
        });
        return convertGalleryIdsToMediaIds;
    }

    private MatrixCursor fillCursor(t tVar, StringBuilder sb) {
        ArrayList<Integer> arrayList;
        boolean z;
        String str;
        t tVar2 = tVar;
        MatrixCursor matrixCursor = new MatrixCursor(SmartOpenProvider.ALBUMS_COLUMN);
        ArrayList<Integer> arrayList2 = tVar2.s;
        int i = 0;
        while (i < arrayList2.size()) {
            long currentTimeMillis = System.currentTimeMillis();
            int intValue = arrayList2.get(i).intValue();
            HashMap<Integer, t.a> hashMap = tVar2.t;
            if (hashMap == null || hashMap.isEmpty()) {
                kg8.d(TAG, "fillCursor " + hashMap + " is null");
                return matrixCursor;
            }
            t.a aVar = hashMap.get(Integer.valueOf(intValue));
            if (aVar != null) {
                int i2 = aVar.d;
                if (i2 == 0) {
                    kg8.d(TAG, "fillCursor " + aVar.f13587a + " entry.mCount = 0");
                } else {
                    String str2 = aVar.f13587a;
                    fue fue = aVar.h;
                    String str3 = aVar.f;
                    arrayList = arrayList2;
                    if (intValue == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i3 = aVar.g;
                    if (i3 == 1) {
                        str = createAlbumTagJson(1, z);
                    } else if (i3 == 3) {
                        str = createAlbumTagJson(3, z);
                    } else {
                        str = "";
                    }
                    matrixCursor.addRow(new Object[]{"?set_path=" + fue + "&type=4&album_type=" + intValue + "&isVirtual=true&count=" + i2, str2, Integer.valueOf(i2), 4, str2, Integer.valueOf(aVar.e), str3, str});
                    sb.append(intValue);
                    sb.append(ProxyConfig.MATCH_ALL_SCHEMES);
                    sb.append(i2);
                    sb.append("|");
                    Locale locale = Locale.ENGLISH;
                    Integer valueOf = Integer.valueOf(i2);
                    kg8 kg8 = kg8.f6299a;
                    kg8.d(TAG, String.format(locale, "fillCursor: name=%s, path=%s, count=%d, fillCursorTime=%d", str2, fue, valueOf, yj3.a(currentTimeMillis)));
                    i++;
                    tVar2 = tVar;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            i++;
            tVar2 = tVar;
            arrayList2 = arrayList;
        }
        if (-1 != sb.lastIndexOf("|")) {
            sb.deleteCharAt(sb.lastIndexOf("|"));
        }
        return matrixCursor;
    }

    private void fillUpWithDetailCursor(Cursor cursor, MatrixCursor matrixCursor, int i) {
        Integer num;
        String str;
        Integer num2;
        if (cursor != null && matrixCursor != null && cursor.getCount() >= 0 && matrixCursor.getCount() < i) {
            int columnIndex = cursor.getColumnIndex(COLUMN_MEDIA_ID);
            int columnIndex2 = cursor.getColumnIndex("path");
            int columnIndex3 = cursor.getColumnIndex("datetaken");
            int columnIndex4 = cursor.getColumnIndex(COLUMN_IS_CSHOT);
            while (cursor.moveToNext()) {
                Integer num3 = null;
                if (columnIndex >= 0) {
                    num = Integer.valueOf(cursor.getInt(columnIndex));
                } else {
                    num = null;
                }
                if (columnIndex2 >= 0) {
                    str = cursor.getString(columnIndex2);
                } else {
                    str = null;
                }
                if (columnIndex3 >= 0) {
                    num2 = Integer.valueOf(cursor.getInt(columnIndex3));
                } else {
                    num2 = null;
                }
                if (columnIndex4 >= 0) {
                    num3 = Integer.valueOf(cursor.getInt(columnIndex4));
                }
                matrixCursor.addRow(new Object[]{num, str, num2, num3});
                if (matrixCursor.getCount() >= i) {
                    return;
                }
            }
        }
    }

    private ArrayList<Integer> filterAlbumType(ek8.a aVar, ArrayList<Integer> arrayList) {
        Iterator<Integer> it = arrayList.iterator();
        while (it.hasNext()) {
            int intValue = it.next().intValue();
            if (intValue != 1) {
                if (intValue != 4) {
                    if (intValue != 8) {
                        if (intValue != 16) {
                            if (intValue != 32) {
                                if (intValue != 64) {
                                    if (intValue != 128) {
                                        if (intValue != 256) {
                                            if (intValue != 512) {
                                                if (intValue == 1024 && !aVar.b.contains(VIRTUAL_OLIVE)) {
                                                    it.remove();
                                                }
                                            } else if (!aVar.b.contains(VIRTUAL_PORTRAIT_BLUR)) {
                                                it.remove();
                                            }
                                        } else if (!aVar.b.contains(VIRTUAL_SLOW_MOTION)) {
                                            it.remove();
                                        }
                                    } else if (!aVar.b.contains(VIRTUAL_FASTVIDEO)) {
                                        it.remove();
                                    }
                                } else if (!aVar.b.contains(VIRTUAL_PANORAMA)) {
                                    it.remove();
                                }
                            } else if (!aVar.b.contains(VIRTUAL_CSHOT)) {
                                it.remove();
                            }
                        } else if (!aVar.b.contains(VIRTUAL_GIF)) {
                            it.remove();
                        }
                    } else if (!aVar.b.contains(VIRTUAL_VIDEO)) {
                        it.remove();
                    }
                } else if (!aVar.b.contains(VIRTUAL_FAVORIES)) {
                    it.remove();
                }
            } else if (!aVar.b.contains(VIRTUAL_ALL_PIC)) {
                it.remove();
            }
        }
        return arrayList;
    }

    private boolean filterMediaItemForCursor(boolean z, qlc qlc) {
        if (qlc == null) {
            return false;
        }
        if (!z) {
            return true;
        }
        long Q = qlc.Q();
        if (Q == -1 || (Q & NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) != NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:0x0110 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ef  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.os.Bundle filterOlivePictures(android.os.Bundle r11) {
        /*
        // Method dump skipped, instructions count: 277
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.filterOlivePictures(android.os.Bundle):android.os.Bundle");
    }

    private void generateCursorForAiSearch(MatrixCursor matrixCursor, Cursor cursor, Map<Integer, b> map) {
        int i;
        Integer num;
        int i2;
        int i3;
        b bVar;
        GalleryOpenProvider galleryOpenProvider = this;
        Map<Integer, b> map2 = map;
        if (cursor != null && !galleryOpenProvider.mCompositeDataList.isEmpty()) {
            int columnIndex = cursor.getColumnIndex("_id");
            int columnIndex2 = cursor.getColumnIndex(COLUMN_ITEM_OPEN_DISPLAY_NAME);
            int columnIndex3 = cursor.getColumnIndex("datetaken");
            int columnIndex4 = cursor.getColumnIndex(COLUMN_ADDRESS);
            int columnIndex5 = cursor.getColumnIndex("mime_type");
            int columnIndex6 = cursor.getColumnIndex("_data");
            int columnIndex7 = cursor.getColumnIndex(COLUMN_BUCKET_NAME);
            int columnIndex8 = cursor.getColumnIndex("ocr");
            int columnIndex9 = cursor.getColumnIndex(COLUMN_TAGS);
            int columnIndex10 = cursor.getColumnIndex(COLUMN_ITEM_MODIFIED);
            int columnIndex11 = cursor.getColumnIndex(COLUMN_ITEM_OPEN_SIZE);
            while (cursor.moveToNext()) {
                if (columnIndex >= 0) {
                    num = Integer.valueOf(cursor.getInt(columnIndex));
                } else {
                    num = null;
                }
                if (num == null || (bVar = map2.get(num)) == null) {
                    i3 = columnIndex;
                    i2 = columnIndex2;
                } else {
                    i3 = columnIndex;
                    bVar.c = cursor.getString(columnIndex2);
                    i2 = columnIndex2;
                    bVar.d = cursor.getLong(columnIndex3);
                    bVar.e = cursor.getString(columnIndex4);
                    bVar.f = cursor.getString(columnIndex5);
                    bVar.g = cursor.getString(columnIndex6);
                    bVar.h = cursor.getString(columnIndex7);
                    bVar.j = cursor.getString(columnIndex8);
                    bVar.k = cursor.getString(columnIndex9);
                    bVar.m = cursor.getLong(columnIndex10);
                    bVar.n = cursor.getLong(columnIndex11);
                }
                columnIndex = i3;
                columnIndex2 = i2;
            }
            cursor.close();
            int i4 = 0;
            while (i4 < map.size()) {
                b bVar2 = map2.get(Integer.valueOf(galleryOpenProvider.mCompositeDataList.get(i4).galleryId));
                if (bVar2 != null) {
                    i = i4;
                    matrixCursor.addRow(new Object[]{Integer.valueOf(bVar2.f14302a), bVar2.b, bVar2.c, Long.valueOf(bVar2.d), bVar2.e, bVar2.f, bVar2.g, bVar2.h, bVar2.i, bVar2.j, bVar2.k, bVar2.l, Long.valueOf(bVar2.m), Long.valueOf(bVar2.n)});
                } else {
                    i = i4;
                }
                i4 = i + 1;
                galleryOpenProvider = this;
                map2 = map;
            }
        }
        matrixCursor.moveToPosition(-1);
    }

    private int getAlbumTypeFromArgs(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("album_type");
        if (queryParameter != null && !queryParameter.isEmpty()) {
            try {
                return Integer.parseInt(queryParameter);
            } catch (NumberFormatException e) {
                kg8.o(TAG, "getAlbumTypeFromArgs", e);
            }
        }
        return -1;
    }

    private ArrayList<Integer> getAlbumTypesFromArgs(String str) {
        String queryParameter;
        ArrayList<Integer> arrayList = new ArrayList<>();
        try {
            queryParameter = Uri.parse(str).getQueryParameter(ALBUM_TYPES);
        } catch (Exception e) {
            kg8.o(TAG, "getAlbumTypesFromArgs", e);
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return arrayList;
        }
        String[] split = queryParameter.split(",");
        for (String str2 : split) {
            if (!TextUtils.isEmpty(str2)) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str2)));
            }
        }
        return arrayList;
    }

    private Cursor getAllMediaItemCursor(wmc wmc, String str, String str2) {
        String str3;
        String[] strArr;
        if (wmc.B() == null) {
            return null;
        }
        if (isAscOrder(wmc.B().getOrder())) {
            str3 = " ASC";
        } else {
            str3 = " DESC";
        }
        String b2 = k03.b("datetaken", str3, ",_id", str3);
        String str4 = wmc.B().e() + " AND media_id > 0  AND " + m65.q("local_media") + str;
        String str5 = cjj.f2821a;
        StringBuilder a2 = wdo.a(" SELECT media_id,_data,mime_type,datetaken,date_modified,duration,width,height FROM local_media WHERE (volume_name != ?)");
        if (!TextUtils.isEmpty(str4)) {
            mu4.c(a2, " AND (", str4, ")");
        }
        if (ps7.m()) {
            a2.append(" UNION ALL  SELECT media_id, replace (_data,?,?) AS _data,mime_type,datetaken,date_modified,duration,width,height FROM local_media WHERE (volume_name = ?)");
            if (!TextUtils.isEmpty(str4)) {
                mu4.c(a2, " AND (", str4, ")");
            }
        }
        if (!TextUtils.isEmpty(b2)) {
            StringBuilder sb = new StringBuilder();
            sb.append(" SELECT media_id AS _id,_data,mime_type,datetaken,date_modified,duration,width,height FROM (");
            sb.append((CharSequence) a2);
            sb.append(") AS result ORDER BY ");
            sb.append(b2);
            a2 = sb;
        }
        if (!TextUtils.isEmpty(str2)) {
            a2.append(str2);
        }
        String sb2 = a2.toString();
        if (!ps7.m()) {
            strArr = cjj.b;
        } else {
            strArr = cjj.c;
        }
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = sb2;
        aVar.g = strArr;
        aVar.h = new e93();
        return (Cursor) cg2.a(aVar);
    }

    private Map<Integer, b> getAndesSearchFusionData(Cursor cursor, int i) {
        int i2;
        HashMap hashMap = new HashMap();
        ArrayList<CompositeData> parcelableArrayList = cursor.getExtras().getParcelableArrayList("search_composite_result_entries");
        this.mCompositeDataList = parcelableArrayList;
        if (parcelableArrayList == null) {
            kg8.H(TAG, 3, new lk8(0));
            return hashMap;
        }
        int size = parcelableArrayList.size();
        if (i != -1) {
            i2 = Math.min(i, size);
        } else {
            i2 = size;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.mCompositeDataList.get(i3).galleryId;
            hashMap.put(Integer.valueOf(i4), new b());
            if (bi8.V()) {
                kg8.c(TAG, 3, new Function0() { // from class: com.oplus.aiunit.vision.mk8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GalleryOpenProvider.M(CompositeData.this);
                    }
                });
            }
        }
        kg8.c(TAG, 3, new Function0(hashMap, i, size) { // from class: com.oplus.aiunit.vision.nk8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Map f7626a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.f7626a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GalleryOpenProvider.h(this.f7626a, this.b, this.c);
            }
        });
        return hashMap;
    }

    private String getCallPackage() {
        try {
            return getCallingPackage();
        } catch (SecurityException e) {
            Context context = this.getContext();
            Objects.requireNonNull(context);
            String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
            kg8.I(TAG, "getCallingPackage e:" + e);
            return nameForUid;
        }
    }

    private int getCountFromArgs(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter(COLUMN_COUNT);
        if (queryParameter != null && !queryParameter.isEmpty()) {
            try {
                return Integer.parseInt(queryParameter);
            } catch (NumberFormatException e) {
                kg8.o(TAG, "getCountFromArgs", e);
            }
        }
        return -1;
    }

    private String getCurrentType(Integer num) {
        if (num.intValue() == 2) {
            return "person";
        }
        if (num.intValue() == 1024) {
            return "memory";
        }
        if (num.intValue() == 2048) {
            return "recent";
        }
        if (num.intValue() == 32) {
            return "location";
        }
        if (num.intValue() == 16) {
            return FFmpegMediaMetadataRetriever.METADATA_KEY_DATE;
        }
        if (num.intValue() == 8) {
            return "label";
        }
        if (num.intValue() == 1) {
            return "ocr";
        }
        if (num.intValue() == 256) {
            return "multi";
        }
        if (num.intValue() != 4) {
            if (num.intValue() == 64) {
                return "child_label";
            }
            if (num.intValue() == 16384) {
                return "file_name";
            }
        }
        return FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM;
    }

    private static Object getCursorValue(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        int type = cursor.getType(i);
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i));
        }
        if (type == 3) {
            return cursor.getString(i);
        }
        if (type != 4) {
            return null;
        }
        return cursor.getBlob(i);
    }

    private void getDataFormLocalMediaForAiSearch(Map<Integer, b> map, String[] strArr, String str, String[] strArr2, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        List asList = Arrays.asList(strArr2);
        ok8 ok8 = new Function1(strArr, str, str2, map) { // from class: com.oplus.aiunit.vision.ok8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String[] f8094a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ Map d;

            {
                this.f8094a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GalleryOpenProvider.j(this.f8094a, this.b, this.c, this.d, (List) obj);
            }
        };
        Intrinsics.checkNotNullParameter(asList, "list");
        Intrinsics.checkNotNullParameter(ok8, "onBatch");
        new lz1(asList, 999, ok8).a();
        kg8.c(TAG, 3, new Function0(map, currentTimeMillis) { // from class: com.oplus.aiunit.vision.pk8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Map f8538a;
            public final /* synthetic */ long b;

            {
                this.f8538a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GalleryOpenProvider.R(this.b, this.f8538a);
            }
        });
    }

    private String getDataModifiedFromArgs(String str) {
        return Uri.parse(str).getQueryParameter(COLUMN_ITEM_MODIFIED);
    }

    private String getDateTakenFromArgs(String str) {
        return Uri.parse(str).getQueryParameter("datetaken");
    }

    private Cursor getDetailDataForAiSearch(String[] strArr, String[] strArr2, String str) {
        StringBuilder sb = new StringBuilder("_id IN (");
        for (int i = 0; i < strArr2.length; i++) {
            sb.append(Constants.STRING_VALUE_UNSET);
            if (i < strArr2.length - 1) {
                sb.append(", ");
            }
        }
        sb.append(")");
        Bundle bundle = new Bundle();
        bundle.putString("selection", sb.toString());
        bundle.putStringArray("selectionArgs", strArr2);
        bundle.putString("order", str);
        try {
            return (Cursor) CompletableFuture.supplyAsync(new tza(new zn5(bundle), 1)).exceptionally((Function) new udc(1)).get();
        } catch (InterruptedException | ExecutionException e) {
            kg8.m(TAG, 3, e, new al8(0));
            return null;
        }
    }

    private String getExtraNameFromArgs(String str) {
        return Uri.parse(str).getQueryParameter(COLUMN_EXTRA_NAMES);
    }

    public static c getFaceInfo(Context context, long j) {
        Throwable th;
        Cursor cursor;
        Exception e;
        c cVar = null;
        cVar = null;
        cVar = null;
        Cursor cursor2 = null;
        try {
            Pattern pattern = m65.f7057a;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = "SELECT scan_face._id, media_id, group_name, rect_left, rect_top, rect_right, rect_bottom, thumb_width, thumb_height, local_media.media_type FROM scan_face INNER JOIN local_media ON local_media._data=scan_face._data WHERE scan_face._id=" + j + " AND media_id > 0 ";
            aVar.h = new e93();
            cursor = (Cursor) j35.b.d(new gfi(aVar));
            if (cursor != null) {
                try {
                    try {
                        int columnIndex = cursor.getColumnIndex(COLUMN_MEDIA_ID);
                        int columnIndex2 = cursor.getColumnIndex("group_name");
                        int columnIndex3 = cursor.getColumnIndex("rect_left");
                        int columnIndex4 = cursor.getColumnIndex("rect_top");
                        int columnIndex5 = cursor.getColumnIndex("rect_right");
                        int columnIndex6 = cursor.getColumnIndex("rect_bottom");
                        int columnIndex7 = cursor.getColumnIndex("thumb_width");
                        int columnIndex8 = cursor.getColumnIndex("thumb_height");
                        int columnIndex9 = cursor.getColumnIndex("media_type");
                        if (cursor.moveToNext()) {
                            cursor.getString(columnIndex2);
                            cVar = new c(cursor.getLong(columnIndex), cursor.getFloat(columnIndex3), cursor.getFloat(columnIndex4), cursor.getFloat(columnIndex5), cursor.getFloat(columnIndex6), cursor.getFloat(columnIndex7), cursor.getFloat(columnIndex8), cursor.getInt(columnIndex9));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        kg8.o(TAG, "getFaceInfo exception:", e);
                        yfa.a(cursor);
                        return cVar;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    yfa.a(cursor2);
                    throw th;
                }
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            yfa.a(cursor2);
            throw th;
        }
        yfa.a(cursor);
        return cVar;
    }

    /* access modifiers changed from: private */
    public boolean getForceQuery(String str) {
        return STRING_TRUE.equalsIgnoreCase(Uri.parse(str).getQueryParameter(FORCE_QUERY));
    }

    private boolean getFromFromArgs(String str) {
        return STRING_TRUE.equalsIgnoreCase(Uri.parse(str).getQueryParameter(SmartOpenProvider.STRING_IS_FROM_SMART));
    }

    private Deferred<Boolean> getFuture() {
        if (this.mOpenListConfigFuture == null) {
            synchronized (this.mOpenListConfigFutureInitLock) {
                if (this.mOpenListConfigFuture == null) {
                    this.mOpenListConfigFuture = BuildersKt.async(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.rk8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return GalleryOpenProvider.o(GalleryOpenProvider.this, (CoroutineScope) obj, (Continuation) obj2);
                        }
                    });
                }
            }
        }
        return this.mOpenListConfigFuture;
    }

    private int getHealthIsDescFromArgs(String str) {
        return getIntValueFromArgs(str, COLUMN_HEALTH_IS_DESC);
    }

    private int getHealthTypeFromArgs(String str) {
        return getIntValueFromArgs(str, COLUMN_HEALTH_TYPE);
    }

    private String getIdListFromArgs(String str) {
        return Uri.parse(str).getQueryParameter(COLUMN_ID_LIST);
    }

    private int getIntValueFromArgs(String str, String str2) {
        String queryParameter = Uri.parse(str).getQueryParameter(str2);
        if (queryParameter != null && !queryParameter.isEmpty()) {
            try {
                return Integer.parseInt(queryParameter);
            } catch (NumberFormatException e) {
                kg8.l(TAG, 3, "getIntValueFromArgs with key:" + str2, e);
            }
        }
        return -1;
    }

    private boolean getIsNeedVirtualFromArgs(String str) {
        return STRING_TRUE.equalsIgnoreCase(Uri.parse(str).getQueryParameter(IS_NEED_VIRTUAL));
    }

    private boolean getIsVirtualArgs(String str) {
        return STRING_TRUE.equalsIgnoreCase(Uri.parse(str).getQueryParameter(IS_VIRTUAL));
    }

    private String getLimitFromArgs(String str) {
        return Uri.parse(str).getQueryParameter("LIMIT");
    }

    private int getMemoryIdFromArgs(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter(MEMORY_ID);
        if (queryParameter != null && !queryParameter.isEmpty()) {
            try {
                return Integer.parseInt(queryParameter);
            } catch (NumberFormatException e) {
                kg8.o(TAG, "getMemoryIdFromArgs", e);
            }
        }
        return -1;
    }

    @SuppressLint({"getLastPathSegmentRisk"})
    public static String getMimeType(@NonNull Uri uri) {
        qlc qlc = (qlc) j45.g(fue.b(uri.getPath()));
        if (qlc != null) {
            return qlc.H();
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null) {
            File file = new File(lastPathSegment);
            if (file.exists() && file.isFile()) {
                String b2 = t0d.b(file.getAbsolutePath(), null);
                kg8.b(TAG, 3, "getMimeType, " + b2 + " by file suffix");
                return b2;
            }
        }
        return null;
    }

    private String getMimeTypeFromArgs(String str) {
        return Uri.parse(str).getQueryParameter("mime_type");
    }

    private String getOffsetFromArgs(String str) {
        return Uri.parse(str).getQueryParameter("OFFSET");
    }

    private int getQueryRowLimit(@Nullable String[] strArr, int i) {
        String queryParameter = Uri.parse(kde.b(strArr)).getQueryParameter(SEARCH_ALBUM_DETAIL_RESULT_ROW_LIMIT);
        if (queryParameter == null || queryParameter.isEmpty()) {
            return i;
        }
        try {
            return Integer.parseInt(queryParameter);
        } catch (Exception e) {
            kg8.H(TAG, 3, new gll(e, 1));
            return i;
        }
    }

    private String getQueryWord(String str, boolean z) {
        String queryParameter = Uri.parse(str).getQueryParameter(amj.T);
        kg8.B(TAG, "[getQueryWord] word = " + queryParameter + ", keyword = " + str);
        if (queryParameter == null || !z) {
            return queryParameter;
        }
        return queryParameter.toLowerCase();
    }

    private String getRecommendNameFromArgs(String str) {
        return Uri.parse(str).getQueryParameter("name");
    }

    private int getSearchResultTypeFromArgs(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter(SEARCH_RESULT_TYPE);
        if (queryParameter != null && !queryParameter.isEmpty()) {
            try {
                return Integer.parseInt(queryParameter);
            } catch (NumberFormatException e) {
                kg8.o(TAG, "getSearchResultTypeFromArgs", e);
            }
        }
        return -1;
    }

    private String getSetPathFromArgs(String str) {
        return Uri.parse(str).getQueryParameter(SET_PATH);
    }

    private int getStartIndexFromArgs(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter(START_INDEX);
        if (queryParameter != null && !queryParameter.isEmpty()) {
            try {
                return Integer.parseInt(queryParameter);
            } catch (NumberFormatException e) {
                kg8.o(TAG, "getStartIndexFromArgs", e);
            }
        }
        return -1;
    }

    private int getSupportMediaType(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 2) {
            return 3;
        }
        return 2;
    }

    private int getTypeFromArgs(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("type");
        if (queryParameter != null && !queryParameter.isEmpty()) {
            try {
                return Integer.parseInt(queryParameter);
            } catch (NumberFormatException e) {
                kg8.o(TAG, "getTypeFromArgs", e);
            }
        }
        return -1;
    }

    public static Uri getUriById(Long l) {
        return MediaStore.Files.getContentUri("external", l.longValue());
    }

    private static boolean isAllowAccessUri(Context context, String str, Bundle bundle) {
        if (bundle == null) {
            kg8.I(TAG, "isAllowAccessUri, extras is null, return false");
            return false;
        }
        Uri uri = (Uri) bundle.getParcelable("imageUri");
        if (uri == null) {
            kg8.I(TAG, "isAllowAccessUri, uri is null, return false");
            return false;
        }
        try {
            if (context.createPackageContext(str, 3).checkCallingUriPermission(uri, 1) == 0) {
                return true;
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            kg8.o(TAG, "isAllowAccessUri, checkCallingUriPermission", e);
            return false;
        }
    }

    private boolean isAndesSearchEnable() {
        return bq4.d("feature_is_support_andes_search", false, false);
    }

    private boolean isAscOrder(String str) {
        int indexOf = str.indexOf("DESC");
        int indexOf2 = str.indexOf("ASC");
        if (indexOf2 <= -1 || (indexOf != -1 && indexOf2 >= indexOf)) {
            return false;
        }
        return true;
    }

    private boolean isOpenFileAccessibleDir(String str) {
        String g = OplusEnvironment.g();
        if (TextUtils.isEmpty(g)) {
            return false;
        }
        StringBuilder a2 = wdo.a(g);
        a2.append((String) j21.f5721a.getValue());
        String sb = a2.toString();
        StringBuilder a3 = wdo.a(g);
        a3.append(j21.a());
        String sb2 = a3.toString();
        if (Objects.equals(sb, str) || Objects.equals(sb2, str)) {
            return true;
        }
        return false;
    }

    private boolean isSpecialMethod(String str) {
        if (str.equals(OCS_WRITE_PERMIT) || str.equals(FILTER_OLIVE_PICTURES)) {
            return true;
        }
        return false;
    }

    private boolean isSpecialMethodNoNeedDetectPermission(String str) {
        if (str.equals(GET_PROTECTED_DIRS) || str.equals(GET_TRUSTED_PACKAGE_NAMES)) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String[] lambda$convertGalleryIdsToMediaIds$41(int i) {
        return new String[i];
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$convertGalleryIdsToMediaIds$42() {
        return "[convertGalleryIdsToMediaIds] cursor is null or empty";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$convertGalleryIdsToMediaIds$43() {
        return "[convertGalleryIdsToMediaIds] query failed";
    }

    /* access modifiers changed from: private */
    public static List lambda$convertGalleryIdsToMediaIds$44(String[] strArr, Map map, List list) {
        Integer num;
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = strArr;
            StringBuilder sb = new StringBuilder("media_id > 0  AND ");
            Pattern pattern = m65.f7057a;
            sb.append(m65.G(list.size(), "_id"));
            aVar.g = sb.toString();
            aVar.h = (String[]) list.toArray(new String[0]);
            aVar.m = new e93();
            Cursor cursor = (Cursor) aVar.b().a();
            if (cursor == null || cursor.getCount() <= 0) {
                kg8.H(TAG, 3, new sk8());
            } else {
                int columnIndex = cursor.getColumnIndex("_id");
                int columnIndex2 = cursor.getColumnIndex(COLUMN_MEDIA_ID);
                while (cursor.moveToNext()) {
                    Integer num2 = null;
                    if (columnIndex >= 0) {
                        num = Integer.valueOf(cursor.getInt(columnIndex));
                    } else {
                        num = null;
                    }
                    if (columnIndex2 >= 0) {
                        num2 = Integer.valueOf(cursor.getInt(columnIndex2));
                    }
                    if (!(num == null || num2 == null)) {
                        map.put(num, num2);
                    }
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception e) {
            kg8.m(TAG, 3, e, new tk8());
        }
        return Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$convertGalleryIdsToMediaIds$45(Integer num) {
        return "[convertGalleryIdsToMediaIds] no mediaId found for galleryId: " + num;
    }

    /* access modifiers changed from: private */
    public static String lambda$convertGalleryIdsToMediaIds$46(List list, List list2, long j) {
        StringBuilder sb = new StringBuilder("[convertGalleryIdsToMediaIds] converted ");
        sb.append(list.size());
        sb.append(" galleryIds to ");
        sb.append(list2.size());
        sb.append(" mediaIds, cost=");
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$doAndesSearch$19() {
        return "[doAndesSearch], packageBean or packageBean.getTags() is null";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$doAndesSearch$21() {
        return "[doAndesSearch] invalid index!";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$doAndesSearch$22() {
        return "[doAndesSearch] search result is empty, return";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$doAndesSearch$23(int i, int i2, int i3) {
        StringBuilder a2 = bl2.a("[doAndesSearch] type = ", i, ", count = ", i2, ", albumType = ");
        a2.append(i3);
        return a2.toString();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$doAndesSearch$24() {
        return "[doAndesSearch] error occurred when get id";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$doAndesSearch$25() {
        return "[doAndesSearch] error occurred when query";
    }

    /* access modifiers changed from: private */
    public static String lambda$doAndesSearch$26(int i, long j) {
        StringBuilder a2 = be8.a("[doAndesSearch], count=", i, ", cost=");
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, a2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$doAndesSearchForMediaIds$30() {
        return "[doAndesSearchForMediaIds], packageBean or packageBean.getTags() is null";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$doAndesSearchForMediaIds$32() {
        return "[doAndesSearchForMediaIds] error occurred when query";
    }

    /* access modifiers changed from: private */
    public static String lambda$doAndesSearchForMediaIds$33(int i, long j) {
        StringBuilder a2 = be8.a("[doAndesSearchForMediaIds], count=", i, ", cost=");
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, a2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$extractGalleryIdsFromAndesSearch$5() {
        return "[extractMediaIdsFromAndesSearch], compositeDataList is null";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$extractGalleryIdsFromAndesSearch$6(List list, int i, int i2) {
        return "[extractMediaIdsFromAndesSearch], galleryIds size:" + list.size() + ", limit:" + i + ", CompositeDataList size:" + i2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$extractIdsFromTraditionSearch$37() {
        return "[extractMediaIdsFromTraditionSearch] invalid index for id_list";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$extractIdsFromTraditionSearch$38(int i, int i2, String str) {
        StringBuilder a2 = bl2.a("[extractMediaIdsFromTraditionSearch] type = ", i, ", count = ", i2, ", name = ");
        a2.append(str);
        return a2.toString();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$extractMediaIdsFromAndesSearch$34() {
        return "[extractMediaIdsFromAndesSearch], compositeDataList is null";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$extractMediaIdsFromAndesSearch$35(CompositeData compositeData) {
        return "[extractMediaIdsFromAndesSearch], galleryId:" + compositeData.galleryId + ", score:" + compositeData.rrfScore;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$extractMediaIdsFromAndesSearch$36(List list, List list2, int i, int i2) {
        StringBuilder sb = new StringBuilder("[extractMediaIdsFromAndesSearch], galleryIds size:");
        sb.append(list.size());
        sb.append(", mediaIds size:");
        sb.append(list2.size());
        sb.append(", limit:");
        return yge.a(sb, i, ", CompositeDataList size:", i2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$getAndesSearchFusionData$27() {
        return "[getAndesSearchFusionData], mCompositeDataList is null";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$getAndesSearchFusionData$28(CompositeData compositeData) {
        return "[getAndesSearchFusionData], ID:" + compositeData.galleryId + ", score:" + compositeData.rrfScore;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$getAndesSearchFusionData$29(Map map, int i, int i2) {
        return "[getAndesSearchFusionData], size:" + map.size() + ", limit:" + i + ", CompositeDataList size:" + i2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$getDataFormLocalMediaForAiSearch$47() {
        return "getDataFormLocalMediaForAiSearch error cursor is null or cursor count is lower 0";
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List lambda$getDataFormLocalMediaForAiSearch$48(java.lang.String[] r5, java.lang.String r6, java.lang.String r7, java.util.Map r8, java.util.List r9) {
        /*
            com.oplus.aiunit.vision.ebi$a r0 = new com.oplus.aiunit.vision.ebi$a
            r0.<init>()
            r1 = 0
            r0.f6623a = r1
            r0.b = r1
            r0.f = r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r2 = "media_id > 0  AND "
            r5.<init>(r2)
            java.util.regex.Pattern r2 = com.oplus.aiunit.vision.m65.f7057a
            int r2 = r9.size()
            java.lang.String r6 = com.oplus.aiunit.vision.m65.G(r2, r6)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r0.g = r5
            java.lang.String[] r5 = new java.lang.String[r1]
            java.lang.Object[] r5 = r9.toArray(r5)
            java.lang.String[] r5 = (java.lang.String[]) r5
            r0.h = r5
            r0.k = r7
            com.oplus.aiunit.vision.e93 r5 = new com.oplus.aiunit.vision.e93
            r5.<init>()
            r0.m = r5
            com.oplus.aiunit.vision.ebi r5 = r0.b()
            java.lang.Object r5 = r5.a()
            android.database.Cursor r5 = (android.database.Cursor) r5
            r6 = 0
            if (r5 == 0) goto L_0x00b5
            int r7 = r5.getCount()     // Catch: all -> 0x00cb
            if (r7 <= 0) goto L_0x00b5
            java.lang.String r7 = "_id"
            int r7 = r5.getColumnIndex(r7)     // Catch: all -> 0x00cb
            java.lang.String r9 = "media_id"
            int r9 = r5.getColumnIndex(r9)     // Catch: all -> 0x00cb
            java.lang.String r0 = "volume_name"
            int r0 = r5.getColumnIndex(r0)     // Catch: all -> 0x00cb
            java.lang.String r1 = "description"
            int r1 = r5.getColumnIndex(r1)     // Catch: all -> 0x00cb
        L_0x0065:
            boolean r2 = r5.moveToNext()     // Catch: all -> 0x00cb
            if (r2 == 0) goto L_0x00c1
            if (r7 < 0) goto L_0x0076
            int r2 = r5.getInt(r7)     // Catch: all -> 0x00cb
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: all -> 0x00cb
            goto L_0x0077
        L_0x0076:
            r2 = r6
        L_0x0077:
            if (r9 < 0) goto L_0x0082
            int r3 = r5.getInt(r9)     // Catch: all -> 0x00cb
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: all -> 0x00cb
            goto L_0x0083
        L_0x0082:
            r3 = r6
        L_0x0083:
            if (r2 == 0) goto L_0x0065
            if (r3 == 0) goto L_0x0065
            java.lang.Object r4 = r8.get(r2)     // Catch: all -> 0x00cb
            com.oplus.gallery.openabilitypage.GalleryOpenProvider$b r4 = (com.oplus.gallery.openabilitypage.GalleryOpenProvider.b) r4     // Catch: all -> 0x00cb
            if (r4 == 0) goto L_0x0065
            int r3 = r3.intValue()     // Catch: all -> 0x00cb
            r4.f14302a = r3     // Catch: all -> 0x00cb
            if (r0 < 0) goto L_0x009c
            java.lang.String r3 = r5.getString(r0)     // Catch: all -> 0x00cb
            goto L_0x009d
        L_0x009c:
            r3 = r6
        L_0x009d:
            android.net.Uri r3 = android.provider.MediaStore.Images.Media.getContentUri(r3)     // Catch: all -> 0x00cb
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: all -> 0x00cb
            r4.b = r3     // Catch: all -> 0x00cb
            if (r1 < 0) goto L_0x00ae
            java.lang.String r3 = r5.getString(r1)     // Catch: all -> 0x00cb
            goto L_0x00af
        L_0x00ae:
            r3 = r6
        L_0x00af:
            r4.i = r3     // Catch: all -> 0x00cb
            r8.put(r2, r4)     // Catch: all -> 0x00cb
            goto L_0x0065
        L_0x00b5:
            java.lang.String r7 = "GalleryOpenProvider"
            com.oplus.aiunit.vision.exe r8 = new com.oplus.aiunit.vision.exe     // Catch: all -> 0x00cb
            r9 = 2
            r8.<init>(r9)     // Catch: all -> 0x00cb
            r9 = 3
            com.oplus.aiunit.vision.kg8.m(r7, r9, r6, r8)     // Catch: all -> 0x00cb
        L_0x00c1:
            if (r5 == 0) goto L_0x00c6
            r5.close()
        L_0x00c6:
            java.util.List r5 = java.util.Collections.emptyList()
            return r5
        L_0x00cb:
            r6 = move-exception
            if (r5 == 0) goto L_0x00d6
            r5.close()     // Catch: all -> 0x00d2
            goto L_0x00d6
        L_0x00d2:
            r5 = move-exception
            r6.addSuppressed(r5)
        L_0x00d6:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.lambda$getDataFormLocalMediaForAiSearch$48(java.lang.String[], java.lang.String, java.lang.String, java.util.Map, java.util.List):java.util.List");
    }

    /* access modifiers changed from: private */
    public static String lambda$getDataFormLocalMediaForAiSearch$49(Map map, long j) {
        StringBuilder sb = new StringBuilder("getDataFormLocalMediaForAiSearch, count=");
        q62.b(map, sb, ", cost=");
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$getDetailDataForAiSearch$51() {
        return "[getDetailDataForAiSearch] Exception in CompletableFuture supplyAsync";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Cursor lambda$getDetailDataForAiSearch$52(Throwable th) {
        kg8.m(TAG, 3, th, new fk8(0));
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$getDetailDataForAiSearch$53() {
        return "Exception in dmp query";
    }

    /* access modifiers changed from: private */
    public Boolean lambda$getFuture$0(CoroutineScope coroutineScope, Continuation continuation) {
        qi8.d("GalleryOpenProvider.getFuture");
        this.mOpenListConfig = ek8.p();
        Lazy lazy = tce.f10290a;
        try {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            JSONArray jSONArray = new JSONArray(r8j.g(context, "pref_component", "ocs_auth_result", ""));
            kg8.e("OpenAbilityCallManager", "getOcsResultFromSP jsonArray:" + jSONArray, null);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Bundle bundle = new Bundle();
                bundle.putInt("uid", jSONObject.getInt("uid"));
                bundle.putInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID));
                bundle.putString("package_name", jSONObject.getString("package_name"));
                bundle.putByteArray("permits", Base64.decode(jSONObject.getString("permits"), 2));
                tce.b.put(jSONObject.getInt("uid"), bundle);
            }
        } catch (JSONException e) {
            kg8.o("OpenAbilityCallManager", "getOcsAuthResultFromSP e", e);
        }
        qi8.g();
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(wsl wsl, int i) {
        getFuture();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$queryAiSearch$15() {
        return "[queryAiSearch] search result is empty, return";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String[] lambda$queryAiSearch$16(int i) {
        return new String[i];
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String[] lambda$queryAiSearch$17(int i) {
        return new String[i];
    }

    /* access modifiers changed from: private */
    public static String lambda$queryAiSearch$18(MatrixCursor matrixCursor, int i, long j) {
        StringBuilder sb = new StringBuilder("[queryAiSearch] resultCursor count=");
        sb.append(matrixCursor.getCount());
        sb.append(", row=");
        sb.append(matrixCursor.getColumnCount());
        sb.append(", limit=");
        sb.append(i);
        sb.append(", cost=");
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$queryAiSearchMediaIds$12() {
        return "[queryAiSearchMediaIds] start";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$queryAiSearchMediaIds$13() {
        return "[queryAiSearchMediaIds] packageBean is null";
    }

    /* access modifiers changed from: private */
    public static String lambda$queryAiSearchMediaIds$14(MatrixCursor matrixCursor, long j) {
        StringBuilder sb = new StringBuilder("[queryAiSearchMediaIds] completed, count=");
        sb.append(matrixCursor.getCount());
        sb.append(", cost=");
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }

    /* access modifiers changed from: private */
    public static String lambda$queryHealthInfo$11(int i, int i2, int i3, int i4, int i5, long j) {
        StringBuilder a2 = bl2.a("[queryHealthInfo] resultCursor count=", i, ", healthType=", i2, ", limit=");
        u61.b(a2, i3, ", ", i4, ", isDesc=");
        a2.append(i5);
        a2.append(", cost=");
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, a2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$querySearchMediaItems$2() {
        return "querySearchMediaItems, packageBean or packageBean.getTags() is null";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$querySearchMediaItems$4() {
        return "querySearchMediaItems error occurred when query";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String[] lambda$saveMediaInfoByIdList$7(int i) {
        return new String[i];
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$saveMediaInfoByIdList$8() {
        return "saveMediaInfoByIdList, cursor is null";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$saveMediaInfoByIdList$9() {
        return "saveMediaInfoByIdList error occurred when query";
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x0526, code lost:
        if (r3 != false) goto L_0x0528;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.os.Bundle matchMethod(@androidx.annotation.NonNull java.lang.String r22, java.lang.String r23, android.os.Bundle r24, com.oplus.aiunit.vision.ek8.a r25, boolean r26) {
        /*
        // Method dump skipped, instructions count: 2024
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.matchMethod(java.lang.String, java.lang.String, android.os.Bundle, com.oplus.aiunit.vision.ek8$a, boolean):android.os.Bundle");
    }

    private boolean noNeedDetectPermission(int i) {
        if (i == 9 || i == 11 || i == 12) {
            return true;
        }
        return false;
    }

    private Cursor queryAiSearch(@Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2, ek8.a aVar) {
        long currentTimeMillis = System.currentTimeMillis();
        new HashMap();
        MatrixCursor matrixCursor = new MatrixCursor(AI_SEARCH_CURSOR);
        int queryRowLimit = getQueryRowLimit(strArr2, -1);
        Map<Integer, b> doAndesSearch = doAndesSearch(strArr, str, strArr2, str2, queryRowLimit, aVar);
        if (doAndesSearch.isEmpty()) {
            kg8.H(TAG, 3, new ctc(1));
            return matrixCursor;
        }
        Set<Integer> keySet = doAndesSearch.keySet();
        getDataFormLocalMediaForAiSearch(doAndesSearch, AI_SEARCH_LOCAL_MEDIA_PROJECTION, "_id", (String[]) keySet.stream().map(new odc(3)).toArray(new wk8()), str2);
        generateCursorForAiSearch(matrixCursor, getDetailDataForAiSearch(AI_SEARCH_DMP_PROJECTION, (String[]) keySet.stream().map(new xk8()).toArray(new yk8()), str2), doAndesSearch);
        kg8.c(TAG, 3, new Function0(matrixCursor, queryRowLimit, currentTimeMillis) { // from class: com.oplus.aiunit.vision.zk8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ MatrixCursor f13033a;
            public final /* synthetic */ int b;
            public final /* synthetic */ long c;

            {
                this.f13033a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GalleryOpenProvider.V(this.f13033a, this.b, this.c);
            }
        });
        return matrixCursor;
    }

    private Cursor queryAlbumInfo(String str, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        String b2 = kde.b(strArr);
        int typeFromArgs = getTypeFromArgs(b2);
        String recommendNameFromArgs = getRecommendNameFromArgs(b2);
        String extraNameFromArgs = getExtraNameFromArgs(b2);
        boolean fromFromArgs = getFromFromArgs(b2);
        if (typeFromArgs == 2) {
            trackQueryAlbumInfo(str, currentTimeMillis);
            return getPersonsByGroupId(getContext(), Long.parseLong(recommendNameFromArgs), fromFromArgs);
        } else if (typeFromArgs != 4) {
            if (!(typeFromArgs == 8 || typeFromArgs == 16 || typeFromArgs == 32)) {
                if (typeFromArgs == 1024) {
                    trackQueryAlbumInfo(str, currentTimeMillis);
                    return getMemoryMediaIDListBySetId(getContext(), (long) getMemoryIdFromArgs(b2), fromFromArgs);
                } else if (typeFromArgs != 2048) {
                    String idListFromArgs = getIdListFromArgs(b2);
                    trackQueryAlbumInfo(str, currentTimeMillis);
                    return searchAlbumInfoByIdList(idListFromArgs, fromFromArgs);
                }
            }
            return getAlbumInfoByName(typeFromArgs, recommendNameFromArgs, extraNameFromArgs, fromFromArgs);
        } else {
            String setPathFromArgs = getSetPathFromArgs(b2);
            if (getIsVirtualArgs(b2)) {
                return getVirtualAlbumInfoByPath(setPathFromArgs, getCountFromArgs(b2), getAlbumTypeFromArgs(b2), b2);
            }
            trackQueryAlbumInfo(str, currentTimeMillis);
            return getAlbumInfoByPath(setPathFromArgs, fromFromArgs, b2);
        }
    }

    private Cursor queryCategories() {
        Resources resources = zt4.f13129a.getResources();
        String string = resources.getString(R$string.common_search_recommend_subtitle_date);
        String string2 = resources.getString(R$string.common_search_recommend_subtitle_person);
        String string3 = resources.getString(R$string.common_search_recommend_subtitle_location);
        String string4 = resources.getString(R$string.label_group_title);
        String string5 = resources.getString(R$string.common_tab_memories);
        MatrixCursor matrixCursor = new MatrixCursor(CATEGORY_PROJECTION);
        matrixCursor.addRow(new Object[]{"recommend/time/date", string, -1});
        matrixCursor.addRow(new Object[]{"recommend/location", string3, -1});
        matrixCursor.addRow(new Object[]{"recommend/person", string2, -1});
        matrixCursor.addRow(new Object[]{"recommend/label", string4, -1});
        matrixCursor.addRow(new Object[]{"recommend/memories", string5, -1});
        matrixCursor.moveToPosition(-1);
        return matrixCursor;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.database.Cursor queryFavoriteAlbums() {
        /*
            r7 = this;
            android.database.MatrixCursor r7 = new android.database.MatrixCursor
            java.lang.String[] r0 = com.oplus.gallery.openabilitypage.GalleryOpenProvider.FAVORITE_ITEM_PROJECTION
            r7.<init>(r0)
            java.lang.String r0 = com.oplus.gallery.business_lib.model.data.local.set.q.H
            r0 = 0
            r1 = 0
            com.oplus.aiunit.vision.ebi$a r2 = new com.oplus.aiunit.vision.ebi$a     // Catch: Exception -> 0x0042, all -> 0x0040
            r2.<init>()     // Catch: Exception -> 0x0042, all -> 0x0040
            r2.f6623a = r0     // Catch: Exception -> 0x0042, all -> 0x0040
            r2.b = r0     // Catch: Exception -> 0x0042, all -> 0x0040
            r3 = 2051(0x803, float:2.874E-42)
            java.lang.String r3 = com.oplus.gallery.business_lib.model.data.local.set.q.N0(r3)     // Catch: Exception -> 0x0042, all -> 0x0040
            r2.g = r3     // Catch: Exception -> 0x0042, all -> 0x0040
            java.lang.String r3 = "1"
            r2.l = r3     // Catch: Exception -> 0x0042, all -> 0x0040
            com.oplus.aiunit.vision.e93 r3 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x0042, all -> 0x0040
            r3.<init>()     // Catch: Exception -> 0x0042, all -> 0x0040
            r2.m = r3     // Catch: Exception -> 0x0042, all -> 0x0040
            com.oplus.aiunit.vision.ebi r2 = r2.b()     // Catch: Exception -> 0x0042, all -> 0x0040
            java.lang.Object r2 = r2.a()     // Catch: Exception -> 0x0042, all -> 0x0040
            android.database.Cursor r2 = (android.database.Cursor) r2     // Catch: Exception -> 0x0042, all -> 0x0040
            if (r2 == 0) goto L_0x004c
            boolean r3 = r2.moveToNext()     // Catch: Exception -> 0x003e, all -> 0x0097
            if (r3 == 0) goto L_0x004c
            com.oplus.aiunit.vision.yfa.a(r2)
            r2 = 1
            goto L_0x0050
        L_0x003e:
            r3 = move-exception
            goto L_0x0045
        L_0x0040:
            r7 = move-exception
            goto L_0x0099
        L_0x0042:
            r2 = move-exception
            r3 = r2
            r2 = r1
        L_0x0045:
            java.lang.String r4 = "FavoritesAlbum"
            java.lang.String r5 = "loadFavoritesBucketEntry exception:"
            com.oplus.aiunit.vision.kg8.o(r4, r5, r3)     // Catch: all -> 0x0097
        L_0x004c:
            com.oplus.aiunit.vision.yfa.a(r2)
            r2 = r0
        L_0x0050:
            if (r2 == 0) goto L_0x0058
            com.oplus.aiunit.vision.fue r1 = com.oplus.aiunit.vision.t1l.x1
            com.oplus.aiunit.vision.wmc r1 = com.oplus.aiunit.vision.j45.h(r1)
        L_0x0058:
            if (r1 == 0) goto L_0x0092
            int r2 = r1.q()
            java.util.List r0 = r1.M(r0, r2)
            java.util.Iterator r0 = r0.iterator()
        L_0x0066:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0092
            java.lang.Object r1 = r0.next()
            com.oplus.aiunit.vision.qlc r1 = (com.oplus.aiunit.vision.qlc) r1
            int r2 = r1.F()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = r1.w()
            java.lang.String r4 = r1.J()
            long r5 = r1.q()
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r3, r4, r1}
            r7.addRow(r1)
            goto L_0x0066
        L_0x0092:
            r0 = -1
            r7.moveToPosition(r0)
            return r7
        L_0x0097:
            r7 = move-exception
            r1 = r2
        L_0x0099:
            com.oplus.aiunit.vision.yfa.a(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.queryFavoriteAlbums():android.database.Cursor");
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0059 A[Catch: all -> 0x00a5, LOOP:0: B:24:0x0057->B:25:0x0059, LOOP_END, TryCatch #0 {all -> 0x00a5, blocks: (B:3:0x0028, B:9:0x0034, B:23:0x004e, B:25:0x0059, B:26:0x0067), top: B:38:0x0028 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.database.Cursor queryHealthInfo(java.lang.String[] r17) {
        /*
        // Method dump skipped, instructions count: 212
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.queryHealthInfo(java.lang.String[]):android.database.Cursor");
    }

    private Bundle queryLabelIdsAndSeniorScore(Bundle bundle) {
        long j;
        if (bundle == null) {
            kg8.I(TAG, "queryLabelIdsAndSeniorScore, extras is null, return");
            return null;
        }
        Uri uri = (Uri) bundle.getParcelable("imageUri");
        if (uri == null) {
            kg8.I(TAG, "queryLabelIdsAndSeniorScore, uri is null, return");
            return null;
        }
        try {
            j = ContentUris.parseId(uri);
        } catch (NumberFormatException unused) {
            kg8.n(TAG, "queryLabelIdsAndSeniorScore, uri parseId error");
            j = 0;
        }
        if (j <= 0) {
            kg8.I(TAG, "queryLabelIdsAndSeniorScore, mediaId error, return");
            return null;
        }
        Bundle bundle2 = new Bundle();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = " SELECT  group_concat (scan_label.scene_id,'|') AS scene_id,senior_media.senior_score AS senior_score FROM local_media LEFT OUTER JOIN scan_label ON local_media._original_data = scan_label._data LEFT OUTER JOIN senior_media ON local_media._original_data = senior_media._data WHERE local_media.media_id = ?  AND local_media.is_trashed != 1 ";
        aVar.g = new String[]{String.valueOf(j)};
        aVar.h = new e93();
        Cursor cursor = (Cursor) aVar.a().a();
        if (cursor != null) {
            try {
                cursor.moveToPosition(-1);
                int columnIndex = cursor.getColumnIndex("scene_id");
                int columnIndex2 = cursor.getColumnIndex(COLUMN_SENIOR_SCORE);
                while (cursor.moveToNext()) {
                    bundle2.putString("scene_id", cursor.getString(columnIndex));
                    bundle2.putFloat(COLUMN_SENIOR_SCORE, cursor.getFloat(columnIndex2));
                }
            } catch (Throwable th) {
                try {
                    cursor.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        return bundle2;
    }

    private MatrixCursor queryLocalEntrySetItem(String[] strArr) {
        String b2 = kde.b(strArr);
        int typeFromArgs = getTypeFromArgs(b2);
        return albumsToCursor(getStartIndexFromArgs(b2), getCountFromArgs(b2), ro0.a(getSupportMediaType(typeFromArgs), !getIsNeedVirtualFromArgs(b2), true));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:79:0x027e
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:86)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private android.database.Cursor queryRecommendAlbums(java.lang.String r39, java.lang.String[] r40, com.oplus.aiunit.vision.ek8.a r41) {
        /*
        // Method dump skipped, instructions count: 2675
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.queryRecommendAlbums(java.lang.String, java.lang.String[], com.oplus.aiunit.vision.ek8$a):android.database.Cursor");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.database.Cursor queryRecommendForRecentlyAdded() {
        /*
            r12 = this;
            android.database.MatrixCursor r0 = new android.database.MatrixCursor
            java.lang.String[] r1 = com.oplus.gallery.openabilitypage.GalleryOpenProvider.ITEM_PROJECTION
            r0.<init>(r1)
            r12.getContext()
            java.lang.String r12 = com.oplus.aiunit.vision.cjj.f2821a
            java.lang.String r12 = "SearchDBHelper"
            java.lang.String r1 = "media_id"
            java.lang.String r2 = "_data"
            java.lang.String r3 = "datetaken"
            java.lang.String[] r4 = new java.lang.String[]{r1, r2, r3}
            java.lang.String r5 = "date_modified DESC"
            r6 = 3
            r7 = 0
            com.oplus.aiunit.vision.ebi$a r8 = new com.oplus.aiunit.vision.ebi$a     // Catch: Exception -> 0x0096, all -> 0x0094
            r8.<init>()     // Catch: Exception -> 0x0096, all -> 0x0094
            r9 = 0
            r8.f6623a = r9     // Catch: Exception -> 0x0096, all -> 0x0094
            r8.b = r9     // Catch: Exception -> 0x0096, all -> 0x0094
            r8.f = r4     // Catch: Exception -> 0x0096, all -> 0x0094
            java.lang.String r4 = com.oplus.aiunit.vision.cjj.h()     // Catch: Exception -> 0x0096, all -> 0x0094
            r8.g = r4     // Catch: Exception -> 0x0096, all -> 0x0094
            r8.k = r5     // Catch: Exception -> 0x0096, all -> 0x0094
            com.oplus.aiunit.vision.e93 r4 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x0096, all -> 0x0094
            r4.<init>()     // Catch: Exception -> 0x0096, all -> 0x0094
            r8.m = r4     // Catch: Exception -> 0x0096, all -> 0x0094
            com.oplus.aiunit.vision.ebi r4 = new com.oplus.aiunit.vision.ebi     // Catch: Exception -> 0x0096, all -> 0x0094
            r4.<init>(r8)     // Catch: Exception -> 0x0096, all -> 0x0094
            com.oplus.aiunit.vision.j35 r5 = com.oplus.aiunit.vision.j35.b     // Catch: Exception -> 0x0096, all -> 0x0094
            java.lang.Object r4 = r5.c(r4)     // Catch: Exception -> 0x0096, all -> 0x0094
            android.database.Cursor r4 = (android.database.Cursor) r4     // Catch: Exception -> 0x0096, all -> 0x0094
            if (r4 == 0) goto L_0x0086
            int r5 = r4.getCount()     // Catch: Exception -> 0x0091, all -> 0x008f
            if (r5 != 0) goto L_0x004d
            goto L_0x0086
        L_0x004d:
            int r3 = r4.getColumnIndex(r3)     // Catch: Exception -> 0x0091, all -> 0x008f
            int r1 = r4.getColumnIndex(r1)     // Catch: Exception -> 0x0091, all -> 0x008f
            int r2 = r4.getColumnIndex(r2)     // Catch: Exception -> 0x0091, all -> 0x008f
        L_0x0059:
            boolean r5 = r4.moveToNext()     // Catch: Exception -> 0x0091, all -> 0x008f
            if (r5 == 0) goto L_0x0081
            long r7 = r4.getLong(r3)     // Catch: Exception -> 0x0091, all -> 0x008f
            java.lang.String r5 = r4.getString(r2)     // Catch: Exception -> 0x0091, all -> 0x008f
            int r10 = r4.getInt(r1)     // Catch: Exception -> 0x0091, all -> 0x008f
            java.lang.Object[] r11 = new java.lang.Object[r6]     // Catch: Exception -> 0x0091, all -> 0x008f
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: Exception -> 0x0091, all -> 0x008f
            r11[r9] = r10     // Catch: Exception -> 0x0091, all -> 0x008f
            r10 = 1
            r11[r10] = r5     // Catch: Exception -> 0x0091, all -> 0x008f
            java.lang.Long r5 = java.lang.Long.valueOf(r7)     // Catch: Exception -> 0x0091, all -> 0x008f
            r7 = 2
            r11[r7] = r5     // Catch: Exception -> 0x0091, all -> 0x008f
            r0.addRow(r11)     // Catch: Exception -> 0x0091, all -> 0x008f
            goto L_0x0059
        L_0x0081:
            r1 = -1
            r0.moveToPosition(r1)     // Catch: Exception -> 0x0091, all -> 0x008f
            goto L_0x008b
        L_0x0086:
            java.lang.String r1 = "getMediaItemListByRecentlyAdded, cursor is null!"
            com.oplus.aiunit.vision.kg8.b(r12, r6, r1)     // Catch: Exception -> 0x0091, all -> 0x008f
        L_0x008b:
            com.oplus.aiunit.vision.yfa.a(r4)
            goto L_0x009f
        L_0x008f:
            r12 = move-exception
            goto L_0x00a1
        L_0x0091:
            r1 = move-exception
            r7 = r4
            goto L_0x0097
        L_0x0094:
            r12 = move-exception
            goto L_0x00a0
        L_0x0096:
            r1 = move-exception
        L_0x0097:
            java.lang.String r2 = "getMediaItemListByRecentlyAdded Exception:"
            com.oplus.aiunit.vision.kg8.l(r12, r6, r2, r1)     // Catch: all -> 0x0094
            com.oplus.aiunit.vision.yfa.a(r7)
        L_0x009f:
            return r0
        L_0x00a0:
            r4 = r7
        L_0x00a1:
            com.oplus.aiunit.vision.yfa.a(r4)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.queryRecommendForRecentlyAdded():android.database.Cursor");
    }

    private Cursor queryRecycleFiles(String[] strArr, String str, String[] strArr2, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        String[] strArr3 = RECYCLE_FILES_COLUMN;
        if (!TextUtils.equals(Arrays.toString(strArr3), Arrays.toString(strArr))) {
            kg8.o(TAG, "queryRecycleFiles, projection wrong, projection: " + Arrays.toString(strArr), null);
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            Pattern pattern = m65.f7057a;
            str2 = "local_media.date_recycled DESC, local_media._id DESC";
        }
        String[] strArr4 = {"media_type", "_data", COLUMN_ITEM_OPEN_SIZE, COLUMN_DATE_ADD, "title", "duration"};
        MatrixCursor matrixCursor = new MatrixCursor(strArr3);
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr4;
        aVar.g = "((" + m65.w("local_media") + " AND (invalid IN (0,4))) OR invalid = 5) AND ((cshot_id = 0 ) OR _id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _original_data =  MIN (_original_data)))";
        aVar.k = str2;
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        if (cursor != null) {
            try {
                if (cursor.getCount() > 0) {
                    int columnIndex = cursor.getColumnIndex("media_type");
                    int columnIndex2 = cursor.getColumnIndex("_data");
                    int columnIndex3 = cursor.getColumnIndex(COLUMN_ITEM_OPEN_SIZE);
                    int columnIndex4 = cursor.getColumnIndex(COLUMN_DATE_ADD);
                    int columnIndex5 = cursor.getColumnIndex("title");
                    int columnIndex6 = cursor.getColumnIndex("duration");
                    while (cursor.moveToNext()) {
                        matrixCursor.addRow(new Object[]{Integer.valueOf(cursor.getInt(columnIndex)), cursor.getString(columnIndex2), Integer.valueOf(cursor.getInt(columnIndex3)), Long.valueOf(cursor.getLong(columnIndex4)), cursor.getString(columnIndex5), Long.valueOf(cursor.getLong(columnIndex6))});
                    }
                }
            } catch (Throwable th) {
                try {
                    cursor.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        StringBuilder sb = new StringBuilder("queryRecycleFiles, count: ");
        sb.append(matrixCursor.getCount());
        sb.append(", time: ");
        kg8 kg8 = kg8.f6299a;
        xn.c(currentTimeMillis, sb, TAG, null);
        return matrixCursor;
    }

    private Cursor querySearchAlbumDetail(@Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2, ek8.a aVar) {
        Closeable closeable;
        Exception e;
        Cursor querySearchAlbums;
        long currentTimeMillis = System.currentTimeMillis();
        MatrixCursor matrixCursor = new MatrixCursor(LOCAL_ITEM_PROJECTION);
        int queryRowLimit = getQueryRowLimit(strArr2, 12);
        Cursor cursor = null;
        try {
            querySearchAlbums = querySearchAlbums("searchAlbums", strArr, str, strArr2, str2, aVar);
        } catch (Exception e2) {
            e = e2;
            closeable = null;
        } catch (Throwable th) {
            th = th;
            closeable = null;
        }
        if (querySearchAlbums != null) {
            try {
            } catch (Exception e3) {
                e = e3;
                cursor = querySearchAlbums;
                closeable = null;
                try {
                    kg8.o(TAG, "[querySearchAlbumDetail] exception:", e);
                    yfa.a(cursor);
                    yfa.a(closeable);
                    matrixCursor.moveToPosition(-1);
                    StringBuilder sb = new StringBuilder("[querySearchAlbumDetail] resultCursor count=");
                    sb.append(matrixCursor.getCount());
                    sb.append(", cost=");
                    kg8 kg8 = kg8.f6299a;
                    sb.append(System.currentTimeMillis() - currentTimeMillis);
                    kg8.d(TAG, sb.toString());
                    return matrixCursor;
                } catch (Throwable th2) {
                    th = th2;
                    yfa.a(cursor);
                    yfa.a(closeable);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = querySearchAlbums;
                closeable = null;
                yfa.a(cursor);
                yfa.a(closeable);
                throw th;
            }
            if (querySearchAlbums.getCount() > 0) {
                int columnIndex = querySearchAlbums.getColumnIndex("key");
                if (columnIndex < 0) {
                    kg8.I(TAG, "[querySearchAlbumDetail] <key> column not found in querySearchAlbums result. empty result will be returned!");
                    yfa.a(querySearchAlbums);
                    return matrixCursor;
                }
                while (querySearchAlbums.moveToNext()) {
                    cursor = queryAlbumInfo("albumInfo", new String[]{querySearchAlbums.getString(columnIndex)});
                    fillUpWithDetailCursor(cursor, matrixCursor, queryRowLimit);
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (matrixCursor.getCount() >= queryRowLimit) {
                        break;
                    }
                }
                yfa.a(querySearchAlbums);
                yfa.a(cursor);
                matrixCursor.moveToPosition(-1);
                StringBuilder sb = new StringBuilder("[querySearchAlbumDetail] resultCursor count=");
                sb.append(matrixCursor.getCount());
                sb.append(", cost=");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.d(TAG, sb.toString());
                return matrixCursor;
            }
        }
        kg8.I(TAG, "[querySearchAlbumDetail] null or empty when querySearchAlbums. empty result will be returned!");
        yfa.a(querySearchAlbums);
        return matrixCursor;
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x0183  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0186  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.database.Cursor querySearchAlbums(@androidx.annotation.Nullable java.lang.String r27, @androidx.annotation.Nullable java.lang.String[] r28, @androidx.annotation.Nullable java.lang.String r29, @androidx.annotation.Nullable java.lang.String[] r30, @androidx.annotation.Nullable java.lang.String r31, com.oplus.aiunit.vision.ek8.a r32) {
        /*
        // Method dump skipped, instructions count: 454
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.querySearchAlbums(java.lang.String, java.lang.String[], java.lang.String, java.lang.String[], java.lang.String, com.oplus.aiunit.vision.ek8$a):android.database.Cursor");
    }

    private Cursor querySearchInfo(String[] strArr, Bundle bundle, ek8.a aVar) {
        ArrayList arrayList = aVar.b;
        if (arrayList == null || arrayList.isEmpty()) {
            kg8.e(TAG, "querySearchInfo, packageBean or packageBean.getTags() is null", null);
            return null;
        }
        ArrayList arrayList2 = aVar.b;
        if (!arrayList2.contains(TAG_SEARCH_INFO)) {
            kg8.e(TAG, "querySearchInfo, Tags is not contains searchInfo, Tags:" + arrayList2.toString(), null);
            return null;
        }
        return zt4.f13129a.getContentResolver().query(Uri.parse("content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider/searchInfo"), strArr, bundle, null);
    }

    private Cursor querySupportQuery() {
        MatrixCursor matrixCursor = new MatrixCursor(SUPPORT_QUERY_PROJECTION);
        matrixCursor.addRow(new Object[]{1});
        matrixCursor.moveToPosition(-1);
        return matrixCursor;
    }

    private Cursor queryTimelineCount(String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        String[] strArr2 = TIMELINE_COUNT_COLUMN;
        if (!TextUtils.equals(Arrays.toString(strArr2), Arrays.toString(strArr))) {
            kg8.n(TAG, "queryTimelineCount, projection wrong, projection: " + Arrays.toString(strArr));
            return null;
        }
        Pattern pattern = m65.f7057a;
        MatrixCursor matrixCursor = new MatrixCursor(strArr2);
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr2;
        aVar.g = MediaSetUtils.d(getContext(), 3, false) + " AND media_id > 0 ";
        aVar.m = new e93();
        Cursor cursor = (Cursor) aVar.b().a();
        if (cursor != null) {
            try {
                if (cursor.getCount() > 0) {
                    while (cursor.moveToNext()) {
                        matrixCursor.addRow(new Object[]{Integer.valueOf(cursor.getInt(0)), Integer.valueOf(cursor.getInt(1))});
                    }
                }
            } catch (Throwable th) {
                try {
                    cursor.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        StringBuilder sb = new StringBuilder("queryTimelineCount, count: ");
        sb.append(matrixCursor.getCount());
        sb.append(", time: ");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.d(TAG, sb.toString());
        return matrixCursor;
    }

    private Cursor queryVirtualAlbumSet(String str, String[] strArr, ek8.a aVar) {
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList<Integer> albumTypesFromArgs = getAlbumTypesFromArgs(kde.b(strArr));
        kg8.e(TAG, "queryVirtualAlbumSet albumTypes:" + albumTypesFromArgs, null);
        ArrayList arrayList = aVar.b;
        if (arrayList == null || arrayList.isEmpty()) {
            kg8.e(TAG, "queryVirtualAlbumSet, packageBean or packageBean.getTags() is null", null);
            addOtherVirtualFail(str, currentTimeMillis, albumTypesFromArgs, "tags is null or empty");
            return null;
        }
        wmc h = j45.h(t1l.m);
        if (h == null) {
            kg8.o(TAG, "queryVirtualAlbumSet, mediaSet is null, return null.", null);
            addOtherVirtualFail(str, currentTimeMillis, albumTypesFromArgs, "mediaSet is null");
            return null;
        }
        t tVar = (t) h;
        if (albumTypesFromArgs.size() > 0) {
            tVar.s = filterAlbumType(aVar, albumTypesFromArgs);
        } else {
            tVar.s = addAlbumTypes(aVar);
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        tVar.a0();
        long currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis2;
        StringBuilder sb = new StringBuilder();
        long currentTimeMillis4 = System.currentTimeMillis();
        MatrixCursor fillCursor = fillCursor(tVar, sb);
        kg8.e(TAG, String.format(Locale.ENGLISH, "queryVirtualAlbumSet: reloadTime=%d, fillCursorTime=%d", Long.valueOf(currentTimeMillis3), Long.valueOf(System.currentTimeMillis() - currentTimeMillis4)), null);
        fillCursor.moveToPosition(-1);
        wce.d(wce.a("QueryAlbums", str, umj.b, "1", "", String.valueOf(System.currentTimeMillis() - currentTimeMillis)), wce.c(sb.toString()));
        return fillCursor;
    }

    private static Map<Integer, Map<String, Object>> saveMediaInfoByIdList(@NonNull String[] strArr, int i, List<Integer> list) {
        Throwable th;
        Cursor cursor;
        Exception e;
        boolean z;
        String[] strArr2;
        Cursor cursor2;
        HashMap hashMap = new HashMap();
        if (list == null || list.isEmpty()) {
            return hashMap;
        }
        try {
            cursor = null;
            try {
                int length = strArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    } else if ("_id".equals(strArr[i2])) {
                        z = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (!z) {
                    strArr2 = new String[strArr.length + 1];
                    System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                    strArr2[strArr.length] = "_id";
                } else {
                    strArr2 = strArr;
                }
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = strArr2;
                StringBuilder sb = new StringBuilder();
                Pattern pattern = m65.f7057a;
                sb.append("media_id > 0 ");
                sb.append(" AND ");
                sb.append(m65.G(list.size(), "_id"));
                aVar.g = sb.toString();
                aVar.h = (String[]) list.stream().map(new dfc(3)).toArray(new jl8());
                aVar.m = new e93();
                aVar.l = i + "";
                cursor2 = (Cursor) aVar.b().a();
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
        } catch (Exception e3) {
            e = e3;
            cursor = cursor2;
            kg8.m(TAG, 3, e, new o64(1));
            yfa.a(cursor);
            return hashMap;
        } catch (Throwable th3) {
            th = th3;
            yfa.a(cursor2);
            throw th;
        }
        if (cursor2 == null) {
            kg8.H(TAG, 3, new xfh(1));
            yfa.a(cursor2);
            return hashMap;
        }
        int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("_id");
        while (cursor2.moveToNext()) {
            int i3 = cursor2.getInt(columnIndexOrThrow);
            HashMap hashMap2 = new HashMap();
            for (String str : strArr) {
                int columnIndex = cursor2.getColumnIndex(str);
                if (columnIndex >= 0) {
                    hashMap2.put(str, getCursorValue(cursor2, columnIndex));
                }
            }
            hashMap.put(Integer.valueOf(i3), hashMap2);
        }
        kg8.b(TAG, 3, "saveMediaInfoByIdList dataMap size=" + hashMap.size());
        yfa.a(cursor2);
        return hashMap;
    }

    private boolean shouldFilterOlive(String str) {
        return STRING_TRUE.equalsIgnoreCase(Uri.parse(str).getQueryParameter(FILTER_OLIVE));
    }

    private void sortQueryResultByCount(List<HashMap<String, Object>> list, String str) {
        if (!list.isEmpty()) {
            Collections.sort(list, new a());
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            String str2 = null;
            for (int i = 0; i < size; i++) {
                HashMap<String, Object> hashMap = list.get(i);
                int intValue = ((Integer) hashMap.get(amj.p0)).intValue();
                String str3 = (String) hashMap.get(amj.j0);
                if (intValue == 8) {
                    if (!TextUtils.isEmpty(str3) && str3.equalsIgnoreCase(str)) {
                        str2 = str3;
                    }
                } else if (intValue == 64) {
                    arrayList.add(hashMap);
                }
            }
            if (!(str2 == null || TextUtils.isEmpty(str2) || arrayList.isEmpty())) {
                list.removeAll(arrayList);
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    HashMap<String, Object> hashMap2 = list.get(i2);
                    String str4 = (String) hashMap2.get(amj.j0);
                    if (((Integer) hashMap2.get(amj.p0)).intValue() == 8 && str2.equalsIgnoreCase(str4)) {
                        list.addAll(i2 + 1, arrayList);
                        return;
                    }
                }
            }
        }
    }

    private void trackQueryAlbumInfo(String str, long j) {
        String str2 = umj.b;
        kg8 kg8 = kg8.f6299a;
        wce.d(wce.a("QueryAlbums", str, str2, "1", "", String.valueOf(System.currentTimeMillis() - j)), null);
    }

    private List<HashMap<String, Object>> transformCursorToList(ek8.a aVar, Cursor cursor) {
        String str;
        Cursor cursor2 = cursor;
        int columnIndex = cursor2.getColumnIndex(amj.e0);
        int columnIndex2 = cursor2.getColumnIndex(amj.p0);
        int columnIndex3 = cursor2.getColumnIndex(amj.q0);
        int columnIndex4 = cursor2.getColumnIndex(amj.j0);
        int columnIndex5 = cursor2.getColumnIndex(amj.l0);
        int columnIndex6 = cursor2.getColumnIndex(amj.n0);
        int columnIndex7 = cursor2.getColumnIndex(amj.f0);
        int columnIndex8 = cursor2.getColumnIndex(amj.S);
        ArrayList arrayList = new ArrayList();
        String str2 = "";
        String str3 = str2;
        while (cursor.moveToNext()) {
            int i = cursor2.getInt(columnIndex);
            long j = cursor2.getLong(columnIndex7);
            String string = cursor2.getString(columnIndex4);
            int i2 = cursor2.getInt(columnIndex5);
            int i3 = cursor2.getInt(columnIndex2);
            int i4 = cursor2.getInt(columnIndex3);
            String string2 = cursor2.getString(columnIndex6);
            int i5 = cursor2.getInt(columnIndex8);
            StringBuilder sb = new StringBuilder();
            if (i3 != 1) {
                str = str2;
                if (i3 != 2) {
                    int i6 = 4;
                    if (i3 != 4) {
                        if (!(i3 == 8 || i3 == 16 || i3 == 32)) {
                            if (i3 == 1024) {
                                sb.append("?type=");
                                sb.append(i3);
                                sb.append("&extra_names=&memoryId=");
                                sb.append(j);
                                ssc ssc = (ssc) j45.h(t1l.N0.d(j));
                                if (ssc != null) {
                                    boolean e = e01.j().e();
                                    Pattern pattern = m65.f7057a;
                                    ssc.d0(new ssc.a(string, (int) j, i2, "local_media.datetaken DESC, local_media.media_id DESC", e));
                                    if (!((ArrayList) ssc.s()).isEmpty()) {
                                        j = (long) ((qlc) ((ArrayList) ssc.s()).get(0)).F();
                                    }
                                }
                            } else if (i3 != 16384) {
                                sb.append("?id_list=");
                                sb.append(string2);
                                sb.append("&search_result_type=");
                                sb.append(i3);
                            }
                            str3 = str;
                        }
                        i6 = 4;
                    }
                    if (i4 == i6 && aVar.b.contains(IGNORE_SEARCH_RECYCLE)) {
                        cursor2 = cursor;
                        columnIndex = columnIndex;
                        columnIndex4 = columnIndex4;
                        columnIndex2 = columnIndex2;
                        columnIndex3 = columnIndex3;
                        columnIndex5 = columnIndex5;
                        columnIndex6 = columnIndex6;
                        columnIndex7 = columnIndex7;
                        columnIndex8 = columnIndex8;
                        str2 = str;
                    }
                    sb.append("?id_list=");
                    sb.append(string2);
                    sb.append("&search_result_type=");
                    sb.append(i3);
                    str3 = createAlbumTagJson(false, i5);
                } else {
                    sb.append("?type=");
                    sb.append(i3);
                    sb.append("&name=");
                    sb.append(i);
                    sb.append("&extra_names=null");
                    c faceInfo = getFaceInfo(getContext(), j);
                    if (faceInfo != null) {
                        str3 = createAlbumTagJson(faceInfo);
                        j = faceInfo.f14303a;
                    }
                }
            } else {
                str = str2;
                sb.append("?id_list=");
                sb.append(string2);
                sb.append("&search_result_type=");
                sb.append(i3);
                str3 = createAlbumTagJson(true, i5);
            }
            Uri uriById = getUriById(Long.valueOf(j));
            HashMap hashMap = new HashMap();
            hashMap.put("type", Integer.valueOf(i3));
            hashMap.put("name", string);
            hashMap.put(COLUMN_COUNT, Integer.valueOf(i2));
            hashMap.put(COLUMN_COVER_ID, Long.valueOf(j));
            hashMap.put("key", sb.toString());
            hashMap.put(COLUMN_COVER_URI, uriById);
            hashMap.put("albumTag", str3);
            arrayList.add(hashMap);
            cursor2 = cursor;
            columnIndex = columnIndex;
            columnIndex4 = columnIndex4;
            columnIndex2 = columnIndex2;
            columnIndex3 = columnIndex3;
            columnIndex5 = columnIndex5;
            columnIndex6 = columnIndex6;
            columnIndex7 = columnIndex7;
            columnIndex8 = columnIndex8;
            str2 = str;
        }
        return arrayList;
    }

    @Override // android.content.ContentProvider
    @SuppressLint({"ContentProviderCall"})
    public Bundle call(@NonNull String str, String str2, Bundle bundle) {
        long currentTimeMillis;
        long clearCallingIdentity;
        if (bi8.f2380a) {
            kg8.d(TAG, "call, method: " + str + ", arg:" + str2);
            if (bundle != null) {
                kg8.d(TAG, "call, extras:" + f87.f(bundle.toString()));
            }
        }
        if (str.isEmpty()) {
            kg8.d(TAG, "[call] method isEmpty");
            return super.call(str, str2, bundle);
        }
        String callPackage = getCallPackage();
        if ((!isSpecialMethodNoNeedDetectPermission(str) && CTAHelper.e(getContext(), TAG)) || (!isSpecialMethod(str) && !checkReadPermission(getContext(), callPackage, bundle))) {
            return uic.a("apiproxy_biz_code", 201);
        }
        try {
            currentTimeMillis = System.currentTimeMillis();
            int callingPid = Binder.getCallingPid();
            int callingUid = Binder.getCallingUid();
            umj.b = callPackage;
            clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                ek8.a checkPackageBean = checkPackageBean(callPackage, callingUid);
                if (str.equals(GET_OPEN_CAPABILITY_SERVICE)) {
                    return tce.c(callingPid, callingUid);
                }
                boolean c2 = CTAHelper.c(getContext(), "com.oplus.permission.safe.AUTHENTICATE", callPackage);
                if (checkPackageBean != null || c2) {
                    return matchMethod(str, str2, bundle, checkPackageBean, c2);
                }
                kg8 kg8 = kg8.f6299a;
                kg8.d(TAG, String.format(Locale.ENGLISH, "[call] time for this call is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis)));
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return null;
            } catch (Exception e) {
                kg8.o(TAG, "GalleryOpenProvider call exception", e);
                kg8.d(TAG, String.format(Locale.ENGLISH, "[call] time for this call is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis)));
                Binder.restoreCallingIdentity(clearCallingIdentity);
                kg8.d(TAG, "call super method:".concat(str));
                return super.call(str, str2, bundle);
            }
        } finally {
            kg8 kg82 = kg8.f6299a;
            kg8.d(TAG, String.format(Locale.ENGLISH, "[call] time for this call is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis)));
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        kg8.e(TAG, "delete, uriInfo: " + uri, null);
        int match = URI_MATCHER.match(uri);
        String callPackage = getCallPackage();
        int callingUid = Binder.getCallingUid();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (!noNeedDetectPermission(match) && CTAHelper.e(getContext(), TAG)) {
                return 0;
            }
            if (!((Boolean) dc5.a(this.mOpenListConfigFuture)).booleanValue()) {
                kg8.e(TAG, "delete, open list config init failed!", null);
                return 0;
            }
            ek8.a o = this.mOpenListConfig.o(callingUid, callPackage);
            if (o == null) {
                kg8.e(TAG, "delete, callPackage:" + callPackage + " isNotAllow", null);
                return 0;
            } else if (match == 9 && (arrayList3 = o.b) != null && arrayList3.contains(TAG_LOCKED_PICTURES)) {
                return izb.a(str, strArr);
            } else {
                if (match == 10 && (arrayList2 = o.b) != null && arrayList2.contains(TAG_RECYCLE_FILES)) {
                    return deleteRecycleFiles(o.f3724a, str, strArr);
                }
                if (match == 11 && (arrayList = o.b) != null && arrayList.contains(TAG_FAST_CAPTURES)) {
                    return yq7.c(str, strArr);
                }
                throw new UnsupportedOperationException("delete, uri: " + uri + ", callPackage: " + callPackage);
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x0015 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<java.lang.Integer> doAndesSearchForMediaIds(@androidx.annotation.Nullable java.lang.String[] r16, @androidx.annotation.Nullable java.lang.String r17, @androidx.annotation.Nullable java.lang.String[] r18, @androidx.annotation.Nullable java.lang.String r19, int r20, com.oplus.aiunit.vision.ek8.a r21) {
        /*
            r15 = this;
            r0 = r15
            r1 = r20
            r2 = r21
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 1
            r5 = 3
            java.lang.String r6 = "GalleryOpenProvider"
            if (r2 == 0) goto L_0x007a
            java.util.ArrayList r2 = r2.b
            if (r2 != 0) goto L_0x0015
            goto L_0x007a
        L_0x0015:
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.String r2 = "content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider"
            android.net.Uri r10 = android.net.Uri.parse(r2)
            java.lang.String r2 = com.oplus.aiunit.vision.kde.b(r18)
            java.lang.String r9 = r2.toLowerCase()
            java.lang.String r9 = r15.getQueryWord(r9, r4)
            com.oplus.aiunit.vision.jk8 r11 = new com.oplus.aiunit.vision.jk8
            r11.<init>(r9, r2)
            com.oplus.aiunit.vision.kg8.c(r6, r5, r11)
            r2 = 0
            android.content.Context r9 = com.oplus.aiunit.vision.zt4.f13129a     // Catch: Exception -> 0x005d, all -> 0x005b
            android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: Exception -> 0x005d, all -> 0x005b
            r11 = r16
            r12 = r17
            r13 = r18
            r14 = r19
            android.database.Cursor r2 = r9.query(r10, r11, r12, r13, r14)     // Catch: Exception -> 0x005d, all -> 0x005b
            if (r2 == 0) goto L_0x0066
            boolean r9 = r15.isAndesSearchEnable()     // Catch: Exception -> 0x005d, all -> 0x005b
            if (r9 == 0) goto L_0x0054
            java.util.List r0 = r15.extractMediaIdsFromAndesSearch(r2, r1)     // Catch: Exception -> 0x005d, all -> 0x005b
        L_0x0052:
            r3 = r0
            goto L_0x0066
        L_0x0054:
            java.lang.String r9 = com.oplus.aiunit.vision.amj.n0     // Catch: Exception -> 0x005d, all -> 0x005b
            java.util.List r0 = r15.extractIdsFromTraditionSearch(r2, r1, r9)     // Catch: Exception -> 0x005d, all -> 0x005b
            goto L_0x0052
        L_0x005b:
            r0 = move-exception
            goto L_0x0076
        L_0x005d:
            r0 = move-exception
            com.oplus.aiunit.vision.tfh r1 = new com.oplus.aiunit.vision.tfh     // Catch: all -> 0x005b
            r1.<init>(r4)     // Catch: all -> 0x005b
            com.oplus.aiunit.vision.kg8.m(r6, r5, r0, r1)     // Catch: all -> 0x005b
        L_0x0066:
            com.oplus.aiunit.vision.yfa.a(r2)
            int r0 = r3.size()
            com.oplus.aiunit.vision.kk8 r1 = new com.oplus.aiunit.vision.kk8
            r1.<init>(r0, r7)
            com.oplus.aiunit.vision.kg8.c(r6, r5, r1)
            return r3
        L_0x0076:
            com.oplus.aiunit.vision.yfa.a(r2)
            throw r0
        L_0x007a:
            com.oplus.aiunit.vision.fjb r0 = new com.oplus.aiunit.vision.fjb
            r0.<init>(r4)
            com.oplus.aiunit.vision.kg8.c(r6, r5, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.doAndesSearchForMediaIds(java.lang.String[], java.lang.String, java.lang.String[], java.lang.String, int, com.oplus.aiunit.vision.ek8$a):java.util.List");
    }

    public Cursor getAlbumInfoByName(int i, String str, String str2, boolean z) {
        Closeable closeable;
        Throwable th;
        Cursor cursor;
        Exception e;
        String str3;
        Cursor cursor2;
        Throwable th2;
        Cursor cursor3;
        Exception e2;
        int i2 = 1;
        if (str2 == null || TextUtils.isEmpty(str2) || str2.equals("null")) {
            try {
                try {
                    if (i == 2048) {
                        str3 = amj.s;
                    } else if (i == 16) {
                        str3 = amj.s;
                    } else if (i == 32) {
                        str3 = amj.u;
                    } else if (i == 8) {
                        str3 = amj.y;
                    } else {
                        str3 = amj.I;
                    }
                    cursor = zt4.f13129a.getContentResolver().query(URI_SUGGESTION, GROUP_PROJECTION, "keyword", new String[]{str3 + Constants.STRING_VALUE_UNSET + amj.T + "=" + str}, null);
                    if (cursor != null) {
                        try {
                            if (cursor.moveToFirst()) {
                                Cursor searchAlbumInfoByIdList = searchAlbumInfoByIdList(cursor.getString(cursor.getColumnIndexOrThrow(amj.n0)), z);
                                yfa.a(cursor);
                                return searchAlbumInfoByIdList;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            kg8.o(TAG, "getAlbumInfoByName querySearchSuggestionProvider Exception:", e);
                            yfa.a(cursor);
                            return null;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    closeable = 2048;
                    yfa.a(closeable);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                cursor = null;
            } catch (Throwable th4) {
                th = th4;
                closeable = null;
                yfa.a(closeable);
                throw th;
            }
            yfa.a(cursor);
            return null;
        }
        List<String> i3 = w07.i(str2);
        if (i3 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str4 : i3) {
            try {
                ContentResolver contentResolver = zt4.f13129a.getContentResolver();
                Uri uri = URI_SUGGESTION;
                String[] strArr = ITEM_PROJECTION;
                String[] strArr2 = new String[i2];
                strArr2[0] = amj.u + Constants.STRING_VALUE_UNSET + amj.T + "=" + str4;
                cursor3 = contentResolver.query(uri, strArr, "keyword", strArr2, null);
                if (cursor3 != null) {
                    try {
                        try {
                            if (cursor3.moveToFirst()) {
                                sb.append(cursor3.getString(cursor3.getColumnIndexOrThrow(amj.n0)));
                                sb.append(",");
                            }
                        } catch (Exception e5) {
                            e2 = e5;
                            kg8.o(TAG, "getAlbumInfoByName exception:", e2);
                            yfa.a(cursor3);
                            i2 = 1;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                        cursor2 = cursor3;
                        yfa.a(cursor2);
                        throw th2;
                    }
                }
            } catch (Exception e6) {
                e2 = e6;
                cursor3 = null;
            } catch (Throwable th6) {
                th2 = th6;
                cursor2 = null;
            }
            yfa.a(cursor3);
            i2 = 1;
        }
        int lastIndexOf = sb.lastIndexOf(",");
        if (lastIndexOf != -1) {
            sb.deleteCharAt(lastIndexOf);
        }
        return searchAlbumInfoByIdList(sb.toString(), z);
    }

    public Cursor getAlbumInfoByPath(String str, boolean z, String str2) {
        int i;
        MatrixCursor matrixCursor;
        boolean z2;
        wmc h = j45.h(fue.b(str));
        boolean shouldFilterOlive = shouldFilterOlive(str2);
        if (h == null) {
            kg8.d(TAG, " getAlbumInfoByPath " + str + " error");
            return null;
        }
        kg8.d(TAG, " getAlbumInfoByPath " + str);
        int q = h.q();
        if (q == 0) {
            return null;
        }
        List<qlc> M = h.M(0, q);
        if (M == null) {
            i = 0;
        } else {
            i = M.size();
        }
        if (i == 0) {
            return null;
        }
        if (z) {
            matrixCursor = new MatrixCursor(ALBUM_ITEM_COLUMN);
        } else {
            matrixCursor = new MatrixCursor(LOCAL_ITEM_PROJECTION);
        }
        for (qlc qlc : M) {
            String b2 = tad.b(qlc.w());
            long q2 = qlc.q();
            if (qlc instanceof uvb) {
                z2 = m65.I(qlc.n());
            } else {
                z2 = false;
            }
            String H = qlc.H();
            long p = qlc.p();
            int s = qlc.s();
            int R = qlc.R();
            int y = qlc.y();
            if (filterMediaItemForCursor(shouldFilterOlive, qlc)) {
                if (z) {
                    matrixCursor.addRow(new Object[]{Integer.valueOf(qlc.F()), b2, H, Long.valueOf(q2), Long.valueOf(p), Integer.valueOf(s), Integer.valueOf(R), Integer.valueOf(y)});
                } else {
                    Integer valueOf = Integer.valueOf(qlc.F());
                    Long valueOf2 = Long.valueOf(q2);
                    int i2 = z2 ? 1 : 0;
                    int i3 = z2 ? 1 : 0;
                    int i4 = z2 ? 1 : 0;
                    matrixCursor.addRow(new Object[]{valueOf, b2, valueOf2, Integer.valueOf(i2)});
                }
            }
        }
        matrixCursor.moveToPosition(-1);
        return matrixCursor;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:39:0x0022 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:31:0x01af */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:32:0x01b1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v9, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r9v10, resolved type: java.lang.String[] */
    /* JADX DEBUG: Multi-variable search result rejected for r9v11, resolved type: java.lang.String[] */
    /* JADX WARN: Multi-variable type inference failed */
    public Cursor getMemoryMediaIDListBySetId(Context context, long j, boolean z) {
        Cursor cursor;
        MatrixCursor matrixCursor;
        Throwable th;
        Cursor cursor2;
        Exception e;
        Cursor cursor3;
        long currentTimeMillis = System.currentTimeMillis();
        if (z) {
            String[] strArr = ALBUM_ITEM_COLUMN;
            matrixCursor = new MatrixCursor(strArr);
            cursor = strArr;
        } else {
            String[] strArr2 = MEMORIES_ITEM_PROJECTION;
            matrixCursor = new MatrixCursor(strArr2);
            cursor = strArr2;
        }
        try {
            cursor2 = null;
            try {
                Pattern pattern = m65.f7057a;
                gfi.a aVar = new gfi.a();
                aVar.f6623a = 0;
                aVar.b = 20;
                aVar.f = "SELECT local_media.media_id, local_media._data, local_media.datetaken, date_modified, date_added, duration,_size, width, height, _display_name, mime_type FROM memories_setmap INNER JOIN local_media ON local_media._data=memories_setmap._data WHERE " + ("set_id = " + j + " AND media_id > 0 ") + " ORDER BY local_media.datetaken ASC";
                aVar.g = null;
                aVar.h = new e93();
                cursor3 = (Cursor) j35.b.d(aVar.a());
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
        } catch (Exception e3) {
            e = e3;
            cursor2 = cursor3;
            kg8.K(TAG, "getMemoryMediaIDListBySetId queryMemory exception:", e);
            yfa.a(cursor2);
            cursor = cursor2;
            matrixCursor.moveToPosition(-1);
            return matrixCursor;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor3;
            yfa.a(cursor);
            throw th;
        }
        if (cursor3 == null) {
            kg8.I(TAG, "getMemoryMediaIDListBySetId cursor is null");
            yfa.a(matrixCursor);
            yfa.a(cursor3);
            return null;
        } else if (cursor3.getCount() <= 0) {
            kg8.I(TAG, "getMemoryMediaIDListBySetId cursor size is " + cursor3.getCount());
            yfa.a(matrixCursor);
            yfa.a(cursor3);
            return null;
        } else {
            int columnIndex = cursor3.getColumnIndex(COLUMN_MEDIA_ID);
            int columnIndex2 = cursor3.getColumnIndex("_data");
            int columnIndex3 = cursor3.getColumnIndex("datetaken");
            int columnIndex4 = cursor3.getColumnIndex(COLUMN_ITEM_OPEN_SIZE);
            int columnIndex5 = cursor3.getColumnIndex("width");
            int columnIndex6 = cursor3.getColumnIndex("height");
            int columnIndex7 = cursor3.getColumnIndex("mime_type");
            int columnIndex8 = cursor3.getColumnIndex(COLUMN_DATE_ADD);
            int columnIndex9 = cursor3.getColumnIndex(COLUMN_ITEM_OPEN_DISPLAY_NAME);
            int columnIndex10 = cursor3.getColumnIndex(COLUMN_ITEM_MODIFIED);
            int columnIndex11 = cursor3.getColumnIndex("duration");
            while (cursor3.moveToNext()) {
                int i = cursor3.getInt(columnIndex);
                String b2 = tad.b(cursor3.getString(columnIndex2));
                long j2 = cursor3.getLong(columnIndex3);
                String string = cursor3.getString(columnIndex7);
                int i2 = cursor3.getInt(columnIndex11);
                int i3 = cursor3.getInt(columnIndex5);
                int i4 = cursor3.getInt(columnIndex6);
                if (z) {
                    matrixCursor.addRow(new Object[]{Integer.valueOf(i), b2, string, Long.valueOf(j2), cursor3.getString(columnIndex10), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
                } else {
                    matrixCursor.addRow(new Object[]{Integer.valueOf(i), b2, Long.valueOf(j2), Long.valueOf(cursor3.getLong(columnIndex4)), Integer.valueOf(i3), Integer.valueOf(i4), string, Integer.valueOf(cursor3.getInt(columnIndex8)), cursor3.getString(columnIndex9)});
                }
                columnIndex = columnIndex;
            }
            kg8 kg8 = kg8.f6299a;
            kg8.d(TAG, "getMemoryMediaIDListBySetId costTime = " + (System.currentTimeMillis() - currentTimeMillis));
            yfa.a(cursor3);
            cursor = columnIndex4;
            matrixCursor.moveToPosition(-1);
            return matrixCursor;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x001b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x0145 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x0147 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.database.Cursor getPersonsByGroupId(android.content.Context r27, long r28, boolean r30) {
        /*
        // Method dump skipped, instructions count: 346
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.getPersonsByGroupId(android.content.Context, long, boolean):android.database.Cursor");
    }

    @SuppressLint({"getLastPathSegmentRisk"})
    public Cursor getShareCursor(Uri uri, String[] strArr) {
        int i;
        kg8.d(TAG, "getShareCursor, query shareHeif");
        String lastPathSegment = uri.getLastPathSegment();
        File file = new File(lastPathSegment);
        if (strArr == null) {
            strArr = OPEN_SHARE_ITEM_COLUMN;
        }
        String[] strArr2 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str : strArr) {
            if ("_data".equals(str)) {
                strArr2[i2] = "_data";
                i = i2 + 1;
                objArr[i2] = lastPathSegment;
            } else if (COLUMN_ITEM_OPEN_DISPLAY_NAME.equals(str)) {
                strArr2[i2] = COLUMN_ITEM_OPEN_DISPLAY_NAME;
                i = i2 + 1;
                objArr[i2] = file.getName();
            } else if (COLUMN_ITEM_OPEN_SIZE.equals(str)) {
                strArr2[i2] = COLUMN_ITEM_OPEN_SIZE;
                i = i2 + 1;
                objArr[i2] = Long.valueOf(file.length());
            } else if ("mime_type".equals(str)) {
                strArr2[i2] = "mime_type";
                i = i2 + 1;
                objArr[i2] = getType(uri);
            }
            i2 = i;
        }
        String[] copyOf = copyOf(strArr2, i2);
        Object[] copyOf2 = copyOf(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(copyOf, 1);
        matrixCursor.addRow(copyOf2);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return getMimeType(uri);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public Cursor getVirtualAlbumInfoByPath(String str, int i, int i2, String str2) {
        StringBuilder b2 = xr4.b("getVirtualAlbumInfoByPath path:", str, ", albumCount:", i, ", albumType:");
        b2.append(i2);
        kg8.e(TAG, b2.toString(), null);
        long currentTimeMillis = System.currentTimeMillis();
        wmc h = j45.h(fue.b(str));
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append(ProxyConfig.MATCH_ALL_SCHEMES);
        if (h == null) {
            kg8.e(TAG, "getVirtualAlbumInfoByPath " + str + " error", null);
            sb.append(i);
            wce.d(wce.a("QueryAlbums", str, umj.b, "0", if3.a("getVirtualAlbumInfoByPath ", str, " error"), String.valueOf(System.currentTimeMillis() - currentTimeMillis)), wce.c(sb.toString()));
            return null;
        }
        Cursor allMediaItemCursor = getAllMediaItemCursor(h, buildWhereClause(str2), buildPagingClause(str2));
        sb.append(i);
        wce.d(wce.a("QueryAlbums", str, umj.b, "1", "", String.valueOf(System.currentTimeMillis() - currentTimeMillis)), wce.c(sb.toString()));
        if (allMediaItemCursor == null) {
            kg8.e(TAG, " getVirtualAlbumInfoByPath cursor is null", null);
            return null;
        }
        allMediaItemCursor.moveToPosition(-1);
        return allMediaItemCursor;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        kg8.e(TAG, "insert, uriInfo: " + uri, null);
        int match = URI_MATCHER.match(uri);
        String callPackage = getCallPackage();
        int callingUid = Binder.getCallingUid();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (!noNeedDetectPermission(match) && CTAHelper.e(getContext(), TAG)) {
                return null;
            }
            if (!((Boolean) dc5.a(getFuture())).booleanValue()) {
                kg8.e(TAG, "insert, open list config init failed!", null);
                return null;
            }
            ek8.a o = this.mOpenListConfig.o(callingUid, callPackage);
            if (o == null) {
                kg8.e(TAG, "insert, callPackage:" + callPackage + " isNotAllow", null);
                return null;
            }
            ArrayList arrayList = o.b;
            if (match == 9 && arrayList != null && arrayList.contains(TAG_LOCKED_PICTURES)) {
                return izb.b(contentValues);
            }
            if (match == 11 && arrayList != null && arrayList.contains(TAG_FAST_CAPTURES)) {
                return yq7.d(contentValues);
            }
            throw new UnsupportedOperationException("insert, uri: " + uri + ", callPackage: " + callPackage);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        com.oplus.gallery.foundation.gstartup.a.b(new a.c() { // from class: com.oplus.aiunit.vision.uk8
            @Override // com.oplus.gallery.foundation.gstartup.a.c
            public final void a(mtl.b bVar, int i) {
                GalleryOpenProvider.n(GalleryOpenProvider.this, bVar, i);
            }
        });
        return true;
    }

    @Override // android.content.ContentProvider
    @SuppressLint({"getLastPathSegmentRisk"})
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String path = uri.getPath();
        if (path == null || (!(StringsKt__StringsKt.contains$default(path, "../", false, 2, (Object) null)) && !(StringsKt__StringsKt.contains$default(path, "..", false, 2, (Object) null)) && !(StringsKt__StringsKt.contains$default(path, "%2e%2e", false, 2, (Object) null)) && !(StringsKt__StringsKt.contains$default(path, "%u002e%u002e", false, 2, (Object) null)) && !(StringsKt__StringsKt.contains$default(path, "%252e%252e", false, 2, (Object) null)))) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            throw new SecurityException("Permission denied");
        } else if (URI_MATCHER.match(uri) != 12) {
            return super.openFile(uri, str);
        } else {
            kg8.e(TAG, "openFile, open shareHeif for fd", null);
            File file = new File(uri.getLastPathSegment());
            if (file.exists()) {
                if (isOpenFileAccessibleDir(file.getParent() + File.separator)) {
                    return ParcelFileDescriptor.open(file, 268435456);
                }
                throw new SecurityException("Permission denied");
            }
            throw new FileNotFoundException("file not found");
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:103:0x0098 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [long] */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.Throwable, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v35, types: [java.lang.Throwable, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v42, types: [java.lang.Throwable, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v48, types: [java.lang.Throwable, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v68, types: [java.lang.Throwable, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v79, types: [java.lang.Throwable, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARNING: Unknown variable types count: 7 */
    @Override // android.content.ContentProvider
    @androidx.annotation.Nullable
    @android.annotation.SuppressLint({"getLastPathSegmentRisk"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.database.Cursor query(@androidx.annotation.NonNull android.net.Uri r17, @androidx.annotation.Nullable java.lang.String[] r18, @androidx.annotation.Nullable java.lang.String r19, @androidx.annotation.Nullable java.lang.String[] r20, @androidx.annotation.Nullable java.lang.String r21) {
        /*
        // Method dump skipped, instructions count: 952
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.query(android.net.Uri, java.lang.String[], java.lang.String, java.lang.String[], java.lang.String):android.database.Cursor");
    }

    public Cursor queryAiSearchMediaIds(@Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2, ek8.a aVar) {
        kg8.c(TAG, 3, new xgb(1));
        long currentTimeMillis = System.currentTimeMillis();
        if (aVar == null) {
            kg8.H(TAG, 3, new gl8(0));
            return new MatrixCursor(new String[]{COLUMN_MEDIA_ID});
        }
        List<Integer> doAndesSearchForMediaIds = doAndesSearchForMediaIds(strArr, str, strArr2, str2, getQueryRowLimit(strArr2, -1), aVar);
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{COLUMN_MEDIA_ID});
        for (Integer num : doAndesSearchForMediaIds) {
            matrixCursor.addRow(new Object[]{num});
        }
        kg8.c(TAG, 3, new Function0(matrixCursor, currentTimeMillis) { // from class: com.oplus.aiunit.vision.hl8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ MatrixCursor f5128a;
            public final /* synthetic */ long b;

            {
                this.f5128a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GalleryOpenProvider.J(this.b, this.f5128a);
            }
        });
        return matrixCursor;
    }

    public Cursor querySearchMediaItems(@Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2, ek8.a aVar) {
        Cursor cursor;
        Throwable th;
        Cursor cursor2;
        MatrixCursor matrixCursor;
        StringBuilder sb;
        Exception e;
        List<Integer> list;
        int count;
        String[] strArr3 = strArr;
        long currentTimeMillis = System.currentTimeMillis();
        if (aVar == null || aVar.b == null) {
            kg8.c(TAG, 3, new el8(0));
            return null;
        }
        if (strArr3 == null || strArr3.length == 0) {
            strArr3 = SEARCH_ITEM_COLUMN;
        }
        int min = Math.min(999, getQueryRowLimit(strArr2, 12));
        String b2 = kde.b(strArr2);
        kg8.c(TAG, 3, new Function0(getQueryWord(b2.toLowerCase(), true), b2) { // from class: com.oplus.aiunit.vision.fl8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f4189a;
            public final /* synthetic */ String b;

            {
                this.f4189a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GalleryOpenProvider.u(this.f4189a, this.b);
            }
        });
        MatrixCursor matrixCursor2 = new MatrixCursor(strArr3);
        try {
            try {
                matrixCursor = matrixCursor2;
                try {
                    cursor2 = zt4.f13129a.getContentResolver().query(URI_SUGGESTION, new String[]{"_id"}, str, strArr2, str2);
                    if (cursor2 != null) {
                        try {
                            try {
                                if (isAndesSearchEnable()) {
                                    list = extractGalleryIdsFromAndesSearch(cursor2, min);
                                } else {
                                    list = extractIdsFromTraditionSearch(cursor2, min, amj.o0);
                                }
                                buildCursorAccordingToProjection(strArr3, list, saveMediaInfoByIdList(strArr3, min, list), matrixCursor);
                                count = matrixCursor.getCount();
                            } catch (Exception e2) {
                                e = e2;
                                kg8.m(TAG, 3, e, new wgb(1));
                                sb = new StringBuilder("querySearchMediaItems resultCursor count=0, cost=");
                                sb.append(System.currentTimeMillis() - currentTimeMillis);
                                kg8.b(TAG, 3, sb.toString());
                                yfa.a(cursor2);
                                return matrixCursor;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursor2;
                            kg8.b(TAG, 3, "querySearchMediaItems resultCursor count=0, cost=" + (System.currentTimeMillis() - currentTimeMillis));
                            yfa.a(cursor);
                            throw th;
                        }
                    } else {
                        count = 0;
                    }
                    sb = be8.a("querySearchMediaItems resultCursor count=", count, ", cost=");
                } catch (Exception e3) {
                    e = e3;
                    cursor2 = null;
                    kg8.m(TAG, 3, e, new wgb(1));
                    sb = new StringBuilder("querySearchMediaItems resultCursor count=0, cost=");
                    sb.append(System.currentTimeMillis() - currentTimeMillis);
                    kg8.b(TAG, 3, sb.toString());
                    yfa.a(cursor2);
                    return matrixCursor;
                }
            } catch (Exception e4) {
                e = e4;
                matrixCursor = matrixCursor2;
            }
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            kg8.b(TAG, 3, sb.toString());
            yfa.a(cursor2);
            return matrixCursor;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
            kg8.b(TAG, 3, "querySearchMediaItems resultCursor count=0, cost=" + (System.currentTimeMillis() - currentTimeMillis));
            yfa.a(cursor);
            throw th;
        }
    }

    public Cursor searchAlbumInfoByIdList(String str, boolean z) {
        MatrixCursor matrixCursor;
        boolean z2;
        if (str == null || TextUtils.isEmpty(str)) {
            return null;
        }
        if (z) {
            matrixCursor = new MatrixCursor(ALBUM_ITEM_COLUMN);
        } else {
            matrixCursor = new MatrixCursor(LOCAL_ITEM_PROJECTION);
        }
        Iterator it = cjj.g(str.length(), COLUMN_MEDIA_ID, str).iterator();
        while (it.hasNext()) {
            qlc qlc = (qlc) it.next();
            String b2 = tad.b(qlc.w());
            long q = qlc.q();
            if (qlc instanceof uvb) {
                z2 = m65.I(qlc.n());
            } else {
                z2 = false;
            }
            String H = qlc.H();
            int s = qlc.s();
            long p = qlc.p();
            int R = qlc.R();
            int y = qlc.y();
            if (z) {
                matrixCursor.addRow(new Object[]{Integer.valueOf(qlc.F()), b2, H, Long.valueOf(q), Long.valueOf(p), Integer.valueOf(s), Integer.valueOf(R), Integer.valueOf(y)});
            } else {
                Integer valueOf = Integer.valueOf(qlc.F());
                Long valueOf2 = Long.valueOf(q);
                int i = z2 ? 1 : 0;
                int i2 = z2 ? 1 : 0;
                int i3 = z2 ? 1 : 0;
                matrixCursor.addRow(new Object[]{valueOf, b2, valueOf2, Integer.valueOf(i)});
            }
        }
        matrixCursor.moveToPosition(-1);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        ArrayList arrayList;
        ArrayList arrayList2;
        kg8.e(TAG, "update, uriInfo: " + uri, null);
        int match = URI_MATCHER.match(uri);
        String callPackage = getCallPackage();
        int callingUid = Binder.getCallingUid();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (!noNeedDetectPermission(match) && CTAHelper.e(getContext(), TAG)) {
                return 0;
            }
            if (!((Boolean) dc5.a(this.mOpenListConfigFuture)).booleanValue()) {
                kg8.e(TAG, "update, open list config init failed!", null);
                return 0;
            }
            ek8.a o = this.mOpenListConfig.o(callingUid, callPackage);
            if (o == null) {
                kg8.e(TAG, "update, callPackage:" + callPackage + " isNotAllow", null);
                return 0;
            } else if (match == 9 && (arrayList2 = o.b) != null && arrayList2.contains(TAG_LOCKED_PICTURES)) {
                return izb.e(contentValues, str, strArr);
            } else {
                if (match == 11 && (arrayList = o.b) != null && arrayList.contains(TAG_FAST_CAPTURES)) {
                    return yq7.k(contentValues, str, strArr);
                }
                throw new UnsupportedOperationException("update, uri: " + uri + ", callPackage: " + callPackage);
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    private Object[] copyOf(Object[] objArr, int i) {
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:10:0x0005 */
    /* JADX WARN: Type inference failed for: r1v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String createAlbumTagJson(boolean r2, int r3) {
        /*
            r1 = this;
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            if (r2 == 0) goto L_0x001e
            java.lang.String r2 = "ocr"
            r3 = 1
            r1.put(r2, r3)     // Catch: JSONException -> 0x0024
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: JSONException -> 0x0024
            r2.<init>()     // Catch: JSONException -> 0x0024
            java.lang.String r3 = "cropType"
            r0 = 0
            r2.put(r3, r0)     // Catch: JSONException -> 0x0024
            java.lang.String r3 = "cropArea"
            r1.put(r3, r2)     // Catch: JSONException -> 0x0024
            goto L_0x002c
        L_0x001e:
            java.lang.String r2 = "coverType"
            r1.put(r2, r3)     // Catch: JSONException -> 0x0024
            goto L_0x002c
        L_0x0024:
            r2 = move-exception
            java.lang.String r3 = "GalleryOpenProvider"
            java.lang.String r0 = "createAlbumTagJson"
            com.oplus.aiunit.vision.kg8.o(r3, r0, r2)
        L_0x002c:
            java.lang.String r1 = r1.toString()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.GalleryOpenProvider.createAlbumTagJson(boolean, int):java.lang.String");
    }

    private String createAlbumTagJson(int i, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ALBUM_TAG_COVERTYPE, i);
            jSONObject.put(ALBUM_TAG_FAVORITE, z);
        } catch (JSONException e) {
            kg8.o(TAG, "createAlbumTagJson", e);
        }
        return jSONObject.toString();
    }

    @Override // android.content.ContentProvider
    @Nullable
    @SuppressLint({"getLastPathSegmentRisk"})
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable Bundle bundle, @Nullable CancellationSignal cancellationSignal) {
        String format;
        long currentTimeMillis = System.currentTimeMillis();
        kg8.d(TAG, "query, uriInfo: " + uri + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + uri.getPath() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + uri.getQuery() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + uri.getAuthority() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + uri.getHost() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + uri.getScheme() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + uri.getLastPathSegment() + " getPathSegments=" + uri.getPathSegments());
        String callPackage = getCallPackage();
        int callingUid = Binder.getCallingUid();
        int match = URI_MATCHER.match(uri);
        if (match != 12 && !checkReadExternalPermission(getContext(), callPackage)) {
            return null;
        }
        umj.b = callPackage;
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (match == 13) {
                try {
                    ek8.a checkQueryPermission = checkQueryPermission(callPackage, callingUid, match);
                    if (checkQueryPermission != null) {
                        return querySearchInfo(strArr, bundle, checkQueryPermission);
                    }
                    MatrixCursor matrixCursor = new MatrixCursor(CATEGORY_PROJECTION);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("error_code", "1");
                    bundle2.putString(ERROR_MSG, ERROR_MSG_NO_QUERY_PERMISSION);
                    matrixCursor.setExtras(bundle2);
                    return matrixCursor;
                } catch (Exception e) {
                    kg8.o(TAG, "query exception", e);
                    format = String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                }
            } else {
                format = String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            }
            kg8.d(TAG, format);
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return super.query(uri, strArr, bundle, cancellationSignal);
        } finally {
            kg8.d(TAG, String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis)));
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }
}
