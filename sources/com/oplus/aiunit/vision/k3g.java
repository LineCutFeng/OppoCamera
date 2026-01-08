package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuCShotActionRule.kt */
/* loaded from: classes8.dex */
public final class k3g implements tv5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Continuation<Bitmap> f6143a;

    public k3g(SafeContinuation safeContinuation) {
        this.f6143a = safeContinuation;
    }

    @Override // com.oplus.aiunit.vision.tv5
    public final void a(Drawable drawable) {
        f5m f5m;
        if (drawable instanceof f5m) {
            f5m = (f5m) drawable;
        } else {
            f5m = null;
        }
        if (f5m != null) {
            Bitmap bitmap = f5m.c;
            Continuation<Bitmap> continuation = this.f6143a;
            if (bitmap == null || bitmap.getConfig() == null) {
                continuation.resumeWith(Result.m99constructorimpl(null));
                return;
            }
            Bitmap C = w52.C(bitmap, f5m.f4002a, false);
            Result.Companion companion = Result.Companion;
            if (Intrinsics.areEqual(C, bitmap)) {
                Intrinsics.checkNotNull(C);
                C = C.copy(a42.f(C), false);
            }
            continuation.resumeWith(Result.m99constructorimpl(C));
        }
    }
}
