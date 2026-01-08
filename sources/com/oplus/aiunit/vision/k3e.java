package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Rect;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EffectPattern;
import com.oplus.gallery.photoeditor.editingvvm.notification.NotificationSection;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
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

/* compiled from: OliveStrategy.kt */
/* loaded from: classes10.dex */
public class k3e implements e9a {

    /* renamed from: a  reason: collision with root package name */
    public final int f6142a = R$id.strategy_olive;
    public final List<doj> b = CollectionsKt.listOf((Object[]) new doj[]{PageContainerSection.H, NotificationSection.s, OperatingSection.x, PreviewSection.e0, TransitionSection.y, OliveSection.j0});
    public final Lazy c = LazyKt.lazy(b.INSTANCE);
    public final int d = R$string.base_olive_title;
    public final boolean e = true;

    /* compiled from: OliveStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends k3e {
        public final int f = R$id.strategy_specific_olive_slow_motion;

        @Override // com.oplus.aiunit.vision.k3e, com.oplus.aiunit.vision.g7a
        public final int e() {
            return this.f;
        }

        @Override // com.oplus.aiunit.vision.k3e, com.oplus.aiunit.vision.g7a
        public final int u() {
            return 0;
        }
    }

    /* compiled from: OliveStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a> {
        public static final b INSTANCE = new b();

        /* compiled from: OliveStrategy.kt */
        /* loaded from: classes10.dex */
        public static final class a implements u7a {

            /* compiled from: OliveStrategy.kt */
            /* renamed from: com.oplus.aiunit.vision.k3e$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0282a extends Lambda implements Function1<Integer, Integer> {
                final /* synthetic */ Resources $resources;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0282a(Resources resources) {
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
                Intrinsics.checkNotNullParameter(resources, "resources");
                Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
                if (bVar.g.f14056a == AppUiResponder.ScreenMode.LARGE) {
                    z = true;
                } else {
                    z = false;
                }
                C0282a aVar = new C0282a(resources);
                if (z) {
                    i2 = aVar.invoke((C0282a) Integer.valueOf(R$dimen.photo_editor_margin_24_dp)).intValue();
                    i = aVar.invoke((C0282a) Integer.valueOf(R$dimen.photoeditorpage_olive_preview_large_margin_bottom)).intValue();
                } else {
                    i2 = 0;
                    i = 0;
                }
                return new Rect(0, i2, 0, i);
            }

            @Override // com.oplus.aiunit.vision.u7a
            public final boolean b(AppUiResponder.b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
                if (bVar.g.f14056a != AppUiResponder.ScreenMode.LARGE || bVar.h.f14056a.booleanValue() || bVar.i.f14056a.booleanValue()) {
                    return false;
                }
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
        return this.f6142a;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int f() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean g() {
        return this.e;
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
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int n() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final u7a o() {
        return (u7a) this.c.getValue();
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int p() {
        return com.oplus.gallery.photoeditor.R$string.picture3d_button_save;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final EffectPattern q() {
        return EffectPattern.SINGLE_EFFECT;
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
