package com.oplus.gallery.openabilitypage;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.amj;
import com.oplus.aiunit.vision.cjj;
import com.oplus.aiunit.vision.dc5;
import com.oplus.aiunit.vision.ek8;
import com.oplus.aiunit.vision.hbd;
import com.oplus.aiunit.vision.hs;
import com.oplus.aiunit.vision.izb;
import com.oplus.aiunit.vision.kde;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.mu4;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.umj;
import com.oplus.aiunit.vision.wsl;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.yq7;
import com.oplus.aiunit.vision.zt4;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.foundation.gstartup.a;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes9.dex */
public class SmartOpenProvider extends ContentProvider {
    private static final int AI_SEARCH = 21;
    private static final int ALBUM_DETAIL = 6;
    private static final int ALBUM_INFO = 2;
    private static final int ALL_RECOMMEND_ALBUMS = 4;
    public static final String AUTHORITY = "com.open.gallery.smart.provider";
    public static final String CATEGORY_ID = "categoryID";
    public static final String CATEGORY_NAME = "categoryName";
    public static final String COLUMN_ALBUM_TAG = "albumTag";
    public static final String COLUMN_ITEM_DATA = "_data";
    private static final int FAST_CAPTURES = 15;
    private static final int GET_ALBUMS = 8;
    private static final int GET_FAVORITE_ALBUMS = 9;
    private static final int GET_SUPPORT_CATEGORIES = 10;
    private static final int HEALTH_INFO = 22;
    public static final String IGNORE_CHILD_LABEL = "IgnoreChildLabel";
    public static final String IGNORE_SEARCH_ORDER = "IgnoreSearchOrder";
    public static final String IS_CTA_PERMITTED = "isCtaPermitted";
    private static final int LOCKED_PICTURES = 13;
    public static final String OPEN_PROVIDER_AUTHORITY = "com.oppo.gallery3d.open.provider";
    public static final String PATH_ALBUM_INFO = "albumInfo";
    private static final int PHOTO_PICKER_SEARCH = 23;
    private static final int PRIVATE = 3;
    public static final String QUERY_RECOMMEND_ALL = "recommend/all";
    public static final String QUERY_RECOMMEND_DATE = "recommend/time/date";
    public static final String QUERY_RECOMMEND_LABEL = "recommend/label";
    public static final String QUERY_RECOMMEND_LOCATION = "recommend/location";
    public static final String QUERY_RECOMMEND_MEMORIES = "recommend/memories";
    public static final String QUERY_RECOMMEND_PERSON = "recommend/person";
    private static final int RECOMMEND_ALBUMS = 7;
    private static final int RECYCLE_FILES = 14;
    private static final int SEARCH = 1;
    private static final int SEARCH_ALBUMS = 5;
    private static final int SEARCH_ALBUM_DETAIL = 19;
    private static final int SEARCH_INFO = 17;
    private static final int SEARCH_MEDIA_ITEMS = 20;
    public static final String SEARCH_RESULT_TYPE_MULTI = "";
    public static final String SEARCH_RESULT_TYPE_OCR = "OCR";
    public static final String SEARCH_RESULT_TYPE_SPECIAL = "GIF";
    public static final String SEARCH_RESULT_TYPE_UNKNOWN = "δ֪";
    private static final int SHARE = 16;
    public static final String STRING_IS_FROM_SMART = "isFromSmart";
    private static final int SUPPORT_QUERY = 18;
    public static final String TABLE_ALBUMS = "getAlbums";
    public static final String TABLE_ALBUM_INFO = "albumInfo";
    public static final String TABLE_ALL_RECOMMEND_ALBUMS = "albums";
    public static final String TABLE_RECOMMEND_ALBUMS = "recommendAlbums";
    public static final String TABLE_SEARCH_ALBUMS = "searchAlbums";
    public static final String TABLE_VIRTUAL_ALBUMS = "virtualAlbums";
    public static final String TAG = "SmartOpenProvider";
    private static final int TIMELINE_DATA = 12;
    private static final UriMatcher URI_MATCHER;
    private static final int VIRTUAL_ALBUMS = 11;
    public static final Uri BASE_URI = Uri.parse("content://com.open.gallery.smart.provider");
    public static final Uri URI_OPEN_PROVIDER = Uri.parse("content://com.oppo.gallery3d.open.provider");
    public static final Set<String> BREENO_INVOKED_METHODS = Collections.unmodifiableSet(new HashSet(Arrays.asList("openCloudSync", "closeCloudSync", "openCloudSyncSetting", "openAIGCEliminate", "autoEliminatePasserby", "openGroupPhoto", "faceResolution", "closeEyesRepair", "imageDebluring", "imageDereflective", "imageEnhance", "getCurrentShowPhotoUri", "getPhotoShowState", "imageComposition", "imageAiLighting")));
    public static final String COLUMN_ALBUM_ID = "albumID";
    public static final String COLUMN_ALBUM_NAME = "albumName";
    public static final String COLUMN_ALBUM_COUNT = "albumCapacity";
    public static final String COLUMN_ALBUM_COVER_ID = "coverID";
    public static final String COLUMN_ALBUM_COVER_DATA = "coverData";
    public static final String[] ALBUMS_COLUMN = {COLUMN_ALBUM_ID, COLUMN_ALBUM_NAME, COLUMN_ALBUM_COUNT, "categoryID", "categoryName", COLUMN_ALBUM_COVER_ID, COLUMN_ALBUM_COVER_DATA, "albumTag"};
    private final Object mOpenListConfigFutureInitLock = new Object();
    private volatile Deferred<Boolean> mOpenListConfigFuture = null;
    private ek8 mOpenListConfig = null;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        URI_MATCHER = uriMatcher;
        uriMatcher.addURI(AUTHORITY, "search", 1);
        uriMatcher.addURI(AUTHORITY, "albumInfo", 2);
        uriMatcher.addURI(AUTHORITY, "private", 3);
        uriMatcher.addURI(AUTHORITY, TABLE_ALL_RECOMMEND_ALBUMS, 4);
        uriMatcher.addURI(AUTHORITY, "getFavoritesAlbum", 9);
        uriMatcher.addURI(AUTHORITY, TABLE_ALBUMS, 8);
        uriMatcher.addURI(AUTHORITY, TABLE_SEARCH_ALBUMS, 5);
        uriMatcher.addURI(AUTHORITY, "albumDetail", 6);
        uriMatcher.addURI(AUTHORITY, TABLE_RECOMMEND_ALBUMS, 7);
        uriMatcher.addURI(AUTHORITY, "supportCategories", 10);
        uriMatcher.addURI(AUTHORITY, TABLE_VIRTUAL_ALBUMS, 11);
        uriMatcher.addURI(AUTHORITY, "timeline", 12);
        uriMatcher.addURI(AUTHORITY, "locked_pictures", 13);
        uriMatcher.addURI(AUTHORITY, "recyclefiles", 14);
        uriMatcher.addURI(AUTHORITY, "fast_captures", 15);
        uriMatcher.addURI(AUTHORITY, "share/*", 16);
        uriMatcher.addURI(AUTHORITY, "searchInfo", 17);
        uriMatcher.addURI(AUTHORITY, "supportQuery", 18);
        uriMatcher.addURI(AUTHORITY, "searchAlbumsDetail", 19);
        uriMatcher.addURI(AUTHORITY, GalleryOpenProvider.QUERY_SEARCH_MEDIA_ITEMS, 20);
        uriMatcher.addURI(AUTHORITY, BusinessConstants.CALL_METHOD_AISEARCH, 21);
        uriMatcher.addURI(AUTHORITY, "photopickersearch", 23);
        uriMatcher.addURI(AUTHORITY, "healthInfo", 22);
    }

    private ek8.a checkCallingPackagePermission(String str, int i, int i2) {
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

    private Deferred<Boolean> getFuture() {
        if (this.mOpenListConfigFuture == null) {
            synchronized (this.mOpenListConfigFutureInitLock) {
                if (this.mOpenListConfigFuture == null) {
                    this.mOpenListConfigFuture = BuildersKt.async(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.yyk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SmartOpenProvider.this.lambda$getFuture$0((CoroutineScope) obj, (Continuation) obj2);
                        }
                    });
                }
            }
        }
        return this.mOpenListConfigFuture;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$getFuture$0(CoroutineScope coroutineScope, Continuation continuation) {
        qi8.d("SmartOpenProvider.getFuture");
        this.mOpenListConfig = ek8.p();
        qi8.g();
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(wsl wsl, int i) {
        getFuture();
    }

    private String[] matchCategoryByType(int i, int i2, Cursor cursor) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String[] strArr = new String[3];
        Resources resources = zt4.f13129a.getResources();
        if (i == 2) {
            str5 = resources.getString(R$string.common_search_recommend_subtitle_person);
            str = cursor.getString(i2);
            str4 = "recommend/person";
        } else if (i == 8) {
            str5 = resources.getString(R$string.label_group_title);
            str = cursor.getString(i2);
            str4 = "recommend/label";
        } else if (i == 16) {
            str5 = resources.getString(R$string.common_search_recommend_subtitle_date);
            str = cursor.getString(i2);
            str4 = "recommend/time/date";
        } else if (i != 32) {
            str = "";
            if (i != 1024) {
                str3 = null;
                str2 = null;
                strArr[0] = str3;
                strArr[1] = str2;
                strArr[2] = str;
                return strArr;
            }
            str5 = resources.getString(R$string.common_tab_memories);
            str4 = "recommend/memories";
        } else {
            str5 = resources.getString(R$string.common_search_recommend_subtitle_location);
            str = cursor.getString(i2);
            str4 = "recommend/location";
        }
        str2 = str5;
        str3 = str4;
        strArr[0] = str3;
        strArr[1] = str2;
        strArr[2] = str;
        return strArr;
    }

    private boolean noNeedDetectPermission(int i) {
        if (i == 13 || i == 15 || i == 16) {
            return true;
        }
        return false;
    }

    private Cursor queryAlbumInfo(String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        StringBuilder sb = new StringBuilder();
        if (strArr2 != null) {
            for (String str3 : strArr2) {
                sb.append(str3);
            }
        }
        sb.append("&isFromSmart=true");
        try {
            return zt4.f13129a.getContentResolver().query(URI_OPEN_PROVIDER.buildUpon().appendEncodedPath("albumInfo").build(), strArr, "keyword", new String[]{sb.toString()}, str2);
        } catch (Exception e) {
            kg8.o(TAG, "searchAlbumInfo exception:", e);
            return null;
        }
    }

    private Cursor queryGalleryOpenProvider(String str, String[] strArr, String str2, String[] strArr2, String str3) {
        try {
            return zt4.f13129a.getContentResolver().query(URI_OPEN_PROVIDER.buildUpon().appendEncodedPath(str).build(), strArr, str2, strArr2, str3);
        } catch (Exception e) {
            kg8.o(TAG, "queryGalleryOpenProvider exception:", e);
            return null;
        }
    }

    /* JADX INFO: finally extract failed */
    private Cursor queryRecommendAlbums(String str, String[] strArr, String str2, String[] strArr2, String str3) {
        Cursor cursor;
        MatrixCursor matrixCursor = new MatrixCursor(ALBUMS_COLUMN);
        Uri build = URI_OPEN_PROVIDER.buildUpon().appendEncodedPath(TABLE_RECOMMEND_ALBUMS).build();
        String b = kde.b(strArr2);
        char c = 0;
        if (!b.isEmpty() && b.charAt(0) == '?') {
            b = b.substring(1);
        }
        try {
            StringBuilder b2 = hbd.b("recommend/all?force=false", b);
            StringBuilder sb = new StringBuilder();
            cursor = null;
            try {
                cursor = zt4.f13129a.getContentResolver().query(build, strArr, "keyword", new String[]{b2.toString()}, str3);
                if (cursor != null) {
                    int columnIndex = cursor.getColumnIndex("type");
                    int columnIndex2 = cursor.getColumnIndex("name");
                    int columnIndex3 = cursor.getColumnIndex("key");
                    int columnIndex4 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_COVER_ID);
                    int columnIndex5 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_COUNT);
                    int columnIndex6 = cursor.getColumnIndex("albumTag");
                    while (cursor.moveToNext()) {
                        sb.append(Long.valueOf(cursor.getLong(columnIndex4)));
                        sb.append(",");
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    HashMap c2 = cjj.c(getContext(), sb.toString());
                    cursor.moveToPosition(-1);
                    while (cursor.moveToNext()) {
                        String string = cursor.getString(columnIndex3);
                        String string2 = cursor.getString(columnIndex2);
                        int i = cursor.getInt(columnIndex5);
                        Long valueOf = Long.valueOf(cursor.getLong(columnIndex4));
                        String[] matchCategoryByType = matchCategoryByType(cursor.getInt(columnIndex), columnIndex6, cursor);
                        matrixCursor.addRow(new Object[]{string, string2, Integer.valueOf(i), matchCategoryByType[c], matchCategoryByType[1], valueOf, (String) c2.get(valueOf), matchCategoryByType[2]});
                        columnIndex = columnIndex;
                        c = 0;
                    }
                }
            } catch (Exception e) {
                kg8.o(TAG, "queryRecommendAlbums exception:", e);
            }
            yfa.a(cursor);
            matrixCursor.moveToPosition(-1);
            return matrixCursor;
        } catch (Throwable th) {
            yfa.a(cursor);
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    private Cursor querySearchAlbums(@Nullable String[] strArr, @Nullable String[] strArr2, @Nullable String str, ek8.a aVar) {
        boolean z;
        ArrayList arrayList;
        Uri build = URI_OPEN_PROVIDER.buildUpon().appendEncodedPath(TABLE_SEARCH_ALBUMS).build();
        String trim = kde.b(strArr2).trim();
        Cursor cursor = null;
        if (trim == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(amj.I);
            sb.append(Constants.STRING_VALUE_UNSET);
            sb.append(amj.T + "=" + trim);
            sb.append(BuildHeader.CONNECT_CHAR);
            sb.append(amj.X + "=false");
            MatrixCursor matrixCursor = new MatrixCursor(ALBUMS_COLUMN);
            StringBuilder sb2 = new StringBuilder();
            try {
                boolean z2 = true;
                cursor = zt4.f13129a.getContentResolver().query(build, strArr, "keyword", new String[]{sb.toString()}, str);
                if (cursor != null) {
                    int columnIndex = cursor.getColumnIndex("type");
                    int columnIndex2 = cursor.getColumnIndex("name");
                    int columnIndex3 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_COUNT);
                    int columnIndex4 = cursor.getColumnIndex("key");
                    int columnIndex5 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_COVER_ID);
                    int columnIndex6 = cursor.getColumnIndex("albumTag");
                    while (cursor.moveToNext()) {
                        sb2.append(Long.valueOf(cursor.getLong(columnIndex5)));
                        sb2.append(",");
                    }
                    if (sb2.length() > 0) {
                        sb2.deleteCharAt(sb2.length() - 1);
                    }
                    HashMap c = cjj.c(getContext(), sb2.toString());
                    cursor.moveToPosition(-1);
                    while (cursor.moveToNext()) {
                        int i = cursor.getInt(columnIndex);
                        if (i != 64 || aVar == null || (arrayList = aVar.b) == null || !arrayList.contains(IGNORE_CHILD_LABEL)) {
                            String searchResultCategory = getSearchResultCategory(i);
                            if (SEARCH_RESULT_TYPE_UNKNOWN.equals(searchResultCategory)) {
                                z = z2;
                            } else {
                                Long valueOf = Long.valueOf(cursor.getLong(columnIndex5));
                                String string = cursor.getString(columnIndex2);
                                int i2 = cursor.getInt(columnIndex3);
                                String string2 = cursor.getString(columnIndex4);
                                String string3 = cursor.getString(columnIndex6);
                                String str2 = "";
                                if (c != null) {
                                    str2 = (String) c.get(valueOf);
                                }
                                z = true;
                                matrixCursor.addRow(new Object[]{string2, string, Integer.valueOf(i2), Integer.valueOf(i), searchResultCategory, valueOf, str2, string3});
                            }
                            z2 = z;
                        }
                    }
                }
            } catch (Exception e) {
                kg8.o(TAG, "querySearchAlbums exception:", e);
            }
            yfa.a(cursor);
            matrixCursor.moveToPosition(-1);
            return matrixCursor;
        } catch (Throwable th) {
            yfa.a(cursor);
            throw th;
        }
    }

    private Cursor querySearchInfo(String str, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        return zt4.f13129a.getContentResolver().query(URI_OPEN_PROVIDER.buildUpon().appendEncodedPath(str).build(), strArr, bundle, cancellationSignal);
    }

    private Cursor queryVirtualAlbums(String str, String[] strArr, String str2, String[] strArr2, String str3) {
        try {
            return zt4.f13129a.getContentResolver().query(URI_OPEN_PROVIDER.buildUpon().appendEncodedPath(TABLE_VIRTUAL_ALBUMS).build(), strArr, str2, strArr2, str3);
        } catch (Exception e) {
            kg8.o(TAG, "queryVirtualAlbums exception:", e);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    @SuppressLint({"ContentProviderCall"})
    public Bundle call(@NonNull String str, String str2, Bundle bundle) {
        boolean z;
        StringBuilder a2 = xdo.a("call, method: ", str, ", arg:", str2, ", extras:");
        a2.append(bundle);
        kg8.d(TAG, a2.toString());
        long currentTimeMillis = System.currentTimeMillis();
        try {
            if (str.isEmpty()) {
                kg8.d(TAG, "[call] method isEmpty");
                return super.call(str, str2, bundle);
            }
            if (!str.equals(GalleryOpenProvider.IS_SMART_GALLERY_AVAILABLE) && !str.equals(GalleryOpenProvider.GET_THUMBNAIL) && !str.equals(GalleryOpenProvider.OCS_WRITE_PERMIT) && !str.equals(GalleryOpenProvider.GET_RESOURCE_VERSION_LIST) && !str.equals(GalleryOpenProvider.GET_LABEL_IDS_SENIOR_SCORE) && !str.equals(GalleryOpenProvider.FILTER_OLIVE_PICTURES) && !BREENO_INVOKED_METHODS.contains(str) && !str.equals(GalleryOpenProvider.GET_PROTECTED_DIRS) && !str.equals(GalleryOpenProvider.GET_TRUSTED_PACKAGE_NAMES) && !str.equals(GalleryOpenProvider.INSERT_RECYCLE_BIN)) {
                boolean z2 = true;
                if (Intrinsics.areEqual(str, "watermark.hasWatermark")) {
                    z = true;
                } else {
                    z = Intrinsics.areEqual(str, "watermark.remove");
                }
                if (!z && !str.equals(GalleryOpenProvider.GET_OPEN_CAPABILITY_SERVICE)) {
                    if (str.equals(IS_CTA_PERMITTED)) {
                        if (CTAHelper.k()) {
                            z2 = false;
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean(str, z2);
                        return bundle2;
                    }
                    kg8.d(TAG, String.format(Locale.ENGLISH, "time for this call is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis)));
                    kg8.d(TAG, "call super method:".concat(str));
                    return super.call(str, str2, bundle);
                }
            }
            return zt4.f13129a.getContentResolver().call(GalleryOpenProvider.BASE_URI, str, str2, bundle);
        } finally {
            kg8.d(TAG, String.format(Locale.ENGLISH, "time for this call is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis)));
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        kg8.e(TAG, "delete, uriInfo: " + uri, null);
        int match = URI_MATCHER.match(uri);
        String callingPackage = getCallingPackage();
        int callingUid = Binder.getCallingUid();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            ek8.a checkCallingPackagePermission = checkCallingPackagePermission(callingPackage, callingUid, match);
            if (checkCallingPackagePermission == null) {
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return 0;
            }
            ArrayList arrayList = checkCallingPackagePermission.b;
            if (match == 13 && arrayList != null && arrayList.contains(GalleryOpenProvider.TAG_LOCKED_PICTURES)) {
                int a2 = izb.a(str, strArr);
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return a2;
            } else if (match == 14 && arrayList != null && arrayList.contains(GalleryOpenProvider.TAG_RECYCLE_FILES)) {
                int deleteRecycleFiles = GalleryOpenProvider.deleteRecycleFiles(checkCallingPackagePermission.f3724a, str, strArr);
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return deleteRecycleFiles;
            } else if (match != 15 || arrayList == null || !arrayList.contains(GalleryOpenProvider.TAG_FAST_CAPTURES)) {
                throw new UnsupportedOperationException("delete, uri: " + uri + ", callPackage: " + callingPackage);
            } else {
                int c = yq7.c(str, strArr);
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return c;
            }
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    public String getSearchResultCategory(int i) {
        Resources resources = zt4.f13129a.getResources();
        if (i == 1) {
            return SEARCH_RESULT_TYPE_OCR;
        }
        if (i == 2) {
            return resources.getString(R$string.common_search_recommend_subtitle_person);
        }
        if (i == 4) {
            return resources.getString(R$string.common_set_label_local_albums);
        }
        if (i != 8) {
            if (i == 16) {
                return resources.getString(R$string.common_search_recommend_subtitle_date);
            }
            if (i == 32) {
                return resources.getString(R$string.common_search_recommend_subtitle_location);
            }
            if (i != 64) {
                if (i == 256) {
                    return "";
                }
                if (i == 512) {
                    return SEARCH_RESULT_TYPE_SPECIAL;
                }
                if (i == 1024) {
                    return resources.getString(R$string.common_tab_memories);
                }
                if (i != 16384) {
                    return SEARCH_RESULT_TYPE_UNKNOWN;
                }
                return resources.getString(R$string.common_search_result_type_file_name);
            }
        }
        return resources.getString(R$string.label_group_title);
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return GalleryOpenProvider.getMimeType(uri);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        kg8.e(TAG, "insert, uriInfo: " + uri, null);
        int match = URI_MATCHER.match(uri);
        String callingPackage = getCallingPackage();
        int callingUid = Binder.getCallingUid();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            ek8.a checkCallingPackagePermission = checkCallingPackagePermission(callingPackage, callingUid, match);
            if (checkCallingPackagePermission == null) {
                return null;
            }
            ArrayList arrayList = checkCallingPackagePermission.b;
            if (match == 13 && arrayList != null && arrayList.contains(GalleryOpenProvider.TAG_LOCKED_PICTURES)) {
                return izb.b(contentValues);
            }
            if (match == 15 && arrayList != null && arrayList.contains(GalleryOpenProvider.TAG_FAST_CAPTURES)) {
                return yq7.d(contentValues);
            }
            throw new UnsupportedOperationException("insert, uri: " + uri + ", callPackage: " + callingPackage);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        a.b(new a.c() { // from class: com.oplus.aiunit.vision.zyk
            @Override // com.oplus.gallery.foundation.gstartup.a.c
            public final void a(mtl.b bVar, int i) {
                SmartOpenProvider.this.lambda$onCreate$1(bVar, i);
            }
        });
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    @SuppressLint({"getLastPathSegmentRisk"})
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        String str3;
        int match;
        ek8.a aVar;
        String str4;
        Cursor cursor;
        long currentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("query, uriInfo: ");
        sb.append(uri);
        sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        sb.append(uri.getPath());
        sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        sb.append(uri.getQuery());
        sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        sb.append(uri.getAuthority());
        sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        sb.append(uri.getHost());
        sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        sb.append(uri.getScheme());
        sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        sb.append(uri.getLastPathSegment());
        sb.append(" getPathSegments=");
        sb.append(uri.getPathSegments());
        mu4.c(sb, " selection=", str, " selectionArgs=");
        sb.append(Arrays.toString(strArr2));
        kg8.e(TAG, sb.toString(), null);
        String nameForUid = getContext().getPackageManager().getNameForUid(Binder.getCallingUid());
        if (!GalleryOpenProvider.checkReadExternalPermission(getContext(), nameForUid)) {
            return null;
        }
        try {
            umj.b = nameForUid;
            try {
                match = URI_MATCHER.match(uri);
                String b = kde.b(strArr2);
                if (StringsKt.k(GalleryOpenProvider.STRING_TRUE, Uri.parse(b).getQueryParameter(GalleryOpenProvider.FROM_OCS))) {
                    aVar = kde.a(b);
                } else {
                    aVar = checkCallingPackagePermission(nameForUid, Binder.getCallingUid(), match);
                }
            } catch (Exception e) {
                kg8.o(TAG, "SmartOpenProvider query exception", e);
                str3 = String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            }
            if (match != 16 && aVar == null) {
                return null;
            }
            switch (match) {
                case 1:
                    cursor = querySearchAlbums(strArr, strArr2, str2, aVar);
                    str4 = String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    break;
                case 2:
                    cursor = queryAlbumInfo(strArr, str, strArr2, str2);
                    str4 = String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    break;
                case 3:
                    cursor = queryVirtualAlbums(uri.getPath(), strArr, str, strArr2, str2);
                    str4 = String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    break;
                case 4:
                    cursor = queryRecommendAlbums(uri.getPath(), strArr, str, strArr2, str2);
                    str4 = String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    break;
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    cursor = queryGalleryOpenProvider(uri.getEncodedPath(), strArr, str, strArr2, str2);
                    str4 = String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    break;
                case 6:
                    cursor = queryGalleryOpenProvider("albumInfo", strArr, str, strArr2, str2);
                    str4 = String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    break;
                case 17:
                default:
                    str3 = String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    kg8.e(TAG, str3, null);
                    return null;
            }
            kg8.e(TAG, str4, null);
            return cursor;
        } finally {
            kg8.e(TAG, String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis)), null);
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        kg8.e(TAG, "update, uriInfo: " + uri, null);
        int match = URI_MATCHER.match(uri);
        String callingPackage = getCallingPackage();
        int callingUid = Binder.getCallingUid();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            ek8.a checkCallingPackagePermission = checkCallingPackagePermission(callingPackage, callingUid, match);
            if (checkCallingPackagePermission == null) {
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return 0;
            }
            ArrayList arrayList = checkCallingPackagePermission.b;
            if (match == 13 && arrayList != null && arrayList.contains(GalleryOpenProvider.TAG_LOCKED_PICTURES)) {
                int e = izb.e(contentValues, str, strArr);
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return e;
            } else if (match != 15 || arrayList == null || !arrayList.contains(GalleryOpenProvider.TAG_FAST_CAPTURES)) {
                throw new UnsupportedOperationException("update, uri: " + uri + ", callPackage: " + callingPackage);
            } else {
                int k = yq7.k(contentValues, str, strArr);
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return k;
            }
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @Override // android.content.ContentProvider
    @Nullable
    @SuppressLint({"getLastPathSegmentRisk"})
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable Bundle bundle, @Nullable CancellationSignal cancellationSignal) {
        long currentTimeMillis;
        String format;
        try {
            currentTimeMillis = System.currentTimeMillis();
            kg8.d(TAG, "query, uriInfo: " + uri + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + uri.getPath() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + uri.getQuery() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + uri.getAuthority() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + uri.getHost() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + uri.getScheme() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + uri.getLastPathSegment() + " getPathSegments=" + uri.getPathSegments());
            try {
            } catch (Exception e) {
                kg8.o(TAG, "query exception", e);
                format = String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            }
            if (URI_MATCHER.match(uri) == 17) {
                return querySearchInfo(uri.getPath(), strArr, bundle, cancellationSignal);
            }
            format = String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            kg8.d(TAG, format);
            return super.query(uri, strArr, bundle, cancellationSignal);
        } finally {
            kg8.d(TAG, String.format(Locale.ENGLISH, "time for this query is %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis)));
        }
    }
}
