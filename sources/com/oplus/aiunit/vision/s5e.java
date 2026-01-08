package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveBeanId;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OliveVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$notifyUpdateCover$1$3", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class s5e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ w3e $bean;
    int label;
    final /* synthetic */ h this$0;

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function4<Bitmap, Bitmap, Object, Integer, Unit> {
        final /* synthetic */ w3e $bean;
        final /* synthetic */ h this$0;

        /* compiled from: OliveVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$notifyUpdateCover$1$3$1$1", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.s5e$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0448a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ w3e $bean;
            final /* synthetic */ Bitmap $gainmap;
            final /* synthetic */ Object $hdrMeta;
            final /* synthetic */ Bitmap $result;
            int label;
            final /* synthetic */ h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0448a(h hVar, w3e w3e, Bitmap bitmap, Bitmap bitmap2, Object obj, Continuation<? super C0448a> continuation) {
                super(2, continuation);
                this.this$0 = hVar;
                this.$bean = w3e;
                this.$result = bitmap;
                this.$gainmap = bitmap2;
                this.$hdrMeta = obj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0448a(this.this$0, this.$bean, this.$result, this.$gainmap, this.$hdrMeta, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Bitmap bitmap;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    h hVar = this.this$0;
                    w3e w3e = this.$bean;
                    Bitmap bitmap2 = this.$result;
                    Bitmap bitmap3 = this.$gainmap;
                    Object obj2 = this.$hdrMeta;
                    List<String> list = h.Q;
                    hVar.getClass();
                    Bitmap bitmap4 = w3e.c;
                    w3e.c = bitmap2;
                    w3e.p = false;
                    t6e t6e = null;
                    if (bitmap3 == null || bitmap3.isRecycled()) {
                        kg8.H("OliveVM", 3, new n4e(bitmap3));
                        w3e.d = null;
                    } else {
                        w3e.d = bitmap3;
                    }
                    hVar.K(false);
                    w3e.b(OliveBeanId.COVER);
                    w3e.D = obj2;
                    k8i<w3e> k8i = hVar.h;
                    if (k8i != null) {
                        k8i.a(w3e);
                    }
                    vod B = hVar.B();
                    if (!Intrinsics.areEqual(bitmap4, bitmap2)) {
                        if (B != null) {
                            bitmap = B.f11359a;
                        } else {
                            bitmap = null;
                        }
                        if (!Intrinsics.areEqual(bitmap4, bitmap) && bitmap4 != null) {
                            bitmap4.recycle();
                        }
                    }
                    xpa xpa = hVar.c;
                    if (xpa != null) {
                        han.e(xpa, "PreviewVM/IsTouchable", Boolean.TRUE);
                    }
                    h hVar2 = this.this$0;
                    AvEffect.a0.f14093a.getClass();
                    yde y = hVar2.y(AvEffect.a0.b);
                    if (y instanceof t6e) {
                        t6e = (t6e) y;
                    }
                    if (t6e == null) {
                        t6e = e6e.a(this.$bean);
                    }
                    w3e w3e2 = this.$bean;
                    s96.g(hVar2, t6e.o(t6e, w3e2.b, w3e2.e, w3e2.m, w3e2.n, w3e2.l, false, false, 0, 0, false, null, 0.0f, 0, 0, 0, 0, 0, 131040), null, false, null, 14);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0448a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h hVar, w3e w3e) {
            super(4);
            this.this$0 = hVar;
            this.$bean = w3e;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Bitmap bitmap2, Object obj, Integer num) {
            invoke(bitmap, bitmap2, obj, num);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap, Bitmap bitmap2, Object obj, Integer num) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, Dispatchers.getMain(), null, new C0448a(this.this$0, this.$bean, bitmap, bitmap2, obj, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s5e(h hVar, w3e w3e, Continuation<? super s5e> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$bean = w3e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s5e(this.this$0, this.$bean, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            h hVar = this.this$0;
            w3e w3e = this.$bean;
            h.q(hVar, new a(hVar, w3e), w3e, w3e.b);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((s5e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
