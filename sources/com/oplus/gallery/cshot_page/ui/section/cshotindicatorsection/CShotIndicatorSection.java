package com.oplus.gallery.cshot_page.ui.section.cshotindicatorsection;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.ho2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mo2;
import com.oplus.aiunit.vision.oc8;
import com.oplus.aiunit.vision.oo2;
import com.oplus.aiunit.vision.po2;
import com.oplus.aiunit.vision.qo2;
import com.oplus.aiunit.vision.ro2;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.vr2;
import com.oplus.aiunit.vision.xr2;
import com.oplus.gallery.cshot_page.ui.CShotFragment;
import com.oplus.gallery.cshot_page.ui.section.cshotindicatorsection.CShotIndicatorSection;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.foundation.arch.sectionpage.AbsSection;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopagerindicator.PhotoPagerIndicator;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CShotIndicatorSection.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/cshot_page/ui/section/cshotindicatorsection/CShotIndicatorSection;", "Lcom/oplus/gallery/foundation/arch/sectionpage/AbsSection;", "Lcom/oplus/gallery/cshot_page/ui/CShotFragment;", "Lcom/oplus/gallery/cshot_page/viewmodel/CShotViewModel;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@ExperimentalUnsignedTypes
/* loaded from: classes8.dex */
public final class CShotIndicatorSection extends AbsSection<CShotFragment, CShotViewModel> {
    public View c;
    public PhotoPagerIndicator d;
    public ImageView e;
    public ho2 f;
    public boolean h;
    public final CShotIndicatorSection$coverPreviewShotObserver$1 j;
    public final Lazy g = LazyKt.lazy(a.INSTANCE);
    public float i = 1.0f;

    /* compiled from: CShotIndicatorSection.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_tablet", false, 6));
        }
    }

    /* compiled from: CShotIndicatorSection.kt */
    /* loaded from: classes8.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13908a;

        public b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13908a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13908a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13908a;
        }

        public final int hashCode() {
            return this.f13908a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13908a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CShotIndicatorSection(cla<CShotFragment, CShotViewModel> cla) {
        super(cla);
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.j = new CShotIndicatorSection$coverPreviewShotObserver$1(this, cla);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        boolean z;
        int i;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        AppUiResponder.c<Integer> cVar = bVar.c;
        int intValue = cVar.f14056a.intValue();
        AppUiResponder.c<Integer> cVar2 = bVar.d;
        int intValue2 = cVar2.f14056a.intValue();
        PhotoPagerIndicator photoPagerIndicator = this.d;
        if (photoPagerIndicator != null) {
            boolean z2 = true;
            if (intValue >= 600) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                photoPagerIndicator.setForeground(ResourcesCompat.getDrawable(photoPagerIndicator.getResources(), R$drawable.photopage_foreground_cshoe_fade, null));
            } else {
                photoPagerIndicator.setForeground(null);
            }
            if (intValue2 > 540) {
                z2 = false;
            }
            if (z2) {
                i = photoPagerIndicator.getResources().getDimensionPixelSize(R$dimen.photopage_cshot_indicator_item_size_small);
            } else {
                i = photoPagerIndicator.getResources().getDimensionPixelSize(R$dimen.photopage_cshot_indicator_item_size_default);
            }
            photoPagerIndicator.setItemWidth(i);
            View view = this.c;
            if (!(view == null || (layoutParams = view.getLayoutParams()) == null)) {
                Intrinsics.checkNotNull(layoutParams);
                if (layoutParams.height != i) {
                    layoutParams.height = i;
                    View view2 = this.c;
                    if (view2 != null) {
                        view2.requestLayout();
                    }
                }
            }
        }
        if (((float) cVar.f14056a.intValue()) > cVar2.f14056a.floatValue() * 1.5f && !((Boolean) this.g.getValue()).booleanValue()) {
            this.i = 0.6f;
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void H() {
        FragmentActivity activity = ((CShotFragment) this.f13946a.w1()).getActivity();
        if (activity != null) {
            CShotViewModel D = D();
            D.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!D.isFoldRemapDisplayEnabled()) {
                kg8.c("CShotViewModel", 3, vr2.INSTANCE);
            } else {
                BuildersKt.launch$default(D, tfj.i(Dispatchers.INSTANCE), null, new xr2(D, activity, null), 2, null);
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        PhotoPagerIndicator photoPagerIndicator = this.d;
        if (photoPagerIndicator != null) {
            photoPagerIndicator.setAdapter(null);
        }
        ((CShotViewModel) this.f13946a.B0()).W().f.removeObserver(this.j);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        RecyclerView recyclerView;
        ViewGroup.LayoutParams layoutParams;
        int i;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = view.findViewById(R$id.cshot_indicator_layout);
        this.e = (ImageView) view.findViewById(R$id.cshot_indicator_arrow);
        PhotoPagerIndicator photoPagerIndicator = (PhotoPagerIndicator) view.findViewById(R$id.cshot_indicator);
        int i2 = 0;
        View childAt = photoPagerIndicator.getChildAt(0);
        Integer num = null;
        if (childAt instanceof RecyclerView) {
            recyclerView = (RecyclerView) childAt;
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
        }
        photoPagerIndicator.setExtraFriction(2.0f);
        photoPagerIndicator.a((PhotoPager) view.findViewById(R$id.cshot_pager));
        photoPagerIndicator.addOnLayoutChangeListener(new View.OnLayoutChangeListener(photoPagerIndicator) { // from class: com.oplus.aiunit.vision.no2
            public final /* synthetic */ PhotoPagerIndicator b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                CShotIndicatorSection cShotIndicatorSection = CShotIndicatorSection.this;
                Intrinsics.checkNotNullParameter(cShotIndicatorSection, "this$0");
                PhotoPagerIndicator photoPagerIndicator2 = this.b;
                if (!(i3 == i7 && i5 == i9)) {
                    if (!Float.isNaN(cShotIndicatorSection.D().Y().g())) {
                        cShotIndicatorSection.W(Float.max(cShotIndicatorSection.D().Y().g(), 0.5625f), photoPagerIndicator2.getLayoutParams().height);
                    }
                    cShotIndicatorSection.X();
                }
                if (!cShotIndicatorSection.h && !Float.isNaN(cShotIndicatorSection.D().Y().g())) {
                    cShotIndicatorSection.W(Float.max(cShotIndicatorSection.D().Y().g(), 0.5625f), photoPagerIndicator2.getLayoutParams().height);
                    cShotIndicatorSection.X();
                    cShotIndicatorSection.h = true;
                }
            }
        });
        this.d = photoPagerIndicator;
        ho2 ho2 = new ho2(this, D());
        PhotoPagerIndicator photoPagerIndicator2 = this.d;
        if (photoPagerIndicator2 != null) {
            photoPagerIndicator2.setAdapter(ho2);
        }
        oo2 oo2 = new oo2(this);
        Intrinsics.checkNotNullParameter(oo2, "<set-?>");
        ho2.d = oo2;
        po2 po2 = new po2(ho2);
        Intrinsics.checkNotNullParameter(po2, "<set-?>");
        mo2 mo2 = ho2.c;
        mo2.getClass();
        Intrinsics.checkNotNullParameter(po2, "<set-?>");
        mo2.d = po2;
        this.f = ho2;
        D().x.observe(this, new b(new qo2(this)));
        float f = this.i;
        ImageView imageView = this.e;
        if (!(imageView == null || (layoutParams2 = imageView.getLayoutParams()) == null)) {
            layoutParams2.width = (int) (((float) layoutParams2.width) * f);
            layoutParams2.height = (int) (((float) layoutParams2.height) * f);
            ImageView imageView2 = this.e;
            if (imageView2 != null) {
                imageView2.requestLayout();
            }
        }
        PhotoPagerIndicator photoPagerIndicator3 = this.d;
        if (!(photoPagerIndicator3 == null || (layoutParams = photoPagerIndicator3.getLayoutParams()) == null)) {
            PhotoPagerIndicator photoPagerIndicator4 = this.d;
            if (photoPagerIndicator4 != null) {
                Integer valueOf = Integer.valueOf(photoPagerIndicator4.getItemSpacing());
                if (valueOf != null) {
                    i = valueOf.intValue();
                } else {
                    i = 0;
                }
                photoPagerIndicator4.setItemSpacing((int) (((float) i) * f));
            }
            layoutParams.height = (int) (((float) layoutParams.height) * f);
            PhotoPagerIndicator photoPagerIndicator5 = this.d;
            if (photoPagerIndicator5 != null) {
                num = Integer.valueOf(photoPagerIndicator5.getItemWidth());
            }
            if (num != null) {
                i2 = num.intValue();
            }
            W(f, i2);
        }
        ho2 ho22 = this.f;
        if (ho22 != null) {
            ho22.e = f;
        }
        PhotoPagerIndicator photoPagerIndicator6 = this.d;
        if (photoPagerIndicator6 != null) {
            photoPagerIndicator6.postDelayed(new oc8(this, 3), 200);
        }
        if (!D().V().e) {
            cla<PageArch, PageViewModel> cla = this.f13946a;
            ((CShotViewModel) cla.B0()).W().f.observe((LifecycleOwner) cla.w1(), this.j);
        }
        D().Y().f.d.observe(this, new b(new ro2(this)));
    }

    public final void W(float f, int i) {
        PhotoPagerIndicator photoPagerIndicator = this.d;
        if (photoPagerIndicator != null) {
            photoPagerIndicator.setItemWidth((int) (((float) i) * f));
        }
        PhotoPagerIndicator photoPagerIndicator2 = this.d;
        if (photoPagerIndicator2 != null) {
            photoPagerIndicator2.requestLayout();
        }
    }

    public final void X() {
        Integer num;
        int i;
        PhotoPagerIndicator photoPagerIndicator = this.d;
        int i2 = 0;
        if (photoPagerIndicator != null) {
            int itemSpacing = photoPagerIndicator.getItemSpacing() + photoPagerIndicator.getItemWidth();
            int measuredWidth = photoPagerIndicator.getMeasuredWidth();
            if (itemSpacing > 0) {
                i = (int) Math.ceil(((double) measuredWidth) / ((double) itemSpacing));
            } else {
                i = 0;
            }
            num = Integer.valueOf(i);
        } else {
            num = null;
        }
        CShotViewModel D = D();
        if (num != null) {
            i2 = num.intValue();
        }
        D.y.setValue(Integer.valueOf(i2));
        Integer value = D.x.getValue();
        if (value != null) {
            D.a0(value.intValue(), i2);
        }
        kg8.e("CShotIndicatorSection", "[updateVisibleItemCount] count: " + num, null);
    }
}
