package com.oplus.aiunit.vision;

import com.oplus.log.ISimpleLog;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OldLogger.kt */
@SourceDebugExtension({"SMAP\nOldLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n1#2:327\n*E\n"})
/* loaded from: classes9.dex */
public final class awd implements ada {
    public boolean c;
    public boolean d;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f2122a = LazyKt.lazy(d.INSTANCE);
    public final Lazy b = LazyKt.lazy(new e(this));
    public boolean e = bi8.b0();

    /* compiled from: OldLogger.kt */
    @SourceDebugExtension({"SMAP\nOldLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger$d$2\n+ 2 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n319#2:327\n1#3:328\n*S KotlinDebug\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger$d$2\n*L\n150#1:327\n150#1:328\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ String $msg;
        final /* synthetic */ awd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(awd awd, String str, String str2) {
            super(0);
            this.this$0 = awd;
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

    /* compiled from: OldLogger.kt */
    @SourceDebugExtension({"SMAP\nOldLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger$e$2\n+ 2 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n319#2:327\n1#3:328\n*S KotlinDebug\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger$e$2\n*L\n259#1:327\n259#1:328\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ String $msg;
        final /* synthetic */ awd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(awd awd, String str, String str2) {
            super(0);
            this.this$0 = awd;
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

    /* compiled from: OldLogger.kt */
    @SourceDebugExtension({"SMAP\nOldLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger$e$3\n+ 2 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n319#2:327\n1#3:328\n*S KotlinDebug\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger$e$3\n*L\n260#1:327\n260#1:328\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ String $msg;
        final /* synthetic */ awd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(awd awd, String str, String str2) {
            super(0);
            this.this$0 = awd;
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

    /* compiled from: OldLogger.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<e0c> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final e0c invoke() {
            return new e0c();
        }
    }

    /* compiled from: OldLogger.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<f8l> {
        final /* synthetic */ awd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(awd awd) {
            super(0);
            this.this$0 = awd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final f8l invoke() {
            return null;
        }
    }

    /* compiled from: OldLogger.kt */
    @SourceDebugExtension({"SMAP\nOldLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger$w$2\n+ 2 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n319#2:327\n1#3:328\n*S KotlinDebug\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger$w$2\n*L\n223#1:327\n223#1:328\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ String $msg;
        final /* synthetic */ awd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(awd awd, String str, String str2) {
            super(0);
            this.this$0 = awd;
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

    /* compiled from: OldLogger.kt */
    @SourceDebugExtension({"SMAP\nOldLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger$w$3\n+ 2 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n319#2:327\n1#3:328\n*S KotlinDebug\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger$w$3\n*L\n224#1:327\n224#1:328\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ String $moduleName;
        final /* synthetic */ String $msg;
        final /* synthetic */ awd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(awd awd, String str, String str2) {
            super(0);
            this.this$0 = awd;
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

    @Override // com.oplus.aiunit.vision.ada
    public final void a(String str, int i, String str2, Throwable th) {
        f8l p;
        if (!(str == null || (p = p()) == null)) {
            p.a(str);
        }
        o().c(str, th, new ewd(this, "", str2));
        oz9 oz9 = dy0.f3471a;
        if (oz9 != null) {
            fwd fwd = new fwd(this, "", str2);
            Intrinsics.checkNotNullParameter(fwd, "msgBlock");
            if (oz9.f8281a) {
                String a2 = ael.a(th, fwd);
                ISimpleLog iSimpleLog = oz9.c;
                if (iSimpleLog != null) {
                    iSimpleLog.i(str, a2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void b(String str, String str2, int i, String str3, Throwable th) {
        f8l p;
        if (!(str2 == null || (p = p()) == null)) {
            p.a(str2);
        }
        o().e(str2, th, new f(this, str, str3));
        oz9 oz9 = dy0.f3471a;
        if (oz9 != null) {
            g gVar = new g(this, str, str3);
            Intrinsics.checkNotNullParameter(gVar, "msgBlock");
            if (oz9.f8281a) {
                String a2 = ael.a(th, gVar);
                ISimpleLog iSimpleLog = oz9.c;
                if (iSimpleLog != null) {
                    iSimpleLog.w(str2, a2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void c(String str, String str2, Throwable th, int i, Function0 function0) {
        f8l p;
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (q()) {
            if (!(str2 == null || (p = p()) == null)) {
                p.a(str2);
            }
            o().a(str2, th, new bwd(this, str, function0));
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void d(String str, String str2, Throwable th, int i, Function0 function0) {
        f8l p;
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (!(str2 == null || (p = p()) == null)) {
            p.a(str2);
        }
        o().b(str2, th, new cwd(this, str, function0));
        oz9 oz9 = dy0.f3471a;
        if (oz9 != null) {
            dwd dwd = new dwd(this, str, function0);
            Intrinsics.checkNotNullParameter(dwd, "msgBlock");
            if (oz9.f8281a) {
                String a2 = ael.a(th, dwd);
                ISimpleLog iSimpleLog = oz9.c;
                if (iSimpleLog != null) {
                    iSimpleLog.e(str2, a2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void e() {
        this.e = true;
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void f(String str, Throwable th, Function0 function0) {
        f8l p;
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (this.e && q()) {
            if (!(str == null || (p = p()) == null)) {
                p.a(str);
            }
            o().d(str, th, new jwd(this, "", function0));
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void g(String str, String str2, Throwable th, int i, Function0 function0) {
        f8l p;
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (!(str2 == null || (p = p()) == null)) {
            p.a(str2);
        }
        o().c(str2, th, new gwd(this, str, function0));
        oz9 oz9 = dy0.f3471a;
        if (oz9 != null) {
            hwd hwd = new hwd(this, str, function0);
            Intrinsics.checkNotNullParameter(hwd, "msgBlock");
            if (oz9.f8281a) {
                String a2 = ael.a(th, hwd);
                ISimpleLog iSimpleLog = oz9.c;
                if (iSimpleLog != null) {
                    iSimpleLog.i(str2, a2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void h(UserTraceConfigDto userTraceConfigDto) {
        oz9 oz9 = dy0.f3471a;
        if (oz9 != null) {
            oz9.a(userTraceConfigDto);
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void j(boolean z) {
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void k(String str, String str2, int i, String str3, Throwable th) {
        f8l p;
        if (!(str2 == null || (p = p()) == null)) {
            p.a(str2);
        }
        o().b(str2, th, new b(this, str, str3));
        oz9 oz9 = dy0.f3471a;
        if (oz9 != null) {
            c cVar = new c(this, str, str3);
            Intrinsics.checkNotNullParameter(cVar, "msgBlock");
            if (oz9.f8281a) {
                String a2 = ael.a(th, cVar);
                ISimpleLog iSimpleLog = oz9.c;
                if (iSimpleLog != null) {
                    iSimpleLog.e(str2, a2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void l(String str, String str2, int i, String str3, Throwable th) {
        f8l p;
        if (q()) {
            if (!(str2 == null || (p = p()) == null)) {
                p.a(str2);
            }
            o().a(str2, th, new a(this, str, str3));
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void m(String str, String str2, Throwable th, int i, Function0 function0) {
        f8l p;
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (!(str2 == null || (p = p()) == null)) {
            p.a(str2);
        }
        o().e(str2, th, new kwd(this, str, function0));
        oz9 oz9 = dy0.f3471a;
        if (oz9 != null) {
            lwd lwd = new lwd(this, str, function0);
            Intrinsics.checkNotNullParameter(lwd, "msgBlock");
            if (oz9.f8281a) {
                String a2 = ael.a(th, lwd);
                ISimpleLog iSimpleLog = oz9.c;
                if (iSimpleLog != null) {
                    iSimpleLog.w(str2, a2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void n(boolean z) {
        this.d = z;
    }

    public final e0c o() {
        return (e0c) this.f2122a.getValue();
    }

    public final f8l p() {
        return (f8l) this.b.getValue();
    }

    public final boolean q() {
        if (this.d || this.c) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void release() {
        f8l p = p();
        if (p != null) {
            p.d.cancel();
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void v(String str, String str2, Throwable th) {
        f8l p;
        if (this.e && q()) {
            if (!(str == null || (p = p()) == null)) {
                p.a(str);
            }
            o().d(str, th, new iwd(this, "", str2));
        }
    }

    @Override // com.oplus.aiunit.vision.ada
    public final void i(boolean z) {
    }
}
