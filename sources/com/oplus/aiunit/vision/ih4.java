package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* compiled from: CollageSolutionViewBinder.kt */
/* loaded from: classes8.dex */
public final class ih4 extends Lambda implements Function1<Uri, Unit> {
    final /* synthetic */ lh4 $solutionViewModel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ih4(lh4 lh4) {
        super(1);
        this.$solutionViewModel = lh4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Uri uri) {
        invoke(uri);
        return Unit.INSTANCE;
    }

    public final void invoke(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        lh4 lh4 = this.$solutionViewModel;
        lh4.getClass();
        Intrinsics.checkNotNullParameter(uri, "uri");
        l24 l24 = lh4.e;
        synchronized (l24) {
            Intrinsics.checkNotNullParameter(uri, "jobKey");
            Job job = (Job) l24.d.remove(uri);
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
    }
}
