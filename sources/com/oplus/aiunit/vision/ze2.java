package com.oplus.aiunit.vision;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: IndexFactory.kt */
/* loaded from: classes9.dex */
public final class ze2 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f12963a = LazyKt.lazy(new c(this));
    public final ConcurrentHashMap<Integer, Channel<Integer>> b = new ConcurrentHashMap<>();

    /* compiled from: IndexFactory.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.BrightenSessionIndexFactory", f = "IndexFactory.kt", i = {0, 0}, l = {VibrateUtils.TYPE_STEPABLE_REGULATE}, m = "createNewIndexChannel", n = {"$this$createNewIndexChannel_u24lambda_u2410", "i"}, s = {"L$1", "I$0"})
    /* loaded from: classes9.dex */
    public static final class a extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ ze2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ze2 ze2, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = ze2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.b(this);
        }
    }

    /* compiled from: IndexFactory.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.BrightenSessionIndexFactory", f = "IndexFactory.kt", i = {0, 0, 1}, l = {111, 122}, m = "getIndex", n = {"this", "key", "key"}, s = {"L$0", "I$0", "I$0"})
    /* loaded from: classes9.dex */
    public static final class b extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ ze2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ze2 ze2, Continuation<? super b> continuation) {
            super(continuation);
            this.this$0 = ze2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.c(0, false, this);
        }
    }

    /* compiled from: IndexFactory.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ ze2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ze2 ze2) {
            super(0);
            this.this$0 = ze2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            this.this$0.getClass();
            int d = vx6.d();
            if (d <= 0) {
                kg8.o("BrightenSessionIndexFactory", "Current version is " + d + ", local hdr do not support.", null);
            }
            return 3;
        }
    }

    /* compiled from: IndexFactory.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.BrightenSessionIndexFactory", f = "IndexFactory.kt", i = {0, 0}, l = {93}, m = "recycleIndex", n = {"key", "index"}, s = {"I$0", "I$1"})
    /* loaded from: classes9.dex */
    public static final class d extends ContinuationImpl {
        int I$0;
        int I$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ ze2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ze2 ze2, Continuation<? super d> continuation) {
            super(continuation);
            this.this$0 = ze2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.d(0, 0, this);
        }
    }

    public final void a(int i) {
        kg8.A("BrightenSessionIndexFactory", "ClearIndex with the channel for " + i);
        Channel<Integer> remove = this.b.remove(Integer.valueOf(i));
        if (remove != null) {
            SendChannel.DefaultImpls.close$default(remove, null, 1, null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0078 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(kotlin.coroutines.Continuation<? super kotlinx.coroutines.channels.Channel<java.lang.Integer>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.oplus.aiunit.vision.ze2.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.oplus.aiunit.vision.ze2$a r0 = (com.oplus.aiunit.vision.ze2.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.ze2$a r0 = new com.oplus.aiunit.vision.ze2$a
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            int r6 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$1
            kotlinx.coroutines.channels.Channel r4 = (kotlinx.coroutines.channels.Channel) r4
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.channels.Channel r5 = (kotlinx.coroutines.channels.Channel) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L_0x0076
        L_0x0035:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003d:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.Lazy r6 = r6.f12963a
            java.lang.Object r7 = r6.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r2 = 6
            r4 = 0
            kotlinx.coroutines.channels.Channel r7 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r7, r4, r4, r2, r4)
            java.lang.Object r6 = r6.getValue()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r2 = 0
            r4 = r7
            r5 = r4
        L_0x005f:
            if (r2 >= r6) goto L_0x0078
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            r0.L$0 = r5
            r0.L$1 = r4
            r0.I$0 = r2
            r0.I$1 = r6
            r0.label = r3
            java.lang.Object r7 = r4.send(r7, r0)
            if (r7 != r1) goto L_0x0076
            return r1
        L_0x0076:
            int r2 = r2 + r3
            goto L_0x005f
        L_0x0078:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ze2.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x009c A[Catch: all -> 0x00d3, TRY_LEAVE, TryCatch #0 {all -> 0x00d3, blocks: (B:26:0x0098, B:28:0x009c), top: B:43:0x0098 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00df  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(int r11, boolean r12, kotlin.coroutines.Continuation<? super java.lang.Integer> r13) {
        /*
        // Method dump skipped, instructions count: 239
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ze2.c(int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(12:2|(2:4|(10:6|8|34|(1:(2:11|12)(2:13|14))(2:15|(2:17|18)(2:19|(2:21|(1:23))(3:31|32|33)))|24|27|(1:29)|30|32|33))|7|8|34|(0)(0)|24|27|(0)|30|32|33) */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x009f, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00a0, code lost:
        r10 = kotlin.Result.Companion;
        r8 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r8));
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(int r9, int r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.oplus.aiunit.vision.ze2.d
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.oplus.aiunit.vision.ze2$d r0 = (com.oplus.aiunit.vision.ze2.d) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.ze2$d r0 = new com.oplus.aiunit.vision.ze2$d
            r0.<init>(r8, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            java.lang.String r4 = " for key "
            r5 = 1
            java.lang.String r6 = "BrightenSessionIndexFactory"
            java.lang.String r7 = "Recycle index "
            if (r2 == 0) goto L_0x003c
            if (r2 != r5) goto L_0x0034
            int r10 = r0.I$1
            int r9 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: all -> 0x009f
            goto L_0x0083
        L_0x0034:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003c:
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = -1
            if (r10 != r11) goto L_0x0062
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r11 = "recycleIndex will be ignore with index "
            r8.<init>(r11)
            r8.append(r10)
            r8.append(r4)
            r8.append(r9)
            r9 = 32
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.oplus.aiunit.vision.kg8.o(r6, r8, r3)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x0062:
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, kotlinx.coroutines.channels.Channel<java.lang.Integer>> r8 = r8.b
            java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9)
            java.lang.Object r8 = r8.get(r11)
            kotlinx.coroutines.channels.Channel r8 = (kotlinx.coroutines.channels.Channel) r8
            if (r8 == 0) goto L_0x00bf
            kotlin.Result$Companion r11 = kotlin.Result.Companion     // Catch: all -> 0x009f
            java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)     // Catch: all -> 0x009f
            r0.I$0 = r9     // Catch: all -> 0x009f
            r0.I$1 = r10     // Catch: all -> 0x009f
            r0.label = r5     // Catch: all -> 0x009f
            java.lang.Object r8 = r8.send(r11, r0)     // Catch: all -> 0x009f
            if (r8 != r1) goto L_0x0083
            return r1
        L_0x0083:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: all -> 0x009f
            r8.<init>(r7)     // Catch: all -> 0x009f
            r8.append(r10)     // Catch: all -> 0x009f
            r8.append(r4)     // Catch: all -> 0x009f
            r8.append(r9)     // Catch: all -> 0x009f
            java.lang.String r8 = r8.toString()     // Catch: all -> 0x009f
            com.oplus.aiunit.vision.kg8.A(r6, r8)     // Catch: all -> 0x009f
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: all -> 0x009f
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)     // Catch: all -> 0x009f
            goto L_0x00aa
        L_0x009f:
            r8 = move-exception
            kotlin.Result$Companion r10 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)
        L_0x00aa:
            java.lang.Throwable r10 = kotlin.Result.m102exceptionOrNullimpl(r8)
            if (r10 == 0) goto L_0x00bb
            java.lang.String r11 = "Recycle index error for key "
            java.lang.String r0 = " with exception "
            java.lang.StringBuilder r9 = com.oplus.aiunit.vision.be8.a(r11, r9, r0)
            com.oplus.aiunit.vision.n4c.b(r10, r9, r6, r3)
        L_0x00bb:
            kotlin.Result.m98boximpl(r8)
            goto L_0x00c8
        L_0x00bf:
            java.lang.String r8 = " failed for key "
            java.lang.String r8 = com.oplus.aiunit.vision.cfi.a(r7, r10, r8, r9)
            com.oplus.aiunit.vision.kg8.o(r6, r8, r3)
        L_0x00c8:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ze2.d(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
