package com.oplus.cloudkitlib.metadata;

import android.content.Context;
import com.oplus.aiunit.vision.e5i;
import com.oplus.aiunit.vision.k4i;
import com.oplus.aiunit.vision.l4i;
import com.oplus.aiunit.vision.m4i;
import com.oplus.aiunit.vision.mml;
import com.oplus.aiunit.vision.sna;
import com.oplus.aiunit.vision.wn;
import com.oplus.cloudkitlib.metadata.BackupDataResult;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivateMetadataFlow.kt */
/* loaded from: classes7.dex */
public abstract class c<T extends wn<?>> extends a<T> {
    public final mml f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, sna sna, h.HandlerC0805h hVar) {
        super(context, sna);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sna, "syncAllow");
        Intrinsics.checkNotNullParameter(hVar, "metadataSyncHandler");
        this.f = hVar;
        l(BackupDataResult.BackupError.SYS_RECORD_ID_NOT_FOUND, new k4i(this));
        l(BackupDataResult.BackupError.UNIQUE_ID_EXIST, new l4i(this));
        l(BackupDataResult.BackupError.NEED_FETCH, new m4i());
    }

    public abstract e5i B(List<? extends T> list);

    public abstract e5i C(List<? extends T> list);

    @Override // com.oplus.cloudkitlib.metadata.a
    public final void y() {
        this.f.a(32);
    }
}
