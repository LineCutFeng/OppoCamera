package com.oplus.gallery.framework.abilities.hardware.hdr;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.framework.abilities.hardware.hdr.d;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: BlendBitmapAnimation.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.BlendBitmapAnimation$dispatchOnAnimationEndOrCancel$1", f = "BlendBitmapAnimation.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ d this$0;

    /* compiled from: BlendBitmapAnimation.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.BlendBitmapAnimation$dispatchOnAnimationEndOrCancel$1$1", f = "BlendBitmapAnimation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBlendBitmapAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlendBitmapAnimation.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/BlendBitmapAnimation$dispatchOnAnimationEndOrCancel$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,271:1\n1#2:272\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $shareBitmap;
        int label;
        final /* synthetic */ d this$0;

        /* compiled from: BlendBitmapAnimation.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.hardware.hdr.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0798a extends Lambda implements Function0<String> {
            final /* synthetic */ d this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0798a(d dVar) {
                super(0);
                this.this$0 = dVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("dispatchOnAnimationEndOrCancel animationRefreshRate=");
                d.c cVar = this.this$0.j;
                sb.append(1000.0f / ((float) ((cVar.c - cVar.b) / ((long) cVar.d))));
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, d dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$shareBitmap = bitmap;
            this.this$0 = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$shareBitmap, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d.b bVar;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmap = this.$shareBitmap;
                if (!(bitmap == null || (bVar = this.this$0.e) == null)) {
                    bVar.a(bitmap);
                }
                kg8.c("BlendBitmapAnimation", 3, new C0798a(this.this$0));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(d dVar, Continuation<? super e> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap2 = this.this$0.c;
            if (bitmap2 != null) {
                bitmap = bitmap2.asShared();
            } else {
                bitmap = null;
            }
            d dVar = this.this$0;
            Bitmap bitmap3 = dVar.d;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            dVar.d = null;
            Bitmap bitmap4 = dVar.c;
            if (bitmap4 != null) {
                bitmap4.recycle();
            }
            dVar.c = null;
            Bitmap bitmap5 = dVar.b;
            if (bitmap5 != null) {
                bitmap5.recycle();
            }
            dVar.b = null;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar = new a(bitmap, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
