package com.oplus.aiunit.vision;

import android.graphics.drawable.BitmapDrawable;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SlidingShowSegmentViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowSegmentViewModel$createLoaderJob$1", f = "SlidingShowSegmentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class quk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $position;
    final /* synthetic */ Object $viewData;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ruk<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public quk(ruk<Object> ruk, Object obj, int i, Continuation<? super quk> continuation) {
        super(2, continuation);
        this.this$0 = ruk;
        this.$viewData = obj;
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        quk quk = new quk(this.this$0, this.$viewData, this.$position, continuation);
        quk.L$0 = obj;
        return quk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            BitmapDrawable g = this.this$0.g(this.$viewData);
            if (g != null) {
                ruk<Object> ruk = this.this$0;
                Object obj2 = this.$viewData;
                int i = this.$position;
                ruk.f.remove(obj2);
                LinkedHashMap linkedHashMap = ruk.e;
                if (((BitmapDrawable) linkedHashMap.get(obj2)) == null) {
                    linkedHashMap.put(obj2, g);
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ruk.f9640a, Dispatchers.getMain(), null, new suk(ruk, i, null), 2, null);
                    sum.a("[notifyImageLoadFinish] position: ", i, ruk.d(), null);
                    Unit unit2 = Unit.INSTANCE;
                }
                kg8.e(ruk.d(), "[createLoaderJob] position: " + i + " requestImage success", null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                ruk<Object> ruk2 = this.this$0;
                Object obj3 = this.$viewData;
                int i2 = this.$position;
                ruk2.f.remove(obj3);
                kg8.e(ruk2.d(), "[createLoaderJob] position: " + i2 + " requestImage fail", null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((quk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
