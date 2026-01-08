package com.oplus.cloudkitlib.file;

import com.oplus.aiunit.vision.que;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FileTransferTaskManager.kt */
/* loaded from: classes7.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ Object $file;
    final /* synthetic */ TransferPriority $priority;
    final /* synthetic */ FileTransferTaskManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(TransferPriority transferPriority, FileTransferTaskManager fileTransferTaskManager, Object obj) {
        super(0);
        this.$priority = transferPriority;
        this.this$0 = fileTransferTaskManager;
        this.$file = obj;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.heytap.cloudkit.libsync.service.CloudIOFile, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.heytap.cloudkit.libsync.service.CloudIOFile, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[enqueue] insert data priority:");
        sb.append(this.$priority);
        sb.append(" syncType:");
        FileTransferTaskManager fileTransferTaskManager = this.this$0;
        int type = this.$file.getType();
        fileTransferTaskManager.getClass();
        sb.append(FileTransferTaskManager.m(type));
        sb.append(" path: ");
        sb.append(que.b.a(this.$file.getFilePath()));
        return sb.toString();
    }
}
