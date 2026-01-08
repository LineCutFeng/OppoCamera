package com.oplus.gallery.framework.abilities.hardware.hdr;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.SystemClock;
import com.oplus.aiunit.vision.a62;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.v9c;
import com.oplus.aiunit.vision.y41;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: BlendBitmapAnimation.kt */
@SourceDebugExtension({"SMAP\nBlendBitmapAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlendBitmapAnimation.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/BlendBitmapAnimation\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,271:1\n32#2:272\n95#2,14:273\n*S KotlinDebug\n*F\n+ 1 BlendBitmapAnimation.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/BlendBitmapAnimation\n*L\n139#1:272\n139#1:273,14\n*E\n"})
/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final v9c f14154a;
    public Bitmap b;
    public Bitmap c;
    public Bitmap d;
    public b e;
    public ValueAnimator h;
    public Job i;
    public final Paint f = new Paint();
    public final Canvas g = new Canvas();
    public final c j = new c(this);

    /* compiled from: BlendBitmapAnimation.kt */
    /* loaded from: classes9.dex */
    public static abstract class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        public final int f14155a = 15;
        public long b;
        public long c;
        public int d;

        public abstract void a(ValueAnimator valueAnimator);

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(valueAnimator, "animator");
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.b == 0) {
                this.b = elapsedRealtime;
            }
            if (elapsedRealtime - this.c >= ((long) this.f14155a)) {
                this.d++;
                this.c = SystemClock.elapsedRealtime();
                a(valueAnimator);
            }
        }
    }

    /* compiled from: BlendBitmapAnimation.kt */
    /* loaded from: classes9.dex */
    public interface b {
        void a(Bitmap bitmap);

        void onAnimationEnd();
    }

    /* compiled from: BlendBitmapAnimation.kt */
    /* loaded from: classes9.dex */
    public static final class c extends a {
        public final /* synthetic */ d e;

        /* compiled from: BlendBitmapAnimation.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "blendBitmapProducer already running ";
            }
        }

        /* compiled from: BlendBitmapAnimation.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.BlendBitmapAnimation$animatorUpdateListener$1$onUpdate$2", f = "BlendBitmapAnimation.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ValueAnimator $animator;
            int label;
            final /* synthetic */ d this$0;

            /* compiled from: BlendBitmapAnimation.kt */
            @DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.BlendBitmapAnimation$animatorUpdateListener$1$onUpdate$2$1$1", f = "BlendBitmapAnimation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* loaded from: classes9.dex */
            public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Bitmap $bitmap;
                int label;
                final /* synthetic */ d this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(d dVar, Bitmap bitmap, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.this$0 = dVar;
                    this.$bitmap = bitmap;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.this$0, this.$bitmap, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        b bVar = this.this$0.e;
                        if (bVar == null) {
                            return null;
                        }
                        Bitmap bitmap = this.$bitmap;
                        Intrinsics.checkNotNullExpressionValue(bitmap, "$bitmap");
                        bVar.a(bitmap);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ValueAnimator valueAnimator, d dVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$animator = valueAnimator;
                this.this$0 = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$animator, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Bitmap bitmap;
                Bitmap asShared;
                Bitmap bitmap2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    qi8.d("BlendBitmapAnimation.setMaskBlendBitmap");
                    Object animatedValue = this.$animator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    int intValue = ((Integer) animatedValue).intValue();
                    d dVar = this.this$0;
                    Bitmap bitmap3 = dVar.b;
                    if (bitmap3 == null || (bitmap2 = dVar.c) == null || (bitmap = dVar.d) == null) {
                        bitmap = null;
                    } else {
                        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                        Canvas canvas = dVar.g;
                        canvas.setBitmap(bitmap);
                        Paint paint = dVar.f;
                        paint.setAlpha(255 - intValue);
                        canvas.drawBitmap(bitmap3, (Rect) null, rect, paint);
                        paint.setAlpha(intValue);
                        canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                    }
                    if (!(bitmap == null || (asShared = bitmap.asShared()) == null)) {
                        d dVar2 = this.this$0;
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        a aVar = new a(dVar2, asShared, null);
                        this.label = 1;
                        obj = BuildersKt.withContext(main, aVar, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    qi8.g();
                    return Unit.INSTANCE;
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Unit unit = (Unit) obj;
                qi8.g();
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public c(d dVar) {
            this.e = dVar;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.d.a
        public final void a(ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(valueAnimator, "animator");
            d dVar = this.e;
            Job job = dVar.i;
            boolean z = false;
            if (job != null && !job.isCompleted()) {
                z = true;
            }
            if (z) {
                kg8.c("BlendBitmapAnimation", 3, a.INSTANCE);
            } else {
                dVar.i = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.g(Dispatchers.INSTANCE), null, new b(valueAnimator, dVar, null), 2, null);
            }
        }
    }

    /* compiled from: BlendBitmapAnimation.kt */
    /* renamed from: com.oplus.gallery.framework.abilities.hardware.hdr.d$d  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0797d extends Lambda implements Function0<String> {
        public static final C0797d INSTANCE = new C0797d();

        public C0797d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "animation already complete. skip cancel...";
        }
    }

    /* compiled from: BlendBitmapAnimation.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d dVar = this.this$0;
            dVar.getClass();
            kg8.c("BlendBitmapAnimation", 3, a62.INSTANCE);
            ValueAnimator valueAnimator = dVar.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            dVar.h = null;
            Job job = dVar.i;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            dVar.i = null;
        }
    }

    public d(v9c v9c) {
        Intrinsics.checkNotNullParameter(v9c, "animationData");
        this.f14154a = v9c;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.h;
        boolean z = false;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            z = true;
        }
        if (!z) {
            kg8.H("BlendBitmapAnimation", 3, C0797d.INSTANCE);
        } else {
            fw4.a(y41.f12395a, new e(this));
        }
    }
}
