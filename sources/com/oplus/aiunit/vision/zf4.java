package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollagePreviewAreaViewModel.kt */
/* loaded from: classes8.dex */
public final class zf4 {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f12969a;
    public final tii b = new tii();
    public final tii c = new tii();

    /* compiled from: CollagePreviewAreaViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.previewarea.CollagePreviewAreaViewModel$1", f = "CollagePreviewAreaViewModel.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ zf4 this$0;

        /* compiled from: CollagePreviewAreaViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.zf4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0607a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ zf4 f12970a;

            public C0607a(zf4 zf4) {
                this.f12970a = zf4;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                CollageViewModel.FragmentState fragmentState = (CollageViewModel.FragmentState) obj;
                Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new yf4(this.f12970a, null), continuation);
                if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return withContext;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zf4 zf4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = zf4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zf4 zf4 = this.this$0;
                MutableStateFlow<CollageViewModel.FragmentState> mutableStateFlow = zf4.f12969a.v;
                C0607a aVar = new C0607a(zf4);
                this.label = 1;
                if (mutableStateFlow.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public zf4(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        this.f12969a = collageViewModel;
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(collageViewModel), null, null, new a(this, null), 3, null);
    }

    public final void a() {
        tii tii;
        CollageViewModel collageViewModel = this.f12969a;
        if (collageViewModel.v.getValue() == CollageViewModel.FragmentState.DETAILS_MENU) {
            tii = this.b;
        } else {
            tii = this.c;
        }
        if (!tii.u2()) {
            collageViewModel.getClass();
            Intrinsics.checkNotNullParameter(tii, "previewArea");
            cx3 cx3 = collageViewModel.D;
            if (!Intrinsics.areEqual(cx3.c.h.c(), tii)) {
                kg8.c("CollageViewModel", 3, new fi4(tii));
                cx3.d(new gi4(tii));
                collageViewModel.U();
                qc4 J = collageViewModel.J();
                float[] fArr = tii.f8797a;
                float f = fArr[0];
                float f2 = fArr[1];
                float f3 = fArr[2];
                float f4 = fArr[3];
                J.getClass();
                J.c.setValue(new RectF(f, f2, f3, f4));
            }
        }
    }
}
