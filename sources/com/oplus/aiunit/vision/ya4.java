package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollageInputArgumentViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel$notifyReplaceAssets$2", f = "CollageInputArgumentViewModel.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ya4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ fue $path;
    final /* synthetic */ int $slot;
    int label;
    final /* synthetic */ CollageInputArgumentViewModel this$0;

    /* compiled from: CollageInputArgumentViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel$notifyReplaceAssets$2$1", f = "CollageInputArgumentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCollageInputArgumentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageInputArgumentViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/input/CollageInputArgumentViewModel$notifyReplaceAssets$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $assetDuration;
        final /* synthetic */ fue $path;
        final /* synthetic */ int $slot;
        int label;
        final /* synthetic */ CollageInputArgumentViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageInputArgumentViewModel collageInputArgumentViewModel, int i, fue fue, long j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = collageInputArgumentViewModel;
            this.$slot = i;
            this.$path = fue;
            this.$assetDuration = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$slot, this.$path, this.$assetDuration, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CollageInputArgumentViewModel collageInputArgumentViewModel = this.this$0;
                int i = this.$slot;
                collageInputArgumentViewModel.h = i;
                collageInputArgumentViewModel.f = collageInputArgumentViewModel.c.getValue().get(i);
                collageInputArgumentViewModel.g = collageInputArgumentViewModel.d.getValue().get(i).longValue();
                MutableStateFlow<List<fue>> mutableStateFlow = this.this$0.c;
                List<fue> mutableList = CollectionsKt.toMutableList((Collection) mutableStateFlow.getValue());
                mutableList.set(this.$slot, this.$path);
                mutableStateFlow.setValue(mutableList);
                MutableStateFlow<List<Long>> mutableStateFlow2 = this.this$0.d;
                List<Long> mutableList2 = CollectionsKt.toMutableList((Collection) mutableStateFlow2.getValue());
                mutableList2.set(this.$slot, Boxing.boxLong(this.$assetDuration));
                mutableStateFlow2.setValue(mutableList2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ya4(fue fue, CollageInputArgumentViewModel collageInputArgumentViewModel, int i, Continuation<? super ya4> continuation) {
        super(2, continuation);
        this.$path = fue;
        this.this$0 = collageInputArgumentViewModel;
        this.$slot = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ya4(this.$path, this.this$0, this.$slot, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            qlc h = fwb.h(this.$path);
            if (!(h instanceof qlc)) {
                h = null;
            }
            if (h != null) {
                j = (long) h.s();
            } else {
                j = 0;
            }
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, this.$slot, this.$path, j, null);
            this.label = 1;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ya4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
