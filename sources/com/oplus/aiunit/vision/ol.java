package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudBizError;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbsFileFlow.kt */
@SourceDebugExtension({"SMAP\nAbsFileFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsFileFlow.kt\ncom/oplus/cloudkitlib/file/AbsFileFlow\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1549#2:76\n1620#2,3:77\n*S KotlinDebug\n*F\n+ 1 AbsFileFlow.kt\ncom/oplus/cloudkitlib/file/AbsFileFlow\n*L\n73#1:76\n73#1:77,3\n*E\n"})
/* loaded from: classes7.dex */
public abstract class ol<T extends CloudIOFile> {

    /* renamed from: a  reason: collision with root package name */
    public final sna f8098a;
    public final mml b;
    public final FileTransferTaskManager c;
    public volatile boolean d;
    public volatile boolean e;

    public ol(h.p pVar, h.HandlerC0805h hVar, FileTransferTaskManager fileTransferTaskManager) {
        Intrinsics.checkNotNullParameter(pVar, "fileSyncAllow");
        Intrinsics.checkNotNullParameter(hVar, "metadataSyncHandler");
        Intrinsics.checkNotNullParameter(fileTransferTaskManager, "fileTransferTaskManager");
        this.f8098a = pVar;
        this.b = hVar;
        this.c = fileTransferTaskManager;
    }

    public static ArrayList d(List list, lnl lnl) {
        Intrinsics.checkNotNullParameter(list, "fileList");
        Intrinsics.checkNotNullParameter(lnl, "syncResult");
        q05 q05 = new q05(new CloudKitError(0, "syncAllow()=false", CloudBizError.LIMIT_STOP), lnl.c);
        List<CloudIOFile> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (CloudIOFile cloudIOFile : list2) {
            arrayList.add(new ag3(cloudIOFile, q05));
        }
        return arrayList;
    }

    public abstract String b();

    public abstract lnl c(int i);
}
