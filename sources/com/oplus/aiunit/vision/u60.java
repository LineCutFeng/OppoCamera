package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AiLightingPipelineImpl.kt */
/* loaded from: classes10.dex */
public final class u60 extends Lambda implements Function2<Bitmap, rba, Unit> {
    final /* synthetic */ o60 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u60(o60 o60) {
        super(2);
        this.this$0 = o60;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
        invoke(bitmap, rba);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, rba rba) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        o60 o60 = this.this$0;
        h70 h70 = o60.d;
        if (h70 != null) {
            h70.e = bitmap;
        }
        Job job = o60.p;
        if (job != null) {
            o60.p = null;
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        o60.p = BuildersKt__Builders_commonKt.launch$default(o60.f7898a, tfj.i(Dispatchers.INSTANCE), null, new t60(o60, h70, null), 2, null);
    }
}
