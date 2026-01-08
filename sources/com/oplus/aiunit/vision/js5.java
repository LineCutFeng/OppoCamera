package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleBeanId;
import com.oplusos.vfxsdk.doodleengine.Paint;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: DoodleVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleVM$onBitmapReceive$2", f = "DoodleVM.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class js5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    int label;
    final /* synthetic */ ur5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public js5(ur5 ur5, Bitmap bitmap, Continuation<? super js5> continuation) {
        super(2, continuation);
        this.this$0 = ur5;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new js5(this.this$0, this.$bitmap, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        tr5 tr5;
        tr5 tr52;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ur5 ur5 = this.this$0;
            this.label = 1;
            ur5.getClass();
            if (TimeoutKt.withTimeoutOrNull(333, new cs5(ur5, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        xpa xpa = this.this$0.c;
        if (xpa == null || (tr52 = (tr5) han.b(xpa, "DoodleVM/UiState")) == null) {
            tr5 = new tr5(null, false, null, false, null, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
        } else {
            DoodleBeanId doodleBeanId = tr52.f10481a;
            ArrayList<Paint> arrayList = tr52.b;
            boolean z = tr52.c;
            Bitmap bitmap = tr52.d;
            int i2 = tr52.e;
            int i3 = tr52.f;
            boolean z2 = tr52.g;
            dre dre = tr52.h;
            boolean z3 = tr52.i;
            boolean z4 = tr52.j;
            Bitmap bitmap2 = tr52.k;
            boolean z5 = tr52.l;
            Intrinsics.checkNotNullParameter(doodleBeanId, "id");
            Intrinsics.checkNotNullParameter(arrayList, "paintList");
            tr5 = new tr5(doodleBeanId, arrayList, z, bitmap, i2, i3, z2, dre, z3, z4, bitmap2, z5);
        }
        tr5.a(DoodleBeanId.START_INIT);
        tr5.d = this.$bitmap;
        k8i<tr5> k8i = this.this$0.f;
        if (k8i != null) {
            k8i.a(tr5);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((js5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
