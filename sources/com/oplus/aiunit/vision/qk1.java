package com.oplus.aiunit.vision;

import android.content.res.Resources;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EffectPattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseAIStrategy.kt */
/* loaded from: classes10.dex */
public abstract class qk1 implements e9a {

    /* renamed from: a  reason: collision with root package name */
    public final int f9028a;
    public final Lazy b;

    /* compiled from: BaseAIStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<C0414a> {
        public static final a INSTANCE = new a();

        /* compiled from: BaseAIStrategy.kt */
        /* renamed from: com.oplus.aiunit.vision.qk1$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0414a implements u7a {

            /* compiled from: BaseAIStrategy.kt */
            /* renamed from: com.oplus.aiunit.vision.qk1$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0415a extends Lambda implements Function1<Integer, Integer> {
                final /* synthetic */ Resources $resources;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0415a(Resources resources) {
                    super(1);
                    this.$resources = resources;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Integer invoke(int i) {
                    return Integer.valueOf(this.$resources.getDimensionPixelSize(i));
                }
            }

            /* JADX WARNING: Removed duplicated region for block: B:13:0x002e  */
            /* JADX WARNING: Removed duplicated region for block: B:14:0x0060  */
            @Override // com.oplus.aiunit.vision.u7a
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final android.graphics.Rect a(android.content.res.Resources r5, com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.b r6) {
                /*
                    r4 = this;
                    java.lang.String r4 = "resources"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
                    java.lang.String r4 = "appUiConfig"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
                    com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$ScreenMode> r4 = r6.g
                    T r4 = r4.f14056a
                    com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$ScreenMode r0 = com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.ScreenMode.LARGE
                    r1 = 0
                    if (r4 != r0) goto L_0x0026
                    android.content.Context r4 = com.oplus.aiunit.vision.zt4.f13129a
                    if (r4 == 0) goto L_0x0018
                    goto L_0x001e
                L_0x0018:
                    java.lang.String r4 = "context"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
                    r4 = 0
                L_0x001e:
                    boolean r4 = com.oplus.aiunit.vision.ogj.j(r4)
                    if (r4 == 0) goto L_0x0026
                    r4 = 1
                    goto L_0x0027
                L_0x0026:
                    r4 = r1
                L_0x0027:
                    com.oplus.aiunit.vision.qk1$a$a$a r0 = new com.oplus.aiunit.vision.qk1$a$a$a
                    r0.<init>(r5)
                    if (r4 == 0) goto L_0x0060
                    int r4 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_24_dp
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                    java.lang.Object r4 = r0.invoke(r4)
                    java.lang.Number r4 = (java.lang.Number) r4
                    int r4 = r4.intValue()
                    int r5 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_40_dp
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                    java.lang.Object r5 = r0.invoke(r5)
                    java.lang.Number r5 = (java.lang.Number) r5
                    int r5 = r5.intValue()
                    int r6 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_negative_12_dp
                    java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                    java.lang.Object r6 = r0.invoke(r6)
                    java.lang.Number r6 = (java.lang.Number) r6
                    int r6 = r6.intValue()
                    goto L_0x00f5
                L_0x0060:
                    boolean r4 = com.oplus.aiunit.vision.kw6.t(r6)
                    if (r4 == 0) goto L_0x00b4
                    com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm$a r4 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.Companion
                    r4.getClass()
                    com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm r4 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.a.a(r6)
                    com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm r2 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.TABLET_LANDSCAPE
                    if (r4 != r2) goto L_0x0076
                    int r4 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_40_dp
                    goto L_0x008f
                L_0x0076:
                    android.graphics.Rect r4 = com.oplus.aiunit.vision.ogj.f8043a
                    com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Integer> r4 = r6.b
                    T r4 = r4.f14056a
                    java.lang.Number r4 = (java.lang.Number) r4
                    int r4 = r4.intValue()
                    int r4 = com.oplus.aiunit.vision.ogj.q(r4)
                    r6 = 600(0x258, float:8.41E-43)
                    if (r4 < r6) goto L_0x008d
                    int r4 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_24_dp
                    goto L_0x008f
                L_0x008d:
                    int r4 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_12_dp
                L_0x008f:
                    int r4 = r5.getDimensionPixelOffset(r4)
                    int r5 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_40_dp
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                    java.lang.Object r5 = r0.invoke(r5)
                    java.lang.Number r5 = (java.lang.Number) r5
                    int r5 = r5.intValue()
                    int r6 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_negative_12_dp
                    java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                    java.lang.Object r6 = r0.invoke(r6)
                    java.lang.Number r6 = (java.lang.Number) r6
                    int r6 = r6.intValue()
                    goto L_0x00f5
                L_0x00b4:
                    int r4 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_24_dp
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
                    java.lang.Object r5 = r0.invoke(r5)
                    java.lang.Number r5 = (java.lang.Number) r5
                    int r1 = r5.intValue()
                    int r5 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_74_dp
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                    java.lang.Object r5 = r0.invoke(r5)
                    java.lang.Number r5 = (java.lang.Number) r5
                    int r5 = r5.intValue()
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                    java.lang.Object r4 = r0.invoke(r4)
                    java.lang.Number r4 = (java.lang.Number) r4
                    int r6 = r4.intValue()
                    int r4 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_4_dp
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                    java.lang.Object r4 = r0.invoke(r4)
                    java.lang.Number r4 = (java.lang.Number) r4
                    int r4 = r4.intValue()
                    r3 = r5
                    r5 = r4
                    r4 = r3
                L_0x00f5:
                    android.graphics.Rect r0 = new android.graphics.Rect
                    r0.<init>(r1, r4, r6, r5)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qk1.a.C0414a.a(android.content.res.Resources, com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b):android.graphics.Rect");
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
        public final C0414a invoke() {
            return new C0414a();
        }
    }

    public qk1() {
        int i;
        if (h96.b.getValue().booleanValue()) {
            i = 2;
        } else {
            i = 1;
        }
        this.f9028a = i;
        this.b = LazyKt.lazy(a.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean a() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public boolean c() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int d() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public boolean i() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public boolean j() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public boolean l() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int n() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public u7a o() {
        return (u7a) this.b.getValue();
    }

    @Override // com.oplus.aiunit.vision.e9a
    public int p() {
        return R$string.picture3d_button_save;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public EffectPattern q() {
        return EffectPattern.SINGLE_EFFECT;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public int r() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean s() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public int u() {
        return this.f9028a;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final void t() {
    }
}
