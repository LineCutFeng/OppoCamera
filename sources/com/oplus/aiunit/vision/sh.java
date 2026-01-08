package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AIUnitModelDownloadInterceptor.kt */
@DebugMetadata(c = "com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitModelDownloadInterceptor$download$1", f = "AIUnitModelDownloadInterceptor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAIUnitModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitModelDownloadInterceptor$download$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,484:1\n29#2:485\n81#3:486\n1#4:487\n*S KotlinDebug\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitModelDownloadInterceptor$download$1\n*L\n188#1:485\n188#1:486\n*E\n"})
/* loaded from: classes8.dex */
public final class sh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ hca.a<Bundle, Unit> $chain;
    int label;
    final /* synthetic */ uh this$0;

    /* compiled from: AIUnitModelDownloadInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ uh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(uh uhVar) {
            super(0);
            this.this$0 = uhVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Function0<Unit> function0 = this.this$0.f;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sh(uh uhVar, hca.a<Bundle, Unit> aVar, Continuation<? super sh> continuation) {
        super(2, continuation);
        this.this$0 = uhVar;
        this.$chain = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new sh(this.this$0, this.$chain, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r10v28, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r10v33 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bundle param;
        hca.a<Bundle, Unit> aVar;
        boolean z;
        Bundle param2;
        GalleryApplication galleryApplication;
        Object obj2;
        GalleryApplication galleryApplication2;
        Object obj3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th = null;
            if (this.this$0.b.c().invoke().booleanValue()) {
                Context applicationContext = this.this$0.f10805a.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication2 = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication2 = th;
                }
                if (galleryApplication2 != 0) {
                    obj3 = galleryApplication2.a(yla.class);
                } else {
                    obj3 = th;
                }
                yla yla = (yla) obj3;
                if (yla != null) {
                    try {
                        yla.N4(System.currentTimeMillis(), this.this$0.b.a());
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            uh uhVar = this.this$0;
            uhVar.h = this.$chain;
            if (uhVar.g == null) {
                Context applicationContext2 = uhVar.f10805a.getApplicationContext();
                if (applicationContext2 instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext2;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj2 = galleryApplication.a(w1a.class);
                } else {
                    obj2 = th;
                }
                uhVar.g = (w1a) obj2;
            }
            w1a w1a = uhVar.g;
            if (w1a != null) {
                uh uhVar2 = this.this$0;
                kg8.e("AIUnitModelDownloadInterceptor", "[download], pluginState:" + uhVar2.b, th);
                Context context = uhVar2.f10805a;
                x1a x1a = uhVar2.b;
                kh khVar = uhVar2.c;
                boolean booleanValue = uhVar2.e.invoke().booleanValue();
                hca.a<Bundle, Unit> aVar2 = uhVar2.h;
                if (aVar2 == null || (param2 = aVar2.getParam()) == null) {
                    z = false;
                } else {
                    z = param2.getBoolean("key_is_skip_confirm");
                }
                w1a.s6(context, x1a, khVar, booleanValue, z, uhVar2.i);
                fw4.b(y41.f12395a, new a(uhVar2));
            } else {
                hca.a<Bundle, Unit> aVar3 = this.this$0.h;
                if (!(aVar3 == null || (param = aVar3.getParam()) == null || (aVar = this.this$0.h) == null)) {
                    aVar.b(param);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((sh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
