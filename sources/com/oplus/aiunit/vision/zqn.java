package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Size;
import com.oplus.aiunit.vision.cln;
import com.oplus.deepthinker.sdk.app.userprofile.labels.CommuteWayLabel;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkEffectConverter.kt */
@SourceDebugExtension({"SMAP\nWatermarkEffectConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkEffectConverter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/effectconvert/WatermarkEffectConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n1#2:157\n*E\n"})
/* loaded from: classes10.dex */
public final class zqn {

    /* renamed from: a  reason: collision with root package name */
    public final xpa f13106a;
    public final fca b;
    public final Size c;
    public final o6e d;

    /* compiled from: WatermarkEffectConverter.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.effectconvert.WatermarkEffectConverter", f = "WatermarkEffectConverter.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {107, 108}, m = "createAddEffect", n = {"this", "record", "lastRecordHashCode", "filePath", "withoutWatermarkVideoSize", "maxLen", "this", "record", "lastRecordHashCode", "filePath", "withoutWatermarkVideoSize", "coverFrame", "maxLen"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"})
    /* loaded from: classes10.dex */
    public static final class a extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ zqn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zqn zqn, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = zqn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.a(null, null, this);
        }
    }

    /* compiled from: WatermarkEffectConverter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<dln, Unit> {
        final /* synthetic */ Continuation<cln> $continuation;
        final /* synthetic */ int $maxLen;
        final /* synthetic */ Size $withoutWatermarkVideoSize;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.cln> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation<? super cln> continuation, int i, Size size) {
            super(1);
            this.$continuation = continuation;
            this.$maxLen = i;
            this.$withoutWatermarkVideoSize = size;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(dln dln) {
            invoke(dln);
            return Unit.INSTANCE;
        }

        public final void invoke(dln dln) {
            cln.a aVar = null;
            Size size = null;
            if (dln != null) {
                int i = this.$maxLen;
                Size size2 = this.$withoutWatermarkVideoSize;
                boolean z = false;
                if (size2 != null && i == xsk.c(size2)) {
                    z = true;
                }
                if (!z) {
                    size = size2;
                }
                aVar = new cln.a(dln.f3325a, dln.b, dln.c, size);
            }
            this.$continuation.resumeWith(Result.m99constructorimpl(aVar));
        }
    }

    /* compiled from: WatermarkEffectConverter.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.effectconvert.WatermarkEffectConverter", f = "WatermarkEffectConverter.kt", i = {}, l = {137}, m = "getCoverFrame", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ zqn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(zqn zqn, Continuation<? super c> continuation) {
            super(continuation);
            this.this$0 = zqn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.b(0, this);
        }
    }

    public zqn(Context context, xpa xpa, fca fca) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xpa, CommuteWayLabel.BUS_TAG);
        Intrinsics.checkNotNullParameter(fca, "info");
        this.f13106a = xpa;
        this.b = fca;
        this.c = fca.H2();
        this.d = new o6e(context);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, com.oplus.gallery.framework.abilities.editing.sink.a] */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x0189: INVOKE  (r9v1 int A[REMOVE]) = (r0v4 android.graphics.Bitmap) type: VIRTUAL call: android.graphics.Bitmap.getWidth():int), (wrap: char : ?: SGET   kotlin.text.Typography.dollar char), (wrap: int : 0x0195: INVOKE  (r9v3 int A[REMOVE]) = (r0v4 android.graphics.Bitmap) type: VIRTUAL call: android.graphics.Bitmap.getHeight():int)] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x03bd  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x03c2 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x03c3 A[PHI: r1 
      PHI: (r1v2 java.lang.Object) = (r1v5 java.lang.Object), (r1v1 java.lang.Object) binds: [B:143:0x03c0, B:12:0x002e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0169  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.oplus.aiunit.vision.syn r29, android.util.Size r30, kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.cln> r31) {
        /*
        // Method dump skipped, instructions count: 964
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zqn.a(com.oplus.aiunit.vision.syn, android.util.Size, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006c, code lost:
        if (r14 != null) goto L_0x0087;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(int r13, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Long, android.graphics.Bitmap>> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.oplus.aiunit.vision.zqn.c
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.oplus.aiunit.vision.zqn$c r0 = (com.oplus.aiunit.vision.zqn.c) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.zqn$c r0 = new com.oplus.aiunit.vision.zqn$c
            r0.<init>(r12, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            java.lang.Object r12 = r0.L$0
            java.lang.Long r12 = (java.lang.Long) r12
            kotlin.ResultKt.throwOnFailure(r14)
            goto L_0x00bb
        L_0x002e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0036:
            kotlin.ResultKt.throwOnFailure(r14)
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$a0 r14 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.a0.f14093a
            r14.getClass()
            java.lang.String r14 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.a0.b
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            java.lang.String r2 = "OperatingVM/FindRecordUntilNonParametric"
            com.oplus.aiunit.vision.xpa r4 = r12.f13106a
            java.lang.Object r14 = com.oplus.aiunit.vision.han.d(r4, r2, r14)
            com.oplus.aiunit.vision.t6e r14 = (com.oplus.aiunit.vision.t6e) r14
            r5 = 0
            r2 = 0
            if (r14 == 0) goto L_0x006f
            r7 = 1000(0x3e8, float:1.401E-42)
            long r7 = (long) r7
            long r9 = r14.j
            long r9 = r9 * r7
            java.lang.Long r14 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r9)
            long r7 = r14.longValue()
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 >= 0) goto L_0x0067
            r7 = r3
            goto L_0x0068
        L_0x0067:
            r7 = 0
        L_0x0068:
            if (r7 != 0) goto L_0x006b
            goto L_0x006c
        L_0x006b:
            r14 = r2
        L_0x006c:
            if (r14 == 0) goto L_0x006f
            goto L_0x0087
        L_0x006f:
            java.lang.String r14 = "InputArgumentsVM/OLivePhotoDataSource"
            java.lang.Object r14 = com.oplus.aiunit.vision.han.b(r4, r14)
            com.oplus.aiunit.vision.opd r14 = (com.oplus.aiunit.vision.opd) r14
            if (r14 == 0) goto L_0x0084
            com.oplus.aiunit.vision.npd r14 = r14.f
            if (r14 == 0) goto L_0x0084
            long r7 = r14.i
            java.lang.Long r14 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r7)
            goto L_0x0085
        L_0x0084:
            r14 = r2
        L_0x0085:
            if (r14 == 0) goto L_0x00c0
        L_0x0087:
            long r4 = r14.longValue()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r2 = "[getCoverFrame] timeInUs: "
            r14.<init>(r2)
            r14.append(r4)
            java.lang.String r2 = ", maxLen: "
            r14.append(r2)
            r14.append(r13)
            java.lang.String r14 = r14.toString()
            java.lang.String r2 = "WatermarkEffectConvertHelper"
            r6 = 3
            com.oplus.aiunit.vision.kg8.b(r2, r6, r14)
            java.lang.Long r14 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r4)
            r0.L$0 = r14
            r0.label = r3
            com.oplus.aiunit.vision.fca r12 = r12.b
            java.lang.Object r12 = com.oplus.aiunit.vision.fca.a.a(r12, r4, r13, r0)
            if (r12 != r1) goto L_0x00b8
            return r1
        L_0x00b8:
            r11 = r14
            r14 = r12
            r12 = r11
        L_0x00bb:
            kotlin.Pair r12 = kotlin.TuplesKt.to(r12, r14)
            return r12
        L_0x00c0:
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.Long r13 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
            r12.<init>(r13, r2)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zqn.b(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
