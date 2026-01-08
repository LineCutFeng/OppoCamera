package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Rect;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.ipu.IpuRecoverType;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterIpuRecover.kt */
@SourceDebugExtension({"SMAP\nFilterIpuRecover.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterIpuRecover.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/ipu/filter/FilterIpuRecover\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1#2:215\n*E\n"})
/* loaded from: classes10.dex */
public final class dz7 implements kab {

    /* renamed from: a  reason: collision with root package name */
    public rz7 f3484a;
    public byte[] b;
    public EditingVM c;
    public k8i<hz1> d;
    public final Lazy e = LazyKt.lazy(c.INSTANCE);
    public final IpuRecoverType f = IpuRecoverType.FILTER;

    /* compiled from: FilterIpuRecover.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createRecord] filterType is null or filterKey is null ";
        }
    }

    /* compiled from: FilterIpuRecover.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Rect[] $faceList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Rect[] rectArr) {
            super(0);
            this.$faceList = rectArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[createRecord] faceList:");
            String arrays = Arrays.toString(this.$faceList);
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            sb.append(' ');
            return sb.toString();
        }
    }

    /* compiled from: FilterIpuRecover.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ipu_filter", false, 4));
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b9  */
    @Override // com.oplus.aiunit.vision.kab
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap a(android.app.Application r8, android.util.Size r9, com.oplus.aiunit.vision.qlc r10, android.net.Uri r11, android.graphics.Bitmap r12) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r1 = "size"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            com.oplus.aiunit.vision.rz7 r7 = r7.f3484a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            r0 = 0
            if (r11 != 0) goto L_0x0017
            goto L_0x00c7
        L_0x0017:
            if (r12 != 0) goto L_0x0021
            java.lang.String r12 = "[getFilterImage] bitmap is null."
            java.lang.String r1 = "getOrLog:  is null."
            com.oplus.aiunit.vision.kg8.K(r12, r1, r0)
            r12 = r0
        L_0x0021:
            if (r12 != 0) goto L_0x0025
            goto L_0x00c7
        L_0x0025:
            if (r7 != 0) goto L_0x002a
            r0 = r12
            goto L_0x00c7
        L_0x002a:
            com.oplus.aiunit.vision.az7 r1 = new com.oplus.aiunit.vision.az7
            r1.<init>()
            boolean r8 = com.oplus.aiunit.vision.k12.f(r1, r8, r11)     // Catch: all -> 0x00c8
            r11 = 3
            java.lang.String r2 = "FilterUtils"
            if (r8 != 0) goto L_0x0041
            com.oplus.aiunit.vision.a18 r8 = com.oplus.aiunit.vision.a18.INSTANCE     // Catch: all -> 0x00c8
            com.oplus.aiunit.vision.kg8.H(r2, r11, r8)     // Catch: all -> 0x00c8
            kotlin.io.CloseableKt.closeFinally(r1, r0)
            goto L_0x0049
        L_0x0041:
            com.oplus.aiunit.vision.zy4 r8 = r1.a()     // Catch: all -> 0x00c8
            kotlin.io.CloseableKt.closeFinally(r1, r0)
            r0 = r8
        L_0x0049:
            if (r0 == 0) goto L_0x0076
            android.graphics.RectF r8 = r0.b
            if (r8 == 0) goto L_0x0076
            float r0 = r8.left
            int r0 = (int) r0
            float r1 = r8.top
            int r1 = (int) r1
            float r3 = r8.width()
            int r3 = (int) r3
            float r8 = r8.height()
            int r8 = (int) r8
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r12, r0, r1, r3, r8)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r8)
            if (r0 != 0) goto L_0x006c
            com.oplus.aiunit.vision.w52.r(r12)
        L_0x006c:
            java.lang.String r0 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            if (r8 != 0) goto L_0x0074
            goto L_0x0076
        L_0x0074:
            r12 = r8
            goto L_0x007b
        L_0x0076:
            com.oplus.aiunit.vision.e18 r8 = com.oplus.aiunit.vision.e18.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r2, r11, r8)
        L_0x007b:
            long r0 = java.lang.System.currentTimeMillis()
            int r8 = r7.c
            int r8 = r8 + 360
            int r8 = r8 % 360
            r3 = 90
            r4 = 0
            r5 = 1
            if (r8 == r3) goto L_0x0092
            r3 = 270(0x10e, float:3.78E-43)
            if (r8 != r3) goto L_0x0090
            goto L_0x0092
        L_0x0090:
            r8 = r4
            goto L_0x0093
        L_0x0092:
            r8 = r5
        L_0x0093:
            android.util.Size r3 = new android.util.Size
            if (r8 == 0) goto L_0x009c
            int r6 = r9.getHeight()
            goto L_0x00a0
        L_0x009c:
            int r6 = r9.getWidth()
        L_0x00a0:
            if (r8 == 0) goto L_0x00a7
            int r8 = r9.getWidth()
            goto L_0x00ab
        L_0x00a7:
            int r8 = r9.getHeight()
        L_0x00ab:
            r3.<init>(r6, r8)
            int r8 = r7.c
            int r9 = com.oplus.aiunit.vision.b18.a(r10)
            int r9 = r9 + r8
            int r7 = r7.d
            if (r7 != r5) goto L_0x00ba
            r4 = r5
        L_0x00ba:
            android.graphics.Bitmap r7 = com.oplus.aiunit.vision.w52.H(r12, r9, r4, r3)
            com.oplus.aiunit.vision.d18 r8 = new com.oplus.aiunit.vision.d18
            r8.<init>(r0)
            com.oplus.aiunit.vision.kg8.c(r2, r11, r8)
            r0 = r7
        L_0x00c7:
            return r0
        L_0x00c8:
            r7 = move-exception
            throw r7     // Catch: all -> 0x00ca
        L_0x00ca:
            r8 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dz7.a(android.app.Application, android.util.Size, com.oplus.aiunit.vision.qlc, android.net.Uri, android.graphics.Bitmap):android.graphics.Bitmap");
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x011c A[Catch: all -> 0x0158, TryCatch #0 {all -> 0x0158, blocks: (B:21:0x0068, B:23:0x006e, B:25:0x007b, B:28:0x0081, B:30:0x0089, B:32:0x0091, B:37:0x00a4, B:39:0x00a8, B:41:0x00b0, B:43:0x00b8, B:46:0x00be, B:49:0x00c4, B:51:0x00ca, B:53:0x00f6, B:55:0x00fa, B:59:0x0105, B:60:0x010b, B:62:0x011c, B:64:0x0120, B:66:0x0128, B:67:0x012c, B:73:0x0144), top: B:85:0x0068 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0137  */
    @Override // com.oplus.aiunit.vision.kab
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.app.Application r12, com.oplus.gallery.photoeditor.editingvvm.EditingVM r13, com.oplus.aiunit.vision.b65 r14, com.oplus.aiunit.vision.qlc r15) {
        /*
        // Method dump skipped, instructions count: 352
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dz7.b(android.app.Application, com.oplus.gallery.photoeditor.editingvvm.EditingVM, com.oplus.aiunit.vision.b65, com.oplus.aiunit.vision.qlc):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00bb, code lost:
        if (r7 != null) goto L_0x00d0;
     */
    @Override // com.oplus.aiunit.vision.kab
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.yde c() {
        /*
        // Method dump skipped, instructions count: 374
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dz7.c():com.oplus.aiunit.vision.yde");
    }

    @Override // com.oplus.aiunit.vision.kab
    public final boolean d() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.kab
    public final boolean e() {
        if (this.f3484a == null && this.b == null) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.kab
    public final boolean f(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        if (!((Boolean) this.e.getValue()).booleanValue()) {
            return false;
        }
        return ((xz7) IPUClient.a(application, xz7.class)).e();
    }

    @Override // com.oplus.aiunit.vision.kab
    public final IpuRecoverType getType() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.kab
    public final void release() {
        xpa xpa;
        EditingVM editingVM = this.c;
        if (editingVM != null && (xpa = editingVM.x) != null) {
            han.p(xpa, "FilterVM/BasicToneSource", this.d);
        }
    }
}
