package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import com.oplus.aiunit.vision.anl;
import com.oplus.aiunit.vision.anm;
import com.oplus.aiunit.vision.g2l;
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

/* compiled from: DownloadCompressedFileFlow.kt */
@SourceDebugExtension({"SMAP\nDownloadCompressedFileFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadCompressedFileFlow.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/DownloadCompressedFileFlow\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1855#2,2:91\n*S KotlinDebug\n*F\n+ 1 DownloadCompressedFileFlow.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/DownloadCompressedFileFlow\n*L\n64#1:91,2\n*E\n"})
/* loaded from: classes9.dex */
public final class f extends ml {
    public final String f = "DownloadCompressedFileFlow";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(h.p pVar, h.HandlerC0805h hVar, FileTransferTaskManager fileTransferTaskManager) {
        super(pVar, hVar, fileTransferTaskManager);
        Intrinsics.checkNotNullParameter(pVar, "fileSyncAllow");
        Intrinsics.checkNotNullParameter(hVar, "metaDataSyncHandler");
        Intrinsics.checkNotNullParameter(fileTransferTaskManager, "fileTransferTaskManager");
    }

    @Override // com.oplus.aiunit.vision.s8a
    public final List<MediaIOFile<us5>> a(int i) {
        boolean d = g2l.d(i, 256);
        String str = this.f;
        if (d) {
            kg8.e(str, "onDownloadFilesGet, is only download origin data", null);
            return CollectionsKt.emptyList();
        }
        List<us5> batchDownloadFiles = GallerySyncAgent.INSTANCE.getBatchDownloadFiles(DownloadSpec.COMPRESSED, 26214400, 20);
        if (batchDownloadFiles == null) {
            batchDownloadFiles = CollectionsKt.emptyList();
        }
        kg8.e(str, "onDownloadFilesGet size=" + batchDownloadFiles.size(), null);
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
        CloudDebugUtil.a(CloudDebugUtil.DebugStage.FILE_DOWNLOAD_COMPRESS, lnl);
        boolean z = anl.f2006a;
        anm anm = lnl.f6847a;
        anl.e(anm.f2007a + anm.b, "cdcc");
        anm anm2 = lnl.f6847a;
        anl.g(anm2.c + anm2.d, "cdcs");
        anl.h(lnl.b(), "sfdc");
        anl.f("cdcst");
    }

    @Override // com.oplus.aiunit.vision.ml
    public final void h() {
        kg8.e(b(), "onDownloadAllFilesStart", null);
        GallerySyncAgent.INSTANCE.updateDownloadingState(true);
        DownloadSpec downloadSpec = DownloadSpec.COMPRESSED;
        FileTransferTaskManager fileTransferTaskManager = this.c;
        fileTransferTaskManager.getClass();
        Intrinsics.checkNotNullParameter(downloadSpec, "downloadSpec");
        sre sre = fileTransferTaskManager.d;
        sre.getClass();
        Intrinsics.checkNotNullParameter(downloadSpec, "<set-?>");
        sre.b = downloadSpec;
        anl.i("cdcst");
    }
}
