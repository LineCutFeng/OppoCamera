package com.coloros.gallery3d.app.tab;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.aiunit.vision.dae;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.l58;
import com.oplus.aiunit.vision.ofm;
import com.oplus.aiunit.vision.pla;
import com.oplus.aiunit.vision.ynm;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TabFragment.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/coloros/gallery3d/app/tab/TabFragment$onPageChangeListener$1", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes5.dex */
public final class TabFragment$onPageChangeListener$1 extends ViewPager2.OnPageChangeCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TabFragment f1300a;

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TabFragment tabFragment, int i) {
            super(0);
            this.this$0 = tabFragment;
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPageSelected, error, fragment isResumed=false. " + this.this$0.w0 + "->" + this.$position;
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, TabFragment tabFragment) {
            super(0);
            this.$position = i;
            this.this$0 = tabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onPageSelected: position: ");
            sb.append(this.$position);
            sb.append(" not in tabMenuIds.indices ");
            sb.append(CollectionsKt.getIndices(this.this$0.f0));
            sb.append(", viewpager size: ");
            ViewPager2 viewPager2 = this.this$0.g0;
            ViewPager2 viewPager22 = null;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            sb.append(viewPager2.getWidth());
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            ViewPager2 viewPager23 = this.this$0.g0;
            if (viewPager23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager22 = viewPager23;
            }
            sb.append(viewPager22.getHeight());
            return sb.toString();
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TabFragment tabFragment, int i) {
            super(0);
            this.this$0 = tabFragment;
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPageSelected, change currentTabIndex. " + this.this$0.w0 + "->" + this.$position + ", isColdLaunch. " + this.this$0.X0;
        }
    }

    public TabFragment$onPageChangeListener$1(TabFragment tabFragment) {
        this.f1300a = tabFragment;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
        super.onPageScrollStateChanged(i);
        int i2 = TabFragment.f1;
        TabFragment tabFragment = this.f1300a;
        COUISegmentButtonLayout F3 = tabFragment.F3();
        if (F3 != null) {
            F3.onPageScrollStateChanged(i);
        }
        tabFragment.V0 = i;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        super.onPageScrolled(i, f, i2);
        int i3 = TabFragment.f1;
        TabFragment tabFragment = this.f1300a;
        tabFragment.getClass();
        COUISegmentButtonLayout F3 = tabFragment.F3();
        if (F3 != null) {
            F3.onPageScrolled(i, f, i2);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        boolean z;
        boolean z2;
        pla pla;
        View view;
        View view2;
        super.onPageSelected(i);
        TabFragment tabFragment = this.f1300a;
        if (!tabFragment.isResumed()) {
            kg8.c("TabFragment", 3, new a(tabFragment, i));
            return;
        }
        if (i < 0 || i >= tabFragment.f0.size()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            kg8.H("TabFragment", 3, new b(i, tabFragment));
            return;
        }
        tabFragment.H = false;
        int i2 = TabFragment.f1;
        COUISegmentButtonLayout F3 = tabFragment.F3();
        if (F3 != null) {
            F3.onPageSelected(i);
        }
        tabFragment.X3(i);
        if (i == 1) {
            tabFragment.L3(0, 1);
        }
        tabFragment.b4(i);
        if (tabFragment.w0 != i) {
            TabFragmentAdapter tabFragmentAdapter = tabFragment.h0;
            if (tabFragmentAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                tabFragmentAdapter = null;
            }
            TemplateFragment z3 = tabFragmentAdapter.z(tabFragment.w0);
            if (z3 != null) {
                l58 l58 = z3.q;
                if (l58 != null) {
                    l58.b();
                }
                if ((z3 instanceof dae) && (view2 = tabFragment.v) != null) {
                    ((dae) z3).j0(view2, false);
                }
            }
            TabFragmentAdapter tabFragmentAdapter2 = tabFragment.h0;
            if (tabFragmentAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                tabFragmentAdapter2 = null;
            }
            TemplateFragment z4 = tabFragmentAdapter2.z(i);
            if (z4 != null) {
                String tag = z4.getTag();
                if (tag == null) {
                    kg8.K("TabFragment", "onPageSelected: fragment tag is null, fragment may destroyed, return", null);
                } else {
                    Intrinsics.checkNotNull(tag);
                    l58 l582 = z4.q;
                    if (l582 != null) {
                        Lifecycle.State state = Lifecycle.State.RESUMED;
                        l582.c(tag, state, tabFragment.getTag(), state);
                    }
                    if ((z4 instanceof dae) && (view = tabFragment.v) != null) {
                        ((dae) z4).j0(view, true);
                    }
                }
            }
            if (tabFragment.X0) {
                ynm.c(kom.b, "2006001011", "2006001", null, false, new ofm(i + 1, 1), 12);
            } else {
                ynm.c(kom.b, "2006001011", "2006001", null, false, new ofm(i + 1, 2), 12);
            }
            kg8.c("TabFragment", 3, new c(tabFragment, i));
            tabFragment.w0 = i;
            if (hma.j(tabFragment.Z2())) {
                pla pla2 = tabFragment.z0;
                if (pla2 == null || pla2.a() != tabFragment.w0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2 && (pla = tabFragment.z0) != null) {
                    pla.b(tabFragment.w0);
                }
            }
        }
        tabFragment.Z0(false);
        tabFragment.g(0, true, false);
    }
}
