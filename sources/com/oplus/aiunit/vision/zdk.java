package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import androidx.core.provider.FontsContractCompat;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.tck;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.zdk;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import com.oplus.sharealbum.bean.QueryItemResponse;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumMediaItemRepository.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumMediaItemRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumMediaItemRepository.kt\ncom/oplus/gallery/sharedalbumpage/model/SharedAlbumMediaItemRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,389:1\n1549#2:390\n1620#2,3:391\n1855#2,2:394\n1549#2:396\n1620#2,3:397\n766#2:402\n857#2,2:403\n29#3:400\n81#4:401\n*S KotlinDebug\n*F\n+ 1 SharedAlbumMediaItemRepository.kt\ncom/oplus/gallery/sharedalbumpage/model/SharedAlbumMediaItemRepository\n*L\n71#1:390\n71#1:391,3\n127#1:394,2\n138#1:396\n138#1:397,3\n256#1:402\n256#1:403,2\n240#1:400\n240#1:401\n*E\n"})
/* loaded from: classes10.dex */
public final class zdk {

    /* compiled from: SharedAlbumMediaItemRepository.kt */
    /* loaded from: classes10.dex */
    public static final class a implements s7a<QueryItemResponse.Item, ContentValues> {

        /* renamed from: a  reason: collision with root package name */
        public final String f12957a;

        public a(String str) {
            Intrinsics.checkNotNullParameter(str, "albumOwnerUserId");
            this.f12957a = str;
        }

        /* renamed from: a */
        public final ContentValues convert(QueryItemResponse.Item item) {
            int i;
            Intrinsics.checkNotNullParameter(item, VideoUtils.STRING_VIDEO_ASPECT_RATIO_ORIGINAL);
            if (item.getType() == 103) {
                i = 3;
            } else {
                i = 1;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_id", item.getGlobalId());
            contentValues.put("global_id", item.getGlobalId());
            contentValues.put("album_id", item.getAlbumId());
            contentValues.put("user_id", item.getUserId());
            contentValues.put("md5", item.getMd5());
            contentValues.put(FontsContractCompat.Columns.FILE_ID, item.getFileId());
            contentValues.put(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, item.getFilePath());
            contentValues.put("media_type", Integer.valueOf(i));
            contentValues.put("duration", Long.valueOf(item.getDuration()));
            contentValues.put("height", Long.valueOf(item.getHeight()));
            contentValues.put("width", Long.valueOf(item.getWidth()));
            contentValues.put("file_size", Integer.valueOf(item.getSize()));
            contentValues.put(AppIds.CREATE_TIME, Long.valueOf(item.getCreateTime()));
            contentValues.put("upload_time", Long.valueOf(item.getUploadTime()));
            contentValues.put("orientation", Integer.valueOf(item.getOrientation()));
            contentValues.put("is_delete", Boolean.FALSE);
            contentValues.put("retry_count", (Integer) 0);
            contentValues.put("file_check", Integer.valueOf(item.getCheck()));
            contentValues.put("album_user_id", this.f12957a);
            return contentValues;
        }
    }

    public static void a(String str) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = 29;
        aVar.e.put("no-notify", "1");
        aVar.f = "album_id = '" + str + "'";
        new ld5(aVar).a();
    }

    public static List b(String str, Collection collection) {
        boolean z;
        if (collection == null || collection.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return CollectionsKt.emptyList();
        }
        a aVar = new a(str);
        Collection<QueryItemResponse.Item> collection2 = collection;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection2, 10));
        for (QueryItemResponse.Item item : collection2) {
            x2b.a aVar2 = new x2b.a();
            aVar2.f6623a = 0;
            aVar2.b = 29;
            aVar2.e.put("no-notify", "1");
            aVar2.f = new s7a(item) { // from class: com.oplus.aiunit.vision.ydk
                public final /* synthetic */ QueryItemResponse.Item b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj) {
                    Void r2 = (Void) obj;
                    zdk.a aVar3 = zdk.a.this;
                    Intrinsics.checkNotNullParameter(aVar3, "$convert");
                    QueryItemResponse.Item item2 = this.b;
                    Intrinsics.checkNotNullParameter(item2, "$item");
                    return aVar3.convert(item2);
                }
            };
            arrayList.add(new x2b(aVar2));
        }
        return arrayList;
    }

    public static ContentValues c(qlc qlc) {
        if (qlc == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, qlc.w());
        contentValues.put("md5", mhc.a(new tt7(qlc.w())));
        contentValues.put("media_type", Integer.valueOf(qlc.G()));
        contentValues.put("duration", Integer.valueOf(qlc.s()));
        contentValues.put("height", Integer.valueOf(qlc.y()));
        contentValues.put("width", Integer.valueOf(qlc.R()));
        contentValues.put("file_size", Long.valueOf(qlc.x()));
        contentValues.put("orientation", Integer.valueOf(qlc.K()));
        return contentValues;
    }

    public static List d(zdk zdk, String str) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        boolean z;
        Boolean bool;
        zdk.getClass();
        Intrinsics.checkNotNullParameter(str, "albumId");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(g5a.class);
        } else {
            autoCloseable = null;
        }
        g5a g5a = (g5a) autoCloseable;
        if (g5a == null) {
            return CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullExpressionValue("album_id = ?  AND global_id IS NOT NULL", "toString(...)");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 29;
        aVar.g = "album_id = ?  AND global_id IS NOT NULL";
        aVar.h = new String[]{str};
        aVar.k = "upload_time DESC ";
        aVar.l = String.valueOf(Integer.MAX_VALUE);
        aVar.m = new e93();
        ArrayList arrayList = new ArrayList();
        for (Object obj : tck.a.a((Cursor) qci.a(aVar))) {
            String str2 = ((tck) obj).f;
            if (str2 != null) {
                g5a.e n8 = g5a.n8();
                if (n8 != null) {
                    bool = n8.d(mu2.d(str2), new zu2(1, null, null, 0, 0.0f, 30));
                } else {
                    bool = null;
                }
                z = Intrinsics.areEqual(bool, Boolean.FALSE);
            } else {
                z = false;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        g5a.close();
        return arrayList;
    }

    public static int e(String str) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 29;
        aVar.f = m65.l();
        aVar.g = "album_id = ?  AND global_id IS NULL AND file_check = 0";
        aVar.h = new String[]{str};
        aVar.m = new gw4();
        return ((Number) loi.a(aVar, "exec(...)")).intValue();
    }

    public static List f(String str) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 29;
        aVar.g = "album_id = ?  AND global_id IS NULL AND file_check = 0";
        aVar.h = new String[]{str};
        aVar.m = new oik();
        return (List) loi.a(aVar, "exec(...)");
    }
}
