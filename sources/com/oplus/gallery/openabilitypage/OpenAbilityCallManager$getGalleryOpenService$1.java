package com.oplus.gallery.openabilitypage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Binder;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.lde;
import com.oplus.aiunit.vision.tce;
import com.oplus.aiunit.vision.zt4;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.ocs.gallery.galleryService.AlbumBean;
import com.oplus.ocs.gallery.galleryService.IOpenCapability;
import com.oplus.ocs.gallery.galleryService.MediaItemBean;
import com.oplus.ocs.gallery.galleryService.OptionsParcelable;
import com.oplus.ocs.gallery.galleryService.RecommendAlbumBean;
import com.oplus.ocs.gallery.galleryService.VirtualAlbumBean;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: OpenAbilityCallManager.kt */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\n\u0018\u00002\u00020\u0001J<\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eH\u0017J$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eH\u0017J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010H\u0017J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eH\u0017J\b\u0010\u0019\u001a\u00020\u0002H\u0016R\u001b\u0010\u001e\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"com/oplus/gallery/openabilitypage/OpenAbilityCallManager$getGalleryOpenService$1", "Lcom/oplus/ocs/gallery/galleryService/IOpenCapability$Stub;", "", "id", "", "filePath", "", "modify", "mediaType", "type", "Lcom/oplus/ocs/gallery/galleryService/OptionsParcelable;", "o", "Landroid/graphics/Bitmap;", GalleryOpenProvider.GET_THUMBNAIL, "", Constants.MessagerConstants.ARGS_KEY, "", "Lcom/oplus/ocs/gallery/galleryService/MediaItemBean;", "getAlbumDetail", "Lcom/oplus/ocs/gallery/galleryService/VirtualAlbumBean;", "getVirtualAlbums", "Lcom/oplus/ocs/gallery/galleryService/RecommendAlbumBean;", "getRecommendAlbums", "Lcom/oplus/ocs/gallery/galleryService/AlbumBean;", SmartOpenProvider.TABLE_ALBUMS, "isSupportQuery", "couldQuery$delegate", "Lkotlin/Lazy;", "getCouldQuery", "()I", "couldQuery", "openabilitypage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class OpenAbilityCallManager$getGalleryOpenService$1 extends IOpenCapability.Stub {
    private final Lazy couldQuery$delegate = LazyKt.lazy(new a(this));

    /* compiled from: OpenAbilityCallManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ OpenAbilityCallManager$getGalleryOpenService$1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(OpenAbilityCallManager$getGalleryOpenService$1 openAbilityCallManager$getGalleryOpenService$1) {
            super(0);
            this.this$0 = openAbilityCallManager$getGalleryOpenService$1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.isSupportQuery());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable] */
    @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
    @SuppressLint({HttpHeaders.RANGE})
    public List<MediaItemBean> getAlbumDetail(Map<String, String> map) {
        boolean z;
        kg8.b("OpenAbilityCallManager", 3, "getAlbumDetail args = " + map);
        if (getCouldQuery() == 0) {
            kg8.G(3, "OpenAbilityCallManager", "getAlbumDetail calling package doesn't have readExternalPermission");
            return new ArrayList();
        }
        StringBuilder sb = new StringBuilder();
        Uri build = SmartOpenProvider.BASE_URI.buildUpon().appendEncodedPath("albumInfo").build();
        String str = "";
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (Intrinsics.areEqual(key, "album_id")) {
                    z = true;
                } else {
                    z = Intrinsics.areEqual(key, "key");
                }
                if (z) {
                    str = value;
                } else if (Intrinsics.areEqual(key, StringsKt.trim((CharSequence) " LIMIT ").toString())) {
                    sb.append(BuildHeader.CONNECT_CHAR + StringsKt.trim((CharSequence) " LIMIT ").toString() + '=' + value);
                } else if (Intrinsics.areEqual(key, StringsKt.trim((CharSequence) " OFFSET ").toString())) {
                    sb.append(BuildHeader.CONNECT_CHAR + StringsKt.trim((CharSequence) " OFFSET ").toString() + '=' + value);
                } else if (Intrinsics.areEqual(key, GalleryOpenProvider.FILTER_OLIVE)) {
                    sb.append("&isOlive=" + value);
                }
            }
        }
        sb.insert(0, str);
        sb.append(tce.a());
        kg8.b("OpenAbilityCallManager", 3, "getAlbumDetail selectionArgs = " + ((Object) sb));
        String[] strArr = {sb.toString()};
        ArrayList arrayList = new ArrayList();
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Cursor query = context.getContentResolver().query(build, null, null, strArr, null);
        if (query != null) {
            Cursor cursor = query;
            try {
                Cursor cursor2 = cursor;
                int columnIndex = cursor2.getColumnIndex("_id");
                int columnIndex2 = cursor2.getColumnIndex("_data");
                int columnIndex3 = cursor2.getColumnIndex("datetaken");
                int columnIndex4 = cursor2.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
                int columnIndex5 = cursor2.getColumnIndex("mime_type");
                int columnIndex6 = cursor2.getColumnIndex("duration");
                while (cursor2.moveToNext()) {
                    MediaItemBean mediaItemBean = new MediaItemBean();
                    mediaItemBean.setId(cursor2.getLong(columnIndex));
                    mediaItemBean.setData(cursor2.getString(columnIndex2));
                    mediaItemBean.setDateTaken(cursor2.getLong(columnIndex3));
                    mediaItemBean.setDateModified(cursor2.getLong(columnIndex4));
                    mediaItemBean.setMimeType(cursor2.getString(columnIndex5));
                    mediaItemBean.setDuration(cursor2.getInt(columnIndex6));
                    arrayList.add(mediaItemBean);
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable] */
    @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
    @SuppressLint({HttpHeaders.RANGE})
    public List<AlbumBean> getAlbums(Map<String, String> map) {
        kg8.b("OpenAbilityCallManager", 3, "getAlbums args = " + map);
        if (getCouldQuery() == 0) {
            kg8.G(3, "OpenAbilityCallManager", "getAlbums calling package doesn't have readExternalPermission");
            return new ArrayList();
        }
        StringBuilder sb = new StringBuilder();
        Uri build = SmartOpenProvider.BASE_URI.buildUpon().appendEncodedPath(SmartOpenProvider.TABLE_ALBUMS).build();
        String str = "";
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                switch (key.hashCode()) {
                    case -1725295093:
                        if (!key.equals(GalleryOpenProvider.IS_NEED_VIRTUAL)) {
                            break;
                        } else {
                            sb.append("&isNeedVirtual=" + value);
                            break;
                        }
                    case -1593646704:
                        if (!key.equals(GalleryOpenProvider.START_INDEX)) {
                            break;
                        } else {
                            sb.append("&startIndex=" + value);
                            break;
                        }
                    case 3575610:
                        if (key.equals("type")) {
                            str = lda.b("?type=", value);
                            break;
                        } else {
                            break;
                        }
                    case 94851343:
                        if (!key.equals(GalleryOpenProvider.COLUMN_COUNT)) {
                            break;
                        } else {
                            sb.append("&count=" + value);
                            break;
                        }
                }
            }
        }
        sb.insert(0, str);
        sb.append(tce.a());
        kg8.b("OpenAbilityCallManager", 3, "getAlbums selectionArgs = " + ((Object) sb));
        String[] strArr = {sb.toString()};
        ArrayList arrayList = new ArrayList();
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Cursor query = context.getContentResolver().query(build, null, null, strArr, null);
        if (query != null) {
            Cursor cursor = query;
            try {
                Cursor cursor2 = cursor;
                int columnIndex = cursor2.getColumnIndex("type");
                int columnIndex2 = cursor2.getColumnIndex("name");
                int columnIndex3 = cursor2.getColumnIndex("key");
                int columnIndex4 = cursor2.getColumnIndex(GalleryOpenProvider.COLUMN_COVER_ID);
                int columnIndex5 = cursor2.getColumnIndex(GalleryOpenProvider.COLUMN_COVER_URI);
                int columnIndex6 = cursor2.getColumnIndex(GalleryOpenProvider.COLUMN_COUNT);
                while (cursor2.moveToNext()) {
                    AlbumBean albumBean = new AlbumBean();
                    albumBean.setType(cursor2.getInt(columnIndex));
                    albumBean.setName(cursor2.getString(columnIndex2));
                    albumBean.setKey(cursor2.getString(columnIndex3));
                    albumBean.setCoverId(cursor2.getLong(columnIndex4));
                    albumBean.setCoverUri(cursor2.getString(columnIndex5));
                    albumBean.setCount(cursor2.getInt(columnIndex6));
                    arrayList.add(albumBean);
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }

    public final int getCouldQuery() {
        return ((Number) this.couldQuery$delegate.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
    @SuppressLint({HttpHeaders.RANGE})
    public List<RecommendAlbumBean> getRecommendAlbums() {
        if (getCouldQuery() == 0) {
            kg8.G(3, "OpenAbilityCallManager", "getRecommendAlbums calling package doesn't have readExternalPermission");
            return new ArrayList();
        }
        StringBuilder sb = new StringBuilder(com.oplus.tblplayer.Constants.STRING_VALUE_UNSET);
        Uri build = SmartOpenProvider.BASE_URI.buildUpon().appendEncodedPath(SmartOpenProvider.TABLE_ALL_RECOMMEND_ALBUMS).build();
        sb.append(tce.a());
        kg8.b("OpenAbilityCallManager", 3, "getRecommendAlbums selectionArgs = " + ((Object) sb));
        String[] strArr = {sb.toString()};
        ArrayList arrayList = new ArrayList();
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Cursor query = context.getContentResolver().query(build, null, null, strArr, null);
        if (query != null) {
            Cursor cursor = query;
            try {
                Cursor cursor2 = cursor;
                int columnIndex = cursor2.getColumnIndex(SmartOpenProvider.COLUMN_ALBUM_ID);
                int columnIndex2 = cursor2.getColumnIndex(SmartOpenProvider.COLUMN_ALBUM_NAME);
                int columnIndex3 = cursor2.getColumnIndex(SmartOpenProvider.COLUMN_ALBUM_COUNT);
                int columnIndex4 = cursor2.getColumnIndex("categoryID");
                int columnIndex5 = cursor2.getColumnIndex("categoryName");
                int columnIndex6 = cursor2.getColumnIndex(SmartOpenProvider.COLUMN_ALBUM_COVER_ID);
                int columnIndex7 = cursor2.getColumnIndex(SmartOpenProvider.COLUMN_ALBUM_COVER_DATA);
                int columnIndex8 = cursor2.getColumnIndex("albumTag");
                while (cursor2.moveToNext()) {
                    RecommendAlbumBean recommendAlbumBean = new RecommendAlbumBean();
                    recommendAlbumBean.setAlbumID(cursor2.getString(columnIndex));
                    recommendAlbumBean.setAlbumName(cursor2.getString(columnIndex2));
                    recommendAlbumBean.setAlbumCapacity(cursor2.getInt(columnIndex3));
                    recommendAlbumBean.setCategoryID(cursor2.getString(columnIndex4));
                    recommendAlbumBean.setCategoryName(cursor2.getString(columnIndex5));
                    recommendAlbumBean.setCoverID(cursor2.getLong(columnIndex6));
                    recommendAlbumBean.setCoverData(cursor2.getString(columnIndex7));
                    recommendAlbumBean.setAlbumTag(cursor2.getString(columnIndex8));
                    arrayList.add(recommendAlbumBean);
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
    public Bitmap getThumbnail(int i, String str, long j, int i2, int i3, OptionsParcelable optionsParcelable) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return lde.a(i, str, j, i2, i3, optionsParcelable);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
    @SuppressLint({HttpHeaders.RANGE})
    public List<VirtualAlbumBean> getVirtualAlbums(Map<String, String> map) {
        String str;
        kg8.b("OpenAbilityCallManager", 3, "getVirtualAlbums args = " + map);
        if (getCouldQuery() == 0) {
            kg8.G(3, "OpenAbilityCallManager", "getVirtualAlbums calling package doesn't have readExternalPermission");
            return new ArrayList();
        }
        StringBuilder sb = new StringBuilder(com.oplus.tblplayer.Constants.STRING_VALUE_UNSET);
        Uri build = SmartOpenProvider.BASE_URI.buildUpon().appendEncodedPath(SmartOpenProvider.TABLE_VIRTUAL_ALBUMS).build();
        if (!(map == null || (str = map.get(GalleryOpenProvider.ALBUM_TYPES)) == null)) {
            sb.append("albumTypes=".concat(str));
        }
        sb.append(tce.a());
        kg8.b("OpenAbilityCallManager", 3, "getVirtualAlbums selectionArgs = " + ((Object) sb));
        String[] strArr = {sb.toString()};
        ArrayList arrayList = new ArrayList();
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Cursor query = context.getContentResolver().query(build, null, null, strArr, null);
        if (query != null) {
            Cursor cursor = query;
            try {
                Cursor cursor2 = cursor;
                int columnIndex = cursor2.getColumnIndex(SmartOpenProvider.COLUMN_ALBUM_ID);
                int columnIndex2 = cursor2.getColumnIndex(SmartOpenProvider.COLUMN_ALBUM_NAME);
                int columnIndex3 = cursor2.getColumnIndex(SmartOpenProvider.COLUMN_ALBUM_COUNT);
                int columnIndex4 = cursor2.getColumnIndex("categoryID");
                int columnIndex5 = cursor2.getColumnIndex("categoryName");
                int columnIndex6 = cursor2.getColumnIndex(SmartOpenProvider.COLUMN_ALBUM_COVER_ID);
                int columnIndex7 = cursor2.getColumnIndex(SmartOpenProvider.COLUMN_ALBUM_COVER_DATA);
                int columnIndex8 = cursor2.getColumnIndex("albumTag");
                while (cursor2.moveToNext()) {
                    VirtualAlbumBean virtualAlbumBean = new VirtualAlbumBean();
                    virtualAlbumBean.setAlbumID(cursor2.getString(columnIndex));
                    virtualAlbumBean.setAlbumName(cursor2.getString(columnIndex2));
                    virtualAlbumBean.setAlbumCapacity(cursor2.getInt(columnIndex3));
                    virtualAlbumBean.setCategoryID(cursor2.getInt(columnIndex4));
                    virtualAlbumBean.setCategoryName(cursor2.getString(columnIndex5));
                    virtualAlbumBean.setCoverID(cursor2.getLong(columnIndex6));
                    virtualAlbumBean.setCoverData(cursor2.getString(columnIndex7));
                    virtualAlbumBean.setAlbumTag(cursor2.getString(columnIndex8));
                    arrayList.add(virtualAlbumBean);
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
    public int isSupportQuery() {
        String str;
        Object[] objArr;
        Lazy lazy = tce.f10290a;
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        int callingUid = Binder.getCallingUid();
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        String[] packagesForUid = packageManager.getPackagesForUid(callingUid);
        boolean z = true;
        if (packagesForUid != null) {
            if (packagesForUid.length == 0) {
                objArr = 1;
            } else {
                objArr = null;
            }
            if (objArr == null) {
                z = false;
            }
        }
        if (!z) {
            str = packagesForUid[0];
        } else {
            str = null;
        }
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return GalleryOpenProvider.checkReadExternalPermission(context2, str) ? 1 : 0;
    }
}
