package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoContainerSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$subscribeLiveDataFromViewModel$16", f = "PhotoContainerSection.kt", i = {}, l = {1020}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class lif extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoContainerSection this$0;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoContainerSection f6785a;

        public a(PhotoContainerSection photoContainerSection) {
            this.f6785a = photoContainerSection;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Pair pair = (Pair) obj;
            qi8.b("PhotoContainerSection-menuTheme.updateImmersiveBgVisibility", new kif(this.f6785a));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lif(PhotoContainerSection photoContainerSection, Continuation<? super lif> continuation) {
        super(2, continuation);
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lif(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<Pair<twc, twc>> q = PhotoContainerSection.c0(this.this$0).L().q();
            a aVar = new a(this.this$0);
            this.label = 1;
            if (q.collect(aVar, this) == coroutine_suspended) {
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
        return ((lif) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
