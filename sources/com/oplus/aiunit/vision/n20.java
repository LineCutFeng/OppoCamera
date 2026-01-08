package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.na1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AiFilterManager.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aifilter.controller.AiFilterManager$addStyle$1", f = "AiFilterManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class n20 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ g2a $callback;
    final /* synthetic */ Uri $imageUri;
    int label;
    final /* synthetic */ l10 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n20(l10 l10, Uri uri, g2a g2a, Continuation<? super n20> continuation) {
        super(2, continuation);
        this.this$0 = l10;
        this.$imageUri = uri;
        this.$callback = g2a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n20(this.this$0, this.$imageUri, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.c.d(this.$imageUri);
            int e = this.this$0.c.e();
            if (e != 0) {
                i = 1;
                if (e != 1) {
                    i = 2;
                }
            } else {
                i = 0;
            }
            if (i != 0) {
                this.$callback.b(i);
                return Unit.INSTANCE;
            }
            l10 l10 = this.this$0;
            Uri uri = this.$imageUri;
            g2a g2a = this.$callback;
            l10.getClass();
            v20 v20 = new v20(g2a, l10);
            if (l10.b.c(new r2g(l10.d, uri, null, null, null, 0), new na1.c(v20) { // from class: com.oplus.aiunit.vision.k10

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Function1 f6117a;

                {
                    this.f6117a = r1;
                }

                @Override // com.oplus.aiunit.vision.na1.c
                public final void a(Object obj2) {
                    this.f6117a.invoke(((sua) obj2).a());
                }
            }) == null) {
                kg8.s("AiFilterManager", 3, null, w20.INSTANCE, 4);
                v20.invoke((v20) null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n20) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
