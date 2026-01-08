package com.oplus.aiunit.vision;

import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DefaultLogger.kt */
@SourceDebugExtension({"SMAP\nDefaultLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n368#1,5:389\n376#1:394\n368#1,5:395\n376#1:400\n368#1,5:401\n376#1:406\n368#1,5:407\n376#1:412\n368#1,5:413\n376#1:418\n368#1,5:419\n376#1:424\n368#1:425\n376#1:426\n368#1:427\n376#1:428\n368#1:429\n376#1:430\n368#1:431\n376#1:432\n1#2:433\n*S KotlinDebug\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger\n*L\n112#1:389,5\n115#1:394\n137#1:395,5\n140#1:400\n159#1:401,5\n162#1:406\n181#1:407,5\n184#1:412\n203#1:413,5\n206#1:418\n227#1:419,5\n230#1:424\n250#1:425\n253#1:426\n273#1:427\n276#1:428\n296#1:429\n299#1:430\n319#1:431\n322#1:432\n*E\n"})
/* loaded from: classes9.dex */
public final class pa5 implements ada {
    public boolean d;
    public boolean e;
    public boolean f;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f8404a = LazyKt.lazy(e.INSTANCE);
    public final Lazy b = LazyKt.lazy(f.INSTANCE);
    public final Lazy c = LazyKt.lazy(new g(this));
    public boolean g = bi8.b0();

    /* compiled from: DefaultLogger.kt */
    @SourceDebugExtension({"SMAP\nDefaultLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$d$2\n+ 2 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n380#2:389\n1#3:390\n*S KotlinDebug\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$d$2\n*L\n160#1:389\n160#1:390\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ String $msg;
        final /* synthetic */ pa5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(pa5 pa5, String str, String str2) {
            super(0);
            this.this$0 = pa5;
            this.$moduleName = str;
            this.$msg = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String a2;
            String str = this.$moduleName;
            String str2 = this.$msg;
            return (str == null || (a2 = if3.a(str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, str2)) == null) ? str2 : a2;
        }
    }

    /* compiled from: DefaultLogger.kt */
    @SourceDebugExtension({"SMAP\nDefaultLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$d$3\n+ 2 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n380#2:389\n1#3:390\n*S KotlinDebug\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$d$3\n*L\n163#1:389\n163#1:390\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ String $msg;
        final /* synthetic */ pa5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(pa5 pa5, String str, String str2) {
            super(0);
            this.this$0 = pa5;
            this.$moduleName = str;
            this.$msg = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String a2;
            String str = this.$moduleName;
            String str2 = this.$msg;
            return (str == null || (a2 = if3.a(str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, str2)) == null) ? str2 : a2;
        }
    }

    /* compiled from: DefaultLogger.kt */
    @SourceDebugExtension({"SMAP\nDefaultLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$e$2\n+ 2 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n380#2:389\n1#3:390\n*S KotlinDebug\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$e$2\n*L\n297#1:389\n297#1:390\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ String $msg;
        final /* synthetic */ pa5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(pa5 pa5, String str, String str2) {
            super(0);
            this.this$0 = pa5;
            this.$moduleName = str;
            this.$msg = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String a2;
            String str = this.$moduleName;
            String str2 = this.$msg;
            return (str == null || (a2 = if3.a(str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, str2)) == null) ? str2 : a2;
        }
    }

    /* compiled from: DefaultLogger.kt */
    @SourceDebugExtension({"SMAP\nDefaultLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$e$3\n+ 2 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n380#2:389\n1#3:390\n*S KotlinDebug\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$e$3\n*L\n300#1:389\n300#1:390\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ String $msg;
        final /* synthetic */ pa5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(pa5 pa5, String str, String str2) {
            super(0);
            this.this$0 = pa5;
            this.$moduleName = str;
            this.$msg = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String a2;
            String str = this.$moduleName;
            String str2 = this.$msg;
            return (str == null || (a2 = if3.a(str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, str2)) == null) ? str2 : a2;
        }
    }

    /* compiled from: DefaultLogger.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<du7> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final du7 invoke() {
            return new du7();
        }
    }

    /* compiled from: DefaultLogger.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<e0c> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final e0c invoke() {
            return new e0c();
        }
    }

    /* compiled from: DefaultLogger.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<f8l> {
        final /* synthetic */ pa5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(pa5 pa5) {
            super(0);
            this.this$0 = pa5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final f8l invoke() {
            return null;
        }
    }

    /* compiled from: DefaultLogger.kt */
    @SourceDebugExtension({"SMAP\nDefaultLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$w$2\n+ 2 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n380#2:389\n1#3:390\n*S KotlinDebug\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$w$2\n*L\n251#1:389\n251#1:390\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ String $msg;
        final /* synthetic */ pa5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(pa5 pa5, String str, String str2) {
            super(0);
            this.this$0 = pa5;
            this.$moduleName = str;
            this.$msg = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String a2;
            String str = this.$moduleName;
            String str2 = this.$msg;
            return (str == null || (a2 = if3.a(str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, str2)) == null) ? str2 : a2;
        }
    }

    /* compiled from: DefaultLogger.kt */
    @SourceDebugExtension({"SMAP\nDefaultLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$w$3\n+ 2 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n380#2:389\n1#3:390\n*S KotlinDebug\n*F\n+ 1 DefaultLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/DefaultLogger$w$3\n*L\n254#1:389\n254#1:390\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ String $msg;
        final /* synthetic */ pa5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(pa5 pa5, String str, String str2) {
            super(0);
            this.this$0 = pa5;
            this.$moduleName = str;
            this.$msg = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String a2;
            String str = this.$moduleName;
            String str2 = this.$msg;
            return (str == null || (a2 = if3.a(str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, str2)) == null) ? str2 : a2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0030, code lost:
        if (r1 != false) goto L_0x0032;
     */
    @Override // com.oplus.aiunit.vision.ada
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.String r7, int r8, java.lang.String r9, java.lang.Throwable r10) {
        /*
            r6 = this;
            if (r7 == 0) goto L_0x000b
            com.oplus.aiunit.vision.f8l r0 = r6.q()
            if (r0 == 0) goto L_0x000b
            r0.a(r7)
        L_0x000b:
            r0 = 1
            boolean r1 = com.oplus.aiunit.vision.lce.d(r0, r8)
            r2 = 0
            if (r1 == 0) goto L_0x0019
            boolean r1 = r6.f
            if (r1 == 0) goto L_0x0019
            r1 = r0
            goto L_0x001a
        L_0x0019:
            r1 = r2
        L_0x001a:
            java.lang.String r3 = ""
            r4 = 2
            if (r1 != 0) goto L_0x0032
            boolean r1 = com.oplus.aiunit.vision.lce.d(r4, r8)
            if (r1 == 0) goto L_0x002f
            boolean r1 = r6.d
            if (r1 != 0) goto L_0x002d
            boolean r1 = r6.e
            if (r1 == 0) goto L_0x002f
        L_0x002d:
            r1 = r0
            goto L_0x0030
        L_0x002f:
            r1 = r2
        L_0x0030:
            if (r1 == 0) goto L_0x003e
        L_0x0032:
            com.oplus.aiunit.vision.e0c r1 = r6.p()
            com.oplus.aiunit.vision.ua5 r5 = new com.oplus.aiunit.vision.ua5
            r5.<init>(r6, r3, r9)
            r1.c(r7, r10, r5)
        L_0x003e:
            r1 = 4
            boolean r8 = com.oplus.aiunit.vision.lce.d(r1, r8)
            if (r8 == 0) goto L_0x004f
            boolean r8 = r6.d
            if (r8 != 0) goto L_0x004d
            boolean r8 = r6.e
            if (r8 == 0) goto L_0x004f
        L_0x004d:
            r8 = r0
            goto L_0x0050
        L_0x004f:
            r8 = r2
        L_0x0050:
            if (r8 == 0) goto L_0x00f5
            com.oplus.aiunit.vision.du7 r8 = r6.o()
            com.oplus.aiunit.vision.va5 r1 = new com.oplus.aiunit.vision.va5
            r1.<init>(r6, r3, r9)
            r8.getClass()
            java.lang.String r6 = "msgBlock"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r6)
            boolean r6 = r8.i
            if (r6 != 0) goto L_0x0069
            goto L_0x00f5
        L_0x0069:
            java.lang.StringBuffer r6 = new java.lang.StringBuffer
            java.time.LocalDateTime r9 = java.time.LocalDateTime.now()
            java.time.format.DateTimeFormatter r5 = r8.b
            java.lang.String r9 = r9.format(r5)
            r6.<init>(r9)
            java.lang.String r9 = " "
            r6.append(r9)
            java.lang.String r5 = r8.d
            r6.append(r5)
            r6.append(r9)
            int r9 = android.os.Process.myTid()
            r6.append(r9)
            java.lang.String r9 = " I "
            r6.append(r9)
            r6.append(r7)
            java.lang.String r7 = ": "
            r6.append(r7)
            java.lang.Object r7 = r1.invoke()
            java.lang.String r7 = (java.lang.String) r7
            r6.append(r7)
            if (r10 == 0) goto L_0x00cd
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = r10.getMessage()
            r7.append(r9)
            r9 = 32
            r7.append(r9)
            java.lang.StackTraceElement[] r9 = r10.getStackTrace()
            java.lang.String r10 = "getStackTrace(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)
            java.lang.Object r9 = kotlin.collections.ArraysKt.getOrNull(r9, r2)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            if (r7 != 0) goto L_0x00cc
            goto L_0x00cd
        L_0x00cc:
            r3 = r7
        L_0x00cd:
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            android.os.Handler r7 = r8.d()
            android.os.Message r6 = android.os.Message.obtain(r7, r0, r6)
            r6.sendToTarget()
            android.os.Handler r6 = r8.d()
            r6.removeMessages(r4)
            android.os.Handler r6 = r8.d()
            r7 = 5000(0x1388, double:2.4703E-320)
            r6.sendEmptyMessageDelayed(r4, r7)
        L_0x00f5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pa5.a(java.lang.String, int, java.lang.String, java.lang.Throwable):void");
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void b(String str, String str2, int i2, String str3, Throwable th) {
        boolean z;
        f8l q;
        if (!(str2 == null || (q = q()) == null)) {
            q.a(str2);
        }
        boolean z2 = true;
        if (!lce.d(1, i2) || !this.f) {
            z = false;
        } else {
            z = true;
        }
        if (z || lce.d(2, i2)) {
            p().e(str2, th, new h(this, str, str3));
        }
        if (!lce.d(4, i2) || (!this.d && !this.e)) {
            z2 = false;
        }
        if (z2) {
            o().h(str2, th, new i(this, str, str3));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0033, code lost:
        if (r1 != false) goto L_0x0035;
     */
    @Override // com.oplus.aiunit.vision.ada
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(java.lang.String r5, java.lang.String r6, java.lang.Throwable r7, int r8, kotlin.jvm.functions.Function0 r9) {
        /*
            r4 = this;
            java.lang.String r0 = "msgBlock"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            if (r6 == 0) goto L_0x0010
            com.oplus.aiunit.vision.f8l r0 = r4.q()
            if (r0 == 0) goto L_0x0010
            r0.a(r6)
        L_0x0010:
            r0 = 1
            boolean r1 = com.oplus.aiunit.vision.lce.d(r0, r8)
            r2 = 0
            if (r1 == 0) goto L_0x001e
            boolean r1 = r4.f
            if (r1 == 0) goto L_0x001e
            r1 = r0
            goto L_0x001f
        L_0x001e:
            r1 = r2
        L_0x001f:
            if (r1 != 0) goto L_0x0035
            r1 = 2
            boolean r1 = com.oplus.aiunit.vision.lce.d(r1, r8)
            if (r1 == 0) goto L_0x0032
            boolean r1 = r4.d
            if (r1 != 0) goto L_0x0030
            boolean r1 = r4.e
            if (r1 == 0) goto L_0x0032
        L_0x0030:
            r1 = r0
            goto L_0x0033
        L_0x0032:
            r1 = r2
        L_0x0033:
            if (r1 == 0) goto L_0x0041
        L_0x0035:
            com.oplus.aiunit.vision.e0c r1 = r4.p()
            com.oplus.aiunit.vision.qa5 r3 = new com.oplus.aiunit.vision.qa5
            r3.<init>(r4, r5, r9)
            r1.a(r6, r7, r3)
        L_0x0041:
            r1 = 4
            boolean r8 = com.oplus.aiunit.vision.lce.d(r1, r8)
            if (r8 == 0) goto L_0x0051
            boolean r8 = r4.d
            if (r8 != 0) goto L_0x0052
            boolean r8 = r4.e
            if (r8 == 0) goto L_0x0051
            goto L_0x0052
        L_0x0051:
            r0 = r2
        L_0x0052:
            if (r0 == 0) goto L_0x0060
            com.oplus.aiunit.vision.du7 r8 = r4.o()
            com.oplus.aiunit.vision.ra5 r0 = new com.oplus.aiunit.vision.ra5
            r0.<init>(r4, r5, r9)
            r8.b(r6, r7, r0)
        L_0x0060:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pa5.c(java.lang.String, java.lang.String, java.lang.Throwable, int, kotlin.jvm.functions.Function0):void");
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void d(String str, String str2, Throwable th, int i2, Function0 function0) {
        boolean z;
        f8l q;
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (!(str2 == null || (q = q()) == null)) {
            q.a(str2);
        }
        boolean z2 = true;
        if (!lce.d(1, i2) || !this.f) {
            z = false;
        } else {
            z = true;
        }
        if (z || lce.d(2, i2)) {
            p().b(str2, th, new sa5(this, str, function0));
        }
        if (!lce.d(4, i2) || (!this.d && !this.e)) {
            z2 = false;
        }
        if (z2) {
            o().c(str2, th, new ta5(this, str, function0));
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void e() {
        this.g = true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003b, code lost:
        if (r2 != false) goto L_0x003d;
     */
    @Override // com.oplus.aiunit.vision.ada
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(java.lang.String r7, java.lang.Throwable r8, kotlin.jvm.functions.Function0 r9) {
        /*
            r6 = this;
            java.lang.String r0 = "msgBlock"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r6.g
            if (r0 != 0) goto L_0x000a
            return
        L_0x000a:
            if (r7 == 0) goto L_0x0015
            com.oplus.aiunit.vision.f8l r0 = r6.q()
            if (r0 == 0) goto L_0x0015
            r0.a(r7)
        L_0x0015:
            r0 = 1
            r1 = 3
            boolean r2 = com.oplus.aiunit.vision.lce.d(r0, r1)
            r3 = 0
            if (r2 == 0) goto L_0x0024
            boolean r2 = r6.f
            if (r2 == 0) goto L_0x0024
            r2 = r0
            goto L_0x0025
        L_0x0024:
            r2 = r3
        L_0x0025:
            java.lang.String r4 = ""
            if (r2 != 0) goto L_0x003d
            r2 = 2
            boolean r2 = com.oplus.aiunit.vision.lce.d(r2, r1)
            if (r2 == 0) goto L_0x003a
            boolean r2 = r6.d
            if (r2 != 0) goto L_0x0038
            boolean r2 = r6.e
            if (r2 == 0) goto L_0x003a
        L_0x0038:
            r2 = r0
            goto L_0x003b
        L_0x003a:
            r2 = r3
        L_0x003b:
            if (r2 == 0) goto L_0x0049
        L_0x003d:
            com.oplus.aiunit.vision.e0c r2 = r6.p()
            com.oplus.aiunit.vision.ab5 r5 = new com.oplus.aiunit.vision.ab5
            r5.<init>(r6, r4, r9)
            r2.d(r7, r8, r5)
        L_0x0049:
            r2 = 4
            boolean r1 = com.oplus.aiunit.vision.lce.d(r2, r1)
            if (r1 == 0) goto L_0x0059
            boolean r1 = r6.d
            if (r1 != 0) goto L_0x005a
            boolean r1 = r6.e
            if (r1 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r0 = r3
        L_0x005a:
            if (r0 == 0) goto L_0x0068
            com.oplus.aiunit.vision.du7 r0 = r6.o()
            com.oplus.aiunit.vision.bb5 r1 = new com.oplus.aiunit.vision.bb5
            r1.<init>(r6, r4, r9)
            r0.g(r7, r8, r1)
        L_0x0068:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pa5.f(java.lang.String, java.lang.Throwable, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0033, code lost:
        if (r1 != false) goto L_0x0035;
     */
    @Override // com.oplus.aiunit.vision.ada
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(java.lang.String r5, java.lang.String r6, java.lang.Throwable r7, int r8, kotlin.jvm.functions.Function0 r9) {
        /*
            r4 = this;
            java.lang.String r0 = "msgBlock"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            if (r6 == 0) goto L_0x0010
            com.oplus.aiunit.vision.f8l r0 = r4.q()
            if (r0 == 0) goto L_0x0010
            r0.a(r6)
        L_0x0010:
            r0 = 1
            boolean r1 = com.oplus.aiunit.vision.lce.d(r0, r8)
            r2 = 0
            if (r1 == 0) goto L_0x001e
            boolean r1 = r4.f
            if (r1 == 0) goto L_0x001e
            r1 = r0
            goto L_0x001f
        L_0x001e:
            r1 = r2
        L_0x001f:
            if (r1 != 0) goto L_0x0035
            r1 = 2
            boolean r1 = com.oplus.aiunit.vision.lce.d(r1, r8)
            if (r1 == 0) goto L_0x0032
            boolean r1 = r4.d
            if (r1 != 0) goto L_0x0030
            boolean r1 = r4.e
            if (r1 == 0) goto L_0x0032
        L_0x0030:
            r1 = r0
            goto L_0x0033
        L_0x0032:
            r1 = r2
        L_0x0033:
            if (r1 == 0) goto L_0x0041
        L_0x0035:
            com.oplus.aiunit.vision.e0c r1 = r4.p()
            com.oplus.aiunit.vision.wa5 r3 = new com.oplus.aiunit.vision.wa5
            r3.<init>(r4, r5, r9)
            r1.e(r6, r7, r3)
        L_0x0041:
            r1 = 4
            boolean r8 = com.oplus.aiunit.vision.lce.d(r1, r8)
            if (r8 == 0) goto L_0x0051
            boolean r8 = r4.d
            if (r8 != 0) goto L_0x0052
            boolean r8 = r4.e
            if (r8 == 0) goto L_0x0051
            goto L_0x0052
        L_0x0051:
            r0 = r2
        L_0x0052:
            if (r0 == 0) goto L_0x0060
            com.oplus.aiunit.vision.du7 r8 = r4.o()
            com.oplus.aiunit.vision.xa5 r0 = new com.oplus.aiunit.vision.xa5
            r0.<init>(r4, r5, r9)
            r8.h(r6, r7, r0)
        L_0x0060:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pa5.g(java.lang.String, java.lang.String, java.lang.Throwable, int, kotlin.jvm.functions.Function0):void");
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void h(UserTraceConfigDto userTraceConfigDto) {
        oz9 oz9 = dy0.f3471a;
        if (oz9 != null) {
            oz9.a(userTraceConfigDto);
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void i(boolean z) {
        this.f = z;
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void j(boolean z) {
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void k(String str, String str2, int i2, String str3, Throwable th) {
        boolean z;
        f8l q;
        if (!(str2 == null || (q = q()) == null)) {
            q.a(str2);
        }
        boolean z2 = true;
        if (!lce.d(1, i2) || !this.f) {
            z = false;
        } else {
            z = true;
        }
        if (z || lce.d(2, i2)) {
            p().b(str2, th, new c(this, str, str3));
        }
        if (!lce.d(4, i2) || (!this.d && !this.e)) {
            z2 = false;
        }
        if (z2) {
            o().c(str2, th, new d(this, str, str3));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x002e, code lost:
        if (r1 != false) goto L_0x0030;
     */
    @Override // com.oplus.aiunit.vision.ada
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(java.lang.String r5, java.lang.String r6, int r7, java.lang.String r8, java.lang.Throwable r9) {
        /*
            r4 = this;
            if (r6 == 0) goto L_0x000b
            com.oplus.aiunit.vision.f8l r0 = r4.q()
            if (r0 == 0) goto L_0x000b
            r0.a(r6)
        L_0x000b:
            r0 = 1
            boolean r1 = com.oplus.aiunit.vision.lce.d(r0, r7)
            r2 = 0
            if (r1 == 0) goto L_0x0019
            boolean r1 = r4.f
            if (r1 == 0) goto L_0x0019
            r1 = r0
            goto L_0x001a
        L_0x0019:
            r1 = r2
        L_0x001a:
            if (r1 != 0) goto L_0x0030
            r1 = 2
            boolean r1 = com.oplus.aiunit.vision.lce.d(r1, r7)
            if (r1 == 0) goto L_0x002d
            boolean r1 = r4.d
            if (r1 != 0) goto L_0x002b
            boolean r1 = r4.e
            if (r1 == 0) goto L_0x002d
        L_0x002b:
            r1 = r0
            goto L_0x002e
        L_0x002d:
            r1 = r2
        L_0x002e:
            if (r1 == 0) goto L_0x003c
        L_0x0030:
            com.oplus.aiunit.vision.e0c r1 = r4.p()
            com.oplus.aiunit.vision.pa5$a r3 = new com.oplus.aiunit.vision.pa5$a
            r3.<init>(r4, r5, r8)
            r1.a(r6, r9, r3)
        L_0x003c:
            r1 = 4
            boolean r7 = com.oplus.aiunit.vision.lce.d(r1, r7)
            if (r7 == 0) goto L_0x004c
            boolean r7 = r4.d
            if (r7 != 0) goto L_0x004d
            boolean r7 = r4.e
            if (r7 == 0) goto L_0x004c
            goto L_0x004d
        L_0x004c:
            r0 = r2
        L_0x004d:
            if (r0 == 0) goto L_0x005b
            com.oplus.aiunit.vision.du7 r7 = r4.o()
            com.oplus.aiunit.vision.pa5$b r0 = new com.oplus.aiunit.vision.pa5$b
            r0.<init>(r4, r5, r8)
            r7.b(r6, r9, r0)
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pa5.l(java.lang.String, java.lang.String, int, java.lang.String, java.lang.Throwable):void");
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void m(String str, String str2, Throwable th, int i2, Function0 function0) {
        boolean z;
        f8l q;
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (!(str2 == null || (q = q()) == null)) {
            q.a(str2);
        }
        boolean z2 = true;
        if (!lce.d(1, i2) || !this.f) {
            z = false;
        } else {
            z = true;
        }
        if (z || lce.d(2, i2)) {
            p().e(str2, th, new cb5(this, str, function0));
        }
        if (!lce.d(4, i2) || (!this.d && !this.e)) {
            z2 = false;
        }
        if (z2) {
            o().h(str2, th, new db5(this, str, function0));
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void n(boolean z) {
        this.d = z;
    }

    public final du7 o() {
        return (du7) this.f8404a.getValue();
    }

    public final e0c p() {
        return (e0c) this.b.getValue();
    }

    public final f8l q() {
        return (f8l) this.c.getValue();
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void release() {
        f8l q = q();
        if (q != null) {
            q.d.cancel();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0036, code lost:
        if (r2 != false) goto L_0x0038;
     */
    @Override // com.oplus.aiunit.vision.ada
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v(java.lang.String r7, java.lang.String r8, java.lang.Throwable r9) {
        /*
            r6 = this;
            boolean r0 = r6.g
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            if (r7 == 0) goto L_0x0010
            com.oplus.aiunit.vision.f8l r0 = r6.q()
            if (r0 == 0) goto L_0x0010
            r0.a(r7)
        L_0x0010:
            r0 = 1
            r1 = 3
            boolean r2 = com.oplus.aiunit.vision.lce.d(r0, r1)
            r3 = 0
            if (r2 == 0) goto L_0x001f
            boolean r2 = r6.f
            if (r2 == 0) goto L_0x001f
            r2 = r0
            goto L_0x0020
        L_0x001f:
            r2 = r3
        L_0x0020:
            java.lang.String r4 = ""
            if (r2 != 0) goto L_0x0038
            r2 = 2
            boolean r2 = com.oplus.aiunit.vision.lce.d(r2, r1)
            if (r2 == 0) goto L_0x0035
            boolean r2 = r6.d
            if (r2 != 0) goto L_0x0033
            boolean r2 = r6.e
            if (r2 == 0) goto L_0x0035
        L_0x0033:
            r2 = r0
            goto L_0x0036
        L_0x0035:
            r2 = r3
        L_0x0036:
            if (r2 == 0) goto L_0x0044
        L_0x0038:
            com.oplus.aiunit.vision.e0c r2 = r6.p()
            com.oplus.aiunit.vision.ya5 r5 = new com.oplus.aiunit.vision.ya5
            r5.<init>(r6, r4, r8)
            r2.d(r7, r9, r5)
        L_0x0044:
            r2 = 4
            boolean r1 = com.oplus.aiunit.vision.lce.d(r2, r1)
            if (r1 == 0) goto L_0x0054
            boolean r1 = r6.d
            if (r1 != 0) goto L_0x0055
            boolean r1 = r6.e
            if (r1 == 0) goto L_0x0054
            goto L_0x0055
        L_0x0054:
            r0 = r3
        L_0x0055:
            if (r0 == 0) goto L_0x0063
            com.oplus.aiunit.vision.du7 r0 = r6.o()
            com.oplus.aiunit.vision.za5 r1 = new com.oplus.aiunit.vision.za5
            r1.<init>(r6, r4, r8)
            r0.g(r7, r9, r1)
        L_0x0063:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pa5.v(java.lang.String, java.lang.String, java.lang.Throwable):void");
    }
}
