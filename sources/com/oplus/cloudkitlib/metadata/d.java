package com.oplus.cloudkitlib.metadata;

import android.content.Context;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.oplus.aiunit.vision.lnl;
import com.oplus.aiunit.vision.sna;
import com.oplus.aiunit.vision.wn;
import com.oplus.cloudkitlib.metadata.DirtyBackupData;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PublicMetadataFlow.kt */
/* loaded from: classes7.dex */
public abstract class d<T extends wn<?>> extends a<T> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, sna sna) {
        super(context, sna);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sna, "syncAllow");
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void c(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "successList");
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public DirtyBackupData<T> d() {
        return new DirtyBackupData<>();
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void h(CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudKitError, "error");
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final List<T> i(Map<DirtyBackupData.BackupDataErrorType, ? extends List<T>> map) {
        Intrinsics.checkNotNullParameter(map, "errorMap");
        return CollectionsKt.emptyList();
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void k(lnl lnl) {
        Intrinsics.checkNotNullParameter(lnl, "result");
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final long o() {
        return -1;
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void b() {
    }
}
