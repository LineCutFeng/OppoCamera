package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ComplexSetModel.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.data.model.ComplexSetModel$asynchronousReload$2$1", f = "ComplexSetModel.kt", i = {0, 0}, l = {CloudHttpStatusCode.HTTP_DATA_ERROR}, m = "invokeSuspend", n = {"$this$forEachIndexed$iv", "index$iv"}, s = {"L$0", "I$0"})
@SourceDebugExtension({"SMAP\nComplexSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComplexSetModel.kt\ncom/oplus/gallery/framework/abilities/data/model/ComplexSetModel$asynchronousReload$2$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,280:1\n13374#2,3:281\n*S KotlinDebug\n*F\n+ 1 ComplexSetModel.kt\ncom/oplus/gallery/framework/abilities/data/model/ComplexSetModel$asynchronousReload$2$1\n*L\n227#1:281,3\n*E\n"})
/* loaded from: classes9.dex */
public final class ln4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ mn4 this$0;

    /* compiled from: ComplexSetModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.data.model.ComplexSetModel$asynchronousReload$2$1$1$1$1", f = "ComplexSetModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ mn4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mn4 mn4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = mn4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                com.oplus.gallery.framework.abilities.data.model.a.notifyContentChanged$default(this.this$0, null, 1, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ln4(mn4 mn4, Continuation<? super ln4> continuation) {
        super(2, continuation);
        this.this$0 = mn4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ln4(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x007d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 1
            if (r1 == 0) goto L_0x0025
            if (r1 != r2) goto L_0x001d
            int r1 = r13.I$2
            int r3 = r13.I$1
            int r4 = r13.I$0
            java.lang.Object r5 = r13.L$1
            com.oplus.aiunit.vision.mn4 r5 = (com.oplus.aiunit.vision.mn4) r5
            java.lang.Object r6 = r13.L$0
            com.oplus.aiunit.vision.vi0[] r6 = (com.oplus.aiunit.vision.vi0[]) r6
            kotlin.ResultKt.throwOnFailure(r14)
            goto L_0x0078
        L_0x001d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0025:
            kotlin.ResultKt.throwOnFailure(r14)
            com.oplus.aiunit.vision.mn4 r14 = r13.this$0
            r1 = 0
            r14.g = r1
            com.oplus.aiunit.vision.vi0[] r3 = r14.d
            int r4 = r3.length
            r5 = r14
            r14 = r1
            r6 = r3
            r3 = r14
            r1 = r4
        L_0x0035:
            if (r3 >= r1) goto L_0x007d
            r4 = r6[r3]
            int r7 = r14 + 1
            long r8 = r4.reload()
            long[] r10 = r5.e
            r11 = r10[r14]
            int r11 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r11 == 0) goto L_0x007a
            r10[r14] = r8
            long r8 = com.oplus.gallery.business_lib.model.data.base.MediaObject.k()
            r5.h = r8
            int r14 = r5.g
            int r4 = r4.getCount()
            int r4 = r4 + r14
            r5.g = r4
            kotlinx.coroutines.Dispatchers r14 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r14 = com.oplus.aiunit.vision.tfj.i(r14)
            com.oplus.aiunit.vision.ln4$a r4 = new com.oplus.aiunit.vision.ln4$a
            r8 = 0
            r4.<init>(r5, r8)
            r13.L$0 = r6
            r13.L$1 = r5
            r13.I$0 = r7
            r13.I$1 = r3
            r13.I$2 = r1
            r13.label = r2
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r4, r13)
            if (r14 != r0) goto L_0x0077
            return r0
        L_0x0077:
            r4 = r7
        L_0x0078:
            r14 = r4
            goto L_0x007b
        L_0x007a:
            r14 = r7
        L_0x007b:
            int r3 = r3 + r2
            goto L_0x0035
        L_0x007d:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ln4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ln4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
