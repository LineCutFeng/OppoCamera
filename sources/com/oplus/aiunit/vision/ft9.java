package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.hardware.HardwareBuffer;
import androidx.annotation.RequiresApi;
import com.oplus.gallery.foundation.hdrtransform.SupportMode;
import com.oplus.ocs.camera.hdrtransform.HdrTransform;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrTransformCpuImpl.kt */
/* loaded from: classes9.dex */
public final class ft9 extends zp1 {
    public volatile boolean b;
    public volatile boolean c;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f4273a = LazyKt.lazy(b.INSTANCE);
    public final int d = 1;

    /* compiled from: HdrTransformCpuImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ ft9 this$0;

        /* compiled from: HdrTransformCpuImpl.kt */
        /* renamed from: com.oplus.aiunit.vision.ft9$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0191a extends Lambda implements Function0<String> {
            final /* synthetic */ ft9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0191a(ft9 ft9) {
                super(0);
                this.this$0 = ft9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[destroy], hasDestroyed=" + this.this$0.c;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ft9 ft9) {
            super(0);
            this.this$0 = ft9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (this.this$0.b) {
                boolean z = false;
                this.this$0.b = false;
                ft9 ft9 = this.this$0;
                if (ft9.j(ft9).d() == 0) {
                    z = true;
                }
                ft9.c = z;
                kg8.c("HdrTransformCpuImpl", 3, new C0191a(this.this$0));
            }
        }
    }

    /* compiled from: HdrTransformCpuImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<HdrTransform> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HdrTransform invoke() {
            return new HdrTransform(false);
        }
    }

    /* compiled from: HdrTransformCpuImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ l1b $initParam;
        final /* synthetic */ ft9 this$0;

        /* compiled from: HdrTransformCpuImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ ht9 $initParameter;
            final /* synthetic */ ft9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ft9 ft9, ht9 ht9) {
                super(0);
                this.this$0 = ft9;
                this.$initParameter = ht9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[init], hasInited=" + this.this$0.b + ", initParameter=" + this.$initParameter;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ft9 ft9, l1b l1b) {
            super(0);
            this.this$0 = ft9;
            this.$initParam = l1b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (!this.this$0.b) {
                ht9 f = this.this$0.f(this.$initParam);
                this.this$0.getClass();
                boolean z = false;
                f.b = 0;
                ft9 ft9 = this.this$0;
                if (ft9.j(ft9).f(f) == 0) {
                    z = true;
                }
                ft9.b = z;
                kg8.c("HdrTransformCpuImpl", 3, new a(this.this$0, f));
            }
        }
    }

    /* compiled from: HdrTransformCpuImpl.kt */
    @SourceDebugExtension({"SMAP\nHdrTransformCpuImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrTransformCpuImpl.kt\ncom/oplus/gallery/foundation/hdrtransform/impl/HdrTransformCpuImpl$process$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ rqm $transformParam;
        final /* synthetic */ ft9 this$0;

        /* compiled from: HdrTransformCpuImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[process], before using the process, please ensure that the initialization has been successfully completed";
            }
        }

        /* compiled from: HdrTransformCpuImpl.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ kt9 $processParams;
            final /* synthetic */ rqm $transformParam;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(rqm rqm, kt9 kt9) {
                super(0);
                this.$transformParam = rqm;
                this.$processParams = kt9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[process], transformParam: " + this.$transformParam + ", processParams: " + this.$processParams;
            }
        }

        /* compiled from: HdrTransformCpuImpl.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "process: error. ";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ft9 ft9, rqm rqm) {
            super(0);
            this.this$0 = ft9;
            this.$transformParam = rqm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object obj;
            if (!this.this$0.b || this.this$0.c) {
                kg8.H("HdrTransformCpuImpl", 3, a.INSTANCE);
                return Boolean.FALSE;
            }
            kt9 kt9 = new kt9();
            ft9 ft9 = this.this$0;
            rqm rqm = this.$transformParam;
            ft9.c(rqm, kt9);
            ft9.k(rqm, kt9);
            kg8.c("HdrTransformCpuImpl", 3, new b(this.$transformParam, kt9));
            ft9 ft92 = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Boolean.valueOf(ft9.j(ft92).h(kt9) == 0));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.m("HdrTransformCpuImpl", 3, r3, c.INSTANCE);
            }
            obj = Boolean.FALSE;
            if (Result.m105isFailureimpl(obj)) {
            }
            boolean booleanValue = ((Boolean) obj).booleanValue();
            ypm<?> a2 = this.$transformParam.a();
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type com.oplus.gallery.foundation.hdrtransform.data.TransformCpuData");
            Gainmap gainmap = ((wpm) a2).c().getGainmap();
            if (gainmap != null) {
                ft9.g(this.this$0, gainmap);
            }
            return Boolean.valueOf(booleanValue);
        }
    }

    public ft9(SupportMode supportMode) {
        Intrinsics.checkNotNullParameter(supportMode, "supportMode");
    }

    public static final void g(ft9 ft9, Gainmap gainmap) {
        ft9.getClass();
        gainmap.setRatioMin(1.0f, 1.0f, 1.0f);
        gainmap.setRatioMax(4.9261084f, 4.9261084f, 4.9261084f);
        gainmap.setGamma(1.0f, 1.0f, 1.0f);
        gainmap.setEpsilonSdr(0.0f, 0.0f, 0.0f);
        gainmap.setEpsilonHdr(0.0f, 0.0f, 0.0f);
        gainmap.setMinDisplayRatioForHdrTransition(1.0f);
        gainmap.setDisplayRatioForFullHdr(4.9261084f);
        com.oplus.gallery.addon.graphics.a.c(gainmap, -1.0f);
    }

    public static final HdrTransform j(ft9 ft9) {
        return (HdrTransform) ft9.f4273a.getValue();
    }

    @Override // com.oplus.aiunit.vision.wba
    public final void a(l1b l1b) {
        Intrinsics.checkNotNullParameter(l1b, "initParam");
        qi8.b("HdrTransformCpuImpl.init", new c(this, l1b));
    }

    @Override // com.oplus.aiunit.vision.wba
    @SuppressLint({"NewApi"})
    public final boolean b(rqm rqm) {
        Intrinsics.checkNotNullParameter(rqm, "transformParam");
        return ((Boolean) qi8.b("HdrTransformCpuImpl.process", new d(this, rqm))).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.zp1
    public final int d() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.wba
    public final void destroy() {
        qi8.b("HdrTransformCpuImpl.destroy", new a(this));
    }

    @Override // com.oplus.aiunit.vision.zp1
    public final int e() {
        return 0;
    }

    @RequiresApi(34)
    public final void k(rqm rqm, kt9 kt9) {
        Bitmap.Config config;
        Bitmap gainmapContents;
        Bitmap gainmapContents2;
        Intrinsics.checkNotNullParameter(kt9, "<this>");
        Intrinsics.checkNotNullParameter(rqm, "transformParam");
        ypm<?> a2 = rqm.a();
        Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type com.oplus.gallery.foundation.hdrtransform.data.TransformCpuData");
        wpm wpm = (wpm) a2;
        kt9.K(wpm.b());
        kt9.M(wpm.c());
        if (wpm.b().getConfig() == Bitmap.Config.HARDWARE) {
            kt9.L(wpm.b().getHardwareBuffer());
        }
        if (wpm.c().getConfig() == Bitmap.Config.HARDWARE) {
            kt9.N(wpm.c().getHardwareBuffer());
        }
        Gainmap gainmap = wpm.c().getGainmap();
        HardwareBuffer hardwareBuffer = null;
        if (gainmap == null || (gainmapContents2 = gainmap.getGainmapContents()) == null) {
            config = null;
        } else {
            config = gainmapContents2.getConfig();
        }
        if (config == Bitmap.Config.HARDWARE) {
            Gainmap gainmap2 = wpm.c().getGainmap();
            if (!(gainmap2 == null || (gainmapContents = gainmap2.getGainmapContents()) == null)) {
                hardwareBuffer = gainmapContents.getHardwareBuffer();
            }
            kt9.O(hardwareBuffer);
        }
    }
}
