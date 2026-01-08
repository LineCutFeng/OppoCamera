package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.Display;
import androidx.lifecycle.Lifecycle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PresentationCast.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.presentation.PresentationCast$createPresentation$1", f = "PresentationCast.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class knh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ s5a $customContent;
    final /* synthetic */ t5a $device;
    final /* synthetic */ Display $display;
    int label;
    final /* synthetic */ lnh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public knh(lnh lnh, Display display, s5a s5a, t5a t5a, Continuation<? super knh> continuation) {
        super(2, continuation);
        this.this$0 = lnh;
        this.$display = display;
        this.$customContent = s5a;
        this.$device = t5a;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2$lambda$0(lnh lnh, s5a s5a, t5a t5a, DialogInterface dialogInterface) {
        if (!lnh.f) {
            lnh.f = true;
            lnh.g(lnh, Lifecycle.Event.ON_CREATE);
        }
        y5a y5a = lnh.g;
        if (y5a != null) {
            y5a.e(s5a);
        }
        lnh.g(lnh, Lifecycle.Event.ON_START);
        lnh.g(lnh, Lifecycle.Event.ON_RESUME);
        lnh.a(2, t5a, 0);
        w5a w5a = lnh.j;
        if (w5a != null) {
            w5a.b();
        }
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2$lambda$1(lnh lnh, t5a t5a, DialogInterface dialogInterface) {
        lnh.g(lnh, Lifecycle.Event.ON_PAUSE);
        lnh.g(lnh, Lifecycle.Event.ON_STOP);
        if (!lnh.f) {
            lnh.g(lnh, Lifecycle.Event.ON_DESTROY);
        }
        w5a w5a = lnh.j;
        if (w5a != null) {
            w5a.a();
        }
        lnh.m = null;
        lnh.a(3, t5a, 0);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new knh(this.this$0, this.$display, this.$customContent, this.$device, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            lnh lnh = this.this$0;
            t73 t73 = lnh.m;
            if (t73 == null) {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                t73 = new t73(context, this.$display, this.$customContent);
                lnh lnh2 = this.this$0;
                s5a s5a = this.$customContent;
                t5a t5a = this.$device;
                t73.setOnShowListener(new DialogInterface.OnShowListener(s5a, t5a) { // from class: com.oplus.aiunit.vision.inh
                    public final /* synthetic */ s5a b;
                    public final /* synthetic */ t5a c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        knh.b(lnh.this, this.b, this.c, dialogInterface);
                    }
                });
                t73.setOnDismissListener(new DialogInterface.OnDismissListener(t5a) { // from class: com.oplus.aiunit.vision.jnh
                    public final /* synthetic */ t5a b;

                    {
                        this.b = r2;
                    }

                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        knh.a(lnh.this, this.b, dialogInterface);
                    }
                });
            }
            lnh.m = t73;
            kg8.e("PresentationCast", "createPresentation, " + this.this$0.m, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((knh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
