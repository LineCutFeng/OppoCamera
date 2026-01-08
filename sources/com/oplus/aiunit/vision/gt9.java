package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.hdrtransform.SupportMode;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import com.oplus.ocs.camera.hdrtransform.HdrTransform;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrTransformGpuImpl.kt */
/* loaded from: classes9.dex */
public final class gt9 extends zp1 {

    /* renamed from: a  reason: collision with root package name */
    public final SupportMode f4733a;
    public volatile boolean c;
    public volatile boolean d;
    public boolean f;
    public final Lazy b = LazyKt.lazy(b.INSTANCE);
    public final int e = 1;

    /* compiled from: HdrTransformGpuImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ gt9 this$0;

        /* compiled from: HdrTransformGpuImpl.kt */
        /* renamed from: com.oplus.aiunit.vision.gt9$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0217a extends Lambda implements Function0<String> {
            final /* synthetic */ gt9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0217a(gt9 gt9) {
                super(0);
                this.this$0 = gt9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[destroy], hasDestroyed=" + this.this$0.d;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gt9 gt9) {
            super(0);
            this.this$0 = gt9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (this.this$0.c) {
                boolean z = false;
                this.this$0.c = false;
                gt9 gt9 = this.this$0;
                if (((HdrTransform) gt9.b.getValue()).d() == 0) {
                    z = true;
                }
                gt9.d = z;
                kg8.c("HdrTransformGpuImpl", 3, new C0217a(this.this$0));
            }
        }
    }

    /* compiled from: HdrTransformGpuImpl.kt */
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

    /* compiled from: HdrTransformGpuImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ l1b $initParam;
        final /* synthetic */ gt9 this$0;

        /* compiled from: HdrTransformGpuImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ ht9 $initParameter;
            final /* synthetic */ gt9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(gt9 gt9, ht9 ht9) {
                super(0);
                this.this$0 = gt9;
                this.$initParameter = ht9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[init], hasInited=" + this.this$0.c + ", initParameter=" + this.$initParameter;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(gt9 gt9, l1b l1b) {
            super(0);
            this.this$0 = gt9;
            this.$initParam = l1b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (!this.this$0.c) {
                ht9 f = this.this$0.f(this.$initParam);
                gt9 gt9 = this.this$0;
                gt9.f = this.$initParam.c;
                gt9.c = ((HdrTransform) gt9.b.getValue()).f(f) == 0;
                kg8.c("HdrTransformGpuImpl", 3, new a(this.this$0, f));
            }
        }
    }

    /* compiled from: HdrTransformGpuImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ rqm $transformParam;
        final /* synthetic */ gt9 this$0;

        /* compiled from: HdrTransformGpuImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[process], it is not init success. please call <init> success first。";
            }
        }

        /* compiled from: HdrTransformGpuImpl.kt */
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
                return "[process], transformParam: " + this.$transformParam + ", processParams=" + this.$processParams;
            }
        }

        /* compiled from: HdrTransformGpuImpl.kt */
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
        public d(gt9 gt9, rqm rqm) {
            super(0);
            this.this$0 = gt9;
            this.$transformParam = rqm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object obj;
            if (!this.this$0.c || this.this$0.d) {
                kg8.H("HdrTransformGpuImpl", 3, a.INSTANCE);
                return Boolean.FALSE;
            }
            gt9 gt9 = this.this$0;
            if (gt9.f4733a == SupportMode.EDIT_DIRECTLY && gt9.f) {
                GLES20.glFinish();
            }
            kt9 kt9 = new kt9();
            gt9 gt92 = this.this$0;
            rqm rqm = this.$transformParam;
            gt92.c(rqm, kt9);
            Intrinsics.checkNotNullParameter(kt9, "<this>");
            Intrinsics.checkNotNullParameter(rqm, "transformParam");
            ypm<?> ypm = rqm.f9584a;
            Intrinsics.checkNotNull(ypm, "null cannot be cast to non-null type com.oplus.gallery.foundation.hdrtransform.data.TransformGpuData");
            hqm hqm = (hqm) ypm;
            i89 i89 = (i89) hqm.f12664a;
            kt9.c = i89.f5388a;
            kt9.f = i89.b;
            kt9.g = i89.c;
            kt9.h = i89.d;
            i89 i892 = (i89) hqm.b;
            kt9.d = i892.f5388a;
            ri8 ri8 = hqm.c;
            kt9.e = ri8.f5388a;
            kt9.k = i89.e;
            kt9.l = i892.e;
            kt9.m = ri8.e;
            kg8.c("HdrTransformGpuImpl", 3, new b(this.$transformParam, kt9));
            gt9 gt93 = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Boolean.valueOf(((HdrTransform) gt93.b.getValue()).h(kt9) == 0));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                kg8.m("HdrTransformGpuImpl", 3, r4, c.INSTANCE);
            }
            obj = Boolean.FALSE;
            if (Result.m105isFailureimpl(obj)) {
            }
            boolean booleanValue = ((Boolean) obj).booleanValue();
            ypm<?> ypm2 = this.$transformParam.f9584a;
            Intrinsics.checkNotNull(ypm2, "null cannot be cast to non-null type com.oplus.gallery.foundation.hdrtransform.data.TransformGpuData");
            ri8 ri82 = ((hqm) ypm2).c;
            this.this$0.getClass();
            float[] fArr = new float[3];
            for (int i = 0; i < 3; i++) {
                fArr[i] = 1.0f;
            }
            float[] fArr2 = new float[3];
            for (int i2 = 0; i2 < 3; i2++) {
                fArr2[i2] = 4.9261084f;
            }
            float[] fArr3 = new float[3];
            for (int i3 = 0; i3 < 3; i3++) {
                fArr3[i3] = 1.0f;
            }
            float[] fArr4 = new float[3];
            for (int i4 = 0; i4 < 3; i4++) {
                fArr4[i4] = 0.0f;
            }
            float[] fArr5 = new float[3];
            for (int i5 = 0; i5 < 3; i5++) {
                fArr5[i5] = 0.0f;
            }
            UHdrMetadataPack uHdrMetadataPack = new UHdrMetadataPack(new UltraHdrInfo(fArr, fArr2, fArr3, fArr4, fArr5, 1.0f, 4.9261084f, -1.0f, 0, 0));
            ri82.getClass();
            Intrinsics.checkNotNullParameter(uHdrMetadataPack, "<set-?>");
            ri82.f = uHdrMetadataPack;
            return Boolean.valueOf(booleanValue);
        }
    }

    public gt9(SupportMode supportMode) {
        Intrinsics.checkNotNullParameter(supportMode, "supportMode");
        this.f4733a = supportMode;
    }

    @Override // com.oplus.aiunit.vision.wba
    public final void a(l1b l1b) {
        Intrinsics.checkNotNullParameter(l1b, "initParam");
        qi8.b("HdrTransformGpuImpl.init", new c(this, l1b));
    }

    @Override // com.oplus.aiunit.vision.wba
    public final boolean b(rqm rqm) {
        Intrinsics.checkNotNullParameter(rqm, "transformParam");
        return ((Boolean) qi8.b("HdrTransformGpuImpl.process", new d(this, rqm))).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.zp1
    public final int d() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.wba
    public final void destroy() {
        qi8.b("HdrTransformGpuImpl.destroy", new a(this));
    }

    @Override // com.oplus.aiunit.vision.zp1
    public final int e() {
        return this.e;
    }
}
