package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.core.provider.FontsContractCompat;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.sharealbum.bean.SharedAlbumAddItemResponse;
import com.oplus.sharealbum.state.CloudKitSharedState;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumMetaDataSync.kt */
/* loaded from: classes11.dex */
public final class qek implements bma<SharedAlbumAddItemResponse> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ mdk f8959a;
    public final /* synthetic */ String b;
    public final /* synthetic */ List<tck> c;
    public final /* synthetic */ rek d;

    public qek(mdk mdk, String str, List<tck> list, rek rek) {
        this.f8959a = mdk;
        this.b = str;
        this.c = list;
        this.d = rek;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.bma
    public final void a(SharedAlbumAddItemResponse sharedAlbumAddItemResponse) {
        SharedAlbumAddItemResponse sharedAlbumAddItemResponse2 = sharedAlbumAddItemResponse;
        if (sharedAlbumAddItemResponse2 == null) {
            kg8.o("SharedAlbumMetaDataSync", "onMetaDataBackupAdd data == null", null);
            return;
        }
        if (sharedAlbumAddItemResponse2.getMatchIds() != null) {
            kg8.e("SharedAlbumMetaDataSync", "onMetaDataBackupAdd success size:" + sharedAlbumAddItemResponse2.getMatchIds().size(), null);
            Map<String, String> matchIds = sharedAlbumAddItemResponse2.getMatchIds();
            Intrinsics.checkNotNullParameter(matchIds, "matchIds");
            ArrayList arrayList = new ArrayList();
            if (!matchIds.isEmpty()) {
                for (Map.Entry<String, String> entry : matchIds.entrySet()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ContentValues a2 = xn.a("global_id", entry.getValue());
                    a2.put("upload_time", Long.valueOf(currentTimeMillis));
                    h6n.a aVar = new h6n.a();
                    aVar.f6623a = 0;
                    aVar.b = 29;
                    aVar.e.put("no-notify", "1");
                    aVar.g = "_id = ? ";
                    aVar.h = new String[]{entry.getKey()};
                    aVar.f = new ut4(a2);
                    h6n h6n = new h6n(aVar);
                    Intrinsics.checkNotNull(h6n);
                    arrayList.add(h6n);
                }
                nz1.a aVar2 = new nz1.a();
                aVar2.b(arrayList);
                new nz1(aVar2).a();
                u7n.b(null, 29, 0);
            }
            this.f8959a.f(20, "", 0, oek.INSTANCE, pek.INSTANCE);
        }
        if (sharedAlbumAddItemResponse2.getExpireIds() != null) {
            kg8.o("SharedAlbumMetaDataSync", "onMetaDataBackupAdd expireIds size:" + sharedAlbumAddItemResponse2.getExpireIds().size(), null);
            List<String> expireIds = sharedAlbumAddItemResponse2.getExpireIds();
            Intrinsics.checkNotNullParameter(expireIds, "itemIds");
            if (!expireIds.isEmpty()) {
                for (String str : expireIds) {
                    ut1.f(0, 29, xn.a(FontsContractCompat.Columns.FILE_ID, ""), "_id = ? ", new String[]{str});
                }
            }
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.bma
    public final void b(int i, String str) {
        CloudKitSharedState cloudKitSharedState;
        int i2;
        boolean z;
        Cursor cursor = null;
        kg8.o("SharedAlbumMetaDataSync", dl2.a("onMetaDataBackupAdd code : ", i, "  message: ", str), null);
        int i3 = 0;
        String str2 = this.b;
        if (360502 == i) {
            kg8.o("SharedAlbumMetaDataSync", "onMetaDataBackupAdd error code : 360502", null);
            Intrinsics.checkNotNullParameter(str2, "albumId");
            List<tck> list = this.c;
            ArrayList a2 = k90.a(list, "list");
            if (!list.isEmpty()) {
                for (tck tck : list) {
                    ld5.a aVar = new ld5.a();
                    aVar.f6623a = 0;
                    aVar.b = 29;
                    aVar.e.put("no-notify", "1");
                    aVar.f = "album_id = ?  AND _id = ? ";
                    aVar.g = new String[]{str2, tck.f10291a};
                    ld5 ld5 = new ld5(aVar);
                    Intrinsics.checkNotNull(ld5);
                    a2.add(ld5);
                }
                nz1.a aVar2 = new nz1.a();
                aVar2.b(a2);
                new nz1(aVar2).a();
                u7n.b(null, 29, 0);
                return;
            }
            return;
        }
        rek rek = this.d;
        if (i == 360401) {
            Intrinsics.checkNotNullParameter(str2, "albumId");
            try {
                try {
                    cursor = ut1.e(0, 28, new String[]{"album_type"}, "_id = ? ", new String[]{str2}, null);
                    if (cursor == null || !cursor.moveToFirst()) {
                        i2 = 1;
                    } else {
                        i2 = cursor.getInt(0);
                    }
                    yfa.a(cursor);
                } catch (UnsupportedOperationException e) {
                    kg8.o("SharedDataProviderUtils", "isFamilyAtlas", e);
                    yfa.a(cursor);
                    i2 = 1;
                }
                if (i2 == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    CloudKitSharedState cloudKitSharedState2 = CloudKitSharedState.NO_PERMISSION;
                    rek.getClass();
                    rek.c(str2, true, cloudKitSharedState2);
                    return;
                }
            } catch (Throwable th) {
                yfa.a(cursor);
                throw th;
            }
        }
        CloudKitSharedState.Companion.getClass();
        CloudKitSharedState[] values = CloudKitSharedState.values();
        int length = values.length;
        while (true) {
            if (i3 >= length) {
                cloudKitSharedState = CloudKitSharedState.FAIL;
                break;
            }
            cloudKitSharedState = values[i3];
            if (cloudKitSharedState.code == i) {
                break;
            }
            i3++;
        }
        rek.getClass();
        rek.c(str2, true, cloudKitSharedState);
    }
}
