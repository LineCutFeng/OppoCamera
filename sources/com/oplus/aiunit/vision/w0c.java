package com.oplus.aiunit.vision;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import java.util.concurrent.Callable;

/* compiled from: LottieAnimationView.java */
/* loaded from: classes.dex */
public final class w0c implements Callable<n1c<y0c>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11512a;
    public final /* synthetic */ LottieAnimationView b;

    public w0c(LottieAnimationView lottieAnimationView, int i) {
        this.b = lottieAnimationView;
        this.f11512a = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final n1c<y0c> call() {
        LottieAnimationView lottieAnimationView = this.b;
        boolean z = lottieAnimationView.n;
        int i = this.f11512a;
        if (!z) {
            return a1c.e(lottieAnimationView.getContext(), i, null);
        }
        Context context = lottieAnimationView.getContext();
        return a1c.e(context, i, a1c.h(i, context));
    }
}
