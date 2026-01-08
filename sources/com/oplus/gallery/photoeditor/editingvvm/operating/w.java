package com.oplus.gallery.photoeditor.editingvvm.operating;

import com.oplus.aiunit.vision.mse;
import com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: RecoverPreviewManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$prepareSrcFileBitmapInfo$2", f = "RecoverPreviewManager.kt", i = {}, l = {Const.CODE_INVALID_INPUT_MAP_FORMAT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class w extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ mse $parametricDataSource;
    int label;
    final /* synthetic */ RecoverPreviewManager this$0;

    /* compiled from: RecoverPreviewManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$prepareSrcFileBitmapInfo$2$1", f = "RecoverPreviewManager.kt", i = {0, 1}, l = {706, 706, Const.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
        final /* synthetic */ mse $parametricDataSource;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ RecoverPreviewManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mse mse, RecoverPreviewManager recoverPreviewManager, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$parametricDataSource = mse;
            this.this$0 = recoverPreviewManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$parametricDataSource, this.this$0, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x009c A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x009d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L_0x0040
                if (r1 == r4) goto L_0x0030
                if (r1 == r3) goto L_0x001f
                if (r1 != r2) goto L_0x0017
                kotlin.ResultKt.throwOnFailure(r10)
                goto L_0x00bc
            L_0x0017:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L_0x001f:
                java.lang.Object r1 = r9.L$2
                com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager r1 = (com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager) r1
                java.lang.Object r3 = r9.L$1
                com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager r3 = (com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager) r3
                java.lang.Object r4 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                kotlin.ResultKt.throwOnFailure(r10)
                goto L_0x009f
            L_0x0030:
                java.lang.Object r1 = r9.L$2
                com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager r1 = (com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager) r1
                java.lang.Object r4 = r9.L$1
                com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager r4 = (com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager) r4
                java.lang.Object r6 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                kotlin.ResultKt.throwOnFailure(r10)
                goto L_0x008c
            L_0x0040:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                com.oplus.aiunit.vision.mse r1 = r9.$parametricDataSource
                com.oplus.aiunit.vision.pse r1 = r1.c
                if (r1 == 0) goto L_0x00bc
                java.lang.String r1 = r1.a()
                if (r1 == 0) goto L_0x00bc
                com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager r6 = r9.this$0
                com.oplus.gallery.foundation.fileaccess.GalleryFileProvider$a r7 = com.oplus.gallery.foundation.fileaccess.GalleryFileProvider.Companion
                com.oplus.gallery.photoeditor.editingvvm.EditingVM r6 = r6.b
                android.app.Application r6 = r6.getApplication()
                android.content.Context r6 = r6.getApplicationContext()
                java.lang.String r8 = "getApplicationContext(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r8)
                r7.getClass()
                android.net.Uri r1 = com.oplus.gallery.foundation.fileaccess.GalleryFileProvider.a.f(r6, r1)
                if (r1 == 0) goto L_0x00bc
                com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager r6 = r9.this$0
                r9.L$0 = r10
                r9.L$1 = r6
                r9.L$2 = r6
                r9.label = r4
                r6.getClass()
                com.oplus.gallery.photoeditor.editingvvm.operating.u r4 = new com.oplus.gallery.photoeditor.editingvvm.operating.u
                r4.<init>(r6, r1, r5)
                kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.callbackFlow(r4)
                if (r1 != r0) goto L_0x0088
                return r0
            L_0x0088:
                r4 = r6
                r6 = r10
                r10 = r1
                r1 = r4
            L_0x008c:
                kotlinx.coroutines.flow.Flow r10 = (kotlinx.coroutines.flow.Flow) r10
                r9.L$0 = r6
                r9.L$1 = r4
                r9.L$2 = r1
                r9.label = r3
                java.lang.Object r10 = kotlinx.coroutines.flow.FlowKt.single(r10, r9)
                if (r10 != r0) goto L_0x009d
                return r0
            L_0x009d:
                r3 = r4
                r4 = r6
            L_0x009f:
                com.oplus.gallery.photoeditor.editingvvm.operating.f$b r10 = (com.oplus.gallery.photoeditor.editingvvm.operating.f.b) r10
                r1.i = r10
                int r10 = r3.f
                r10 = r10 | 16
                r3.f = r10
                java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)
                r9.L$0 = r5
                r9.L$1 = r5
                r9.L$2 = r5
                r9.label = r2
                java.lang.Object r9 = r4.emit(r10, r9)
                if (r9 != r0) goto L_0x00bc
                return r0
            L_0x00bc:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.w.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
            return ((a) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class b<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ RecoverPreviewManager f14966a;

        public b(RecoverPreviewManager recoverPreviewManager) {
            this.f14966a = recoverPreviewManager;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Object emit = this.f14966a.q.emit(Boxing.boxInt(((Number) obj).intValue()), continuation);
            if (emit == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return emit;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w(mse mse, RecoverPreviewManager recoverPreviewManager, Continuation<? super w> continuation) {
        super(2, continuation);
        this.$parametricDataSource = mse;
        this.this$0 = recoverPreviewManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w(this.$parametricDataSource, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowOn = FlowKt.flowOn(FlowKt.flow(new a(this.$parametricDataSource, this.this$0, null)), Dispatchers.getIO());
            b bVar = new b(this.this$0);
            this.label = 1;
            if (flowOn.collect(bVar, this) == coroutine_suspended) {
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
        return ((w) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
