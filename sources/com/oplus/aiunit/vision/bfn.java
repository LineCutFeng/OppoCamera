package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import androidx.annotation.RequiresApi;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: VideoExportUhdrTask.kt */
@RequiresApi(34)
/* loaded from: classes11.dex */
public final class bfn {

    /* renamed from: a  reason: collision with root package name */
    public final xoa f2345a;
    public final long b;
    public final int c;

    /* compiled from: VideoExportUhdrTask.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.task.VideoExportUhdrTask", f = "VideoExportUhdrTask.kt", i = {0, 0, 0}, l = {56}, m = "suspendRun", n = {"this", "outputData", "time"}, s = {"L$0", "L$1", "J$0"})
    /* loaded from: classes11.dex */
    public static final class a extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ bfn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bfn bfn, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = bfn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.b(this);
        }
    }

    /* compiled from: VideoExportUhdrTask.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.task.VideoExportUhdrTask$suspendRun$2", f = "VideoExportUhdrTask.kt", i = {0}, l = {58, 64}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
    /* loaded from: classes11.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super r3n>, Object> {
        final /* synthetic */ r3n $outputData;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ bfn this$0;

        /* compiled from: VideoExportUhdrTask.kt */
        @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.task.VideoExportUhdrTask$suspendRun$2$2", f = "VideoExportUhdrTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nVideoExportUhdrTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoExportUhdrTask.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/task/VideoExportUhdrTask$suspendRun$2$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
        /* loaded from: classes11.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Bitmap $hdrFrame;
            final /* synthetic */ r3n $outputData;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ bfn this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(bfn bfn, Bitmap bitmap, r3n r3n, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = bfn;
                this.$hdrFrame = bitmap;
                this.$outputData = r3n;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, this.$hdrFrame, this.$outputData, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                UHdrMetadataPack uHdrMetadataPack;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Bitmap a2 = this.this$0.f2345a.a(this.$hdrFrame);
                    if (a2 == null) {
                        this.$outputData.c(4);
                        return Unit.INSTANCE;
                    }
                    this.$outputData.c(5);
                    r3n r3n = this.$outputData;
                    Gainmap gainmap = a2.getGainmap();
                    if (gainmap != null) {
                        uHdrMetadataPack = new UHdrMetadataPack(com.oplus.gallery.addon.graphics.a.e(gainmap));
                    } else {
                        uHdrMetadataPack = null;
                    }
                    r3n.d(uHdrMetadataPack);
                    this.$outputData.e(a2);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(bfn bfn, r3n r3n, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = bfn;
            this.$outputData = r3n;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.this$0, this.$outputData, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bfn bfn = this.this$0;
                xoa xoa = bfn.f2345a;
                long j = bfn.b;
                this.L$0 = (CoroutineScope) this.L$0;
                this.label = 1;
                obj = xoa.b(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return this.$outputData;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap == null) {
                r3n r3n = this.$outputData;
                r3n.b = 1;
                return r3n;
            }
            CoroutineDispatcher b = tfj.b(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, bitmap, this.$outputData, null);
            this.L$0 = null;
            this.label = 2;
            if (BuildersKt.withContext(b, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return this.$outputData;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super r3n> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: VideoExportUhdrTask.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ r3n $outputData;
        final /* synthetic */ long $time;
        final /* synthetic */ bfn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(bfn bfn, r3n r3n, long j) {
            super(0);
            this.this$0 = bfn;
            this.$outputData = r3n;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[suspendRun] timeUs=");
            sb.append(this.this$0.b);
            sb.append(" bmpConfig=");
            Bitmap bitmap = this.$outputData.c;
            Integer num = null;
            sb.append(bitmap != null ? bitmap.getConfig() : null);
            sb.append(" colorSpace=");
            Bitmap bitmap2 = this.$outputData.c;
            sb.append(bitmap2 != null ? bitmap2.getColorSpace() : null);
            sb.append("width:");
            Bitmap bitmap3 = this.$outputData.c;
            sb.append(bitmap3 != null ? Integer.valueOf(bitmap3.getWidth()) : null);
            sb.append(", height:");
            Bitmap bitmap4 = this.$outputData.c;
            if (bitmap4 != null) {
                num = Integer.valueOf(bitmap4.getHeight());
            }
            sb.append(num);
            sb.append(" costTime=");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, " ms");
        }
    }

    public bfn(mkn mkn, long j) {
        Intrinsics.checkNotNullParameter(mkn, "videoUhdrEngine");
        this.f2345a = mkn;
        this.b = j;
        this.c = mkn.b;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.r3n> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.oplus.aiunit.vision.bfn.a
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.oplus.aiunit.vision.bfn$a r0 = (com.oplus.aiunit.vision.bfn.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.bfn$a r0 = new com.oplus.aiunit.vision.bfn$a
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            long r1 = r0.J$0
            java.lang.Object r9 = r0.L$1
            com.oplus.aiunit.vision.r3n r9 = (com.oplus.aiunit.vision.r3n) r9
            java.lang.Object r0 = r0.L$0
            com.oplus.aiunit.vision.bfn r0 = (com.oplus.aiunit.vision.bfn) r0
            kotlin.ResultKt.throwOnFailure(r10)
            r8 = r10
            r10 = r9
            r9 = r0
            r0 = r8
            goto L_0x0068
        L_0x0037:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003f:
            kotlin.ResultKt.throwOnFailure(r10)
            long r4 = java.lang.System.currentTimeMillis()
            com.oplus.aiunit.vision.r3n r10 = new com.oplus.aiunit.vision.r3n
            int r2 = r9.c
            r6 = 0
            r7 = 0
            r10.<init>(r2, r6, r7)
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.oplus.aiunit.vision.bfn$b r6 = new com.oplus.aiunit.vision.bfn$b
            r6.<init>(r9, r10, r7)
            r0.L$0 = r9
            r0.L$1 = r10
            r0.J$0 = r4
            r0.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r6, r0)
            if (r0 != r1) goto L_0x0067
            return r1
        L_0x0067:
            r1 = r4
        L_0x0068:
            r3 = r0
            com.oplus.aiunit.vision.r3n r3 = (com.oplus.aiunit.vision.r3n) r3
            com.oplus.aiunit.vision.bfn$c r3 = new com.oplus.aiunit.vision.bfn$c
            r3.<init>(r9, r10, r1)
            java.lang.String r9 = "VideoExportUhdrTask"
            r10 = 3
            com.oplus.aiunit.vision.kg8.c(r9, r10, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bfn.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
