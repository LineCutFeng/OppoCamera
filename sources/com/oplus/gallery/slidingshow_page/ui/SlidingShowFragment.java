package com.oplus.gallery.slidingshow_page.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.luk;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.puk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.stk;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.utk;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.vtk;
import com.oplus.aiunit.vision.vuk;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wuk;
import com.oplus.aiunit.vision.xuk;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yim;
import com.oplus.aiunit.vision.ytk;
import com.oplus.aiunit.vision.yuk;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopagerindicator.PhotoPagerIndicator;
import com.oplus.gallery.slidingshow_page.R$id;
import com.oplus.gallery.slidingshow_page.R$layout;
import com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowViewModel;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SlidingShowFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/slidingshow_page/ui/SlidingShowFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "<init>", "()V", "slidingshow_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@ExperimentalUnsignedTypes
@w6j
@SourceDebugExtension({"SMAP\nSlidingShowFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingShowFragment.kt\ncom/oplus/gallery/slidingshow_page/ui/SlidingShowFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,155:1\n1#2:156\n1855#3,2:157\n1855#3,2:159\n1855#3,2:161\n1855#3,2:163\n*S KotlinDebug\n*F\n+ 1 SlidingShowFragment.kt\ncom/oplus/gallery/slidingshow_page/ui/SlidingShowFragment\n*L\n106#1:157,2\n125#1:159,2\n139#1:161,2\n153#1:163,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SlidingShowFragment extends TemplateFragment {
    public utk d0;
    public SlidingShowViewModel e0;
    public PhotoPager f0;
    public final stk g0;
    public final List<puk> h0;

    /* compiled from: SlidingShowFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ SlidingShowFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SlidingShowFragment slidingShowFragment) {
            super(1);
            this.this$0 = slidingShowFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            SlidingShowFragment slidingShowFragment = this.this$0;
            Intrinsics.checkNotNull(num);
            int intValue = num.intValue();
            for (puk puk : slidingShowFragment.h0) {
                sum.a("[onFocusChanged] focus: ", intValue, puk.b(), null);
            }
        }
    }

    /* compiled from: SlidingShowFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends n58 {
        public final /* synthetic */ SlidingShowFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SlidingShowFragment slidingShowFragment) {
            super(slidingShowFragment);
            this.b = slidingShowFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            if (z) {
                SlidingShowFragment slidingShowFragment = this.b;
                slidingShowFragment.q(false);
                slidingShowFragment.y(0);
            }
        }
    }

    /* compiled from: SlidingShowFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15513a;

        public c(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "function");
            this.f15513a = aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15513a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15513a;
        }

        public final int hashCode() {
            return this.f15513a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15513a.invoke(obj);
        }
    }

    public SlidingShowFragment() {
        luk luk = new luk();
        stk stk = new stk();
        this.g0 = stk;
        this.h0 = CollectionsKt.listOf((Object[]) new puk[]{luk, stk});
    }

    public final utk B3() {
        utk utk = this.d0;
        if (utk != null) {
            return utk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("inputParam");
        return null;
    }

    public final SlidingShowViewModel C3() {
        SlidingShowViewModel slidingShowViewModel = this.e0;
        if (slidingShowViewModel != null) {
            return slidingShowViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("slidingShowViewModel");
        return null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(ViewCompat.MEASURED_STATE_MASK);
        view.setBackground(gradientDrawable);
        View findViewById = view.findViewById(R$id.photo_pager);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.f0 = (PhotoPager) findViewById;
        for (puk puk : this.h0) {
            puk.c(view);
        }
        PhotoPager photoPager = this.f0;
        Drawable drawable = null;
        if (photoPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager = null;
        }
        stk stk = this.g0;
        stk.getClass();
        Intrinsics.checkNotNullParameter(photoPager, "photoPager");
        PhotoPagerIndicator photoPagerIndicator = stk.d;
        if (photoPagerIndicator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicator");
            photoPagerIndicator = null;
        }
        photoPagerIndicator.a(photoPager);
        kg8.e("SlidingShowIndicatorSection", "[bindPhotoPager] photoPager: " + photoPager, null);
        yim.c(this, true, 0, view, false, null, 110);
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null) {
            cOUIToolbar.setBackgroundColor(getResources().getColor(R$color.base_black_55_percent, null));
        }
        COUIToolbar cOUIToolbar2 = this.F;
        if (cOUIToolbar2 != null) {
            Context context = getContext();
            if (context != null) {
                drawable = context.getDrawable(R$drawable.base_menu_ic_back_arrow_sliding_up);
            }
            cOUIToolbar2.setNavigationIcon(drawable);
        }
        C3().b.observe(this, new c(new a(this)));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.fragment_sliding_show;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new b(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Object obj;
        com.oplus.gallery.framework.abilities.data.model.a aVar;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null) {
            String string = arguments.getString("current_page", "");
            String string2 = arguments.getString("media_model_type", "");
            String string3 = arguments.getString("media-set-path", "");
            int i = arguments.getInt("index-hint", 0);
            Intrinsics.checkNotNull(string);
            Intrinsics.checkNotNull(string2);
            Intrinsics.checkNotNull(string3);
            utk utk = new utk(i, arguments, string, string2, string3);
            Intrinsics.checkNotNullParameter(utk, "<set-?>");
            this.d0 = utk;
        } else {
            kg8.o("SlidingShowFragment", "[initInput] have no input arguments", null);
        }
        kg8.e("SlidingShowFragment", "[initInput] inputParam: " + B3(), null);
        SlidingShowViewModel slidingShowViewModel = (SlidingShowViewModel) new ViewModelProvider(this).get(SlidingShowViewModel.class);
        Intrinsics.checkNotNullParameter(slidingShowViewModel, "<set-?>");
        this.e0 = slidingShowViewModel;
        SlidingShowViewModel C3 = C3();
        int i2 = B3().e;
        String str = B3().c;
        String str2 = B3().d;
        Bundle arguments2 = getArguments();
        if (arguments2 == null) {
            arguments2 = new Bundle();
        }
        C3.getClass();
        Intrinsics.checkNotNullParameter(arguments2, "arguments");
        C3.b.setValue(Integer.valueOf(i2));
        try {
            Result.Companion companion = Result.Companion;
            arguments2.putBoolean("is_positive_order", C3.isPositiveOrderFromSetting());
            arguments2.putString("path_str", str2);
            if (str != null) {
                aVar = y45.c(arguments2, str);
            } else {
                aVar = null;
            }
            obj = Result.m99constructorimpl(aVar);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar2 = (com.oplus.gallery.framework.abilities.data.model.a) obj;
        kg8.e("SlidingShowViewModel", "[initModel] model: " + aVar2, null);
        if (aVar2 != null) {
            z = true;
        }
        nl.f("[init] isSuccess: ", z, "SlidingShowViewModel", null);
        if (aVar2 != null) {
            vuk vuk = new vuk(C3);
            wuk wuk = new wuk(C3);
            xuk xuk = new xuk(C3);
            yuk yuk = new yuk(C3);
            vtk vtk = C3.e;
            vtk.getClass();
            Intrinsics.checkNotNullParameter(aVar2, RequestData.TYPE_MODEL);
            Intrinsics.checkNotNullParameter(vuk, "onCountChanged");
            Intrinsics.checkNotNullParameter(wuk, "onContentRangeChanged");
            Intrinsics.checkNotNullParameter(xuk, "onShouldCachedRange");
            Intrinsics.checkNotNullParameter(yuk, "launchInReload");
            vtk.m = aVar2;
            vtk.n = yuk;
            vtk.j = vuk;
            vtk.k = wuk;
            vtk.l = xuk;
            yuk.invoke((yuk) new ytk(vtk, new vei(-1, -1), null));
            kg8.e("PagingManager", "[initPagingManager] model: " + aVar2, null);
        }
        for (puk puk : this.h0) {
            puk.getClass();
            Intrinsics.checkNotNullParameter(this, "fragment");
            Intrinsics.checkNotNullParameter(this, "<set-?>");
            puk.b = this;
            kg8.e(puk.b(), "[attachToFragment] fragment: " + this, null);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        for (puk puk : this.h0) {
            kg8.e(puk.b(), "[onDestroy]", null);
        }
    }
}
