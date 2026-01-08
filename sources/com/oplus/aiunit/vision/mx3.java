package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CoBoxAssetManager.kt */
/* loaded from: classes8.dex */
public final class mx3 extends Lambda implements Function2<String, ra7, Unit> {
    final /* synthetic */ b71 $asset;
    final /* synthetic */ Ref.IntRef $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mx3(b71 b71, Ref.IntRef intRef) {
        super(2);
        this.$asset = b71;
        this.$slot = intRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, ra7 ra7) {
        invoke(str, ra7);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, ra7 ra7) {
        b71 b71;
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
        jcc jcc = (jcc) pz9.c(ra7, jcc.l);
        if (Intrinsics.areEqual((jcc == null || (b71 = jcc.b) == null) ? null : c71.c(b71), this.$asset)) {
            Ref.IntRef intRef = this.$slot;
            t71 t71 = (t71) pz9.c(ra7, t71.d);
            intRef.element = t71 != null ? t71.b : -1;
        }
    }
}
