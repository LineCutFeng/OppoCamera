package com.coloros.gallery3d.app.sidepane;

import android.annotation.SuppressLint;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.coloros.gallery3d.C1084R$drawable;
import com.coloros.gallery3d.C1085R$id;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout;
import com.oplus.aiunit.vision.a21;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kma;
import com.oplus.aiunit.vision.lma;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.uikit.responsiveui.c;
import com.oplus.gallery.foundation.uikit.responsiveui.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SidePaneAccessor.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/coloros/gallery3d/app/sidepane/SidePaneAccessor;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/oplus/aiunit/vision/fma;", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes5.dex */
public final class SidePaneAccessor implements DefaultLifecycleObserver, fma {

    /* renamed from: a  reason: collision with root package name */
    public final SidePaneLayout f1287a;
    public final ImageView b;
    public final ComponentActivity c;
    public final Lazy d = LazyKt.lazy(b.INSTANCE);
    public final Lazy e;

    /* compiled from: SidePaneAccessor.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<C0068a> {
        final /* synthetic */ SidePaneAccessor this$0;

        /* compiled from: SidePaneAccessor.kt */
        /* renamed from: com.coloros.gallery3d.app.sidepane.SidePaneAccessor$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0068a implements c {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ SidePaneAccessor f1288a;

            public C0068a(SidePaneAccessor sidePaneAccessor) {
                this.f1288a = sidePaneAccessor;
            }

            @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
            public final void a(AppUiResponder.b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "uiConfig");
                SidePaneAccessor sidePaneAccessor = this.f1288a;
                sidePaneAccessor.getClass();
                kg8.e("SidePaneAccessor", "notifyAppConfigChanged", null);
                SidePaneLayout sidePaneLayout = sidePaneAccessor.f1287a;
                sidePaneLayout.getClass();
                Intrinsics.checkNotNullParameter(bVar, "uiConfig");
                if (bVar.f14055a.b() || bVar.b.b()) {
                    sidePaneLayout.n();
                    sidePaneLayout.post(new a21(sidePaneLayout, 2));
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SidePaneAccessor sidePaneAccessor) {
            super(0);
            this.this$0 = sidePaneAccessor;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0068a invoke() {
            return new C0068a(this.this$0);
        }
    }

    /* compiled from: SidePaneAccessor.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_side_pane", false, 6));
        }
    }

    public SidePaneAccessor(SidePaneLayout sidePaneLayout, ImageView imageView, ComponentActivity componentActivity) {
        d dVar;
        Intrinsics.checkNotNullParameter(sidePaneLayout, "sidePaneLayout");
        Intrinsics.checkNotNullParameter(imageView, "ivExpand");
        Intrinsics.checkNotNullParameter(componentActivity, "activity");
        this.f1287a = sidePaneLayout;
        this.b = imageView;
        this.c = componentActivity;
        Lazy lazy = LazyKt.lazy(new a(this));
        this.e = lazy;
        componentActivity.getLifecycle().addObserver(this);
        if (componentActivity instanceof d) {
            dVar = (d) componentActivity;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            dVar.w(componentActivity, (c) lazy.getValue());
        }
    }

    @Override // com.oplus.aiunit.vision.fma
    public final void b(kma kma) {
        Intrinsics.checkNotNullParameter(kma, "slideListener");
        this.f1287a.g(kma);
    }

    @Override // com.oplus.aiunit.vision.fma
    public final boolean c() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.fma
    public final int d() {
        return this.f1287a.getSidePaneSlideWidth();
    }

    @Override // com.oplus.aiunit.vision.fma
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void e(boolean z) {
        int i;
        ImageView imageView = this.b;
        if (!Intrinsics.areEqual(imageView.getTag(C1085R$id.tag_is_light), Boolean.valueOf(z))) {
            imageView.setTag(C1085R$id.tag_is_light, Boolean.valueOf(z));
            if (z) {
                i = C1084R$drawable.app_ic_side_pane_control;
            } else {
                i = C1084R$drawable.app_ic_side_pane_control_dark;
            }
            imageView.setImageResource(i);
        }
    }

    @Override // com.oplus.aiunit.vision.fma
    public final SidePaneState f() {
        return this.f1287a.getSidePaneState();
    }

    @Override // com.oplus.aiunit.vision.fma
    public final void g(lma lma) {
        Intrinsics.checkNotNullParameter(lma, "stateListener");
        this.f1287a.q(lma);
    }

    @Override // com.oplus.aiunit.vision.fma
    public final boolean h() {
        return this.f1287a.e;
    }

    @Override // com.oplus.aiunit.vision.fma
    public final void i(lma lma) {
        Intrinsics.checkNotNullParameter(lma, "stateListener");
        this.f1287a.h(lma);
    }

    @Override // com.oplus.aiunit.vision.fma
    public final void j(kma kma) {
        Intrinsics.checkNotNullParameter(kma, "slideListener");
        this.f1287a.p(kma);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        d dVar;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        super.onDestroy(lifecycleOwner);
        this.f1287a.o();
        ComponentActivity componentActivity = this.c;
        if (componentActivity instanceof d) {
            dVar = (d) componentActivity;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            dVar.l((c) this.e.getValue());
        }
    }
}
