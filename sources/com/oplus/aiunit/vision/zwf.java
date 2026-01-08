package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.isolatedlayer.PhotoIsolationFragment;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoIsolationBottomMenu.kt */
@SourceDebugExtension({"SMAP\nPhotoIsolationBottomMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoIsolationBottomMenu.kt\ncom/oplus/gallery/photo_page/ui/isolatedlayer/PhotoIsolationBottomMenu\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,350:1\n1#2:351\n262#3,2:352\n262#3,2:354\n*S KotlinDebug\n*F\n+ 1 PhotoIsolationBottomMenu.kt\ncom/oplus/gallery/photo_page/ui/isolatedlayer/PhotoIsolationBottomMenu\n*L\n164#1:352,2\n172#1:354,2\n*E\n"})
/* loaded from: classes9.dex */
public final class zwf implements v6f {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoIsolationFragment f13171a;
    public FrameLayout d;
    public int e;
    public dia b = null;
    public final rb2 c = new rb2();
    public final AtomicBoolean f = new AtomicBoolean(false);

    public zwf(PhotoIsolationFragment photoIsolationFragment) {
        Intrinsics.checkNotNullParameter(photoIsolationFragment, "fragment");
        this.f13171a = photoIsolationFragment;
    }

    @Override // com.oplus.aiunit.vision.v6f
    public final void a(dia dia) {
        this.b = dia;
    }

    public final FrameLayout b() {
        FrameLayout frameLayout;
        if (this.d == null) {
            View view = this.f13171a.getView();
            if (view != null) {
                frameLayout = (FrameLayout) view.findViewById(R$id.bottom_bar_container);
            } else {
                frameLayout = null;
            }
            this.d = frameLayout;
        }
        return this.d;
    }

    public final oa1<BottomNavigationView> c() {
        Context context = this.f13171a.getContext();
        if (context == null && (context = zt4.f13129a) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intrinsics.checkNotNull(context);
        oa1<BottomNavigationView> a2 = this.c.a(this.e, context);
        kg8.i("PhotoIsolationBottomMenu", new xwf(a2, this), 2);
        return a2;
    }

    @Override // com.oplus.aiunit.vision.v6f
    public final void hide() {
        FrameLayout b = b();
        if (b != null) {
            b.setVisibility(8);
        }
    }

    @Override // com.oplus.aiunit.vision.v6f
    public final void invalidateMenu() {
        boolean z;
        dia dia;
        dia dia2 = this.b;
        if (dia2 != null) {
            Integer valueOf = Integer.valueOf(dia2.f());
            if (valueOf.intValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                BottomNavigationView bottomNavigationView = c().e;
                if (!(bottomNavigationView == null || bottomNavigationView.d == intValue)) {
                    bottomNavigationView.inflateMenu(intValue);
                }
                if (this.e != intValue) {
                    this.e = intValue;
                }
                BottomNavigationView bottomNavigationView2 = c().e;
                if (!(bottomNavigationView2 == null || (dia = this.b) == null)) {
                    dia.g(bottomNavigationView2);
                }
                if (this.f.compareAndSet(false, true)) {
                    kg8.z("PhotoIsolationBottomMenu", null, new vwf(this));
                    c().b(new wwf(this));
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.v6f
    public final void show() {
        FrameLayout b = b();
        if (b != null) {
            b.setVisibility(0);
        }
    }
}
