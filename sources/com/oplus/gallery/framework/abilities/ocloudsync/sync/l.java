package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import com.oplus.aiunit.vision.dp;
import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UploadOriginFileFlow.kt */
@SourceDebugExtension({"SMAP\nUploadOriginFileFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UploadOriginFileFlow.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/UploadOriginFileFlow\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1855#2,2:91\n*S KotlinDebug\n*F\n+ 1 UploadOriginFileFlow.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/UploadOriginFileFlow\n*L\n53#1:91,2\n*E\n"})
/* loaded from: classes9.dex */
public final class l extends dp {
    public final String f = "UploadOriginFileFlow";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(h.p pVar, h.HandlerC0805h hVar, FileTransferTaskManager fileTransferTaskManager) {
        super(pVar, hVar, fileTransferTaskManager);
        Intrinsics.checkNotNullParameter(pVar, "fileSyncAllow");
        Intrinsics.checkNotNullParameter(hVar, "metaDataSyncHandler");
        Intrinsics.checkNotNullParameter(fileTransferTaskManager, "fileTransferTaskManager");
    }

    @Override // com.oplus.aiunit.vision.ol
    public final String b() {
        return this.f;
    }
}
