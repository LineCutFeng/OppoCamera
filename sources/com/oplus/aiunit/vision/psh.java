package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.opengl.transform.Matrix;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class psh implements gs4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rsh f8680a;

    /* compiled from: PreviewAnimControllerImpl.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onContentAnimationEnd]";
        }
    }

    /* compiled from: PreviewAnimControllerImpl.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onContentAnimationStart]";
        }
    }

    /* compiled from: PreviewAnimControllerImpl.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Matrix $matrix;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Matrix matrix) {
            super(0);
            this.$matrix = matrix;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onContentAnimationUpdate] matrix=" + this.$matrix;
        }
    }

    public psh(rsh rsh) {
        this.f8680a = rsh;
    }

    @Override // com.oplus.aiunit.vision.gs4
    public final void a() {
        kg8.c("PreviewAnimControllerImpl", 3, b.INSTANCE);
        bd2.f(this.f8680a.w, Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.gs4
    public final void b() {
        kg8.c("PreviewAnimControllerImpl", 3, a.INSTANCE);
        bd2.f(this.f8680a.w, Boolean.FALSE);
    }

    @Override // com.oplus.aiunit.vision.gs4
    public final void c(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        kg8.c("PreviewAnimControllerImpl", 3, new c(matrix));
    }
}
