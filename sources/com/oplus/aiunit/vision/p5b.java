package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IntelliFuncSwitchHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.settingpage.IntelliFuncSwitchHelper$onStart$1", f = "IntelliFuncSwitchHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class p5b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ q5b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p5b(q5b q5b, Continuation<? super p5b> continuation) {
        super(1, continuation);
        this.this$0 = q5b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new p5b(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            q5b q5b = this.this$0;
            q5b.getClass();
            e5b e5b = new e5b(q5b);
            Activity activity = q5b.f8814a;
            Application application = activity.getApplication();
            Intrinsics.checkNotNull(application);
            Context applicationContext = application.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj2 = galleryApplication.a(w1a.class);
            } else {
                obj2 = th;
            }
            w1a w1a = (w1a) obj2;
            if (w1a != null) {
                try {
                    Application application2 = activity.getApplication();
                    Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
                    w1a.o6(application2, q5b.a().f2376a.a(), new s5b(application, e5b));
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((p5b) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
