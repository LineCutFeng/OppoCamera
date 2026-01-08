package com.oplus.cloudkitlib.file;

import com.oplus.aiunit.vision.cg3;
import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferTaskComparator.kt */
/* loaded from: classes7.dex */
public final class d implements Comparator<FileTransferTaskManager.d> {
    public static int a(FileTransferTaskManager.d dVar, FileTransferTaskManager.d dVar2) {
        Intrinsics.checkNotNullParameter(dVar, "transferTask");
        Intrinsics.checkNotNullParameter(dVar2, "other");
        TransferPriority transferPriority = dVar.c;
        TransferPriority transferPriority2 = dVar2.c;
        if (transferPriority != transferPriority2) {
            return Intrinsics.compare(transferPriority2.getValue(), dVar.c.getValue());
        }
        if (transferPriority == TransferPriority.MAX) {
            return Intrinsics.compare(dVar2.d, dVar.d);
        }
        boolean b = cg3.b(dVar.b);
        if (b == cg3.b(dVar2.b)) {
            return Intrinsics.compare(dVar.d, dVar2.d);
        }
        if (b) {
            return 1;
        }
        return -1;
    }
}
