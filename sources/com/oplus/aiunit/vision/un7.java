package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.cvimageprocess.detect.FaceDetectVendor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FaceDetectorProxy.kt */
/* loaded from: classes9.dex */
public final class un7 implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f10895a;

    /* compiled from: FaceDetectorProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<eaa> {
        final /* synthetic */ Context $context;
        final /* synthetic */ FaceDetectVendor $vendor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(FaceDetectVendor faceDetectVendor, Context context) {
            super(0);
            this.$vendor = faceDetectVendor;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final eaa invoke() {
            FaceDetectVendor faceDetectVendor = this.$vendor;
            Context context = this.$context;
            if (tn7.f10428a[faceDetectVendor.ordinal()] == 1) {
                return new n9b(context);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public un7(FaceDetectVendor faceDetectVendor, Context context) {
        Intrinsics.checkNotNullParameter(faceDetectVendor, "vendor");
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = LazyKt.lazy(new a(faceDetectVendor, context));
        ((eaa) lazy.getValue()).initialize();
        this.f10895a = lazy;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ((eaa) this.f10895a.getValue()).release();
    }
}
