package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EffectPattern;
import com.oplus.gallery.photoeditor.editingvvm.notification.NotificationSection;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection;
import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageContainerSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformStrategy.kt */
/* loaded from: classes10.dex */
public class jrm implements e9a {

    /* renamed from: a  reason: collision with root package name */
    public final int f6016a = R$id.strategy_transform;
    public final List<doj> b = CollectionsKt.listOf((Object[]) new doj[]{PageContainerSection.H, NotificationSection.s, OperatingSection.x, PreviewSection.e0, TransitionSection.y, TransformSection.g0});
    public final int c = R$string.picture3d_editor_text_rotate_clip;
    public final boolean d = true;
    public final boolean e = true;
    public final Lazy f = LazyKt.lazy(a.INSTANCE);

    /* compiled from: TransformStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<C0278a> {
        public static final a INSTANCE = new a();

        /* compiled from: TransformStrategy.kt */
        /* renamed from: com.oplus.aiunit.vision.jrm$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0278a implements u7a {
            /* JADX WARNING: Code restructure failed: missing block: B:9:0x003d, code lost:
                if (r5 >= ((java.lang.Number) com.oplus.aiunit.vision.kw6.j.getValue()).intValue()) goto L_0x003f;
             */
            @Override // com.oplus.aiunit.vision.u7a
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final android.graphics.Rect a(android.content.res.Resources r4, com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.b r5) {
                /*
                    r3 = this;
                    java.lang.String r3 = "resources"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
                    java.lang.String r3 = "appUiConfig"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                    boolean r3 = com.oplus.aiunit.vision.kw6.t(r5)
                    r0 = 0
                    if (r3 != 0) goto L_0x0018
                    int r1 = com.oplus.gallery.photoeditor.R$dimen.picture3d_preview_area_common_horizontal_margin
                    int r1 = r4.getDimensionPixelSize(r1)
                    goto L_0x0019
                L_0x0018:
                    r1 = r0
                L_0x0019:
                    com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Boolean> r2 = r5.i
                    T r2 = r2.f14056a
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    if (r2 == 0) goto L_0x003f
                    com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Integer> r5 = r5.b
                    T r5 = r5.f14056a
                    java.lang.Number r5 = (java.lang.Number) r5
                    int r5 = r5.intValue()
                    kotlin.Lazy r2 = com.oplus.aiunit.vision.kw6.f6492a
                    kotlin.Lazy r2 = com.oplus.aiunit.vision.kw6.j
                    java.lang.Object r2 = r2.getValue()
                    java.lang.Number r2 = (java.lang.Number) r2
                    int r2 = r2.intValue()
                    if (r5 < r2) goto L_0x0040
                L_0x003f:
                    r0 = 1
                L_0x0040:
                    if (r3 == 0) goto L_0x0049
                    int r5 = com.oplus.gallery.photoeditor.R$dimen.picture3d_editor_preview_margin_top_landscape
                    int r5 = r4.getDimensionPixelSize(r5)
                    goto L_0x004f
                L_0x0049:
                    int r5 = com.oplus.gallery.photoeditor.R$dimen.picture3d_editor_preview_margin_top
                    int r5 = r4.getDimensionPixelSize(r5)
                L_0x004f:
                    if (r0 == 0) goto L_0x005a
                    if (r3 == 0) goto L_0x005a
                    int r3 = com.oplus.gallery.photoeditor.R$dimen.picture3d_editor_preview_margin_bottom_landscape
                    int r3 = r4.getDimensionPixelSize(r3)
                    goto L_0x0069
                L_0x005a:
                    if (r3 != 0) goto L_0x0063
                    int r3 = com.oplus.gallery.photoeditor.R$dimen.picture3d_rotate_clip_toolbar_container_margin_top
                    int r3 = r4.getDimensionPixelSize(r3)
                    goto L_0x0069
                L_0x0063:
                    int r3 = com.oplus.gallery.photoeditor.R$dimen.picture3d_rotate_clip_toolbar_container_margin_top
                    int r3 = r4.getDimensionPixelSize(r3)
                L_0x0069:
                    android.graphics.Rect r4 = new android.graphics.Rect
                    r4.<init>(r1, r5, r1, r3)
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jrm.a.C0278a.a(android.content.res.Resources, com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b):android.graphics.Rect");
            }

            @Override // com.oplus.aiunit.vision.u7a
            public final boolean b(AppUiResponder.b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
                return true;
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0278a invoke() {
            return new C0278a();
        }
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean a() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean b() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean c() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int d() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public int e() {
        return this.f6016a;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int f() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean g() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean h() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean i() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean j() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public final List<doj> k() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean l() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean m() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int n() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public u7a o() {
        return (u7a) this.f.getValue();
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int p() {
        return R$string.picture3d_button_save;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final EffectPattern q() {
        return EffectPattern.MULTI_EFFECT_WITH_CONTEXT;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int r() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean s() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public int u() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final void t() {
    }
}
