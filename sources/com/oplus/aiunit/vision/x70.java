package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingSection;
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

/* compiled from: AiLightingStrategy.kt */
/* loaded from: classes10.dex */
public class x70 extends qk1 {
    public final int c = R$string.title_ai_lighting_v2;
    public final Lazy d = LazyKt.lazy(a.INSTANCE);
    public final boolean e = true;
    public final int f = R$id.strategy_ai_lighting;
    public final boolean g = true;
    public final List<doj> h;

    /* compiled from: AiLightingStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<C0545a> {
        public static final a INSTANCE = new a();

        /* compiled from: AiLightingStrategy.kt */
        /* renamed from: com.oplus.aiunit.vision.x70$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0545a implements u7a {

            /* renamed from: a  reason: collision with root package name */
            public final Rect f11999a = new Rect();

            /* compiled from: AiLightingStrategy.kt */
            /* renamed from: com.oplus.aiunit.vision.x70$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0546a extends Lambda implements Function1<Integer, Integer> {
                final /* synthetic */ Resources $resources;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0546a(Resources resources) {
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
                Intrinsics.checkNotNullParameter(resources, "resources");
                Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                boolean k = ogj.k(context);
                C0546a aVar = new C0546a(resources);
                boolean t = kw6.t(bVar);
                Rect rect = this.f11999a;
                if (k) {
                    rect.top = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_top_big)).intValue();
                    rect.bottom = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_bottom_big)).intValue();
                    if (t) {
                        rect.left = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_left_landscape)).intValue();
                        rect.right = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_right_landscape)).intValue();
                    } else {
                        rect.left = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_left_big)).intValue();
                        rect.right = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_right_big)).intValue();
                    }
                } else if (t) {
                    rect.left = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_left_landscape)).intValue();
                    rect.right = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_right_landscape)).intValue();
                    rect.top = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_top_landscape)).intValue();
                    rect.bottom = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_bottom_landscape)).intValue();
                } else {
                    rect.left = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_left_portrait)).intValue();
                    rect.right = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_right_portrait)).intValue();
                    rect.top = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_top_portrait)).intValue();
                    rect.bottom = aVar.invoke((C0546a) Integer.valueOf(R$dimen.photo_editor_ai_lighting_preview_margin_bottom_portrait)).intValue();
                }
                return rect;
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
        public final C0545a invoke() {
            return new C0545a();
        }
    }

    public x70() {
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
        doj doj10 = AiLightingSection.B;
        this.h = CollectionsKt.listOf((Object[]) new doj[]{doj, doj3, doj5, doj7, doj9, AiLightingSection.B});
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean b() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final boolean c() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public int e() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int f() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean g() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean h() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public List<doj> k() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean m() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final u7a o() {
        return (u7a) this.d.getValue();
    }
}
