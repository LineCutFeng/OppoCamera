package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ResolveInfo;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.pi;
import com.oplus.channel.client.utils.Constants;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ResolveInfoViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ResolveInfoViewModel$initAIResolveInfo$1", f = "ResolveInfoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class twi extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ swi this$0;

    /* compiled from: ResolveInfoViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a implements pi.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ swi f10560a;

        public a(swi swi) {
            this.f10560a = swi;
        }

        @Override // com.oplus.aiunit.vision.pi.a
        public final void a() {
            List list;
            List list2;
            List<ResolveInfo> list3;
            swi swi = this.f10560a;
            kwi value = swi.b.getValue();
            if (value == null || (list3 = value.b) == null) {
                list = null;
            } else {
                list = CollectionsKt.toList(list3);
            }
            if (list != null) {
                swi.c.getClass();
                if (pi.b()) {
                    List<? extends ResolveInfo> list4 = pi.d;
                    if (list4 == null) {
                        list4 = CollectionsKt.emptyList();
                    }
                    list2 = CollectionsKt.toList(list4);
                } else {
                    list2 = CollectionsKt.emptyList();
                }
                MutableLiveData<kwi> mutableLiveData = swi.b;
                kwi value2 = mutableLiveData.getValue();
                if (value2 != null) {
                    Intrinsics.checkNotNull(value2);
                    mutableLiveData.postValue(kwi.a(value2, null, list2, null, 27));
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public twi(swi swi, Continuation<? super twi> continuation) {
        super(2, continuation);
        this.this$0 = swi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new twi(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            lsj<fue> value = this.this$0.f10119a.C.getValue();
            if (value != null) {
                swi swi = this.this$0;
                nwi nwi = swi.c;
                a aVar = new a(swi);
                nwi.getClass();
                Context context = swi.e;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(value, "selectionData");
                Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
                if (pi.b()) {
                    pi.c(context, value, aVar);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((twi) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
