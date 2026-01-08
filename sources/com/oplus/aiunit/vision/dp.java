package com.oplus.aiunit.vision;

import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.cloudkitlib.util.CloudDebugUtil;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
import com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.MediaIOFile;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.l;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbsUploadFileFlow.kt */
@SourceDebugExtension({"SMAP\nAbsUploadFileFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsUploadFileFlow.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/AbsUploadFileFlow\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1855#2,2:202\n1855#2,2:204\n*S KotlinDebug\n*F\n+ 1 AbsUploadFileFlow.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/AbsUploadFileFlow\n*L\n138#1:202,2\n187#1:204,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class dp extends ol<MediaIOFile<o6n>> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dp(h.p pVar, h.HandlerC0805h hVar, FileTransferTaskManager fileTransferTaskManager) {
        super(pVar, hVar, fileTransferTaskManager);
        Intrinsics.checkNotNullParameter(pVar, "fileSyncAllow");
        Intrinsics.checkNotNullParameter(hVar, "metaDataSyncHandler");
        Intrinsics.checkNotNullParameter(fileTransferTaskManager, "fileTransferTaskManager");
    }

    @Override // com.oplus.aiunit.vision.ol
    public final lnl c(int i) {
        if (g2l.d(i, 256)) {
            kg8.e(((l) this).f, "uploadAllFiles, is only down origin data", null);
            return new lnl(true, 0);
        }
        l lVar = (l) this;
        kg8.e(lVar.f, "onUploadAllFilesStart", null);
        GallerySyncAgent.INSTANCE.updateUploadingState(true);
        anl.i("mfucst");
        lnl lnl = new lnl(true, 0);
        anm anm = new anm();
        while (!this.d && !this.e && lnl.b) {
            lnl = this.f8098a.a(i);
            if (lnl.b) {
                List<o6n> batchUploadFiles = GallerySyncAgent.INSTANCE.getBatchUploadFiles(26214400, 20);
                if (batchUploadFiles == null) {
                    batchUploadFiles = CollectionsKt.emptyList();
                }
                kg8.e(lVar.f, dic.a(batchUploadFiles, new StringBuilder("onUploadFilesGet size=")), null);
                ArrayList arrayList = new ArrayList();
                for (o6n o6n : batchUploadFiles) {
                    MediaIOFile.a aVar = MediaIOFile.Companion;
                    Intrinsics.checkNotNull(o6n);
                    aVar.getClass();
                    MediaIOFile b = MediaIOFile.a.b(o6n);
                    if (b != null) {
                        arrayList.add(b);
                    }
                }
                if (arrayList.isEmpty()) {
                    break;
                }
                TransferPriority transferPriority = TransferPriority.LOW;
                Intrinsics.checkNotNullParameter(transferPriority, IMediaFormat.KEY_PRIORITY);
                Intrinsics.checkNotNullParameter(arrayList, "fileList");
                lnl a2 = this.f8098a.a(i);
                if (!a2.b) {
                    ArrayList d = ol.d(arrayList, a2);
                    Iterator it = d.iterator();
                    while (it.hasNext()) {
                        ag3 ag3 = (ag3) it.next();
                        e(false, (MediaIOFile) ag3.f1919a, ag3.b);
                    }
                    f(a2, CollectionsKt.emptyList(), d);
                    lnl = a2;
                } else {
                    lnl lnl2 = new lnl(true, 0);
                    lnl = this.c.d(i, transferPriority, arrayList, new cp(this, lnl2, i));
                    lnl.f6847a.a(lnl2.f6847a);
                }
                anm.a(lnl.f6847a);
            }
        }
        Intrinsics.checkNotNullParameter(anm, "<set-?>");
        lnl.f6847a = anm;
        Intrinsics.checkNotNullParameter(lnl, "result");
        Intrinsics.checkNotNullParameter(lnl, "result");
        kg8.e(lVar.f, "onUploadAllFilesEnd", null);
        GallerySyncAgent.INSTANCE.updateUploadingState(false);
        CloudDebugUtil.a(CloudDebugUtil.DebugStage.FILE_UPLOAD, lnl);
        boolean z = anl.f2006a;
        anl.h(lnl.b(), "sfu");
        anl.e(lnl.f6847a.f2007a, "cuic");
        anl.e(lnl.f6847a.b, "cuvc");
        anl.g(lnl.f6847a.c, "cuis");
        anl.g(lnl.f6847a.d, "cuvs");
        anl.f("mfucst");
        return lnl;
    }

    public final void e(boolean z, MediaIOFile<o6n> mediaIOFile, q05 q05) {
        Intrinsics.checkNotNullParameter(mediaIOFile, "cloudIOFile");
        Intrinsics.checkNotNullParameter(q05, "customCloudKitError");
        kg8.e(((l) this).f, "onUploadFileFinish " + que.b.a(mediaIOFile.getFilePath()) + ' ' + z, null);
        if (z) {
            GallerySyncAgent.INSTANCE.onUploadProgress(mediaIOFile.getFileParam(), 1.0d);
        }
        o6n fileParam = mediaIOFile.getFileParam();
        if (z) {
            a aVar = fileParam.f7912a;
            String cloudId = mediaIOFile.getCloudId();
            Intrinsics.checkNotNullExpressionValue(cloudId, "getCloudId(...)");
            aVar.k = cloudId;
            String checkPayload = mediaIOFile.getCheckPayload();
            Intrinsics.checkNotNullExpressionValue(checkPayload, "getCheckPayload(...)");
            a aVar2 = fileParam.f7912a;
            aVar2.Q = checkPayload;
            aVar2.x = aVar2.i();
            fileParam.c = 1;
            GallerySyncAgent.INSTANCE.onUploadSuccessResult(fileParam);
            return;
        }
        GallerySyncAgent.INSTANCE.onUploadFailResult(fileParam, new lnl(q05.f8766a, q05.b));
    }

    public final void f(lnl lnl, List<MediaIOFile<o6n>> list, List<ag3<MediaIOFile<o6n>>> list2) {
        Intrinsics.checkNotNullParameter(lnl, "result");
        Intrinsics.checkNotNullParameter(list, "successFileList");
        Intrinsics.checkNotNullParameter(list2, "errorFileList");
        kg8.e(((l) this).f, "onUploadFilesBatchResult success count:" + list.size() + " error count:" + list2.size(), null);
        ArrayList arrayList = new ArrayList();
        List<MediaIOFile<o6n>> list3 = list;
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            o6n o6n = (o6n) ((MediaIOFile) it.next()).getFileParam();
            o6n.c = 1;
            arrayList.add(o6n);
        }
        anm anm = lnl.f6847a;
        anm.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            o6n o6n2 = (o6n) ((MediaIOFile) it2.next()).getFileParam();
            boolean p = o6n2.f7912a.p();
            a aVar = o6n2.f7912a;
            if (p) {
                anm.f2007a++;
                anm.c += aVar.x;
            } else {
                anm.b++;
                anm.d += aVar.x;
            }
        }
        GallerySyncAgent.INSTANCE.onBatchUploadResults(arrayList);
    }
}
