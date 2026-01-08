package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.MediaIOFile;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsUploadFileFlow.kt */
/* loaded from: classes9.dex */
public final class cp implements FileTransferTaskManager.b<MediaIOFile<o6n>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dp f2933a;
    public final /* synthetic */ FileTransferTaskManager.b<MediaIOFile<o6n>> b = null;
    public final /* synthetic */ lnl c;
    public final /* synthetic */ int d;

    public cp(dp dpVar, lnl lnl, int i) {
        this.f2933a = dpVar;
        this.c = lnl;
        this.d = i;
    }

    @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.b
    public final void a(CloudDataType cloudDataType, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "successFileList");
        Intrinsics.checkNotNullParameter(list2, "errorFileList");
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        lnl lnl = this.c;
        dp dpVar = this.f2933a;
        dpVar.f(lnl, list, list2);
        FileTransferTaskManager.b<MediaIOFile<o6n>> bVar = this.b;
        if (bVar != null) {
            bVar.a(cloudDataType, list, list2);
        }
        if (!list.isEmpty()) {
            dpVar.b.a(this.d);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.heytap.cloudkit.libsync.service.CloudIOFile, com.heytap.cloudkit.libsync.service.CloudDataType, com.oplus.aiunit.vision.q05] */
    @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.b
    public final void b(MediaIOFile<o6n> mediaIOFile, CloudDataType cloudDataType, q05 q05) {
        MediaIOFile<o6n> mediaIOFile2 = mediaIOFile;
        Intrinsics.checkNotNullParameter(mediaIOFile2, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        Intrinsics.checkNotNullParameter(q05, "customCloudKitError");
        this.f2933a.e(q05.f8766a.isSuccess(), mediaIOFile2, q05);
        FileTransferTaskManager.b<MediaIOFile<o6n>> bVar = this.b;
        if (bVar != null) {
            bVar.b(mediaIOFile2, cloudDataType, q05);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.heytap.cloudkit.libsync.service.CloudIOFile, com.heytap.cloudkit.libsync.service.CloudDataType, double] */
    @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.b
    public final void onProgress(MediaIOFile<o6n> mediaIOFile, CloudDataType cloudDataType, double d) {
        MediaIOFile<o6n> mediaIOFile2 = mediaIOFile;
        Intrinsics.checkNotNullParameter(mediaIOFile2, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        dp dpVar = this.f2933a;
        dpVar.getClass();
        Intrinsics.checkNotNullParameter(mediaIOFile2, "cloudIOFile");
        kg8.e(((l) dpVar).f, "onUploadFileProgress " + mediaIOFile2.getMd5() + ' ' + d, null);
        GallerySyncAgent.INSTANCE.onUploadProgress(mediaIOFile2.getFileParam(), d);
        FileTransferTaskManager.b<MediaIOFile<o6n>> bVar = this.b;
        if (bVar != null) {
            bVar.onProgress(mediaIOFile2, cloudDataType, d);
        }
    }
}
