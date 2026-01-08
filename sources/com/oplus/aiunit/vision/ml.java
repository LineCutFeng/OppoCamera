package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
import com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.MediaIOFile;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbsDownloadFileFlow.kt */
@SourceDebugExtension({"SMAP\nAbsDownloadFileFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsDownloadFileFlow.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/AbsDownloadFileFlow\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,242:1\n1855#2,2:243\n1855#2,2:245\n1855#2,2:247\n*S KotlinDebug\n*F\n+ 1 AbsDownloadFileFlow.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/AbsDownloadFileFlow\n*L\n175#1:243,2\n227#1:245,2\n230#1:247,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class ml extends ol<MediaIOFile<us5>> implements s8a<MediaIOFile<us5>> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ml(h.p pVar, h.HandlerC0805h hVar, FileTransferTaskManager fileTransferTaskManager) {
        super(pVar, hVar, fileTransferTaskManager);
        Intrinsics.checkNotNullParameter(pVar, "fileSyncAllow");
        Intrinsics.checkNotNullParameter(hVar, "metaDataSyncHandler");
        Intrinsics.checkNotNullParameter(fileTransferTaskManager, "fileTransferTaskManager");
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, com.oplus.aiunit.vision.lnl] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, com.oplus.aiunit.vision.lnl] */
    /* JADX WARN: Type inference failed for: r11v7, types: [T, com.oplus.aiunit.vision.lnl] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0183  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0185  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.ol
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.lnl c(int r29) {
        /*
        // Method dump skipped, instructions count: 615
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ml.c(int):com.oplus.aiunit.vision.lnl");
    }

    public final lnl e(int i, TransferPriority transferPriority, List list) {
        Intrinsics.checkNotNullParameter(transferPriority, IMediaFormat.KEY_PRIORITY);
        Intrinsics.checkNotNullParameter(list, "fileList");
        lnl a2 = this.f8098a.a(i);
        if (!a2.b) {
            f(list, a2, null);
            return a2;
        }
        lnl lnl = new lnl(true, 0);
        lnl d = this.c.d(i, transferPriority, list, new kl(this, lnl));
        d.f6847a.a(lnl.f6847a);
        return d;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: com.oplus.gallery.framework.abilities.ocloudsync.sync.h$n */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(List list, lnl lnl, h.n nVar) {
        CloudDataType cloudDataType;
        MediaIOFile mediaIOFile;
        ArrayList d = ol.d(list, lnl);
        Iterator it = d.iterator();
        while (it.hasNext()) {
            ag3 ag3 = (ag3) it.next();
            q05 q05 = ag3.b;
            i(false, (MediaIOFile) ag3.f1919a, q05);
            if (nVar != 0) {
                T t = ag3.f1919a;
                nVar.b(t, cg3.a(t), q05);
            }
        }
        k(lnl, CollectionsKt.emptyList(), d);
        if (nVar != 0) {
            List emptyList = CollectionsKt.emptyList();
            ag3 ag32 = (ag3) CollectionsKt.firstOrNull((List<? extends Object>) d);
            if (ag32 == null || (mediaIOFile = (MediaIOFile) ag32.f1919a) == null || (cloudDataType = cg3.a(mediaIOFile)) == null) {
                cloudDataType = CloudDataType.PRIVATE;
            }
            Intrinsics.checkNotNull(cloudDataType);
            nVar.a(cloudDataType, emptyList, d);
        }
    }

    public abstract void g(lnl lnl);

    public abstract void h();

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0044 A[Catch: all -> 0x00ab, TryCatch #0 {all -> 0x00ab, blocks: (B:3:0x002d, B:5:0x0032, B:7:0x0038, B:13:0x0044, B:16:0x0056, B:18:0x0060, B:20:0x0064, B:21:0x0076, B:23:0x0081, B:25:0x008c, B:26:0x00a4), top: B:33:0x002d }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0081 A[Catch: all -> 0x00ab, TryCatch #0 {all -> 0x00ab, blocks: (B:3:0x002d, B:5:0x0032, B:7:0x0038, B:13:0x0044, B:16:0x0056, B:18:0x0060, B:20:0x0064, B:21:0x0076, B:23:0x0081, B:25:0x008c, B:26:0x00a4), top: B:33:0x002d }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(boolean r9, com.oplus.gallery.framework.abilities.ocloudsync.sync.MediaIOFile<com.oplus.aiunit.vision.us5> r10, com.oplus.aiunit.vision.q05 r11) {
        /*
            r8 = this;
            java.lang.String r0 = "onDownloadFileFinish file size error:"
            java.lang.String r1 = "cloudIOFile"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            java.lang.String r1 = "customCloudKitError"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            java.lang.String r1 = r8.b()
            java.lang.String r2 = "onDownloadFileFinish success:"
            java.lang.String r3 = " cacheUri:"
            java.lang.StringBuilder r2 = com.oplus.aiunit.vision.ddo.a(r2, r9, r3)
            java.lang.String r3 = r10.getCacheUri()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 0
            com.oplus.aiunit.vision.kg8.e(r1, r2, r3)
            java.lang.Object r1 = r10.getFileParam()
            com.oplus.aiunit.vision.us5 r1 = (com.oplus.aiunit.vision.us5) r1
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x00ab
            r2 = 1
            if (r9 == 0) goto L_0x0053
            java.lang.String r9 = r10.getCacheUri()     // Catch: all -> 0x00ab
            if (r9 == 0) goto L_0x0041
            int r9 = r9.length()     // Catch: all -> 0x00ab
            if (r9 != 0) goto L_0x003f
            goto L_0x0041
        L_0x003f:
            r9 = 0
            goto L_0x0042
        L_0x0041:
            r9 = r2
        L_0x0042:
            if (r9 != 0) goto L_0x0053
            java.io.File r9 = new java.io.File     // Catch: all -> 0x00ab
            java.net.URI r4 = new java.net.URI     // Catch: all -> 0x00ab
            java.lang.String r10 = r10.getCacheUri()     // Catch: all -> 0x00ab
            r4.<init>(r10)     // Catch: all -> 0x00ab
            r9.<init>(r4)     // Catch: all -> 0x00ab
            goto L_0x0054
        L_0x0053:
            r9 = r3
        L_0x0054:
            if (r9 == 0) goto L_0x0076
            long r4 = r9.length()     // Catch: all -> 0x00ab
            r6 = 0
            int r10 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r10 <= 0) goto L_0x0076
            r1.i = r2     // Catch: all -> 0x00ab
            com.oplus.aiunit.vision.cu5 r10 = r1.h
            long r2 = r9.length()     // Catch: all -> 0x00ab
            r10.c = r2     // Catch: all -> 0x00ab
            java.lang.String r9 = r9.getAbsolutePath()     // Catch: all -> 0x00ab
            r10.d = r9     // Catch: all -> 0x00ab
            com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent r9 = com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent.INSTANCE     // Catch: all -> 0x00ab
            r9.onDownloadSuccessResult(r1)     // Catch: all -> 0x00ab
            goto L_0x00a4
        L_0x0076:
            java.lang.String r10 = r8.b()     // Catch: all -> 0x00ab
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x00ab
            r2.<init>(r0)     // Catch: all -> 0x00ab
            if (r9 == 0) goto L_0x008a
            long r4 = r9.length()     // Catch: all -> 0x00ab
            java.lang.Long r9 = java.lang.Long.valueOf(r4)     // Catch: all -> 0x00ab
            goto L_0x008c
        L_0x008a:
            java.lang.String r9 = "null"
        L_0x008c:
            r2.append(r9)     // Catch: all -> 0x00ab
            java.lang.String r9 = r2.toString()     // Catch: all -> 0x00ab
            com.oplus.aiunit.vision.kg8.o(r10, r9, r3)     // Catch: all -> 0x00ab
            com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent r9 = com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent.INSTANCE     // Catch: all -> 0x00ab
            com.oplus.aiunit.vision.lnl r10 = new com.oplus.aiunit.vision.lnl     // Catch: all -> 0x00ab
            com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError r0 = r11.f8766a     // Catch: all -> 0x00ab
            int r2 = r11.b     // Catch: all -> 0x00ab
            r10.<init>(r0, r2)     // Catch: all -> 0x00ab
            r9.onDownloadFailResult(r1, r10)     // Catch: all -> 0x00ab
        L_0x00a4:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00ab
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)     // Catch: all -> 0x00ab
            goto L_0x00b6
        L_0x00ab:
            r9 = move-exception
            kotlin.Result$Companion r10 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)
        L_0x00b6:
            java.lang.Throwable r9 = kotlin.Result.m102exceptionOrNullimpl(r9)
            if (r9 == 0) goto L_0x00d3
            com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent r10 = com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent.INSTANCE
            com.oplus.aiunit.vision.lnl r0 = new com.oplus.aiunit.vision.lnl
            com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError r2 = r11.f8766a
            int r11 = r11.b
            r0.<init>(r2, r11)
            r10.onDownloadFailResult(r1, r0)
            java.lang.String r8 = r8.b()
            java.lang.String r10 = "onDownloadFileFinish error:"
            com.oplus.aiunit.vision.kg8.o(r8, r10, r9)
        L_0x00d3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ml.i(boolean, com.oplus.gallery.framework.abilities.ocloudsync.sync.MediaIOFile, com.oplus.aiunit.vision.q05):void");
    }

    public final void j(MediaIOFile<us5> mediaIOFile, double d) {
        Intrinsics.checkNotNullParameter(mediaIOFile, "cloudIOFile");
        String b = b();
        kg8.e(b, "onDownloadFileProgress " + mediaIOFile.getMd5() + ' ' + d, null);
        GallerySyncAgent.INSTANCE.onDownloadProgress(mediaIOFile.getFileParam(), d);
    }

    public final void k(lnl lnl, List<MediaIOFile<us5>> list, List<ag3<MediaIOFile<us5>>> list2) {
        Intrinsics.checkNotNullParameter(lnl, "result");
        Intrinsics.checkNotNullParameter(list, "successFileList");
        Intrinsics.checkNotNullParameter(list2, "errorFileList");
        kg8.e(b(), "onDownloadFilesBatchResult " + list.size(), null);
        ArrayList arrayList = new ArrayList();
        List<MediaIOFile<us5>> list3 = list;
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((MediaIOFile) it.next()).getFileParam());
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(((MediaIOFile) ((ag3) it2.next()).f1919a).getFileParam());
        }
        anm anm = lnl.f6847a;
        anm.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it3 = list3.iterator();
        while (it3.hasNext()) {
            us5 us5 = (us5) ((MediaIOFile) it3.next()).getFileParam();
            int i = us5.g;
            cu5 cu5 = us5.h;
            if (i == 1) {
                anm.f2007a++;
                anm.c += cu5.c;
            } else {
                anm.b++;
                anm.d += cu5.c;
            }
        }
        GallerySyncAgent.INSTANCE.onBatchDownloadResults(arrayList);
    }
}
