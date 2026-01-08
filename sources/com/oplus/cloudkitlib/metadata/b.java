package com.oplus.cloudkitlib.metadata;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.oplus.aiunit.vision.lnl;
import com.oplus.aiunit.vision.wn;
import com.oplus.cloudkitlib.metadata.DirtyBackupData;
import java.util.List;
import java.util.Map;

/* compiled from: IMetaDataListener.kt */
/* loaded from: classes7.dex */
public interface b<T extends wn<?>> {
    void a(List<? extends T> list, boolean z, long j, long j2);

    void b();

    void c(List<? extends T> list);

    DirtyBackupData<T> d();

    void e(CloudKitError cloudKitError);

    void f(lnl lnl);

    T g(CloudMetaDataRecord cloudMetaDataRecord);

    void h(CloudKitError cloudKitError);

    List<T> i(Map<DirtyBackupData.BackupDataErrorType, ? extends List<T>> map);

    void j();

    void k(lnl lnl);
}
