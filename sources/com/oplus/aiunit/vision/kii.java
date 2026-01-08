package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: RecoveryAIData.kt */
@DebugMetadata(c = "com.oplus.gallery.phoneclonepage.br.ai.RecoveryAIData$execute$1", f = "RecoveryAIData.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class kii extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $force;
    int label;
    final /* synthetic */ jii this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kii(boolean z, jii jii, Context context, Continuation<? super kii> continuation) {
        super(2, continuation);
        this.$force = z;
        this.this$0 = jii;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kii(this.$force, this.this$0, this.$context, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v11, resolved type: java.util.concurrent.CopyOnWriteArrayList<com.oplus.aiunit.vision.nk1> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$force) {
                this.label = 1;
                if (DelayKt.delay(60000, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jii jii = this.this$0;
        Context context = this.$context;
        boolean z = this.$force;
        Lazy<jii> lazy = jii.d;
        synchronized (jii) {
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            boolean b = r8j.b(context2, "restore_finish_sp", "restore_finish", true);
            if (z || !b) {
                kg8.e("RecoveryAIData", "runnableExecute start", null);
                synchronized (jii.b) {
                    jii.c = false;
                    Unit unit = Unit.INSTANCE;
                }
                r8j.h(context, "restore_finish_sp", "restore_finish", false);
                i4a[] e = zi1.e();
                for (int i2 = 0; i2 < 20; i2++) {
                    i4a i4a = e[i2];
                    if ((i4a instanceof nk1) && !((nk1) i4a).p()) {
                        jii.f5911a.add(i4a);
                    }
                }
                synchronized (jii.b) {
                    jii.b.notifyAll();
                    Unit unit2 = Unit.INSTANCE;
                }
                File externalFilesDir = context.getExternalFilesDir("backupRestore");
                if (externalFilesDir != null) {
                    String absolutePath = externalFilesDir.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    String str = "";
                    for (int i3 = 0; i3 < 20; i3++) {
                        i4a i4a2 = e[i3];
                        if (i4a2 instanceof nk1) {
                            if (!((nk1) i4a2).p()) {
                                nk1 nk1 = (nk1) i4a2;
                                Context context3 = zt4.f13129a;
                                if (context3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context3 = null;
                                }
                                nk1.u(context3, absolutePath);
                                kg8.e("RecoveryAIData", "execute result true", null);
                            } else {
                                str = ((nk1) i4a2).g();
                            }
                        }
                    }
                    jii.a(context, str, false, false);
                }
                r8j.h(context, "restore_finish_sp", "restore_finish", true);
                synchronized (jii.b) {
                    jii.c = true;
                    jii.b.notifyAll();
                    Unit unit3 = Unit.INSTANCE;
                }
                v5f.b(System.currentTimeMillis());
                kg8.e("RecoveryAIData", "runnableExecute end", null);
            } else {
                kg8.e("RecoveryAIData", "runnableExecute return", null);
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((kii) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
