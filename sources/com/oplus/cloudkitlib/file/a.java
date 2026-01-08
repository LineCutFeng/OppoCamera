package com.oplus.cloudkitlib.file;

import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.gallery.business_lib.cloud.TransferPriority;

/* compiled from: FileTransferTaskManager.kt */
/* loaded from: classes7.dex */
public final class a extends FileTransferTaskManager.d {
    public final /* synthetic */ FileTransferTaskManager j;
    public final /* synthetic */ Object k;

    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(FileTransferTaskManager fileTransferTaskManager, String str, Object obj, TransferPriority transferPriority, FileTransferTaskManager.c<Object> cVar, int i, long j) {
        super(fileTransferTaskManager, str, obj, transferPriority, j, cVar, i);
        this.j = fileTransferTaskManager;
        this.k = obj;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.heytap.cloudkit.libsync.service.CloudIOFile, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00d8  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.d, com.heytap.cloudkit.libsync.io.CloudIOFileListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onFinish(com.heytap.cloudkit.libsync.service.CloudIOFile r8, com.heytap.cloudkit.libsync.service.CloudDataType r9, com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError r10) {
        /*
        // Method dump skipped, instructions count: 265
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cloudkitlib.file.a.onFinish(com.heytap.cloudkit.libsync.service.CloudIOFile, com.heytap.cloudkit.libsync.service.CloudDataType, com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError):void");
    }
}
