package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Rect;
import com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EffectPattern;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;
import com.oplus.gallery.photoeditor.editingvvm.notification.NotificationSection;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection;
import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageContainerSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateStrategy.kt */
/* loaded from: classes10.dex */
public class nb extends qk1 {
    public final List<doj> d;
    public final int c = R$id.strategy_ai_eliminate;
    public final int e = R$string.picture3d_editor_text_eliminate_aigc;
    public final boolean f = true;
    public final boolean g = true;
    public final boolean h = true;
    public final boolean i = true;
    public final boolean j = true;
    public final EffectPattern k = EffectPattern.MULTI_EFFECT_WITH_CONTEXT;
    public final Lazy l = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AIEliminateStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<C0349a> {
        public static final a INSTANCE = new a();

        /* compiled from: AIEliminateStrategy.kt */
        /* renamed from: com.oplus.aiunit.vision.nb$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0349a implements u7a {

            /* compiled from: AIEliminateStrategy.kt */
            /* renamed from: com.oplus.aiunit.vision.nb$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0350a extends Lambda implements Function1<Integer, Integer> {
                final /* synthetic */ Resources $resources;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0350a(Resources resources) {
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

            @Override // com.oplus.aiunit.vision.u7a
            public final Rect a(Resources resources, AppUiResponder.b bVar) {
                boolean z;
                int i;
                int i2;
                int i3;
                int i4;
                Intrinsics.checkNotNullParameter(resources, "resources");
                Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
                if (bVar.g.f14056a == AppUiResponder.ScreenMode.LARGE) {
                    z = true;
                } else {
                    z = false;
                }
                C0350a aVar = new C0350a(resources);
                if (z) {
                    i3 = aVar.invoke((C0350a) Integer.valueOf(R$dimen.photo_editor_margin_24_dp)).intValue();
                    i2 = aVar.invoke((C0350a) Integer.valueOf(R$dimen.photo_editor_margin_40_dp)).intValue();
                    i = aVar.invoke((C0350a) Integer.valueOf(R$dimen.photo_editor_margin_negative_12_dp)).intValue();
                } else if (kw6.t(bVar)) {
                    WindowSizeForm.Companion.getClass();
                    if (WindowSizeForm.a.a(bVar) == WindowSizeForm.TABLET_LANDSCAPE) {
                        i4 = R$dimen.photo_editor_margin_40_dp;
                    } else {
                        Rect rect = ogj.f8043a;
                        if (ogj.q(bVar.b.f14056a.intValue()) >= 600) {
                            i4 = R$dimen.photo_editor_margin_24_dp;
                        } else {
                            i4 = R$dimen.photo_editor_margin_12_dp;
                        }
                    }
                    i3 = resources.getDimensionPixelOffset(i4);
                    i2 = aVar.invoke((C0350a) Integer.valueOf(R$dimen.photo_editor_margin_40_dp)).intValue();
                    i = aVar.invoke((C0350a) Integer.valueOf(R$dimen.photo_editor_margin_negative_12_dp)).intValue();
                } else {
                    i3 = 0;
                    i2 = 0;
                    i = 0;
                }
                return new Rect(0, i3, i, i2);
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
        public final C0349a invoke() {
            return new C0349a();
        }
    }

    public nb() {
        int i = PageContainerSection.F;
        doj doj = PageContainerSection.H;
        doj doj2 = NotificationSection.s;
        doj doj3 = NotificationSection.s;
        doj doj4 = OperatingSection.x;
        doj doj5 = OperatingSection.x;
        doj doj6 = PreviewSection.e0;
        doj doj7 = PreviewSection.e0;
        doj doj8 = TransitionSection.y;
        doj doj9 = TransitionSection.y;
        doj doj10 = EliminateSection.g0;
        this.d = CollectionsKt.listOf((Object[]) new doj[]{doj, doj3, doj5, doj7, doj9, EliminateSection.g0});
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean b() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public int e() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int f() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean g() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean h() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final boolean i() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public List<doj> k() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean m() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final u7a o() {
        return (u7a) this.l.getValue();
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final EffectPattern q() {
        return this.k;
    }
}
