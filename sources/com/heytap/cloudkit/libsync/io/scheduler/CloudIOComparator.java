package com.heytap.cloudkit.libsync.io.scheduler;

import com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask;
import com.oplus.aiunit.vision.dv3;
import java.io.Serializable;
import java.util.Comparator;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class CloudIOComparator implements Comparator<dv3.b<?>>, Serializable {
    private static final long serialVersionUID = 1;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(dv3.b<?> bVar, dv3.b<?> bVar2) {
        return compare((dv3.b) bVar, (dv3.b) bVar2);
    }

    public int compare(dv3.b bVar, dv3.b bVar2) {
        return ((ICloudIOTransferTask) bVar2.b).getCloudIOFile().getPriority() - ((ICloudIOTransferTask) bVar.b).getCloudIOFile().getPriority();
    }
}
