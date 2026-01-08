package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConditionHelper.kt */
/* loaded from: classes8.dex */
public final class sp4 {

    /* renamed from: a  reason: collision with root package name */
    public static final sp4 f10029a = new sp4();

    /* compiled from: ConditionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isCommonImage, file path is null";
        }
    }

    /* compiled from: ConditionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isCommonImage, photo is recycle item";
        }
    }

    /* compiled from: ConditionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isCommonImage, photo is shared item";
        }
    }

    /* compiled from: ConditionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isCommonImage, photo is uri item";
        }
    }

    /* compiled from: ConditionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isCommonImage, photo is mtp item";
        }
    }

    /* compiled from: ConditionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isCommonImage, is video";
        }
    }

    /* compiled from: ConditionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isCommonImage, is not isOriginal";
        }
    }

    /* compiled from: ConditionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isCommonImage, is GIF";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0090  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(com.oplus.aiunit.vision.qlc r8) {
        /*
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = r8.w()
            r1 = 3
            java.lang.String r2 = "ConditionHelper"
            r3 = 0
            if (r0 != 0) goto L_0x0017
            com.oplus.aiunit.vision.sp4$a r8 = com.oplus.aiunit.vision.sp4.a.INSTANCE
            r0 = 4
            r4 = 0
            com.oplus.aiunit.vision.kg8.s(r2, r1, r4, r8, r0)
            return r3
        L_0x0017:
            boolean r0 = r8.X()
            if (r0 == 0) goto L_0x0023
            com.oplus.aiunit.vision.sp4$b r8 = com.oplus.aiunit.vision.sp4.b.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r2, r1, r8)
            return r3
        L_0x0023:
            boolean r0 = r8 instanceof com.oplus.aiunit.vision.nik
            if (r0 == 0) goto L_0x002d
            com.oplus.aiunit.vision.sp4$c r8 = com.oplus.aiunit.vision.sp4.c.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r2, r1, r8)
            return r3
        L_0x002d:
            boolean r0 = r8 instanceof com.oplus.aiunit.vision.i7n
            if (r0 == 0) goto L_0x0037
            com.oplus.aiunit.vision.sp4$d r8 = com.oplus.aiunit.vision.sp4.d.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r2, r1, r8)
            return r3
        L_0x0037:
            boolean r0 = r8 instanceof com.oplus.aiunit.vision.pad
            if (r0 == 0) goto L_0x0041
            com.oplus.aiunit.vision.sp4$e r8 = com.oplus.aiunit.vision.sp4.e.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r2, r1, r8)
            return r3
        L_0x0041:
            int r0 = r8.G()
            if (r0 != r1) goto L_0x004d
            com.oplus.aiunit.vision.sp4$f r8 = com.oplus.aiunit.vision.sp4.f.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r2, r1, r8)
            return r3
        L_0x004d:
            boolean r0 = r8 instanceof com.oplus.aiunit.vision.uvb
            r4 = 1
            if (r0 != 0) goto L_0x0053
            goto L_0x007c
        L_0x0053:
            r0 = r8
            com.oplus.aiunit.vision.uvb r0 = (com.oplus.aiunit.vision.uvb) r0
            java.lang.String r5 = r0.j
            int r6 = r0.x
            int r0 = r0.y
            boolean r7 = android.text.TextUtils.isEmpty(r5)
            if (r7 != 0) goto L_0x007c
            if (r6 > 0) goto L_0x007c
            if (r0 <= 0) goto L_0x0067
            goto L_0x007c
        L_0x0067:
            boolean r0 = com.oplus.aiunit.vision.kr7.e(r5)
            if (r0 == 0) goto L_0x006e
            goto L_0x007c
        L_0x006e:
            boolean r0 = com.oplus.aiunit.vision.kr7.b(r5)
            if (r0 == 0) goto L_0x007c
            int r0 = com.oplus.aiunit.vision.kta.a(r5)
            if (r0 == 0) goto L_0x007c
            r0 = r4
            goto L_0x007d
        L_0x007c:
            r0 = r3
        L_0x007d:
            if (r0 != 0) goto L_0x0087
            boolean r0 = com.oplus.aiunit.vision.kr7.g(r8)
            if (r0 != 0) goto L_0x0087
            r0 = r4
            goto L_0x0088
        L_0x0087:
            r0 = r3
        L_0x0088:
            if (r0 != 0) goto L_0x0090
            com.oplus.aiunit.vision.sp4$g r8 = com.oplus.aiunit.vision.sp4.g.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r2, r1, r8)
            return r3
        L_0x0090:
            java.lang.String r8 = r8.H()
            boolean r8 = com.oplus.aiunit.vision.t0d.h(r8)
            if (r8 == 0) goto L_0x00a0
            com.oplus.aiunit.vision.sp4$h r8 = com.oplus.aiunit.vision.sp4.h.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r2, r1, r8)
            return r3
        L_0x00a0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sp4.a(com.oplus.aiunit.vision.qlc):boolean");
    }
}
