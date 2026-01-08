package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: RenderingSystem.kt */
/* loaded from: classes8.dex */
public final class qsi extends Lambda implements Function2<String, ra7, Unit> {
    final /* synthetic */ Ref.IntRef $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qsi(Ref.IntRef intRef) {
        super(2);
        this.$result = intRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, ra7 ra7) {
        invoke(str, ra7);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, ra7 ra7) {
        clb clb;
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
        if (((t71) pz9.c(ra7, t71.d)) != null && (clb = (clb) pz9.c(ra7, clb.t)) != null) {
            Ref.IntRef intRef = this.$result;
            int hashCode = str.hashCode() + (intRef.element * 31);
            intRef.element = hashCode;
            int hashCode2 = Float.hashCode(clb.c) + (hashCode * 31);
            intRef.element = hashCode2;
            int hashCode3 = Float.hashCode(clb.d) + (hashCode2 * 31);
            intRef.element = hashCode3;
            int hashCode4 = Float.hashCode(clb.e) + (hashCode3 * 31);
            intRef.element = hashCode4;
            intRef.element = Float.hashCode(clb.f) + (hashCode4 * 31);
        }
    }
}
