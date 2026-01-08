package com.oplus.aiunit.vision;

import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.jp2;
import com.oplus.gallery.cshot_page.ui.CShotFragment;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.photo_page.R$color;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$id;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Function;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotTopMenuDecoration.kt */
@ExperimentalUnsignedTypes
@SourceDebugExtension({"SMAP\nCShotTopMenuDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotTopMenuDecoration.kt\ncom/oplus/gallery/cshot_page/ui/section/menu/CShotTopMenuDecoration\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n162#2,8:160\n1#3:168\n*S KotlinDebug\n*F\n+ 1 CShotTopMenuDecoration.kt\ncom/oplus/gallery/cshot_page/ui/section/menu/CShotTopMenuDecoration\n*L\n76#1:160,8\n*E\n"})
/* loaded from: classes8.dex */
public final class or2 implements pia {

    /* renamed from: a  reason: collision with root package name */
    public final cla<CShotFragment, CShotViewModel> f8175a;
    public final j1h b;
    public final Function1<Integer, Unit> c;
    public COUIToolbar d;
    public jp2.a e;

    /* compiled from: CShotTopMenuDecoration.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f8176a;

        public a(pr2 pr2) {
            Intrinsics.checkNotNullParameter(pr2, "function");
            this.f8176a = pr2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f8176a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f8176a;
        }

        public final int hashCode() {
            return this.f8176a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f8176a.invoke(obj);
        }
    }

    public or2(cla cla, axf axf, pp2 pp2) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        Intrinsics.checkNotNullParameter(axf, "photoTopMenu");
        Intrinsics.checkNotNullParameter(pp2, "onItemClicked");
        this.f8175a = cla;
        this.b = axf;
        this.c = pp2;
        axf.b = this;
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void a(COUIToolbar cOUIToolbar) {
        int i;
        ViewGroup viewGroup;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(cOUIToolbar, "menuView");
        CShotFragment w1 = this.f8175a.w1();
        int i4 = 0;
        if (!w1.isLandscape() || w1.o1()) {
            i = 0;
        } else {
            i = w1.getResources().getDimensionPixelSize(R$dimen.photopage_cshot_top_menu_horizontal_padding_in_landscape_mode);
        }
        ViewParent parent = cOUIToolbar.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            if (w1.O0(true) != 0) {
                i2 = 0;
            } else {
                i2 = i;
            }
            if (w1.k1(true) == 0) {
                i4 = i;
            }
            if (w1.B3()) {
                i3 = cOUIToolbar.getResources().getDimensionPixelSize(R$dimen.photopage_cshot_top_menu_top_padding_default);
            } else {
                i3 = cOUIToolbar.getResources().getDimensionPixelSize(R$dimen.photopage_cshot_top_menu_top_padding_no_status_bar);
            }
            viewGroup.setPadding(i2, i3, i4, viewGroup.getPaddingBottom());
        }
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void b(COUIToolbar cOUIToolbar) {
        Intrinsics.checkNotNullParameter(cOUIToolbar, "menuView");
        this.d = cOUIToolbar;
        if (cOUIToolbar != null) {
            cOUIToolbar.setIsTitleCenterStyle(true);
        }
        cla<CShotFragment, CShotViewModel> cla = this.f8175a;
        cla.B0().X().e.observe(cla.w1(), new a(new pr2(this)));
        cOUIToolbar.setNavigationOnClickListener(new mm2(this, 3));
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void c(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        if (menuItem.getItemId() == R$id.action_cancel) {
            FragmentActivity activity = this.f8175a.w1().getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        this.c.invoke(Integer.valueOf(menuItem.getItemId()));
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void d(COUIToolbar cOUIToolbar) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(cOUIToolbar, "menuView");
        ViewParent parent = cOUIToolbar.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(R$color.photopage_cshot_background_color);
        }
        cOUIToolbar.setTitleTextColor(ResourcesCompat.getColor(cOUIToolbar.getResources(), R$color.photopage_cshot_actionbar_text_color, null));
    }

    @Override // com.oplus.aiunit.vision.pia
    public final List<Integer> h() {
        List<Integer> listOf;
        jp2.a aVar = this.e;
        if (aVar == null || (listOf = CollectionsKt.listOf(Integer.valueOf(aVar.c))) == null) {
            return CollectionsKt.emptyList();
        }
        return listOf;
    }

    public final void i(boolean z) {
        this.b.invalidateMenu();
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void e() {
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void f() {
    }

    @Override // com.oplus.aiunit.vision.pia
    public final void g() {
    }
}
