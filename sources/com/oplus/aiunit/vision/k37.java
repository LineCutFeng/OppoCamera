package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EliminateSheet.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.EliminateSheet$onCompleteAnimationEnd$1", f = "EliminateSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class k37 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $result;
    int label;
    final /* synthetic */ y27 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k37(y27 y27, Bitmap bitmap, Continuation<? super k37> continuation) {
        super(2, continuation);
        this.this$0 = y27;
        this.$result = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k37(this.this$0, this.$result, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        xte xte;
        xte f;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            u37 c0 = this.this$0.c0();
            Bitmap bitmap = this.$result;
            y27 y27 = this.this$0;
            List<Integer> list = y27.x.h;
            if (y27.F == EliminateType.PASSERBY && (f = y27.c0().f()) != null) {
                List<vkb> list2 = f.b;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (vkb vkb : list2) {
                    if (vkb.g || list.contains(Integer.valueOf(vkb.f11305a))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(vkb.a(vkb, z, 63));
                }
                xte = new xte(f.f12262a, arrayList, f.c);
            } else {
                xte = null;
            }
            c0.h(bitmap, null, xte);
            if (!this.this$0.d0().f() || this.this$0.F == EliminateType.PASSERBY) {
                y27 y272 = this.this$0;
                y272.h0(y272.c0().b(), this.$result);
            }
            this.this$0.X();
            this.this$0.k0(new v37(EliminateState.RESULT_SAVED, null, null, 510));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((k37) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
