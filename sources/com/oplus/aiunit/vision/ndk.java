package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.mdk;
import com.oplus.dmp.sdk.BusinessConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumListRepository.kt */
/* loaded from: classes11.dex */
public final class ndk implements soa {
    @Override // com.oplus.aiunit.vision.soa
    public final void a(CloudDataType cloudDataType, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "successFileList");
        Intrinsics.checkNotNullParameter(list2, "errorFileList");
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        kg8.e("SharedAlbumListRepository", "startDownloadThumbImage.batchResult, success size = " + list.size() + ", errorSize = " + list2.size(), null);
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void b(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        Intrinsics.checkNotNullParameter(cloudKitError, "cloudKitError");
        kg8.e("SharedAlbumListRepository", "startDownloadThumbImage.onIOResult success, path:" + cloudIOFile.getFilePath() + ", success:" + cloudKitError, null);
        if (cloudKitError.isSuccess()) {
            fh2.b.a(new mdk.a());
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            context.getContentResolver().notifyChange(Uri.parse("content://com.oplus.gallery.database.provider.gallery/shared_album"), null);
        }
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void onProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
    }
}
