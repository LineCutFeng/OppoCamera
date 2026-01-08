package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EffectPattern;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection;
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

/* compiled from: AiCompositionStrategy.kt */
/* loaded from: classes10.dex */
public class nz extends qk1 {
    public final List<doj> c;
    public final int d = R$id.strategy_ai_composition;
    public final int e = R$string.title_ai_composition;
    public final boolean f = true;
    public final boolean g = true;
    public final boolean h = true;
    public final EffectPattern i = EffectPattern.MULTI_EFFECT_WITH_CONTEXT;
    public final boolean j = true;
    public final int k = 1;
    public final Lazy l = LazyKt.lazy(b.INSTANCE);

    /* compiled from: AiCompositionStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends nz {
        public final int m = R$id.strategy_specific_ai_composition;

        @Override // com.oplus.aiunit.vision.nz, com.oplus.aiunit.vision.g7a
        public final int e() {
            return this.m;
        }

        @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.g7a
        public final int u() {
            return 0;
        }
    }

    /* compiled from: AiCompositionStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a> {
        public static final b INSTANCE = new b();

        /* compiled from: AiCompositionStrategy.kt */
        /* loaded from: classes10.dex */
        public static final class a implements u7a {

            /* compiled from: AiCompositionStrategy.kt */
            /* renamed from: com.oplus.aiunit.vision.nz$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0362a extends Lambda implements Function1<Integer, Integer> {
                final /* synthetic */ Resources $resources;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0362a(Resources resources) {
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
                int i;
                int i2;
                int i3;
                int i4;
                Intrinsics.checkNotNullParameter(resources, "resources");
                Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                boolean k = ogj.k(context);
                C0362a aVar = new C0362a(resources);
                boolean t = kw6.t(bVar);
                if (k) {
                    if (t) {
                        int i5 = R$dimen.photo_editor_ai_composition_preview_large_margin_horizontal_landscape;
                        i2 = aVar.invoke((C0362a) Integer.valueOf(i5)).intValue();
                        i3 = aVar.invoke((C0362a) Integer.valueOf(i5)).intValue();
                    } else {
                        int i6 = R$dimen.photo_editor_ai_composition_preview_large_margin_horizontal;
                        i2 = aVar.invoke((C0362a) Integer.valueOf(i6)).intValue();
                        i3 = aVar.invoke((C0362a) Integer.valueOf(i6)).intValue();
                    }
                    i = aVar.invoke((C0362a) Integer.valueOf(R$dimen.photo_editor_ai_composition_preview_large_margin_top)).intValue();
                    i4 = aVar.invoke((C0362a) Integer.valueOf(R$dimen.photo_editor_ai_composition_preview_large_margin_bottom)).intValue();
                } else if (t) {
                    i2 = aVar.invoke((C0362a) Integer.valueOf(R$dimen.photo_editor_ai_composition_preview_landscape_margin_left)).intValue();
                    i3 = aVar.invoke((C0362a) Integer.valueOf(R$dimen.photo_editor_ai_composition_preview_landscape_margin_right)).intValue();
                    i = aVar.invoke((C0362a) Integer.valueOf(R$dimen.photo_editor_ai_composition_preview_landscape_margin_top)).intValue();
                    i4 = aVar.invoke((C0362a) Integer.valueOf(R$dimen.photo_editor_ai_composition_preview_landscape_margin_bottom)).intValue();
                } else {
                    int i7 = R$dimen.photo_editor_ai_composition_preview_margin_horizontal;
                    i2 = aVar.invoke((C0362a) Integer.valueOf(i7)).intValue();
                    i3 = aVar.invoke((C0362a) Integer.valueOf(i7)).intValue();
                    i = aVar.invoke((C0362a) Integer.valueOf(R$dimen.photo_editor_ai_composition_preview_margin_top)).intValue();
                    i4 = aVar.invoke((C0362a) Integer.valueOf(R$dimen.photo_editor_ai_composition_preview_margin_bottom)).intValue();
                }
                return new Rect(i2, i, i3, i4);
            }

            @Override // com.oplus.aiunit.vision.u7a
            public final boolean b(AppUiResponder.b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
                return true;
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    public nz() {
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
        doj doj10 = AiCompositionSection.Q;
        this.c = CollectionsKt.listOf((Object[]) new doj[]{doj, doj3, doj5, doj7, doj9, AiCompositionSection.Q});
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean b() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final boolean c() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public int e() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int f() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean g() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean h() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final boolean j() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public final List<doj> k() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean m() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final u7a o() {
        return (u7a) this.l.getValue();
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final EffectPattern q() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final int r() {
        return this.k;
    }
}
