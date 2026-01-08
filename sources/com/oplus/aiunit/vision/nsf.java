package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class nsf implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f7750a;

    public /* synthetic */ nsf(c cVar) {
        this.f7750a = cVar;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        c cVar = this.f7750a;
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        if (booleanValue) {
            Job job = cVar.e;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            bd2.g(cVar.o, Boolean.FALSE);
        }
    }
}
