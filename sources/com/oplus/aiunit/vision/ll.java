package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.MediaIOFile;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.g;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsDownloadFileFlow.kt */
/* loaded from: classes9.dex */
public final class ll implements FileTransferTaskManager.b<MediaIOFile<us5>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ml f6820a;
    public final /* synthetic */ FileTransferTaskManager.b<MediaIOFile<us5>> b;
    public final /* synthetic */ lnl c;

    public ll(g gVar, h.n nVar, lnl lnl) {
        this.f6820a = gVar;
        this.b = nVar;
        this.c = lnl;
    }

    @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.b
    public final void a(CloudDataType cloudDataType, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "successFileList");
        Intrinsics.checkNotNullParameter(list2, "errorFileList");
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        this.f6820a.k(this.c, list, list2);
        FileTransferTaskManager.b<MediaIOFile<us5>> bVar = this.b;
        if (bVar != null) {
            bVar.a(cloudDataType, list, list2);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.heytap.cloudkit.libsync.service.CloudIOFile, com.heytap.cloudkit.libsync.service.CloudDataType, com.oplus.aiunit.vision.q05] */
    @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.b
    public final void b(MediaIOFile<us5> mediaIOFile, CloudDataType cloudDataType, q05 q05) {
        MediaIOFile<us5> mediaIOFile2 = mediaIOFile;
        Intrinsics.checkNotNullParameter(mediaIOFile2, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        Intrinsics.checkNotNullParameter(q05, "customCloudKitError");
        this.f6820a.i(q05.f8766a.isSuccess(), mediaIOFile2, q05);
        FileTransferTaskManager.b<MediaIOFile<us5>> bVar = this.b;
        if (bVar != null) {
            bVar.b(mediaIOFile2, cloudDataType, q05);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.heytap.cloudkit.libsync.service.CloudIOFile, com.heytap.cloudkit.libsync.service.CloudDataType, double] */
    @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.b
    public final void onProgress(MediaIOFile<us5> mediaIOFile, CloudDataType cloudDataType, double d) {
        MediaIOFile<us5> mediaIOFile2 = mediaIOFile;
        Intrinsics.checkNotNullParameter(mediaIOFile2, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        this.f6820a.j(mediaIOFile2, d);
        FileTransferTaskManager.b<MediaIOFile<us5>> bVar = this.b;
        if (bVar != null) {
            bVar.onProgress(mediaIOFile2, cloudDataType, d);
        }
    }
}
