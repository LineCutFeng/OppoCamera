package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.drawable.Drawable;
import kotlin.Pair;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MenuVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.menu.MenuVM$initWatermarkCornerInfo$1", f = "MenuVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class txc extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ rxc this$0;

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getWatermarkCornerDrawable] watermarkCornerDrawableInfo is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public txc(rxc rxc, Continuation<? super txc> continuation) {
        super(2, continuation);
        this.this$0 = rxc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new txc(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair<String, ? extends Drawable> pair;
        k8i<Drawable> k8i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            rxc rxc = this.this$0;
            Application application = rxc.d;
            Intrinsics.checkNotNullParameter(application, "context");
            tzi a2 = rzi.a();
            if (a2 == null) {
                pair = null;
            } else {
                pair = new Pair<>(a2.f10594a, rzi.e(application, a2.c));
            }
            rxc.u = pair;
            Pair<String, ? extends Drawable> pair2 = this.this$0.u;
            if (pair2 == null) {
                kg8.c("MenuVM", 3, a.INSTANCE);
                return Unit.INSTANCE;
            }
            Drawable drawable = (Drawable) pair2.getSecond();
            if (!(drawable == null || (k8i = this.this$0.n) == null)) {
                k8i.a(drawable);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((txc) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
