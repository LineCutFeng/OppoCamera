package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vtk;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: SlidingShowPagingManager.kt */
@DebugMetadata(c = "com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowPagingManager$createReloadTask$1", f = "SlidingShowPagingManager.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class wtk extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ vtk this$0;

    /* compiled from: SlidingShowPagingManager.kt */
    /* loaded from: classes10.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vtk f11855a;

        public a(vtk vtk) {
            this.f11855a = vtk;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Unit unit;
            vei vei;
            vtk.b bVar = (vtk.b) obj;
            vtk.a aVar = bVar.c;
            vtk vtk = this.f11855a;
            if (aVar != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(aVar.c);
                List<qlc> list = vtk.h;
                vei vei2 = aVar.g;
                if (vei2 != null) {
                    vei = vei2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("validRange");
                    vei = null;
                }
                boolean z = false;
                int coerceAtLeast = RangesKt.coerceAtLeast(vei.f11210a, 0);
                if (vei2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("validRange");
                    vei2 = null;
                }
                arrayList.addAll(list.subList(coerceAtLeast, RangesKt.coerceAtLeast(vei2.b + 1, 0)));
                arrayList.addAll(aVar.d);
                vtk.h = arrayList;
                vei vei3 = vtk.f;
                int i = vei3.f11210a;
                vei vei4 = aVar.b;
                if (i == vei4.f11210a && vei3.b == vei4.b) {
                    z = true;
                }
                if (!z) {
                    vtk.f = vei4;
                    vtk.k.invoke(vei4);
                    kg8.e("PagingManager", "contentRange: " + vei4, null);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                int i2 = vtk.i;
                int i3 = bVar.b;
                if (i2 == -1) {
                    vtk.j.invoke(Boxing.boxInt(i3));
                }
                vtk.i = i3;
                vtk.n.invoke(new ytk(vtk, vtk.a(vtk.c, 256), null));
                d3c.a(new StringBuilder("totalCount: "), i3, "PagingManager", null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wtk(vtk vtk, Continuation<? super wtk> continuation) {
        super(1, continuation);
        this.this$0 = vtk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new wtk(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            vtk vtk = this.this$0;
            Flow<vtk.b> flow = vtk.r;
            a aVar = new a(vtk);
            this.label = 1;
            if (flow.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((wtk) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
