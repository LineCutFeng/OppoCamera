package com.oplus.tbluniformeditor.plugins.airepair;

import android.graphics.Bitmap;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* compiled from: AIRepairAlgoImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl$execute$1", f = "AIRepairAlgoImpl.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIRepairAlgoImpl$execute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IPluginArgumentsAccessor $accessor;
    final /* synthetic */ String $command;
    final /* synthetic */ Bitmap $image;
    final /* synthetic */ Boolean[] $success;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AIRepairAlgoImpl this$0;

    /* compiled from: AIRepairAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl$execute$1$1", f = "AIRepairAlgoImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl$execute$1$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
            AnonymousClass1 r7 = new AnonymousClass1(boolArr, str, aIRepairAlgoImpl, bitmap, iPluginArgumentsAccessor, continuation);
            r7.L$0 = obj2;
            return r7;
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x0072  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                if (r0 != 0) goto L_0x007a
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
                java.lang.Boolean[] r0 = r7
                java.lang.String r1 = r8
                r2 = 0
                if (r1 == 0) goto L_0x0065
                int r3 = r1.hashCode()
                r4 = -1988995058(0xffffffff8972580e, float:-2.9171094E-33)
                if (r3 == r4) goto L_0x0051
                r4 = -1455013295(0xffffffffa9464251, float:-4.4022352E-14)
                if (r3 == r4) goto L_0x003d
                r4 = 2136054541(0x7f519b0d, float:2.7861372E38)
                if (r3 == r4) goto L_0x0029
                goto L_0x0065
            L_0x0029:
                java.lang.String r3 = "cmd_deblur"
                boolean r1 = r1.equals(r3)
                if (r1 != 0) goto L_0x0032
                goto L_0x0065
            L_0x0032:
                com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl r1 = r9
                android.graphics.Bitmap r3 = r10
                com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r4 = r11
                boolean r1 = com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl.access$executeDeblur(r1, r6, r3, r4)
                goto L_0x0066
            L_0x003d:
                java.lang.String r3 = "cmd_dereflection"
                boolean r1 = r1.equals(r3)
                if (r1 != 0) goto L_0x0046
                goto L_0x0065
            L_0x0046:
                com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl r1 = r9
                android.graphics.Bitmap r3 = r10
                com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r4 = r11
                boolean r1 = com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl.access$executeDeReflection(r1, r6, r3, r4)
                goto L_0x0066
            L_0x0051:
                java.lang.String r3 = "cmd_sharpen"
                boolean r1 = r1.equals(r3)
                if (r1 != 0) goto L_0x005a
                goto L_0x0065
            L_0x005a:
                com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl r1 = r9
                android.graphics.Bitmap r3 = r10
                com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r4 = r11
                boolean r1 = com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl.access$executeSharpen(r1, r6, r3, r4)
                goto L_0x0066
            L_0x0065:
                r1 = r2
            L_0x0066:
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
                r0[r2] = r1
                boolean r6 = kotlinx.coroutines.CoroutineScopeKt.isActive(r6)
                if (r6 == 0) goto L_0x0077
                com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl r5 = r9
                com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl.access$notifyEnd(r5)
            L_0x0077:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L_0x007a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl$execute$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIRepairAlgoImpl$execute$1(AIRepairAlgoImpl aIRepairAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, Boolean[] boolArr, String str, Bitmap bitmap, Continuation<? super AIRepairAlgoImpl$execute$1> continuation) {
        super(2, continuation);
        this.this$0 = aIRepairAlgoImpl;
        this.$accessor = iPluginArgumentsAccessor;
        this.$success = boolArr;
        this.$command = str;
        this.$image = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIRepairAlgoImpl$execute$1 aIRepairAlgoImpl$execute$1 = new AIRepairAlgoImpl$execute$1(this.this$0, this.$accessor, this.$success, this.$command, this.$image, continuation);
        aIRepairAlgoImpl$execute$1.L$0 = obj;
        return aIRepairAlgoImpl$execute$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ExecutorCoroutineDispatcher access$getAlgorithm = AIRepairAlgoImpl.access$getAlgorithm(this.this$0, Dispatchers.INSTANCE);
            final Boolean[] boolArr = this.$success;
            final String str = this.$command;
            final AIRepairAlgoImpl aIRepairAlgoImpl = this.this$0;
            final Bitmap bitmap = this.$image;
            final IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            Deferred unused = BuildersKt__Builders_commonKt.async$default(coroutineScope, access$getAlgorithm, null, new AnonymousClass1(null), 2, null);
            AIRepairAlgoImpl aIRepairAlgoImpl = this.this$0;
            IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
            this.label = 1;
            if (AIRepairAlgoImpl.access$waitForTimeout(aIRepairAlgoImpl, coroutineScope, iPluginArgumentsAccessor, this) == coroutine_suspended) {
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
        return ((AIRepairAlgoImpl$execute$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
