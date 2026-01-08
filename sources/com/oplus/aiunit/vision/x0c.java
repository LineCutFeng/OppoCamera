package com.oplus.aiunit.vision;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* compiled from: LottieAnimationView.java */
/* loaded from: classes.dex */
public final class x0c implements Callable<n1c<y0c>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f11924a;
    public final /* synthetic */ LottieAnimationView b;

    public x0c(LottieAnimationView lottieAnimationView, String str) {
        this.b = lottieAnimationView;
        this.f11924a = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final n1c<y0c> call() {
        LottieAnimationView lottieAnimationView = this.b;
        boolean z = lottieAnimationView.n;
        String str = this.f11924a;
        if (!z) {
            return a1c.b(lottieAnimationView.getContext(), str, null);
        }
        Context context = lottieAnimationView.getContext();
        HashMap hashMap = a1c.f1750a;
        return a1c.b(context, str, "asset_" + str);
    }
}
