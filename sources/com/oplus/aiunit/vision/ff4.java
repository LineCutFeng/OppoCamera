package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.ae4;
import com.oplus.aiunit.vision.nd4;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollagePopoutViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.popout.CollagePopoutViewModel$notifyPopoutInternal$3$3", f = "CollagePopoutViewModel.kt", i = {}, l = {531, 536}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ff4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $assetSlot;
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ ae4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ff4(ae4 ae4, int i, int i2, Uri uri, Continuation<? super ff4> continuation) {
        super(2, continuation);
        this.this$0 = ae4;
        this.$assetSlot = i;
        this.$layoutSlot = i2;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ff4(this.this$0, this.$assetSlot, this.$layoutSlot, this.$uri, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object obj2;
        Object obj3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ae4 ae4 = this.this$0;
            eih eih = null;
            gih gih = null;
            if (ae4.f1884a.A) {
                if (ae4.j.invoke(Boxing.boxInt(this.$assetSlot)).booleanValue()) {
                    this.this$0.f1884a.F().b(new nd4.a.h(1));
                    ae4 ae42 = this.this$0;
                    int i3 = this.$layoutSlot;
                    int i4 = this.$assetSlot;
                    Uri uri = this.$uri;
                    this.label = 1;
                    ae42.getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    kg8.c("CollagePopoutViewModel", 3, new jf4(i3, i4));
                    vhh g = ae42.g(i4, uri);
                    if (g instanceof gih) {
                        gih = (gih) g;
                    }
                    MutableStateFlow<ae4.a> mutableStateFlow = ae42.u;
                    if (gih != null) {
                        mutableStateFlow.setValue(new ae4.a.b(i3));
                        MutableStateFlow<Set<vhh>> mutableStateFlow2 = ae42.q;
                        Set<vhh> mutableSet = CollectionsKt.toMutableSet(mutableStateFlow2.getValue());
                        mutableSet.removeIf(new yd4(new kf4(uri, i4), 0));
                        mutableSet.add(gih.f(gih, true, i4, false, 506));
                        mutableStateFlow2.setValue(mutableSet);
                        ae42.f1884a.F().b(nd4.a.f.f7555a);
                        obj3 = Unit.INSTANCE;
                    } else {
                        mutableStateFlow.setValue(new ae4.a.c(i3, 0.0f));
                        obj3 = TimeoutKt.withTimeoutOrNull(60000, new lf4(ae42, i3, uri, i4, currentTimeMillis, null), this);
                    }
                    if (obj3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            this.this$0.f1884a.F().b(new nd4.a.h(0));
            ae4 ae43 = this.this$0;
            int i5 = this.$layoutSlot;
            Uri uri2 = this.$uri;
            this.label = 2;
            ae43.getClass();
            long currentTimeMillis2 = System.currentTimeMillis();
            u74 invoke = ae43.f.invoke(Boxing.boxInt(i5));
            if (invoke != null) {
                i = invoke.b;
            } else {
                i = i5;
            }
            vhh g2 = ae43.g(i, uri2);
            if (g2 instanceof eih) {
                eih = (eih) g2;
            }
            MutableStateFlow<ae4.a> mutableStateFlow3 = ae43.u;
            if (eih != null) {
                mutableStateFlow3.setValue(new ae4.a.b(i5));
                MutableStateFlow<Set<vhh>> mutableStateFlow4 = ae43.q;
                Set<vhh> mutableSet2 = CollectionsKt.toMutableSet(mutableStateFlow4.getValue());
                mutableSet2.removeIf(new Predicate(new hf4(uri2, i)) { // from class: com.oplus.aiunit.vision.xd4

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Function1 f12061a;

                    {
                        this.f12061a = r1;
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj4) {
                        Function1 function1 = this.f12061a;
                        Intrinsics.checkNotNullParameter(function1, "$tmp0");
                        return ((Boolean) function1.invoke(obj4)).booleanValue();
                    }
                });
                mutableSet2.add(eih.f(eih, true, i, false, 58));
                mutableStateFlow4.setValue(mutableSet2);
                ae43.f1884a.F().b(nd4.a.f.f7555a);
                obj2 = Unit.INSTANCE;
            } else {
                mutableStateFlow3.setValue(new ae4.a.c(i5, 0.0f));
                obj2 = TimeoutKt.withTimeoutOrNull(60000, new if4(ae43, i5, uri2, i, currentTimeMillis2, null), this);
            }
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 == 1 || i2 == 2) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ff4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
