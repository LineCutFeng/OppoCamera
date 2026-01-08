package com.oplus.aiunit.vision;

import android.database.MatrixCursor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GalleryProviderSource.kt */
/* loaded from: classes9.dex */
public final class qm8 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<MatrixCursor> $resultMatrixCursor;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qm8(Ref.ObjectRef<MatrixCursor> objectRef, long j) {
        super(0);
        this.$resultMatrixCursor = objectRef;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onSearchMedia] success. count:");
        sb.append(this.$resultMatrixCursor.element.getCount());
        sb.append(", costTime:");
        return lh0.a(System.currentTimeMillis(), this.$startTime, sb, "ms");
    }
}
