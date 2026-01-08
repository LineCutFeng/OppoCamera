package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudBizError;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.sharealbum.bean.SharedInfo;
import com.oplus.sharealbum.state.CloudKitSharedState;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumSyncManager.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumSyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumSyncManager.kt\ncom/oplus/sharealbum/sharedsync/SharedAlbumSyncManager$uploadFiles$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,237:1\n1855#2,2:238\n*S KotlinDebug\n*F\n+ 1 SharedAlbumSyncManager.kt\ncom/oplus/sharealbum/sharedsync/SharedAlbumSyncManager$uploadFiles$1\n*L\n149#1:238,2\n*E\n"})
/* loaded from: classes11.dex */
public final class nfk implements soa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ mfk f7582a;

    public nfk(mfk mfk) {
        this.f7582a = mfk;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.soa
    public final void a(CloudDataType cloudDataType, List list, List list2) {
        String str;
        String str2;
        boolean z;
        int i;
        String path;
        Intrinsics.checkNotNullParameter(list, "successFileList");
        Intrinsics.checkNotNullParameter(list2, "errorFileList");
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        Cursor cursor = null;
        if (!list2.isEmpty()) {
            mfk mfk = this.f7582a;
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ag3 ag3 = (ag3) it.next();
                if (ag3.b.f8766a.getSubServerErrorCode() == 9530) {
                    SharedInfo sharedInfo = (SharedInfo) ydb.c(ag3.f1919a.getShareInfo(), SharedInfo.class);
                    if (sharedInfo != null) {
                        str = sharedInfo.getIoData();
                    } else {
                        str = null;
                    }
                    SharedInfo.IOData iOData = (SharedInfo.IOData) ydb.c(str, SharedInfo.IOData.class);
                    if (iOData != null) {
                        str2 = iOData.getGroupId();
                    } else {
                        str2 = null;
                    }
                    if (str2 == null || str2.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        ContentValues contentValues = new ContentValues();
                        Intrinsics.checkNotNullParameter(str2, "albumId");
                        try {
                            try {
                                cursor = ut1.e(0, 28, new String[]{IMediaFormat.KEY_PRIORITY}, "_id = ? ", new String[]{str2}, null);
                            } catch (UnsupportedOperationException e) {
                                kg8.o("SharedDataProviderUtils", "getPriorityByAlbumId", e);
                            }
                            if (cursor != null && cursor.moveToFirst()) {
                                i = cursor.getInt(0);
                                yfa.a(cursor);
                                contentValues.put(IMediaFormat.KEY_PRIORITY, Integer.valueOf(i + 1));
                                ut1.f(0, 28, contentValues, "_id = ? ", new String[]{str2});
                            }
                            i = 1;
                            yfa.a(cursor);
                            contentValues.put(IMediaFormat.KEY_PRIORITY, Integer.valueOf(i + 1));
                            ut1.f(0, 28, contentValues, "_id = ? ", new String[]{str2});
                        } catch (Throwable th) {
                            yfa.a(cursor);
                            throw th;
                        }
                    }
                    rek.c(mfk.b.get(0).c, false, CloudKitSharedState.SPACE_NOT_ENOUGH);
                    return;
                } else if (ag3.b.f8766a.getBizErrorCode() == CloudBizError.NETWORK.getCode()) {
                    rek.c(mfk.b.get(0).c, false, CloudKitSharedState.SHARED_NETWORK_ERROR);
                    return;
                } else if (ag3.b.f8766a.getBizErrorCode() == CloudBizError.NO_FIND_LOCAL_FILE.getCode() && (path = Uri.parse(ag3.f1919a.getFileUri()).getPath()) != null) {
                    Intrinsics.checkNotNull(path);
                    Intrinsics.checkNotNullParameter(path, "filePath");
                    ut1.b("file_path = ?  AND global_id IS NULL AND file_id IS NULL", 0, 29, new String[]{path});
                }
            }
        }
        rek.c(this.f7582a.b.get(0).c, false, CloudKitSharedState.IO_UPLOAD);
        boolean z2 = mfk.c;
        if (mfk.c) {
            kg8.e("SharedAlbumSyncManager", "uploadFiles after uploadSharedFiles isStop", null);
        } else if (!list.isEmpty()) {
            kg8.e("SharedAlbumSyncManager", "uploadIOFiles batchResult next sync", null);
            this.f7582a.g();
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00fd  */
    @Override // com.oplus.aiunit.vision.soa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.heytap.cloudkit.libsync.service.CloudIOFile r11, com.heytap.cloudkit.libsync.service.CloudDataType r12, com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError r13) {
        /*
        // Method dump skipped, instructions count: 284
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nfk.b(com.heytap.cloudkit.libsync.service.CloudIOFile, com.heytap.cloudkit.libsync.service.CloudDataType, com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError):void");
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void onProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
    }
}
