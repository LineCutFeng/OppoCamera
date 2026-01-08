package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import com.oplus.aiunit.vision.anl;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lnl;
import com.oplus.aiunit.vision.ml;
import com.oplus.aiunit.vision.sre;
import com.oplus.aiunit.vision.us5;
import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.cloudkitlib.util.CloudDebugUtil;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.MediaIOFile;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DownloadOriginFileFlow.kt */
@SourceDebugExtension({"SMAP\nDownloadOriginFileFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadOriginFileFlow.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/DownloadOriginFileFlow\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1855#2,2:92\n*S KotlinDebug\n*F\n+ 1 DownloadOriginFileFlow.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/DownloadOriginFileFlow\n*L\n57#1:92,2\n*E\n"})
/* loaded from: classes9.dex */
public final class g extends ml {
    public final String f = "DownloadOriginFileFlow";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(h.p pVar, h.HandlerC0805h hVar, FileTransferTaskManager fileTransferTaskManager) {
        super(pVar, hVar, fileTransferTaskManager);
        Intrinsics.checkNotNullParameter(pVar, "fileSyncAllow");
        Intrinsics.checkNotNullParameter(hVar, "metaDataSyncHandler");
        Intrinsics.checkNotNullParameter(fileTransferTaskManager, "fileTransferTaskManager");
    }

    @Override // com.oplus.aiunit.vision.s8a
    public final List<MediaIOFile<us5>> a(int i) {
        List<us5> batchDownloadFiles = GallerySyncAgent.INSTANCE.getBatchDownloadFiles(DownloadSpec.ORIGIN, 26214400, 20);
        if (batchDownloadFiles == null) {
            batchDownloadFiles = CollectionsKt.emptyList();
        }
        kg8.e(this.f, dic.a(batchDownloadFiles, new StringBuilder("onDownloadFilesGet size=")), null);
        ArrayList arrayList = new ArrayList();
        for (us5 us5 : batchDownloadFiles) {
            MediaIOFile.a aVar = MediaIOFile.Companion;
            Intrinsics.checkNotNull(us5);
            aVar.getClass();
            MediaIOFile a2 = MediaIOFile.a.a(us5);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.ol
    public final String b() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.ml
    public final void g(lnl lnl) {
        Intrinsics.checkNotNullParameter(lnl, "result");
        Intrinsics.checkNotNullParameter(lnl, "result");
        kg8.e(b(), "onDownloadAllFilesEnd", null);
        GallerySyncAgent.INSTANCE.updateDownloadingState(false);
        CloudDebugUtil.a(CloudDebugUtil.DebugStage.FILE_DOWNLOAD_ORIGIN, lnl);
        boolean z = anl.f2006a;
        anl.e(lnl.f6847a.f2007a, "cdioc");
        anl.e(lnl.f6847a.b, "cdvoc");
        anl.g(lnl.f6847a.c, "cdios");
        anl.g(lnl.f6847a.d, "cdvos");
        anl.h(lnl.b(), "sfdo");
        anl.f("odcst");
    }

    @Override // com.oplus.aiunit.vision.ml
    public final void h() {
        kg8.e(b(), "onDownloadAllFilesStart", null);
        GallerySyncAgent.INSTANCE.updateDownloadingState(true);
        DownloadSpec downloadSpec = DownloadSpec.ORIGIN;
        FileTransferTaskManager fileTransferTaskManager = this.c;
        fileTransferTaskManager.getClass();
        Intrinsics.checkNotNullParameter(downloadSpec, "downloadSpec");
        sre sre = fileTransferTaskManager.d;
        sre.getClass();
        Intrinsics.checkNotNullParameter(downloadSpec, "<set-?>");
        sre.b = downloadSpec;
        anl.i("odcst");
    }
}
