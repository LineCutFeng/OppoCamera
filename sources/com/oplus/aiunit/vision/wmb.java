package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.RectF;
import android.util.Size;
import com.oplus.aiunit.vision.client.MattingClient;
import com.oplus.aiunit.vision.result.picture.ContourPoint;
import com.oplus.aiunit.vision.result.picture.ContourPointList;
import com.oplus.aiunit.vision.result.picture.ImageShape;
import com.oplus.aiunit.vision.result.picture.MattingBoxInfo;
import com.oplus.aiunit.vision.result.picture.MattingResult;
import com.oplus.gallery.foundation.liftandshift.common.ThumbImageType;
import com.oplus.gallery.foundation.liftandshift.data.LnSDetectStatus;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: LiftAndShiftImpl.kt */
@SourceDebugExtension({"SMAP\nLiftAndShiftImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiftAndShiftImpl.kt\ncom/oplus/gallery/foundation/liftandshift/LiftAndShiftImpl\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,348:1\n120#2,8:349\n129#2:362\n120#2,10:364\n120#2,10:385\n120#2,10:395\n17#3,5:357\n22#3:363\n766#4:374\n857#4,2:375\n1855#4,2:377\n1855#4,2:379\n2634#4:381\n2634#4:383\n1#5:382\n1#5:384\n*S KotlinDebug\n*F\n+ 1 LiftAndShiftImpl.kt\ncom/oplus/gallery/foundation/liftandshift/LiftAndShiftImpl\n*L\n92#1:349,8\n92#1:362\n123#1:364,10\n268#1:385,10\n338#1:395,10\n93#1:357,5\n93#1:363\n155#1:374\n155#1:375,2\n161#1:377,2\n202#1:379,2\n230#1:381\n253#1:383\n230#1:382\n253#1:384\n*E\n"})
/* loaded from: classes9.dex */
public final class wmb {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<vca> f11763a;
    public MattingClient b;
    public final Mutex c = MutexKt.Mutex$default(false, 1, null);
    public LnSDetectStatus d = LnSDetectStatus.DETECT_FAILED;

    /* compiled from: LiftAndShiftImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.liftandshift.LiftAndShiftImpl", f = "LiftAndShiftImpl.kt", i = {0, 0, 0}, l = {354}, m = "detect", n = {"this", "lnsDetectContext", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    /* loaded from: classes9.dex */
    public static final class a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ wmb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(wmb wmb, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = wmb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.a(null, this);
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[detect] input bitmap is null or recycled, detect photo fail!";
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $inputBmp;
        final /* synthetic */ long $startProcessTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, Bitmap bitmap) {
            super(0);
            this.$startProcessTime = j;
            this.$inputBmp = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[detect] matting.process cost time ");
            long j = this.$startProcessTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ", inputBitmap.size=[");
            mqa.a(this.$inputBmp, sb, ", ");
            sb.append(this.$inputBmp.getHeight());
            sb.append(']');
            return sb.toString();
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[detect] result is empty, current photo has no subject!";
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ MattingResult $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MattingResult mattingResult) {
            super(0);
            this.$it = mattingResult;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[detect] bitmap is recycled, boxInfo=" + this.$it.getBoxInfo();
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[detect] result is null, detect photo fail!";
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[detect] mattingClient is null, detect photo fail!";
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getProcessedResult] we cannot fastly get the mapped content result since renderResults is null.";
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.liftandshift.LiftAndShiftImpl", f = "LiftAndShiftImpl.kt", i = {0, 0, 0}, l = {354}, m = "init", n = {"this", "appContext", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    /* loaded from: classes9.dex */
    public static final class i extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ wmb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(wmb wmb, Continuation<? super i> continuation) {
            super(continuation);
            this.this$0 = wmb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.c(null, this);
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[init] already init matting client.";
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ long $this_apply;
        final /* synthetic */ wmb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(long j, wmb wmb) {
            super(0);
            this.$this_apply = j;
            this.this$0 = wmb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[init] create MattingClient cost time = " + this.$this_apply + " mattingClient = " + this.this$0.b;
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[init] init matting client error! mattingClient is null";
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    @SourceDebugExtension({"SMAP\nLiftAndShiftImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiftAndShiftImpl.kt\ncom/oplus/gallery/foundation/liftandshift/LiftAndShiftImpl$packedResultData$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,348:1\n288#2,2:349\n*S KotlinDebug\n*F\n+ 1 LiftAndShiftImpl.kt\ncom/oplus/gallery/foundation/liftandshift/LiftAndShiftImpl$packedResultData$1$1\n*L\n300#1:349,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class m extends ppb {
        public final /* synthetic */ List<prb> b;
        public final /* synthetic */ Size c;

        /* compiled from: LiftAndShiftImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getSubjectInTapLocation] bitmapSize is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Size size, List list) {
            super(list);
            this.b = list;
            this.c = size;
        }

        @Override // com.oplus.aiunit.vision.ppb
        public final prb a(osb osb) {
            boolean z;
            Intrinsics.checkNotNullParameter(osb, "lnsTapLocation");
            Object obj = null;
            Size size = this.c;
            if (size == null) {
                kg8.P("LiftAndShiftImpl", null, a.INSTANCE, 2);
                return null;
            }
            float width = osb.f8203a * ((float) size.getWidth());
            float height = osb.b * ((float) size.getHeight());
            Iterator<T> it = this.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                prb prb = (prb) next;
                Bitmap bitmap = prb.f8628a;
                RectF rectF = prb.b;
                if (!rectF.contains(width, height) || Color.alpha(bitmap.getPixel((int) (width - rectF.left), (int) (height - rectF.top))) <= 0) {
                    z = false;
                    continue;
                } else {
                    z = true;
                    continue;
                }
                if (z) {
                    obj = next;
                    break;
                }
            }
            return (prb) obj;
        }

        @Override // com.oplus.aiunit.vision.ppb
        public final boolean b(osb osb) {
            Intrinsics.checkNotNullParameter(osb, "lnsTapLocation");
            if (a(osb) != null) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.liftandshift.LiftAndShiftImpl", f = "LiftAndShiftImpl.kt", i = {0, 0}, l = {354}, m = "recycle", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    /* loaded from: classes9.dex */
    public static final class n extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ wmb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(wmb wmb, Continuation<? super n> continuation) {
            super(continuation);
            this.this$0 = wmb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.f(this);
        }
    }

    /* compiled from: LiftAndShiftImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.liftandshift.LiftAndShiftImpl", f = "LiftAndShiftImpl.kt", i = {0, 0}, l = {354}, m = "reset", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    /* loaded from: classes9.dex */
    public static final class o extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ wmb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(wmb wmb, Continuation<? super o> continuation) {
            super(continuation);
            this.this$0 = wmb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.g(this);
        }
    }

    public wmb(vca vca) {
        Intrinsics.checkNotNullParameter(vca, "lnSCallBack");
        this.f11763a = new WeakReference<>(vca);
    }

    public static List b(npb npb, MattingClient mattingClient, Bitmap bitmap) {
        if (npb.b == ThumbImageType.STANDARD_DEFINITION) {
            return MattingClient.process$default(mattingClient, bitmap, null, 2, null);
        }
        List<prb> list = npb.c;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (prb prb : list) {
                Bitmap bitmap2 = prb.f8628a;
                ArrayList arrayList2 = new ArrayList();
                for (Point point : prb.c) {
                    arrayList2.add(new ContourPoint(point.x, point.y));
                }
                RectF rectF = prb.b;
                MattingBoxInfo mattingBoxInfo = new MattingBoxInfo(rectF.left, rectF.top, (int) rectF.width(), (int) rectF.height());
                ContourPointList contourPointList = new ContourPointList(arrayList2);
                Size size = prb.d;
                arrayList.add(new MattingResult(bitmap2, mattingBoxInfo, contourPointList, new ImageShape(size.getWidth(), size.getHeight())));
            }
            List<MattingResult> process = mattingClient.process(arrayList, bitmap);
            if (process != null) {
                return process;
            }
        }
        kg8.P("LiftAndShiftImpl", null, h.INSTANCE, 2);
        return MattingClient.process$default(mattingClient, bitmap, null, 2, null);
    }

    public static prb e(MattingResult mattingResult) {
        ArrayList<ContourPoint> contourPointList;
        MattingBoxInfo boxInfo = mattingResult.getBoxInfo();
        RectF rectF = new RectF(boxInfo.getX(), boxInfo.getY(), boxInfo.getX() + ((float) boxInfo.getW()), boxInfo.getY() + ((float) boxInfo.getH()));
        ImageShape firstShape = mattingResult.getFirstShape();
        if (firstShape == null) {
            kg8.o("LiftAndShiftImpl", "[parseLnSResultToLnsItem], first shape is invalid!", null);
            return null;
        }
        Size size = new Size(firstShape.getWidth(), firstShape.getHeight());
        ArrayList arrayList = new ArrayList();
        ContourPointList contourPointList2 = mattingResult.getContourPointList();
        if (!(contourPointList2 == null || (contourPointList = contourPointList2.getContourPointList()) == null)) {
            for (ContourPoint contourPoint : contourPointList) {
                arrayList.add(new Point(contourPoint.getX(), contourPoint.getY()));
            }
        }
        kg8.e("LiftAndShiftImpl", "[parseLnSResultToLnsItem], item point size = " + arrayList.size(), null);
        Bitmap bitmap = mattingResult.getBitmap();
        if (bitmap != null) {
            return new prb(bitmap, rectF, arrayList, size);
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005a A[Catch: all -> 0x0150, TRY_LEAVE, TryCatch #0 {all -> 0x0150, blocks: (B:17:0x0054, B:19:0x005a, B:22:0x0062, B:25:0x0069, B:28:0x0071, B:30:0x007c, B:32:0x008f, B:37:0x009a, B:41:0x00ad, B:42:0x00b8, B:44:0x00be, B:46:0x00cb, B:51:0x00d6, B:53:0x00e0, B:54:0x00e4, B:55:0x00e8, B:57:0x00ee, B:59:0x00fa, B:60:0x00fe, B:63:0x0104, B:66:0x0115, B:69:0x012e, B:72:0x013f), top: B:78:0x0054 }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0062 A[Catch: all -> 0x0150, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0150, blocks: (B:17:0x0054, B:19:0x005a, B:22:0x0062, B:25:0x0069, B:28:0x0071, B:30:0x007c, B:32:0x008f, B:37:0x009a, B:41:0x00ad, B:42:0x00b8, B:44:0x00be, B:46:0x00cb, B:51:0x00d6, B:53:0x00e0, B:54:0x00e4, B:55:0x00e8, B:57:0x00ee, B:59:0x00fa, B:60:0x00fe, B:63:0x0104, B:66:0x0115, B:69:0x012e, B:72:0x013f), top: B:78:0x0054 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.oplus.aiunit.vision.npb r13, kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.opb> r14) {
        /*
        // Method dump skipped, instructions count: 341
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wmb.a(com.oplus.aiunit.vision.npb, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0060 A[Catch: all -> 0x00a3, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00a3, blocks: (B:17:0x0054, B:20:0x0060, B:23:0x006d, B:25:0x008e, B:28:0x0096), top: B:34:0x0054 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006d A[Catch: all -> 0x00a3, TRY_ENTER, TryCatch #0 {all -> 0x00a3, blocks: (B:17:0x0054, B:20:0x0060, B:23:0x006d, B:25:0x008e, B:28:0x0096), top: B:34:0x0054 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(android.content.Context r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.oplus.aiunit.vision.wmb.i
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.oplus.aiunit.vision.wmb$i r0 = (com.oplus.aiunit.vision.wmb.i) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.wmb$i r0 = new com.oplus.aiunit.vision.wmb$i
            r0.<init>(r10, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0040
            if (r2 != r3) goto L_0x0038
            java.lang.Object r10 = r0.L$2
            kotlinx.coroutines.sync.Mutex r10 = (kotlinx.coroutines.sync.Mutex) r10
            java.lang.Object r11 = r0.L$1
            android.content.Context r11 = (android.content.Context) r11
            java.lang.Object r0 = r0.L$0
            com.oplus.aiunit.vision.wmb r0 = (com.oplus.aiunit.vision.wmb) r0
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = r10
            r10 = r0
            goto L_0x0054
        L_0x0038:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0040:
            kotlin.ResultKt.throwOnFailure(r12)
            r0.L$0 = r10
            r0.L$1 = r11
            kotlinx.coroutines.sync.Mutex r12 = r10.c
            r0.L$2 = r12
            r0.label = r3
            java.lang.Object r0 = r12.lock(r4, r0)
            if (r0 != r1) goto L_0x0054
            return r1
        L_0x0054:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x00a3
            com.oplus.aiunit.vision.client.MattingClient r2 = r10.b     // Catch: all -> 0x00a3
            r5 = 0
            r6 = 2
            java.lang.String r7 = "LiftAndShiftImpl"
            if (r2 == 0) goto L_0x006d
            com.oplus.aiunit.vision.wmb$j r10 = com.oplus.aiunit.vision.wmb.j.INSTANCE     // Catch: all -> 0x00a3
            com.oplus.aiunit.vision.kg8.P(r7, r4, r10, r6)     // Catch: all -> 0x00a3
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)     // Catch: all -> 0x00a3
            r12.unlock(r4)
            return r10
        L_0x006d:
            boolean r2 = com.oplus.aiunit.vision.bi8.f2380a     // Catch: all -> 0x00a3
            com.oplus.aiunit.core.utils.AILog.init(r11, r2)     // Catch: all -> 0x00a3
            com.oplus.aiunit.vision.client.MattingClient r2 = new com.oplus.aiunit.vision.client.MattingClient     // Catch: all -> 0x00a3
            r2.<init>(r11)     // Catch: all -> 0x00a3
            r10.b = r2     // Catch: all -> 0x00a3
            com.oplus.gallery.foundation.liftandshift.data.LnSDetectStatus r11 = com.oplus.gallery.foundation.liftandshift.data.LnSDetectStatus.DETECT_RESET     // Catch: all -> 0x00a3
            r10.d = r11     // Catch: all -> 0x00a3
            long r8 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x00a3
            long r8 = r8 - r0
            com.oplus.aiunit.vision.wmb$k r11 = new com.oplus.aiunit.vision.wmb$k     // Catch: all -> 0x00a3
            r11.<init>(r8, r10)     // Catch: all -> 0x00a3
            com.oplus.aiunit.vision.kg8.i(r7, r11, r6)     // Catch: all -> 0x00a3
            com.oplus.aiunit.vision.client.MattingClient r10 = r10.b     // Catch: all -> 0x00a3
            if (r10 == 0) goto L_0x0096
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)     // Catch: all -> 0x00a3
            r12.unlock(r4)
            return r10
        L_0x0096:
            com.oplus.aiunit.vision.wmb$l r10 = com.oplus.aiunit.vision.wmb.l.INSTANCE     // Catch: all -> 0x00a3
            com.oplus.aiunit.vision.kg8.P(r7, r4, r10, r6)     // Catch: all -> 0x00a3
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)     // Catch: all -> 0x00a3
            r12.unlock(r4)
            return r10
        L_0x00a3:
            r10 = move-exception
            r12.unlock(r4)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wmb.c(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final opb d(LnSDetectStatus lnSDetectStatus, Size size, List<prb> list) {
        m mVar;
        Intrinsics.checkNotNullParameter(lnSDetectStatus, "lnSDetectStatus");
        if (list != null) {
            mVar = new m(size, list);
        } else {
            mVar = null;
        }
        return new opb(lnSDetectStatus, mVar);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0057 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:17:0x004e, B:19:0x0057, B:20:0x005a), top: B:26:0x004e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.oplus.aiunit.vision.wmb.n
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.oplus.aiunit.vision.wmb$n r0 = (com.oplus.aiunit.vision.wmb.n) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.wmb$n r0 = new com.oplus.aiunit.vision.wmb$n
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r4) goto L_0x0034
            java.lang.Object r5 = r0.L$1
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            java.lang.Object r0 = r0.L$0
            com.oplus.aiunit.vision.wmb r0 = (com.oplus.aiunit.vision.wmb) r0
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r5
            r5 = r0
            goto L_0x004e
        L_0x0034:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003c:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            kotlinx.coroutines.sync.Mutex r6 = r5.c
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r0 = r6.lock(r3, r0)
            if (r0 != r1) goto L_0x004e
            return r1
        L_0x004e:
            java.lang.ref.WeakReference<com.oplus.aiunit.vision.vca> r0 = r5.f11763a     // Catch: all -> 0x0069
            r0.clear()     // Catch: all -> 0x0069
            com.oplus.aiunit.vision.client.MattingClient r5 = r5.b     // Catch: all -> 0x0069
            if (r5 == 0) goto L_0x005a
            r5.stop()     // Catch: all -> 0x0069
        L_0x005a:
            java.lang.String r5 = "LiftAndShiftImpl"
            java.lang.String r0 = "[recycle] has been recycled LnS resource."
            com.oplus.aiunit.vision.kg8.e(r5, r0, r3)     // Catch: all -> 0x0069
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0069
            r6.unlock(r3)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x0069:
            r5 = move-exception
            r6.unlock(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wmb.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.oplus.aiunit.vision.wmb.o
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.oplus.aiunit.vision.wmb$o r0 = (com.oplus.aiunit.vision.wmb.o) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.wmb$o r0 = new com.oplus.aiunit.vision.wmb$o
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r4) goto L_0x0034
            java.lang.Object r5 = r0.L$1
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            java.lang.Object r0 = r0.L$0
            com.oplus.aiunit.vision.wmb r0 = (com.oplus.aiunit.vision.wmb) r0
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r5
            r5 = r0
            goto L_0x004e
        L_0x0034:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003c:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            kotlinx.coroutines.sync.Mutex r6 = r5.c
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r0 = r6.lock(r3, r0)
            if (r0 != r1) goto L_0x004e
            return r1
        L_0x004e:
            com.oplus.gallery.foundation.liftandshift.data.LnSDetectStatus r0 = com.oplus.gallery.foundation.liftandshift.data.LnSDetectStatus.DETECT_RESET     // Catch: all -> 0x005a
            r5.d = r0     // Catch: all -> 0x005a
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x005a
            r6.unlock(r3)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x005a:
            r5 = move-exception
            r6.unlock(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wmb.g(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
