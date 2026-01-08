package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Rect;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairSection;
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

/* compiled from: AIRepairStrategy.kt */
/* loaded from: classes10.dex */
public abstract class rf extends qk1 {
    public final List<doj> c;
    public final boolean d = true;
    public final boolean e = true;
    public final boolean f = true;
    public final boolean g = true;
    public final Lazy h = LazyKt.lazy(new a(this));

    /* compiled from: AIRepairStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<C0432a> {
        final /* synthetic */ rf this$0;

        /* compiled from: AIRepairStrategy.kt */
        /* renamed from: com.oplus.aiunit.vision.rf$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0432a implements u7a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ rf f9436a;

            /* compiled from: AIRepairStrategy.kt */
            /* renamed from: com.oplus.aiunit.vision.rf$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0433a extends Lambda implements Function1<Integer, Integer> {
                final /* synthetic */ Resources $resources;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0433a(Resources resources) {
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

            public C0432a(rf rfVar) {
                this.f9436a = rfVar;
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
                int i5 = 0;
                if (bVar.g.f14056a == AppUiResponder.ScreenMode.LARGE) {
                    z = true;
                } else {
                    z = false;
                }
                C0433a aVar = new C0433a(resources);
                if (z) {
                    i3 = aVar.invoke((C0433a) Integer.valueOf(R$dimen.picture3d_editor_image_quality_enhance_preview_large_margin_top)).intValue();
                    i2 = aVar.invoke((C0433a) Integer.valueOf(R$dimen.picture3d_editor_image_quality_enhance_preview_large_margin_bottom)).intValue();
                    i = aVar.invoke((C0433a) Integer.valueOf(R$dimen.picture3d_editor_image_quality_enhance_preview_large_margin_end)).intValue();
                } else if (kw6.t(bVar)) {
                    i3 = aVar.invoke((C0433a) Integer.valueOf(R$dimen.picture3d_editor_image_quality_enhance_preview_landscape_margin_top)).intValue();
                    i2 = aVar.invoke((C0433a) Integer.valueOf(R$dimen.picture3d_editor_image_quality_enhance_preview_landscape_margin_bottom)).intValue();
                    i = aVar.invoke((C0433a) Integer.valueOf(R$dimen.picture3d_editor_image_quality_enhance_preview_landscape_margin_end)).intValue();
                } else {
                    rf rfVar = this.f9436a;
                    if (rfVar.e() == R$id.strategy_ai_deblur || rfVar.e() == R$id.strategy_specific_ai_deblur) {
                        i5 = aVar.invoke((C0433a) Integer.valueOf(R$dimen.picture3d_editor_image_quality_enhance_preview_margin_start)).intValue();
                        i4 = aVar.invoke((C0433a) Integer.valueOf(R$dimen.picture3d_editor_image_quality_enhance_preview_margin_end)).intValue();
                    } else {
                        i4 = 0;
                    }
                    i = i4;
                    i3 = aVar.invoke((C0433a) Integer.valueOf(R$dimen.picture3d_editor_image_quality_enhance_preview_margin_top)).intValue();
                    i2 = aVar.invoke((C0433a) Integer.valueOf(R$dimen.picture3d_editor_image_quality_enhance_preview_margin_bottom)).intValue();
                }
                return new Rect(i5, i3, i, i2);
            }

            @Override // com.oplus.aiunit.vision.u7a
            public final boolean b(AppUiResponder.b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
                return true;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rf rfVar) {
            super(0);
            this.this$0 = rfVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0432a invoke() {
            return new C0432a(this.this$0);
        }
    }

    public rf() {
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
        doj doj10 = AIRepairSection.y;
        this.c = CollectionsKt.listOf((Object[]) new doj[]{doj, doj3, doj5, doj7, doj9, AIRepairSection.y});
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean b() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final boolean c() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean g() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean h() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final boolean i() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public List<doj> k() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean m() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final u7a o() {
        return (u7a) this.h.getValue();
    }
}
