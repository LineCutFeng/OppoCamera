package com.oplus.gallery.photoeditor.editingvvm.operating;

import androidx.core.os.BundleKt;
import com.oplus.aiunit.vision.aii;
import com.oplus.aiunit.vision.bii;
import com.oplus.aiunit.vision.cii;
import com.oplus.aiunit.vision.dii;
import com.oplus.aiunit.vision.eii;
import com.oplus.aiunit.vision.fii;
import com.oplus.aiunit.vision.gii;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.zfi;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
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
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: RecoverPreviewManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$2", f = "RecoverPreviewManager.kt", i = {}, l = {EventType.SCENE_MODE_VIDEO}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class r extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RecoverPreviewManager this$0;

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ RecoverPreviewManager f14964a;

        public a(RecoverPreviewManager recoverPreviewManager) {
            this.f14964a = recoverPreviewManager;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            int intValue = ((Number) obj).intValue();
            RecoverPreviewManager recoverPreviewManager = this.f14964a;
            if (recoverPreviewManager.r == 0) {
                recoverPreviewManager.r = System.currentTimeMillis();
            }
            int i = recoverPreviewManager.g;
            int i2 = intValue ^ i;
            if ((i2 & 1) == 1) {
                kg8.c("RecoverPreviewManager", 3, aii.INSTANCE);
            } else if ((i2 & 2) == 2) {
                kg8.c("RecoverPreviewManager", 3, bii.INSTANCE);
            } else if ((i2 & 4) == 4) {
                kg8.c("RecoverPreviewManager", 3, cii.INSTANCE);
            } else if ((i2 & 8) == 8) {
                kg8.c("RecoverPreviewManager", 3, dii.INSTANCE);
            } else if ((i2 & 16) == 16) {
                kg8.c("RecoverPreviewManager", 3, eii.INSTANCE);
            } else if ((i2 & 32) == 32) {
                kg8.c("RecoverPreviewManager", 3, fii.INSTANCE);
            } else {
                kg8.c("RecoverPreviewManager", 3, new gii(intValue, i));
            }
            recoverPreviewManager.g = intValue;
            ((zfi) recoverPreviewManager.t.b).e(BundleKt.bundleOf(new Pair("process data", Integer.valueOf(intValue))));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r(RecoverPreviewManager recoverPreviewManager, Continuation<? super r> continuation) {
        super(2, continuation);
        this.this$0 = recoverPreviewManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RecoverPreviewManager recoverPreviewManager = this.this$0;
            MutableSharedFlow<Integer> mutableSharedFlow = recoverPreviewManager.q;
            a aVar = new a(recoverPreviewManager);
            this.label = 1;
            if (mutableSharedFlow.collect(aVar, this) == coroutine_suspended) {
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
        return ((r) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
