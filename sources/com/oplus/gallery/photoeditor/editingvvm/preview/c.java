package com.oplus.gallery.photoeditor.editingvvm.preview;

import android.graphics.RectF;
import com.oplus.aiunit.vision.wx0;
import com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewAnimationCommand.kt */
/* loaded from: classes10.dex */
public abstract class c {

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class a extends c {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14984a = new a();
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class b extends c {

        /* renamed from: a  reason: collision with root package name */
        public final float f14985a;
        public final float b;
        public final float c;

        public b(float f, float f2, float f3) {
            this.f14985a = f;
            this.b = f2;
            this.c = f3;
        }
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.preview.c$c  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0956c extends c {

        /* renamed from: a  reason: collision with root package name */
        public final float f14986a;
        public final float b;

        public C0956c(float f, float f2) {
            this.f14986a = f;
            this.b = f2;
        }
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class d extends c {

        /* renamed from: a  reason: collision with root package name */
        public static final d f14987a = new d();
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class e extends c {

        /* renamed from: a  reason: collision with root package name */
        public static final e f14988a = new e();
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class f extends c {

        /* renamed from: a  reason: collision with root package name */
        public static final f f14989a = new f();
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class g extends c {

        /* renamed from: a  reason: collision with root package name */
        public final float f14990a;
        public final float b;

        public g(float f, float f2) {
            this.f14990a = f;
            this.b = f2;
        }
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class h extends c {

        /* renamed from: a  reason: collision with root package name */
        public static final h f14991a = new h();
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class i extends c {

        /* renamed from: a  reason: collision with root package name */
        public final float f14992a;
        public final float b;
        public final float c;

        public i(float f, float f2, float f3) {
            this.f14992a = f;
            this.b = f2;
            this.c = f3;
        }
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class j extends c {

        /* renamed from: a  reason: collision with root package name */
        public final RectF f14993a;

        public j(RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "clipRect");
            this.f14993a = rectF;
        }
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class k extends c {

        /* renamed from: a  reason: collision with root package name */
        public final Matrix f14994a;

        public k(CompoundMatrixProxy compoundMatrixProxy) {
            Intrinsics.checkNotNullParameter(compoundMatrixProxy, "transformMatrix");
            this.f14994a = compoundMatrixProxy;
        }
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class l extends c {

        /* renamed from: a  reason: collision with root package name */
        public final wx0 f14995a;

        public l(wx0 wx0) {
            Intrinsics.checkNotNullParameter(wx0, "strategy");
            this.f14995a = wx0;
        }
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class m extends c {

        /* renamed from: a  reason: collision with root package name */
        public final RectF f14996a;

        public m(RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "displayRect");
            this.f14996a = rectF;
        }
    }

    /* compiled from: PreviewAnimationCommand.kt */
    /* loaded from: classes10.dex */
    public static final class n extends c {

        /* renamed from: a  reason: collision with root package name */
        public static final n f14997a = new n();
    }
}
