package com.oplus.gallery.basebiz.uikit.activity;

import android.app.Application;
import android.content.Context;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.qi8;
import com.oplus.gallery.framework.abilities.hardware.g;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BaseActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.basebiz.uikit.activity.BaseActivity$Companion$setAutoBacklight$1", f = "BaseActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Application $application;
    final /* synthetic */ boolean $isEnable;
    int label;

    /* compiled from: BaseActivity.kt */
    @SourceDebugExtension({"SMAP\nBaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/BaseActivity$Companion$setAutoBacklight$1$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,886:1\n29#2:887\n81#3:888\n1#4:889\n*S KotlinDebug\n*F\n+ 1 BaseActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/BaseActivity$Companion$setAutoBacklight$1$1\n*L\n778#1:887\n778#1:888\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Application $application;
        final /* synthetic */ boolean $isEnable;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Application application, boolean z) {
            super(0);
            this.$application = application;
            this.$isEnable = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r0v7 */
        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Context applicationContext = this.$application.getApplicationContext();
            Throwable th = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            pba pba = (pba) (galleryApplication != 0 ? galleryApplication.a(pba.class) : th);
            if (pba != null) {
                boolean z = this.$isEnable;
                try {
                    g a7 = pba.a7();
                    if (a7 != null) {
                        a7.b(z);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(pba, th2);
                    }
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(boolean z, Application application, Continuation<? super b> continuation) {
        super(2, continuation);
        this.$isEnable = z;
        this.$application = application;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.$isEnable, this.$application, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            StringBuilder b = kj1.b(obj, "BaseActivity.setAutoBacklight.");
            b.append(this.$isEnable);
            qi8.b(b.toString(), new a(this.$application, this.$isEnable));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
