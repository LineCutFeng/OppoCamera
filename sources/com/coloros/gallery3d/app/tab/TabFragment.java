package com.coloros.gallery3d.app.tab;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coloros.gallery3d.C1085R$id;
import com.coloros.gallery3d.R;
import com.coloros.gallery3d.app.tab.TabFragment;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.aiunit.vision.ajm;
import com.oplus.aiunit.vision.aql;
import com.oplus.aiunit.vision.b3j;
import com.oplus.aiunit.vision.bda;
import com.oplus.aiunit.vision.bgi;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bql;
import com.oplus.aiunit.vision.brl;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.bz1;
import com.oplus.aiunit.vision.cql;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.dk5;
import com.oplus.aiunit.vision.e5c;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.eql;
import com.oplus.aiunit.vision.f5c;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.fo7;
import com.oplus.aiunit.vision.fql;
import com.oplus.aiunit.vision.ghh;
import com.oplus.aiunit.vision.gnb;
import com.oplus.aiunit.vision.gql;
import com.oplus.aiunit.vision.h5c;
import com.oplus.aiunit.vision.hm7;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.hok;
import com.oplus.aiunit.vision.hql;
import com.oplus.aiunit.vision.i5c;
import com.oplus.aiunit.vision.ic2;
import com.oplus.aiunit.vision.iql;
import com.oplus.aiunit.vision.j5c;
import com.oplus.aiunit.vision.jfj;
import com.oplus.aiunit.vision.jql;
import com.oplus.aiunit.vision.k3a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kql;
import com.oplus.aiunit.vision.lql;
import com.oplus.aiunit.vision.mc2;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.nbd;
import com.oplus.aiunit.vision.nc2;
import com.oplus.aiunit.vision.nda;
import com.oplus.aiunit.vision.nhm;
import com.oplus.aiunit.vision.nj1;
import com.oplus.aiunit.vision.nln;
import com.oplus.aiunit.vision.noa;
import com.oplus.aiunit.vision.oc2;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.oql;
import com.oplus.aiunit.vision.pla;
import com.oplus.aiunit.vision.pql;
import com.oplus.aiunit.vision.qhm;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.qql;
import com.oplus.aiunit.vision.r3c;
import com.oplus.aiunit.vision.rcm;
import com.oplus.aiunit.vision.rfm;
import com.oplus.aiunit.vision.rla;
import com.oplus.aiunit.vision.rql;
import com.oplus.aiunit.vision.s3c;
import com.oplus.aiunit.vision.saa;
import com.oplus.aiunit.vision.sql;
import com.oplus.aiunit.vision.t4a;
import com.oplus.aiunit.vision.thm;
import com.oplus.aiunit.vision.tql;
import com.oplus.aiunit.vision.vpl;
import com.oplus.aiunit.vision.vql;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wj5;
import com.oplus.aiunit.vision.wql;
import com.oplus.aiunit.vision.xhm;
import com.oplus.aiunit.vision.xna;
import com.oplus.aiunit.vision.xql;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.yim;
import com.oplus.aiunit.vision.zb2;
import com.oplus.aiunit.vision.zhm;
import com.oplus.aiunit.vision.zim;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zm2;
import com.oplus.aiunit.vision.zpl;
import com.oplus.aiunit.vision.zql;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.albumsetpage.map.AnimateStatus;
import com.oplus.gallery.albumsetpage.map.DynamicMapCover;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.ToolBarMarginAdjust;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import com.oplus.gallery.basebiz.widget.MainTabToolbar;
import com.oplus.gallery.basebiz.widget.MultiLayerImageView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/coloros/gallery3d/app/tab/TabFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/aiunit/vision/rla;", "Lcom/oplus/aiunit/vision/saa;", "Lcom/oplus/gallery/basebiz/sidepane/a;", "Lcom/oplus/aiunit/vision/bda;", "Lcom/oplus/aiunit/vision/yca;", "<init>", "()V", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabFragment.kt\ncom/coloros/gallery3d/app/tab/TabFragment\n+ 2 BlurButtonWrapperView.kt\ncom/oplus/gallery/basebiz/widget/BlurButtonWrapperView\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 View.kt\nandroidx/core/view/ViewKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 9 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,2090:1\n77#2,3:2091\n77#2,3:2094\n77#2,3:2119\n77#2,3:2122\n77#2,3:2125\n77#2,3:2128\n77#2,3:2131\n77#2,3:2134\n77#2,3:2137\n77#2,3:2140\n77#2,3:2146\n77#2,3:2150\n77#2,3:2153\n1#3:2097\n29#4:2098\n29#4:2167\n29#4:2198\n29#4:2200\n81#5:2099\n81#5:2168\n81#5:2199\n81#5:2201\n262#6,2:2100\n96#6,13:2102\n260#6:2115\n260#6:2116\n262#6,2:2117\n162#6,8:2156\n262#6,2:2164\n260#6:2166\n262#6,2:2186\n262#6,2:2188\n262#6,2:2190\n1855#7,2:2143\n1855#7:2145\n1856#7:2149\n1855#7,2:2169\n1855#7,2:2192\n1855#7,2:2194\n1855#7,2:2202\n43#8:2171\n95#8,14:2172\n13309#9,2:2196\n*S KotlinDebug\n*F\n+ 1 TabFragment.kt\ncom/coloros/gallery3d/app/tab/TabFragment\n*L\n213#1:2091,3\n215#1:2094,3\n645#1:2119,3\n664#1:2122,3\n678#1:2125,3\n681#1:2128,3\n746#1:2131,3\n820#1:2134,3\n837#1:2137,3\n852#1:2140,3\n930#1:2146,3\n966#1:2150,3\n973#1:2153,3\n425#1:2098\n1551#1:2167\n1905#1:2198\n1913#1:2200\n425#1:2099\n1551#1:2168\n1905#1:2199\n1913#1:2201\n455#1:2100,2\n511#1:2102,13\n589#1:2115\n595#1:2116\n640#1:2117,2\n1083#1:2156,8\n1104#1:2164,2\n1277#1:2166\n1745#1:2186,2\n1746#1:2188,2\n1747#1:2190,2\n898#1:2143,2\n916#1:2145\n916#1:2149\n1592#1:2169,2\n1810#1:2192,2\n1827#1:2194,2\n1922#1:2202,2\n1686#1:2171\n1686#1:2172,14\n1880#1:2196,2\n*E\n"})
/* loaded from: classes5.dex */
public final class TabFragment extends TemplateFragment implements rla, saa, com.oplus.gallery.basebiz.sidepane.a, bda, yca {
    public static final /* synthetic */ int f1 = 0;
    public oc2 A0;
    public ic2 B0;
    public h5c C0;
    public f5c D0;
    public MainTabToolbar E0;
    public ValueAnimator J0;
    public boolean P0;
    public boolean Q0;
    public boolean R0;
    public boolean S0;
    public b3j Y0;
    public noa Z0;
    public boolean a1;
    public ViewPager2 g0;
    public TabFragmentAdapter h0;
    public ViewStub i0;
    public LinearLayout j0;
    public LinearLayout k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public BlurButtonWrapperView n0;
    public BlurButtonWrapperView o0;
    public BlurButtonWrapperView p0;
    public ImageView q0;
    public BlurButtonWrapperView r0;
    public LinearLayout s0;
    public BlurButtonWrapperView t0;
    public BlurButtonWrapperView u0;
    public BlurButtonWrapperView v0;
    public boolean x0;
    public pla z0;
    public final String d0 = "Tab";
    public final Lazy e0 = LazyKt.lazy(u.INSTANCE);
    public final List<Integer> f0 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf((int) C1085R$id.timeline), Integer.valueOf((int) C1085R$id.all_album)});
    public int w0 = -1;
    public final ArrayList y0 = new ArrayList();
    public final Lazy F0 = LazyKt.lazy(new w(this));
    public final Lazy G0 = LazyKt.lazy(new v(this));
    public final Lazy H0 = LazyKt.lazy(new c(this));
    public final ArrayList I0 = new ArrayList();
    public final Lazy K0 = LazyKt.lazy(new l(this));
    public final Lazy L0 = LazyKt.lazy(new n(this));
    public final Lazy M0 = LazyKt.lazy(new m(this));
    public final Lazy N0 = LazyKt.lazy(new o(this));
    public boolean O0 = true;
    public final Lazy T0 = LazyKt.lazy(k.INSTANCE);
    public final Lazy U0 = LazyKt.lazy(e.INSTANCE);
    public int V0 = -1;
    public a W0 = new a(this);
    public boolean X0 = true;
    public final Lazy b1 = LazyKt.lazy(i.INSTANCE);
    public final Lazy c1 = LazyKt.lazy(j.INSTANCE);
    public final b d1 = new b(this);
    public final TabFragment$onPageChangeListener$1 e1 = new TabFragment$onPageChangeListener$1(this);

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class a implements k3a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TabFragment f1297a;

        public a(TabFragment tabFragment) {
            this.f1297a = tabFragment;
        }

        @Override // com.oplus.aiunit.vision.k3a
        public final AnimateStatus a() {
            int i = this.f1297a.V0;
            if (i == -1 || i == 0) {
                return AnimateStatus.IDLE;
            }
            if (i == 1 || i == 2) {
                return AnimateStatus.ANIMATE;
            }
            return AnimateStatus.IDLE;
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class b implements t4a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TabFragment f1298a;

        public b(TabFragment tabFragment) {
            this.f1298a = tabFragment;
        }

        @Override // com.oplus.aiunit.vision.t4a
        public final void a(BlurButtonWrapperView blurButtonWrapperView, boolean z) {
            int i;
            Intrinsics.checkNotNullParameter(blurButtonWrapperView, "tabSubView");
            if (blurButtonWrapperView.getId() == 2131429389) {
                int i2 = TabFragment.f1;
                LinearLayout linearLayout = this.f1298a.s0;
                if (linearLayout != null) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    linearLayout.setVisibility(i);
                }
            }
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class c extends Lambda implements Function0<ImageView> {
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TabFragment tabFragment) {
            super(0);
            this.this$0 = tabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            View view = this.this$0.getView();
            if (view != null) {
                return (ImageView) view.findViewById(2131427794);
            }
            return null;
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $from;
        final /* synthetic */ RecyclerView $recyclerView;
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TabFragment tabFragment, String str, RecyclerView recyclerView) {
            super(0);
            this.this$0 = tabFragment;
            this.$from = str;
            this.$recyclerView = recyclerView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("correctViewPagerPosition:cur=");
            ViewPager2 viewPager2 = this.this$0.g0;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            sb.append(viewPager2.getCurrentItem());
            sb.append(",from=");
            sb.append(this.$from);
            sb.append(",rv=");
            sb.append(this.$recyclerView);
            return sb.toString();
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class e extends Lambda implements Function0<wj5> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final wj5 invoke() {
            return new wj5();
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class f extends n58 {
        public final /* synthetic */ TabFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TabFragment tabFragment) {
            super(tabFragment);
            this.b = tabFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            TabFragment tabFragment = this.b;
            tabFragment.O1(true);
            tabFragment.S3();
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            boolean z2;
            int i;
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            TabFragment tabFragment = this.b;
            tabFragment.y(0);
            tabFragment.S3();
            MainTabToolbar mainTabToolbar = tabFragment.E0;
            if (mainTabToolbar != null) {
                zln.p(mainTabToolbar, 0, tabFragment.B(true), 0, 0, 13);
            }
            Insets d = qol.d(windowInsetsCompat, true);
            tabFragment.I0(d.left, 0, d.right, 0);
            if (tabFragment.k().e.f14056a.intValue() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            View[] viewArr = {tabFragment.j0, tabFragment.i0};
            for (int i2 = 0; i2 < 2; i2++) {
                View view = viewArr[i2];
                if (view != null) {
                    if (z2 && !tabFragment.W()) {
                        i = tabFragment.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_bar_margin_bottom);
                    } else if (tabFragment.d3()) {
                        i = tabFragment.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_bar_margin_bottom_extra) + d.bottom;
                    } else if (tabFragment.e3()) {
                        i = tabFragment.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_bar_margin_bottom);
                    } else {
                        i = d.bottom;
                    }
                    zln.p(view, 0, 0, 0, i, 7);
                }
            }
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(TabFragment tabFragment) {
            super(0);
            this.this$0 = tabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            TabFragment tabFragment = this.this$0;
            int i = TabFragment.f1;
            xna D3 = tabFragment.D3();
            return Boolean.valueOf(D3 != null ? D3.I1() : false);
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class h implements ic2.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TabFragment f1299a;
        public final /* synthetic */ boolean b;

        public h(TabFragment tabFragment, boolean z) {
            this.f1299a = tabFragment;
            this.b = z;
        }

        @Override // com.oplus.aiunit.vision.ic2.a
        public final void a() {
            int i = TabFragment.f1;
            TabFragment tabFragment = this.f1299a;
            COUISegmentButtonLayout G3 = tabFragment.G3();
            boolean z = this.b;
            if (G3 != null) {
                G3.setEnabled(z);
            }
            COUISegmentButtonLayout F3 = tabFragment.F3();
            if (F3 != null) {
                F3.setEnabled(!z);
            }
        }

        @Override // com.oplus.aiunit.vision.ic2.a
        public final void b() {
            int i = TabFragment.f1;
            TabFragment tabFragment = this.f1299a;
            COUISegmentButtonLayout G3 = tabFragment.G3();
            if (G3 != null) {
                G3.setEnabled(true);
            }
            COUISegmentButtonLayout F3 = tabFragment.F3();
            if (F3 != null) {
                F3.setEnabled(true);
            }
        }

        @Override // com.oplus.aiunit.vision.ic2.a
        public final void c() {
            int i = TabFragment.f1;
            this.f1299a.B3(true, false);
        }

        @Override // com.oplus.aiunit.vision.ic2.a
        public final void d() {
            TabFragment.T3(this.f1299a, 2);
        }

        @Override // com.oplus.aiunit.vision.ic2.a
        public final void onCancel() {
            int i = TabFragment.f1;
            TabFragment tabFragment = this.f1299a;
            COUISegmentButtonLayout G3 = tabFragment.G3();
            if (G3 != null) {
                G3.setEnabled(true);
            }
            COUISegmentButtonLayout F3 = tabFragment.F3();
            if (F3 != null) {
                F3.setEnabled(true);
            }
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light", false, 6));
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class j extends Lambda implements Function0<Boolean> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_senior_picked", false, 6));
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class k extends Lambda implements Function0<gnb> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gnb invoke() {
            return new gnb();
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class l extends Lambda implements Function0<Integer> {
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(TabFragment tabFragment) {
            super(0);
            this.this$0 = tabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_picked_segment_button_layout_width));
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class m extends Lambda implements Function0<Integer> {
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(TabFragment tabFragment) {
            super(0);
            this.this$0 = tabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_picked_segment_button_layout_width_large));
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class n extends Lambda implements Function0<Integer> {
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(TabFragment tabFragment) {
            super(0);
            this.this$0 = tabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_picked_segment_button_layout_width_middle));
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class o extends Lambda implements Function0<Integer> {
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(TabFragment tabFragment) {
            super(0);
            this.this$0 = tabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_segment_layout_padding_horizontal));
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $selectionMode;
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(TabFragment tabFragment, boolean z) {
            super(0);
            this.this$0 = tabFragment;
            this.$selectionMode = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setSelectionMode isSelectionMode:" + this.this$0.x0 + " selectionMode:" + this.$selectionMode;
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class q extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean $endAnimImmediately;
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(TabFragment tabFragment, boolean z) {
            super(0);
            this.this$0 = tabFragment;
            this.$endAnimImmediately = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.Z0(this.$endAnimImmediately);
            this.this$0.H2(0, true, false, true);
        }
    }

    /* compiled from: TabFragment.kt */
    @SourceDebugExtension({"SMAP\nTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabFragment.kt\ncom/coloros/gallery3d/app/tab/TabFragment$setSelectionMode$3$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,2090:1\n262#2,2:2091\n*S KotlinDebug\n*F\n+ 1 TabFragment.kt\ncom/coloros/gallery3d/app/tab/TabFragment$setSelectionMode$3$2\n*L\n1629#1:2091,2\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ xna $contentFragment;
        final /* synthetic */ boolean $selectionMode;
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(TabFragment tabFragment, xna xna, boolean z) {
            super(0);
            this.this$0 = tabFragment;
            this.$contentFragment = xna;
            this.$selectionMode = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            MainTabToolbar mainTabToolbar = this.this$0.E0;
            if (mainTabToolbar != null) {
                xna xna = this.$contentFragment;
                boolean z = this.$selectionMode;
                MainTabToolbar.h(mainTabToolbar, xna.l0(null));
                mainTabToolbar.getSearchButtonWrapperView().setVisibility(z ^ true ? 0 : 8);
            }
            this.this$0.H2(0, true, false, true);
            TabFragment.T3(this.this$0, 1);
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class s extends Lambda implements Function0<Unit> {
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(TabFragment tabFragment) {
            super(0);
            this.this$0 = tabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            TabFragment tabFragment = this.this$0;
            int i = TabFragment.f1;
            tabFragment.B3(true, false);
            TabFragment.T3(this.this$0, 2);
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class t extends Lambda implements Function0<Unit> {
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(TabFragment tabFragment) {
            super(0);
            this.this$0 = tabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            TemplateFragment.I2(this.this$0, 0, true, false, 12);
            TabFragment tabFragment = this.this$0;
            int i = TabFragment.f1;
            tabFragment.B3(true, true);
            TabFragment.T3(this.this$0, 3);
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class u extends Lambda implements Function0<xsl> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final xsl invoke() {
            return new xsl();
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class v extends Lambda implements Function0<ImageView> {
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(TabFragment tabFragment) {
            super(0);
            this.this$0 = tabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            View view = this.this$0.getView();
            if (view != null) {
                return (ImageView) view.findViewById(R$id.topTranslucentBlurLayer);
            }
            return null;
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class w extends Lambda implements Function0<ImageView> {
        final /* synthetic */ TabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(TabFragment tabFragment) {
            super(0);
            this.this$0 = tabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            View view = this.this$0.getView();
            if (view != null) {
                return (ImageView) view.findViewById(R$id.topTranslucentView);
            }
            return null;
        }
    }

    /* compiled from: TabFragment.kt */
    /* loaded from: classes5.dex */
    public static final class x implements COUISegmentButtonLayout.SegmentButtonDrawDelegate {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TabFragment f1301a;
        public final /* synthetic */ Context b;

        public x(TabFragment tabFragment, Context context) {
            this.f1301a = tabFragment;
            this.b = context;
        }

        @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonDrawDelegate
        public final Boolean needProxy() {
            return Boolean.TRUE;
        }

        @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonDrawDelegate
        public final Paint setCustomBackrgoundPaint() {
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            paint.setColor(this.b.getColor(R.color.common_transparent));
            return paint;
        }

        @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonDrawDelegate
        public final Paint setCustomIndicatorPaint() {
            boolean z;
            int i;
            int i2 = TabFragment.f1;
            xna D3 = this.f1301a.D3();
            if (D3 != null) {
                z = D3.I1();
            } else {
                z = false;
            }
            if (!z) {
                i = R.color.base_blur_indicator_bg_color_not_immersive;
            } else if (!nj1.b()) {
                i = R.color.base_blur_indicator_bg_color_blur_disable;
            } else {
                i = R.color.base_blur_indicator_bg_color_immersive;
            }
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            paint.setColor(this.b.getColor(i));
            return paint;
        }
    }

    public static void T3(TabFragment tabFragment, int i2) {
        boolean z;
        boolean z2 = true;
        if ((i2 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 2) == 0) {
            z2 = false;
        }
        xna D3 = tabFragment.D3();
        if (D3 != null) {
            if (z2) {
                boolean I1 = D3.I1();
                int v2 = D3.v();
                for (BlurButtonWrapperView blurButtonWrapperView : tabFragment.I3()) {
                    nln.c(blurButtonWrapperView, I1, 0.0f, v2, 2);
                    nln.a(blurButtonWrapperView.getBlurLayerView());
                }
            }
            if (z) {
                boolean u2 = D3.u();
                MainTabToolbar mainTabToolbar = tabFragment.E0;
                if (mainTabToolbar != null) {
                    for (BlurButtonWrapperView blurButtonWrapperView2 : CollectionsKt.listOfNotNull((Object[]) new BlurButtonWrapperView[]{mainTabToolbar.getSearchButtonWrapperView(), mainTabToolbar.getOverflowButtonWrapperView(), mainTabToolbar.getCancelButtonWrapperView()})) {
                        nln.c(blurButtonWrapperView2, u2, 0.0f, 0, 6);
                        nln.a(blurButtonWrapperView2.getBlurLayerView());
                    }
                }
                Lazy lazy = tabFragment.G0;
                if (u2) {
                    ImageView imageView = (ImageView) lazy.getValue();
                    if (imageView != null) {
                        Intrinsics.checkNotNullParameter(imageView, "<this>");
                        if (nj1.c()) {
                            Intrinsics.checkNotNullParameter(imageView, "targetView");
                            if (nj1.c()) {
                                nj1.f(imageView, 15.0f, 0.0f);
                            }
                        } else {
                            Intrinsics.checkNotNullParameter(imageView, "<this>");
                            nj1.a(imageView);
                        }
                    }
                } else {
                    ImageView imageView2 = (ImageView) lazy.getValue();
                    if (imageView2 != null) {
                        Intrinsics.checkNotNullParameter(imageView2, "<this>");
                        nj1.a(imageView2);
                    }
                }
                ImageView imageView3 = (ImageView) lazy.getValue();
                if (imageView3 != null) {
                    nln.a(imageView3);
                }
            }
        }
    }

    public static void U3(TabFragment tabFragment, View view, boolean z, nbd nbd, Function0 function0, int i2) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            nbd = null;
        }
        tabFragment.getClass();
        view.setOnClickListener(new View.OnClickListener(z, tabFragment, function0) { // from class: com.oplus.aiunit.vision.xpl

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f12221a;
            public final /* synthetic */ TabFragment b;
            public final /* synthetic */ Function0 c;

            {
                this.f12221a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = TabFragment.f1;
                TabFragment tabFragment2 = this.b;
                Intrinsics.checkNotNullParameter(tabFragment2, "this$0");
                Function0 function02 = this.c;
                Intrinsics.checkNotNullParameter(function02, "$onClick");
                if (this.f12221a || (!tabFragment2.Q3() && !tabFragment2.R0)) {
                    function02.invoke();
                } else {
                    kg8.H("TabFragment", 3, new crl(tabFragment2));
                }
            }
        });
        bt7.a(nbd, view, new COUIPressFeedbackHelper(view, 2));
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (isResumed()) {
            TabFragmentAdapter tabFragmentAdapter = this.h0;
            if (tabFragmentAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                tabFragmentAdapter = null;
            }
            TemplateFragment z = tabFragmentAdapter.z(this.w0);
            if (z != null) {
                hma.d(Z2(), getContext(), z.L2());
            }
        }
    }

    public final void B3(boolean z, boolean z2) {
        COUISegmentButtonLayout cOUISegmentButtonLayout;
        int i2;
        MultiLayerImageView multiLayerImageView;
        Drawable layerIcon;
        boolean z3;
        boolean z4;
        xna D3 = D3();
        if (D3 != null) {
            boolean I1 = D3.I1();
            if (this.Q0 != I1 || z) {
                T3(this, 2);
            }
            if (this.Q0 != I1 || z) {
                this.Q0 = I1;
                Context context = getContext();
                Lazy lazy = this.T0;
                Lazy lazy2 = this.U0;
                if (context != null) {
                    ArrayList arrayList = this.I0;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((dk5) it.next()).g();
                    }
                    arrayList.clear();
                    ImageView H3 = H3();
                    if (H3 != null) {
                        if (!(!R3())) {
                            H3 = null;
                        }
                        if (H3 != null) {
                            wj5 wj5 = (wj5) lazy2.getValue();
                            if (!z2 || this.x0) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (!I1 || this.x0) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            zhm zhm = new zhm(H3, wj5, z3, z4);
                            zhm.f();
                            arrayList.add(zhm);
                        }
                    }
                    xna D32 = D3();
                    if (D32 != null) {
                        int v2 = D32.v();
                        for (BlurButtonWrapperView blurButtonWrapperView : I3()) {
                            Drawable background = blurButtonWrapperView.getBlurLayerView().getBackground();
                            Intrinsics.checkNotNullExpressionValue(background, "getBackground(...)");
                            nhm nhm = new nhm(context, background, (wj5) lazy2.getValue(), v2);
                            nhm.f();
                            arrayList.add(nhm);
                            if (blurButtonWrapperView.getButtonView() instanceof MultiLayerImageView) {
                                View buttonView = blurButtonWrapperView.getButtonView();
                                if (buttonView != null) {
                                    multiLayerImageView = (MultiLayerImageView) buttonView;
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type com.oplus.gallery.basebiz.widget.MultiLayerImageView");
                                }
                            } else {
                                multiLayerImageView = null;
                            }
                            if (!(multiLayerImageView == null || (layerIcon = multiLayerImageView.getLayerIcon()) == null)) {
                                qhm qhm = new qhm(layerIcon, (gnb) lazy.getValue(), this.S0, new brl(blurButtonWrapperView));
                                qhm.f();
                                arrayList.add(qhm);
                            }
                        }
                    }
                }
                Context context2 = getContext();
                if (context2 != null) {
                    if (!N3(null) || !P3()) {
                        cOUISegmentButtonLayout = F3();
                    } else {
                        cOUISegmentButtonLayout = G3();
                    }
                    if (cOUISegmentButtonLayout != null) {
                        if (cOUISegmentButtonLayout.getSegmentCount() != 0) {
                            boolean isNightMode = COUIDarkModeUtil.isNightMode(context2);
                            int i3 = R.color.base_white;
                            if (isNightMode) {
                                i2 = R.color.base_white;
                            } else if (I1) {
                                i2 = R.color.base_blur_segment_selected_button_text_color;
                            } else {
                                i2 = R.color.base_blur_disable_segment_selected_button_text_color;
                            }
                            cOUISegmentButtonLayout.setSegmentSelectedTextColor(context2.getColor(i2));
                            if (!COUIDarkModeUtil.isNightMode(context2)) {
                                if (I1) {
                                    i3 = R.color.base_blur_segment_unselected_button_text_color;
                                } else {
                                    i3 = R.color.base_blur_disable_segment_unselected_button_text_color;
                                }
                            }
                            cOUISegmentButtonLayout.setSegmentUnselectedTextColor(context2.getColor(i3));
                        }
                        Y3(cOUISegmentButtonLayout);
                    }
                    Context context3 = getContext();
                    if (context3 != null) {
                        gnb gnb = (gnb) lazy.getValue();
                        boolean z5 = !I1;
                        gnb.getClass();
                        Intrinsics.checkNotNullParameter(context3, "context");
                        if (COUIDarkModeUtil.isNightMode(context3)) {
                            gnb.g(false, false);
                        } else {
                            gnb.g(z5, z2);
                        }
                        ((wj5) lazy2.getValue()).g(z5, z2);
                    }
                }
            }
        }
    }

    public final void C3(String str) {
        RecyclerView recyclerView;
        ViewPager2 viewPager2 = this.g0;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        View childAt = viewPager2.getChildAt(0);
        if (childAt instanceof RecyclerView) {
            recyclerView = (RecyclerView) childAt;
        } else {
            recyclerView = null;
        }
        kg8.c("TabFragment", 3, new d(this, str, recyclerView));
        if (recyclerView != null) {
            ViewPager2 viewPager23 = this.g0;
            if (viewPager23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager22 = viewPager23;
            }
            recyclerView.scrollToPosition(viewPager22.getCurrentItem());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0022, code lost:
        if (r0 != false) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.xna D3() {
        /*
            r2 = this;
            com.coloros.gallery3d.app.tab.TabFragmentAdapter r0 = r2.h0
            r1 = 0
            if (r0 != 0) goto L_0x000b
            java.lang.String r0 = "fragmentAdapter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L_0x000b:
            int r2 = r2.w0
            com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment r2 = r0.z(r2)
            if (r2 == 0) goto L_0x0025
            boolean r0 = r2.isAdded()
            if (r0 == 0) goto L_0x0021
            android.content.Context r0 = r2.getContext()
            if (r0 == 0) goto L_0x0021
            r0 = 1
            goto L_0x0022
        L_0x0021:
            r0 = 0
        L_0x0022:
            if (r0 == 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r2 = r1
        L_0x0026:
            boolean r0 = r2 instanceof com.oplus.aiunit.vision.xna
            if (r0 == 0) goto L_0x002d
            r1 = r2
            com.oplus.aiunit.vision.xna r1 = (com.oplus.aiunit.vision.xna) r1
        L_0x002d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.tab.TabFragment.D3():com.oplus.aiunit.vision.xna");
    }

    public final void E3() {
        TabFragmentAdapter tabFragmentAdapter = null;
        ViewPager2 viewPager2 = null;
        if (((Boolean) this.b1.getValue()).booleanValue()) {
            ViewPager2 viewPager22 = this.g0;
            if (viewPager22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager2 = viewPager22;
            }
            viewPager2.setOffscreenPageLimit(1);
            return;
        }
        ViewPager2 viewPager23 = this.g0;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager23 = null;
        }
        TabFragmentAdapter tabFragmentAdapter2 = this.h0;
        if (tabFragmentAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
        } else {
            tabFragmentAdapter = tabFragmentAdapter2;
        }
        viewPager23.setOffscreenPageLimit(tabFragmentAdapter.getItemCount());
    }

    public final COUISegmentButtonLayout F3() {
        BlurButtonWrapperView blurButtonWrapperView = this.n0;
        if (blurButtonWrapperView == null || !(blurButtonWrapperView.getButtonView() instanceof COUISegmentButtonLayout)) {
            return null;
        }
        View buttonView = blurButtonWrapperView.getButtonView();
        if (buttonView != null) {
            return (COUISegmentButtonLayout) buttonView;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.coui.appcompat.segmentbutton.COUISegmentButtonLayout");
    }

    public final COUISegmentButtonLayout G3() {
        BlurButtonWrapperView blurButtonWrapperView = this.o0;
        if (blurButtonWrapperView == null || !(blurButtonWrapperView.getButtonView() instanceof COUISegmentButtonLayout)) {
            return null;
        }
        View buttonView = blurButtonWrapperView.getButtonView();
        if (buttonView != null) {
            return (COUISegmentButtonLayout) buttonView;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.coui.appcompat.segmentbutton.COUISegmentButtonLayout");
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    public final ImageView H3() {
        return (ImageView) this.H0.getValue();
    }

    @Override // com.oplus.aiunit.vision.bda
    public final void I(boolean z) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        float f2;
        xna D3 = D3();
        if (D3 != null) {
            if (this.C0 == null) {
                this.C0 = new h5c();
            }
            this.O0 = z;
            h5c h5c = this.C0;
            if (h5c != null) {
                h5c.f4923a = this.x0;
                h5c.b = D3.u();
                h5c.c = D3.I1();
                h5c.d = this.E0;
                List<? extends View> list = null;
                if (N3(null) && !this.x0) {
                    ArrayList arrayList = new ArrayList();
                    if (P3()) {
                        arrayList.add(this.t0);
                        arrayList.add(this.o0);
                    } else {
                        arrayList.add(this.r0);
                        arrayList.add(this.n0);
                        arrayList.add(this.p0);
                        arrayList.add(this.q0);
                    }
                    list = CollectionsKt.filterNotNull(arrayList);
                }
                h5c.e = list;
                h5c.f = D3.F1();
                h5c.g = ((TemplateFragment) D3).Q2();
                h5c.h = new t(this);
                ValueAnimator valueAnimator3 = h5c.k;
                ValueAnimator valueAnimator4 = h5c.l;
                if (z) {
                    valueAnimator = valueAnimator3;
                } else {
                    valueAnimator = valueAnimator4;
                }
                if (z) {
                    valueAnimator2 = valueAnimator4;
                } else {
                    valueAnimator2 = valueAnimator3;
                }
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                if (!valueAnimator.isRunning()) {
                    valueAnimator4.removeAllListeners();
                    valueAnimator3.removeAllListeners();
                    if (valueAnimator2.isRunning()) {
                        valueAnimator2.cancel();
                        Object animatedValue = valueAnimator2.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        valueAnimator.setFloatValues(((Float) animatedValue).floatValue(), f2);
                    }
                    valueAnimator4.addListener(new i5c(h5c));
                    valueAnimator3.addListener(new j5c(h5c));
                    valueAnimator.start();
                }
            }
        }
    }

    public final List<BlurButtonWrapperView> I3() {
        List mutableListOf = CollectionsKt.mutableListOf(this.u0, this.v0);
        if (!N3(null) || !P3()) {
            mutableListOf.add(this.p0);
            mutableListOf.add(this.r0);
            mutableListOf.add(this.n0);
        } else {
            mutableListOf.add(this.t0);
            mutableListOf.add(this.o0);
        }
        return CollectionsKt.filterNotNull(mutableListOf);
    }

    public final int J3(BlurButtonWrapperView blurButtonWrapperView) {
        boolean z;
        xna D3 = D3();
        if (D3 != null) {
            z = D3.I1();
        } else {
            z = false;
        }
        if (!blurButtonWrapperView.isEnabled()) {
            return qhm.p.getValue().intValue();
        }
        if (z || this.S0) {
            return bz1.h.getValue().intValue();
        }
        return bz1.j.getValue().intValue();
    }

    @Override // com.oplus.aiunit.vision.bda
    public final MainTabToolbar K0() {
        return this.E0;
    }

    public final void K3(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        if (O3()) {
            if (this.B0 == null) {
                this.B0 = new ic2();
            }
            ic2 ic2 = this.B0;
            if (ic2 != null) {
                List mutableListOf = CollectionsKt.mutableListOf(this.p0);
                if (O3()) {
                    mutableListOf.add(this.r0);
                }
                if (!hma.j(Z2()) || !hma.k(Z2()) || !hma.i(Z2())) {
                    mutableListOf.add(this.n0);
                }
                ic2.m = CollectionsKt.filterNotNull(mutableListOf);
                ic2.n = CollectionsKt.listOfNotNull((Object[]) new BlurButtonWrapperView[]{this.t0, this.o0});
                g gVar = new g(this);
                ic2.o = gVar;
                ic2.q = this.d1;
                ic2.p = new h(this, z);
                boolean z8 = false;
                float f2 = 1.0f;
                if (z2) {
                    Handler handler = ic2.f5440a;
                    COUISpringAnimation cOUISpringAnimation = ic2.f;
                    COUISpringAnimation cOUISpringAnimation2 = ic2.h;
                    COUISpringAnimation cOUISpringAnimation3 = ic2.i;
                    COUISpringAnimation cOUISpringAnimation4 = ic2.g;
                    if (z) {
                        if (cOUISpringAnimation.isRunning() || cOUISpringAnimation3.isRunning()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!z5) {
                            Ref.FloatRef floatRef = new Ref.FloatRef();
                            if (cOUISpringAnimation2.isRunning() || cOUISpringAnimation4.isRunning()) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                cOUISpringAnimation2.cancel();
                                floatRef.element = ic2.d.getValue();
                                cOUISpringAnimation4.cancel();
                                hm7 hm7 = ic2.j;
                                if (hm7 != null) {
                                    handler.removeCallbacks(hm7);
                                }
                                f2 = ic2.c.getValue();
                                ic2.a aVar = ic2.p;
                                if (aVar != null) {
                                    aVar.onCancel();
                                }
                            }
                            ic2.a aVar2 = ic2.p;
                            if (aVar2 != null) {
                                aVar2.a();
                            }
                            Function0<Boolean> function0 = ic2.o;
                            if (function0 != null) {
                                z7 = function0.invoke().booleanValue();
                            } else {
                                z7 = false;
                            }
                            ic2.l = z7;
                            cOUISpringAnimation.setStartValue(f2);
                            cOUISpringAnimation.animateToFinalPosition(0.0f);
                            zb2 zb2 = new zb2(0, ic2, floatRef);
                            ic2.k = zb2;
                            handler.postDelayed(zb2, 166);
                        }
                    } else {
                        if (cOUISpringAnimation2.isRunning() || cOUISpringAnimation4.isRunning()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (!z3) {
                            Ref.FloatRef floatRef2 = new Ref.FloatRef();
                            if (cOUISpringAnimation.isRunning() || cOUISpringAnimation3.isRunning()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                cOUISpringAnimation.cancel();
                                floatRef2.element = ic2.b.getValue();
                                cOUISpringAnimation3.cancel();
                                zb2 zb22 = ic2.k;
                                if (zb22 != null) {
                                    handler.removeCallbacks(zb22);
                                }
                                f2 = ic2.e.getValue();
                                ic2.a aVar3 = ic2.p;
                                if (aVar3 != null) {
                                    aVar3.onCancel();
                                }
                            }
                            ic2.a aVar4 = ic2.p;
                            if (aVar4 != null) {
                                aVar4.a();
                            }
                            Function0<Boolean> function02 = ic2.o;
                            if (function02 != null) {
                                z8 = function02.invoke().booleanValue();
                            }
                            ic2.l = z8;
                            cOUISpringAnimation2.setStartValue(f2);
                            cOUISpringAnimation2.animateToFinalPosition(0.0f);
                            hm7 hm72 = new hm7(1, ic2, floatRef2);
                            ic2.j = hm72;
                            handler.postDelayed(hm72, 166);
                        }
                    }
                } else {
                    ic2.l = gVar.invoke().booleanValue();
                    if (z) {
                        ic2.c(ic2.m, 0.0f);
                        ic2.d(ic2.m, false);
                        ic2.d(ic2.n, true);
                        ic2.c(ic2.n, 1.0f);
                    } else {
                        ic2.c(ic2.n, 0.0f);
                        ic2.d(ic2.n, false);
                        ic2.d(ic2.m, true);
                        ic2.c(ic2.m, 1.0f);
                    }
                }
            }
            if (!z) {
                Z3(true);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean L2() {
        xna D3 = D3();
        if (D3 != null) {
            return D3.u();
        }
        return false;
    }

    public final void L3(int i2, int i3) {
        if (O3()) {
            boolean z = true;
            if (!hma.j(Z2()) || !hma.k(Z2())) {
                if (N3(Integer.valueOf(i3)) && P3()) {
                    z = false;
                }
                W3(z);
                return;
            }
            if (hma.g(Z2()) && i2 == 1 && i3 == 0) {
                W3(!P3());
            }
            if (hma.i(Z2()) && i2 == 0 && i3 == 1 && P3()) {
                Z3(true);
            }
        }
    }

    public final void M3(COUISegmentButtonLayout cOUISegmentButtonLayout, boolean z, boolean z2) {
        int segmentCount = cOUISegmentButtonLayout.getSegmentCount();
        if (segmentCount > 0) {
            for (int i2 = 0; i2 < segmentCount; i2++) {
                TextView segmentAt = cOUISegmentButtonLayout.getSegmentAt(i2);
                if (z) {
                    Intrinsics.checkNotNull(segmentAt);
                    segmentAt.setOnTouchListener(new bql(0));
                    segmentAt.setOnClickListener(new cql(this, 0));
                }
                if (z2 && bq4.e("feature_is_support_safe_box_album", false, 6)) {
                    Intrinsics.checkNotNull(segmentAt);
                    segmentAt.setHapticFeedbackEnabled(true);
                    segmentAt.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.dql
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            int i3 = TabFragment.f1;
                            TabFragment tabFragment = TabFragment.this;
                            Intrinsics.checkNotNullParameter(tabFragment, "this$0");
                            if (!view.isSelected()) {
                                return false;
                            }
                            tabFragment.getClass();
                            if (!bq4.e("feature_is_support_user_custom_safe_box", false, 6)) {
                                kim.g(R$string.base_feature_is_disabled_tip);
                            } else if (!tabFragment.x0) {
                                boolean z3 = q9j.f8880a;
                                q9j.e(tabFragment.getActivity(), "bottom_tab");
                            }
                            return true;
                        }
                    });
                }
            }
        }
    }

    public final boolean N3(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return true;
            }
        } else if (this.w0 == 0) {
            return true;
        }
        return false;
    }

    public final boolean O3() {
        return ((Boolean) this.c1.getValue()).booleanValue();
    }

    public final boolean P3() {
        noa noa = this.Z0;
        if (noa != null) {
            return noa.w();
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Q3() {
        /*
            r3 = this;
            boolean r0 = r3.R3()
            r1 = 1
            if (r0 != 0) goto L_0x0029
            com.oplus.aiunit.vision.ic2 r3 = r3.B0
            r0 = 0
            if (r3 == 0) goto L_0x0024
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r2 = r3.f
            boolean r2 = r2.isRunning()
            if (r2 != 0) goto L_0x001f
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r3 = r3.h
            boolean r3 = r3.isRunning()
            if (r3 == 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r3 = r0
            goto L_0x0020
        L_0x001f:
            r3 = r1
        L_0x0020:
            if (r3 != r1) goto L_0x0024
            r3 = r1
            goto L_0x0025
        L_0x0024:
            r3 = r0
        L_0x0025:
            if (r3 == 0) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            r1 = r0
        L_0x0029:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.tab.TabFragment.Q3():boolean");
    }

    public final boolean R3() {
        boolean z;
        boolean z2;
        f5c f5c = this.D0;
        if (f5c == null || !f5c.b()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        oc2 oc2 = this.A0;
        if (oc2 == null || !oc2.a()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    public final void S3() {
        if (isResumed()) {
            TabFragmentAdapter tabFragmentAdapter = this.h0;
            if (tabFragmentAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                tabFragmentAdapter = null;
            }
            int i2 = 0;
            if (tabFragmentAdapter.z(this.w0) instanceof TimelineTabFragment) {
                N1(0);
                return;
            }
            Context context = getContext();
            if (context != null) {
                if (this.x0) {
                    i2 = context.getColor(R.color.coui_color_bottom_bar);
                }
                N1(i2);
            }
        }
    }

    public final void V3(boolean z) {
        ViewPager2 viewPager2 = this.g0;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setUserInputEnabled(z);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        RecyclerView recyclerView;
        LinearLayout linearLayout;
        ActionBar supportActionBar;
        ToolBarMarginAdjust toolBarMarginAdjust;
        ViewStub viewStub;
        COUISegmentButtonLayout F3;
        nda nda;
        nda nda2;
        noa noa;
        MultiLayerImageView multiLayerImageView;
        nbd nbd;
        COUISegmentButtonLayout cOUISegmentButtonLayout;
        COUISegmentButtonLayout cOUISegmentButtonLayout2;
        FrameLayout frameLayout;
        fma Z2;
        k3a k3a;
        DynamicMapCover dynamicMapCover;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.E0 = (MainTabToolbar) view.findViewById(R$id.mainTabToolbar);
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        this.h0 = new TabFragmentAdapter(childFragmentManager, lifecycle);
        View findViewById = view.findViewById(2131430701);
        ViewPager2 viewPager2 = (ViewPager2) findViewById;
        viewPager2.registerOnPageChangeCallback(this.e1);
        TabFragmentAdapter tabFragmentAdapter = this.h0;
        AppCompatActivity appCompatActivity = null;
        if (tabFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            tabFragmentAdapter = null;
        }
        viewPager2.setAdapter(tabFragmentAdapter);
        viewPager2.setSaveEnabled(false);
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        zm2.a(requireActivity, 400, new sql(this), 4);
        int i2 = this.w0;
        if (i2 != -1) {
            viewPager2.setCurrentItem(i2, false);
            this.w0 = -1;
        }
        Intrinsics.checkNotNull(viewPager2);
        View childAt = viewPager2.getChildAt(0);
        if (childAt instanceof RecyclerView) {
            recyclerView = (RecyclerView) childAt;
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.ypl
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    boolean z;
                    int i11 = TabFragment.f1;
                    TabFragment tabFragment = TabFragment.this;
                    Intrinsics.checkNotNullParameter(tabFragment, "this$0");
                    boolean z2 = false;
                    if (i3 == i7 && i4 == i8 && i5 == i9 && i6 == i10) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        fma Z22 = tabFragment.Z2();
                        if (Z22 != null) {
                            z2 = Z22.h();
                        }
                        if (!z2) {
                            tabFragment.C3("onLayoutChanged");
                        }
                    }
                }
            });
        }
        Intrinsics.checkNotNullExpressionValue(findViewById, "apply(...)");
        this.g0 = viewPager2;
        TabFragmentAdapter tabFragmentAdapter2 = this.h0;
        if (tabFragmentAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            tabFragmentAdapter2 = null;
        }
        TemplateFragment z = tabFragmentAdapter2.z(1);
        if (z instanceof MainTabAlbumSetFragment) {
            MainTabAlbumSetFragment mainTabAlbumSetFragment = (MainTabAlbumSetFragment) z;
            a aVar = this.W0;
            mainTabAlbumSetFragment.x0 = aVar;
            if (aVar != null) {
                DynamicMapCover dynamicMapCover2 = mainTabAlbumSetFragment.t0;
                if (dynamicMapCover2 != null) {
                    k3a = dynamicMapCover2.h;
                } else {
                    k3a = null;
                }
                if (k3a == null && (dynamicMapCover = mainTabAlbumSetFragment.t0) != null) {
                    dynamicMapCover.h = mainTabAlbumSetFragment.x0;
                }
            }
        }
        if (g3() && (Z2 = Z2()) != null) {
            if (ViewCompat.isAttachedToWindow(view)) {
                V3(!hma.k(Z2));
            } else {
                view.addOnAttachStateChangeListener(new tql(view, this, Z2));
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.main_tab_bottom_segment_navigation_layout, (ViewGroup) null);
        if (inflate instanceof LinearLayout) {
            linearLayout = (LinearLayout) inflate;
        } else {
            linearLayout = null;
        }
        this.j0 = linearLayout;
        if (linearLayout != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            linearLayout.setLayoutParams(layoutParams);
            FragmentActivity activity = getActivity();
            if (!(activity == null || (frameLayout = (FrameLayout) activity.findViewById(2131428114)) == null)) {
                frameLayout.addView(linearLayout);
            }
            linearLayout.setOnTouchListener(new zpl(this, 0));
        }
        LinearLayout linearLayout2 = this.j0;
        if (linearLayout2 != null) {
            this.l0 = (FrameLayout) linearLayout2.findViewById(R$id.fl_tab_left);
            this.m0 = (FrameLayout) linearLayout2.findViewById(R$id.fl_tab_right);
            BlurButtonWrapperView blurButtonWrapperView = (BlurButtonWrapperView) linearLayout2.findViewById(R$id.main_segment_wrapper_view);
            if (blurButtonWrapperView != null) {
                Intrinsics.checkNotNull(blurButtonWrapperView);
                if (blurButtonWrapperView.getButtonView() instanceof COUISegmentButtonLayout) {
                    View buttonView = blurButtonWrapperView.getButtonView();
                    if (buttonView != null) {
                        cOUISegmentButtonLayout2 = (COUISegmentButtonLayout) buttonView;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.coui.appcompat.segmentbutton.COUISegmentButtonLayout");
                    }
                } else {
                    cOUISegmentButtonLayout2 = null;
                }
                if (cOUISegmentButtonLayout2 != null) {
                    Y3(cOUISegmentButtonLayout2);
                }
            } else {
                blurButtonWrapperView = null;
            }
            this.n0 = blurButtonWrapperView;
            BlurButtonWrapperView blurButtonWrapperView2 = (BlurButtonWrapperView) linearLayout2.findViewById(R$id.picked_segment_wrapper_view);
            if (blurButtonWrapperView2 != null) {
                Intrinsics.checkNotNull(blurButtonWrapperView2);
                if (blurButtonWrapperView2.getButtonView() instanceof COUISegmentButtonLayout) {
                    View buttonView2 = blurButtonWrapperView2.getButtonView();
                    if (buttonView2 != null) {
                        cOUISegmentButtonLayout = (COUISegmentButtonLayout) buttonView2;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.coui.appcompat.segmentbutton.COUISegmentButtonLayout");
                    }
                } else {
                    cOUISegmentButtonLayout = null;
                }
                if (cOUISegmentButtonLayout != null) {
                    Y3(cOUISegmentButtonLayout);
                }
            } else {
                blurButtonWrapperView2 = null;
            }
            this.o0 = blurButtonWrapperView2;
            this.p0 = (BlurButtonWrapperView) linearLayout2.findViewById(R$id.filter_button_wrapper_view);
            this.q0 = (ImageView) linearLayout2.findViewById(R$id.iv_segment_filter_highlight);
            this.r0 = (BlurButtonWrapperView) linearLayout2.findViewById(R$id.picked_button_wrapper_view);
            this.u0 = (BlurButtonWrapperView) linearLayout2.findViewById(R$id.album_sort_wrapper_view);
            this.v0 = (BlurButtonWrapperView) linearLayout2.findViewById(R$id.album_add_wrapper_view);
            TabFragmentAdapter tabFragmentAdapter3 = this.h0;
            if (tabFragmentAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                tabFragmentAdapter3 = null;
            }
            TemplateFragment z2 = tabFragmentAdapter3.z(0);
            if (z2 instanceof nda) {
                nda = (nda) z2;
            } else {
                nda = null;
            }
            if (nda != null) {
                BlurButtonWrapperView blurButtonWrapperView3 = this.p0;
                if (blurButtonWrapperView3 != null) {
                    U3(this, blurButtonWrapperView3, false, null, new hql(nda), 3);
                }
                ImageView imageView = this.q0;
                if (imageView != null) {
                    U3(this, imageView, false, null, new iql(nda), 3);
                }
                BlurButtonWrapperView blurButtonWrapperView4 = this.r0;
                if (blurButtonWrapperView4 != null) {
                    if (blurButtonWrapperView4.getButtonView() instanceof MultiLayerImageView) {
                        View buttonView3 = blurButtonWrapperView4.getButtonView();
                        if (buttonView3 != null) {
                            multiLayerImageView = (MultiLayerImageView) buttonView3;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.oplus.gallery.basebiz.widget.MultiLayerImageView");
                        }
                    } else {
                        multiLayerImageView = null;
                    }
                    if (!(multiLayerImageView instanceof MultiLayerImageView)) {
                        multiLayerImageView = null;
                    }
                    if (multiLayerImageView != null) {
                        nbd = new nbd(multiLayerImageView, 0);
                    } else {
                        nbd = null;
                    }
                    U3(this, blurButtonWrapperView4, false, nbd, new jql(this, nda), 1);
                }
            }
            TabFragmentAdapter tabFragmentAdapter4 = this.h0;
            if (tabFragmentAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                tabFragmentAdapter4 = null;
            }
            TemplateFragment z3 = tabFragmentAdapter4.z(1);
            if (z3 instanceof nda) {
                nda2 = (nda) z3;
            } else {
                nda2 = null;
            }
            if (nda2 != null) {
                BlurButtonWrapperView blurButtonWrapperView5 = this.u0;
                if (blurButtonWrapperView5 != null) {
                    U3(this, blurButtonWrapperView5, false, null, new kql(nda2), 3);
                }
                BlurButtonWrapperView blurButtonWrapperView6 = this.v0;
                if (blurButtonWrapperView6 != null) {
                    U3(this, blurButtonWrapperView6, false, null, new lql(nda2), 3);
                }
            }
            TabFragmentAdapter tabFragmentAdapter5 = this.h0;
            if (tabFragmentAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                tabFragmentAdapter5 = null;
            }
            TemplateFragment z4 = tabFragmentAdapter5.z(0);
            if (z4 instanceof noa) {
                noa = (noa) z4;
            } else {
                noa = null;
            }
            this.Z0 = noa;
        }
        LinearLayout linearLayout3 = this.j0;
        if (linearLayout3 != null) {
            linearLayout3.post(new aql(this, 0));
        }
        ViewPager2 viewPager22 = this.g0;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager22 = null;
        }
        X3(viewPager22.getCurrentItem());
        COUISegmentButtonLayout F32 = F3();
        if (F32 != null) {
            F32.setSegmentButtons(new String[]{F32.getResources().getString(R$string.main_fragment_title_timeline), F32.getResources().getString(R$string.main_fragment_title_all_album)});
            F32.setOnSelectedSegmentChangeListener(new hok(this, 1));
            M3(F32, true, true);
        }
        if (bgi.f2359a && (F3 = F3()) != null) {
            F3.getViewTreeObserver().addOnDrawListener(new zql(this, F3));
        }
        kg8.c("TabFragment", 3, new gql(currentTimeMillis));
        if (O3()) {
            View view2 = getView();
            if (view2 != null) {
                viewStub = (ViewStub) view2.findViewById(R$id.main_timeline_picked_view_stub);
            } else {
                viewStub = null;
            }
            this.i0 = viewStub;
        }
        MainTabToolbar mainTabToolbar = this.E0;
        if (!(mainTabToolbar == null || (toolBarMarginAdjust = this.Z) == null)) {
            toolBarMarginAdjust.v(mainTabToolbar);
        }
        yim.b(this, false, 2, null, null, 28);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.setTitle(R$string.base_toolbar_default_title);
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity3;
        }
        if (!(appCompatActivity == null || (supportActionBar = appCompatActivity.getSupportActionBar()) == null)) {
            supportActionBar.setDisplayHomeAsUpEnabled(false);
        }
        MainTabToolbar mainTabToolbar2 = this.E0;
        if (mainTabToolbar2 != null) {
            U3(this, mainTabToolbar2.getSearchButtonWrapperView(), false, null, new oql(this), 3);
            U3(this, mainTabToolbar2.getCancelButtonWrapperView(), true, null, new pql(this), 2);
            U3(this, mainTabToolbar2.getOverflowButtonWrapperView(), false, null, new qql(this), 3);
            B(true);
        }
        ImageView imageView2 = (ImageView) this.F0.getValue();
        if (imageView2 != null) {
            imageView2.setAlpha(0.0f);
            imageView2.setVisibility(0);
        }
        ImageView H3 = H3();
        if (H3 != null) {
            H3.setAlpha(0.0f);
        }
        ImageView imageView3 = (ImageView) this.G0.getValue();
        if (imageView3 != null) {
            imageView3.getBackground().setAlpha(0);
            imageView3.getViewTreeObserver().addOnGlobalLayoutListener(new rql(imageView3, this));
        }
    }

    public final void W3(boolean z) {
        boolean z2;
        BlurButtonWrapperView blurButtonWrapperView = this.n0;
        if (blurButtonWrapperView != null) {
            blurButtonWrapperView.b(z);
            boolean z3 = false;
            if (blurButtonWrapperView.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                xna D3 = D3();
                if (D3 != null) {
                    z3 = D3.I1();
                }
                blurButtonWrapperView.a(1.0f, z3);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0037  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void X3(int r6) {
        /*
            r5 = this;
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            boolean r6 = r5.N3(r6)
            android.widget.ImageView r0 = r5.q0
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x000f
            goto L_0x003c
        L_0x000f:
            if (r6 == 0) goto L_0x0032
            boolean r3 = r5.P3()
            if (r3 != 0) goto L_0x0032
            com.oplus.gallery.basebiz.widget.BlurButtonWrapperView r3 = r5.p0
            if (r3 == 0) goto L_0x002d
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r4)
            int r4 = com.oplus.gallery.foundation.util.R$id.tag_is_highlight
            java.lang.Object r3 = r3.getTag(r4)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            goto L_0x002e
        L_0x002d:
            r3 = r2
        L_0x002e:
            if (r3 == 0) goto L_0x0032
            r3 = r1
            goto L_0x0033
        L_0x0032:
            r3 = r2
        L_0x0033:
            if (r3 == 0) goto L_0x0037
            r3 = r2
            goto L_0x0039
        L_0x0037:
            r3 = 8
        L_0x0039:
            r0.setVisibility(r3)
        L_0x003c:
            com.oplus.gallery.basebiz.widget.BlurButtonWrapperView r0 = r5.p0
            if (r0 == 0) goto L_0x004e
            if (r6 == 0) goto L_0x004a
            boolean r3 = r5.P3()
            if (r3 != 0) goto L_0x004a
            r3 = r1
            goto L_0x004b
        L_0x004a:
            r3 = r2
        L_0x004b:
            r0.b(r3)
        L_0x004e:
            com.oplus.gallery.basebiz.widget.BlurButtonWrapperView r0 = r5.r0
            if (r0 == 0) goto L_0x0066
            boolean r3 = r5.O3()
            if (r3 == 0) goto L_0x0062
            if (r6 == 0) goto L_0x0062
            boolean r3 = r5.P3()
            if (r3 != 0) goto L_0x0062
            r3 = r1
            goto L_0x0063
        L_0x0062:
            r3 = r2
        L_0x0063:
            r0.b(r3)
        L_0x0066:
            com.oplus.gallery.basebiz.widget.BlurButtonWrapperView r0 = r5.u0
            if (r0 == 0) goto L_0x006f
            r3 = r6 ^ 1
            r0.b(r3)
        L_0x006f:
            com.oplus.gallery.basebiz.widget.BlurButtonWrapperView r0 = r5.v0
            if (r0 == 0) goto L_0x0078
            r3 = r6 ^ 1
            r0.b(r3)
        L_0x0078:
            if (r6 == 0) goto L_0x0085
            boolean r6 = r5.P3()
            if (r6 == 0) goto L_0x0085
            boolean r6 = r5.x0
            if (r6 != 0) goto L_0x0085
            goto L_0x0086
        L_0x0085:
            r1 = r2
        L_0x0086:
            android.widget.LinearLayout r6 = r5.s0
            if (r6 != 0) goto L_0x008b
            goto L_0x0092
        L_0x008b:
            if (r1 == 0) goto L_0x008e
            goto L_0x008f
        L_0x008e:
            r2 = 4
        L_0x008f:
            r6.setVisibility(r2)
        L_0x0092:
            com.oplus.gallery.basebiz.widget.BlurButtonWrapperView r6 = r5.t0
            if (r6 == 0) goto L_0x0099
            r6.b(r1)
        L_0x0099:
            com.oplus.gallery.basebiz.widget.BlurButtonWrapperView r5 = r5.o0
            if (r5 == 0) goto L_0x00a0
            r5.b(r1)
        L_0x00a0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.tab.TabFragment.X3(int):void");
    }

    public final void Y3(COUISegmentButtonLayout cOUISegmentButtonLayout) {
        Context context = getContext();
        if (context != null) {
            cOUISegmentButtonLayout.setSegmentButtonDrawDelegate(new x(this, context));
            cOUISegmentButtonLayout.invalidate();
        }
    }

    @Override // com.oplus.aiunit.vision.bda
    public final void Z0(boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        int i6 = 0;
        if (!z) {
            if (!l()) {
                fma Z2 = Z2();
                if (Z2 != null) {
                    z2 = Z2.h();
                } else {
                    z2 = false;
                }
                if (!z2 && isResumed()) {
                    MainTabToolbar mainTabToolbar = this.E0;
                    if (mainTabToolbar == null || !mainTabToolbar.isInLayout()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        xna D3 = D3();
        if (D3 != null) {
            boolean z4 = this.x0;
            MainTabToolbar mainTabToolbar2 = this.E0;
            if (mainTabToolbar2 != null) {
                MainTabToolbar.h(mainTabToolbar2, D3.l0(null));
                mainTabToolbar2.setTitleShadowVisible(D3.j1());
                BlurButtonWrapperView searchButtonWrapperView = mainTabToolbar2.getSearchButtonWrapperView();
                boolean z5 = !z4;
                if (z5) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                searchButtonWrapperView.setVisibility(i2);
                BlurButtonWrapperView overflowButtonWrapperView = mainTabToolbar2.getOverflowButtonWrapperView();
                if (z5) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                overflowButtonWrapperView.setVisibility(i3);
                BlurButtonWrapperView cancelButtonWrapperView = mainTabToolbar2.getCancelButtonWrapperView();
                if (!z4) {
                    i6 = 8;
                }
                cancelButtonWrapperView.setVisibility(i6);
                String x0 = D3.x0(null);
                Resources resources = mainTabToolbar2.getResources();
                if (this.x0) {
                    i4 = R$dimen.main_tab_toolbar_subtitle_text_size_select_mode;
                } else {
                    i4 = R$dimen.main_tab_toolbar_subtitle_text_size_normal;
                }
                MainTabToolbar.f(mainTabToolbar2, x0);
                MainTabToolbar.g(mainTabToolbar2, true ^ StringsKt.isBlank(x0));
                MainTabToolbar.e(mainTabToolbar2, (float) resources.getDimensionPixelSize(i4));
                if (Intrinsics.areEqual(rcm.j.get(), Boolean.TRUE)) {
                    i5 = 48;
                } else {
                    i5 = 17;
                }
                mainTabToolbar2.setButtonsGravity(i5);
                MainTabToolbar.i(mainTabToolbar2, D3.m1(null));
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.main_tab_layout;
    }

    public final void Z3(boolean z) {
        boolean z2;
        int i2;
        float f2;
        if (hma.j(Z2())) {
            if (!N3(null) || !P3() || z) {
                int i3 = 0;
                if (!hma.k(Z2()) || !hma.i(Z2())) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                W3(!z2);
                LinearLayout linearLayout = this.j0;
                if (linearLayout != null) {
                    if (z2) {
                        i3 = ((Number) this.N0.getValue()).intValue();
                    }
                    linearLayout.setPadding(i3, linearLayout.getPaddingTop(), i3, linearLayout.getPaddingBottom());
                    if (O3()) {
                        BlurButtonWrapperView blurButtonWrapperView = this.n0;
                        if (blurButtonWrapperView != null) {
                            ViewGroup.LayoutParams layoutParams = blurButtonWrapperView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            if (z2) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            layoutParams2.weight = f2;
                            return;
                        }
                        return;
                    }
                    if (z2) {
                        i2 = 8388629;
                    } else {
                        i2 = 17;
                    }
                    linearLayout.setGravity(i2);
                }
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        int i2;
        Resources resources;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        if (bVar.f14055a.b()) {
            Context context = getContext();
            if (context == null || (resources = context.getResources()) == null) {
                i2 = 0;
            } else {
                i2 = resources.getDimensionPixelSize(R$dimen.main_tab_toolbar_horizontal_padding);
            }
            MainTabToolbar mainTabToolbar = this.E0;
            if (mainTabToolbar != null) {
                MainTabToolbar.c(mainTabToolbar, i2, i2);
            }
            if (this.a1) {
                C3("onAppUiStateChanged");
            }
            a4();
        }
    }

    public final void a4() {
        Context context;
        int i2;
        if (O3() && hma.j(Z2()) && (context = getContext()) != null) {
            if (!hma.k(Z2())) {
                i2 = ((Number) this.K0.getValue()).intValue();
            } else if (ogj.o(context)) {
                i2 = ((Number) this.L0.getValue()).intValue();
            } else {
                i2 = ((Number) this.M0.getValue()).intValue();
            }
            LinearLayout linearLayout = this.k0;
            if (linearLayout != null) {
                linearLayout.post(new vpl(i2, 0, this));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bda
    public final void b0(boolean z, boolean z2, boolean z3) {
        BlurButtonWrapperView blurButtonWrapperView;
        Drawable layerIcon;
        boolean z4;
        MultiLayerImageView multiLayerImageView;
        Drawable layerIcon2;
        BlurButtonWrapperView blurButtonWrapperView2 = this.r0;
        MultiLayerImageView multiLayerImageView2 = null;
        boolean z5 = true;
        if (blurButtonWrapperView2 != null) {
            if (z || z2) {
                z4 = false;
            } else {
                z4 = true;
            }
            blurButtonWrapperView2.setEnabled(z4);
            if (blurButtonWrapperView2.getButtonView() instanceof MultiLayerImageView) {
                View buttonView = blurButtonWrapperView2.getButtonView();
                if (buttonView != null) {
                    multiLayerImageView = (MultiLayerImageView) buttonView;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.oplus.gallery.basebiz.widget.MultiLayerImageView");
                }
            } else {
                multiLayerImageView = null;
            }
            if (!(multiLayerImageView == null || (layerIcon2 = multiLayerImageView.getLayerIcon()) == null)) {
                int J3 = J3(blurButtonWrapperView2);
                Intrinsics.checkNotNullParameter(layerIcon2, "<this>");
                DrawableCompat.setTint(layerIcon2, J3);
            }
        }
        if (!z3 && (blurButtonWrapperView = this.p0) != null) {
            if (z && (!z || !z2)) {
                z5 = false;
            }
            blurButtonWrapperView.setEnabled(z5);
            if (blurButtonWrapperView.getButtonView() instanceof MultiLayerImageView) {
                View buttonView2 = blurButtonWrapperView.getButtonView();
                if (buttonView2 != null) {
                    multiLayerImageView2 = (MultiLayerImageView) buttonView2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.oplus.gallery.basebiz.widget.MultiLayerImageView");
                }
            }
            if (multiLayerImageView2 != null && (layerIcon = multiLayerImageView2.getLayerIcon()) != null) {
                int J32 = J3(blurButtonWrapperView);
                Intrinsics.checkNotNullParameter(layerIcon, "<this>");
                DrawableCompat.setTint(layerIcon, J32);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b4(int r5) {
        /*
            r4 = this;
            android.content.Context r0 = r4.getContext()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r5 = r4.N3(r5)
            boolean r1 = com.oplus.aiunit.vision.nj1.c()
            r2 = 1
            r1 = r1 ^ r2
            boolean r3 = com.coui.appcompat.darkmode.COUIDarkModeUtil.isNightMode(r0)
            if (r1 == 0) goto L_0x001e
            if (r3 == 0) goto L_0x001e
            goto L_0x001f
        L_0x001e:
            r2 = 0
        L_0x001f:
            if (r5 == 0) goto L_0x0027
            if (r2 == 0) goto L_0x0027
            r2 = 2131231863(0x7f080477, float:1.807982E38)
            goto L_0x0038
        L_0x0027:
            if (r5 == 0) goto L_0x002f
            if (r2 != 0) goto L_0x002f
            r2 = 2131231862(0x7f080476, float:1.8079817E38)
            goto L_0x0038
        L_0x002f:
            if (r1 == 0) goto L_0x0035
            r2 = 2131231763(0x7f080413, float:1.8079616E38)
            goto L_0x0038
        L_0x0035:
            r2 = 2131231766(0x7f080416, float:1.8079622E38)
        L_0x0038:
            if (r5 == 0) goto L_0x0041
            boolean r3 = r4.W()
            if (r3 != 0) goto L_0x0041
            goto L_0x0057
        L_0x0041:
            if (r5 == 0) goto L_0x004b
            boolean r3 = r4.S0
            if (r3 == 0) goto L_0x004b
            r5 = 2131231743(0x7f0803ff, float:1.8079576E38)
            goto L_0x005a
        L_0x004b:
            if (r5 == 0) goto L_0x0051
            r5 = 2131231861(0x7f080475, float:1.8079815E38)
            goto L_0x005a
        L_0x0051:
            if (r1 == 0) goto L_0x0057
            r5 = 2131231745(0x7f080401, float:1.807958E38)
            goto L_0x005a
        L_0x0057:
            r5 = 2131231744(0x7f080400, float:1.8079578E38)
        L_0x005a:
            kotlin.Lazy r1 = r4.F0
            java.lang.Object r1 = r1.getValue()
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            if (r1 != 0) goto L_0x0065
            goto L_0x006c
        L_0x0065:
            android.graphics.drawable.Drawable r2 = com.oplus.aiunit.vision.wv5.d(r2, r0)
            r1.setBackground(r2)
        L_0x006c:
            android.widget.ImageView r4 = r4.H3()
            if (r4 != 0) goto L_0x0073
            goto L_0x007a
        L_0x0073:
            android.graphics.drawable.Drawable r5 = com.oplus.aiunit.vision.wv5.d(r5, r0)
            r4.setBackground(r5)
        L_0x007a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.tab.TabFragment.b4(int):void");
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState2, "oldState");
        if (this.x0 || sidePaneState.isVisible()) {
            z = false;
        } else {
            z = true;
        }
        V3(z);
        C3("onSidePaneStateChanged");
        S3();
        if (O3()) {
            ViewPager2 viewPager2 = this.g0;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            if (N3(Integer.valueOf(viewPager2.getCurrentItem()))) {
                fma Z2 = Z2();
                if (Z2 == null || !(!Z2.c())) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    SidePaneState sidePaneState3 = SidePaneState.GONE;
                    if ((sidePaneState != sidePaneState3 || sidePaneState2 == sidePaneState3) && (sidePaneState == sidePaneState3 || sidePaneState2 != sidePaneState3)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        K3(P3(), true);
                    } else {
                        a4();
                    }
                }
            }
        }
        Z3(false);
    }

    @Override // com.oplus.aiunit.vision.rla
    public final void exitSelectionMode() {
        TabFragmentAdapter tabFragmentAdapter = this.h0;
        rla rla = null;
        if (tabFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            tabFragmentAdapter = null;
        }
        TemplateFragment z = tabFragmentAdapter.z(this.w0);
        if (z instanceof rla) {
            rla = (rla) z;
        }
        if (rla != null) {
            rla.exitSelectionMode();
        }
        h(false);
    }

    @Override // com.oplus.aiunit.vision.bda
    public final void g(int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        xna D3;
        fma Z2;
        qi8.d("TabFragment.checkPageImmersiveState");
        TabFragmentAdapter tabFragmentAdapter = this.h0;
        if (tabFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            tabFragmentAdapter = null;
        }
        TemplateFragment z5 = tabFragmentAdapter.z(this.w0);
        boolean z6 = false;
        if (z5 == null || z5.isAdded()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            return;
        }
        if (!N3(null) || this.O0) {
            fma Z22 = Z2();
            if (Z22 != null) {
                z4 = Z22.h();
            } else {
                z4 = false;
            }
            if (!z4) {
                if (!(!hma.g(Z2()) || (D3 = D3()) == null || (Z2 = Z2()) == null)) {
                    Z2.e(!D3.u());
                }
                if (z2 && !this.S0 && !this.X0) {
                    z6 = true;
                }
                TemplateFragment.I2(this, i2, z, z6, 8);
                B3(z, z6);
                qi8.g();
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean g3() {
        return hma.j(Z2());
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getAffinities() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getContainer() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.d0;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Lifecycle.Event getLifeCycleEvent() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) this.e0.getValue();
    }

    @Override // com.oplus.aiunit.vision.bda
    public final void h(boolean z) {
        xna D3;
        boolean z2;
        ValueAnimator valueAnimator;
        LinearLayout linearLayout;
        List<BlurButtonWrapperView> list;
        ViewGroup F1;
        boolean z3;
        ValueAnimator valueAnimator2;
        float f2;
        float f3;
        boolean z4;
        ValueAnimator valueAnimator3;
        Float f4;
        float f5;
        f5c f5c;
        kg8.i("TabFragment", new p(this, z), 2);
        COUISegmentButtonLayout F3 = F3();
        if (F3 != null) {
            F3.setEnabled(!z);
        }
        if (!(this.x0 == z || (D3 = D3()) == null)) {
            boolean u2 = D3.u();
            boolean I1 = D3.I1();
            this.x0 = z;
            S3();
            if (z || hma.k(Z2())) {
                z2 = false;
            } else {
                z2 = true;
            }
            V3(z2);
            boolean z5 = !yca.a.d(this);
            if (this.D0 == null) {
                MainTabToolbar mainTabToolbar = this.E0;
                if (mainTabToolbar != null) {
                    f5c = new f5c(mainTabToolbar);
                } else {
                    f5c = null;
                }
                this.D0 = f5c;
            }
            f5c f5c2 = this.D0;
            if (f5c2 != null) {
                ValueAnimator valueAnimator4 = f5c2.f;
                valueAnimator4.removeAllListeners();
                valueAnimator4.addListener(new d5c(f5c2));
                ValueAnimator valueAnimator5 = f5c2.g;
                valueAnimator5.removeAllListeners();
                valueAnimator5.addListener(new e5c(f5c2));
                f5c2.c = z;
                f5c2.b = u2;
                q qVar = new q(this, z5);
                Intrinsics.checkNotNullParameter(qVar, "listener");
                f5c2.d = qVar;
                r rVar = new r(this, D3, z);
                Intrinsics.checkNotNullParameter(rVar, "listener");
                f5c2.e = rVar;
                if (z5) {
                    boolean z6 = f5c2.c;
                    MainTabToolbar mainTabToolbar2 = f5c2.f3997a;
                    for (View view : mainTabToolbar2.b(z6)) {
                        view.setVisibility(4);
                        f5c2.a(0.0f, view);
                    }
                    Function0<Unit> function0 = f5c2.d;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    for (View view2 : mainTabToolbar2.a(f5c2.c)) {
                        view2.setVisibility(0);
                        f5c2.a(1.0f, view2);
                    }
                    Function0<Unit> function02 = f5c2.e;
                    if (function02 != null) {
                        function02.invoke();
                    }
                } else if (!f5c2.b()) {
                    valueAnimator4.start();
                } else if (f5c2.b()) {
                    if (valueAnimator4.isStarted() || valueAnimator4.isRunning()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        valueAnimator3 = valueAnimator4;
                    } else {
                        valueAnimator3 = valueAnimator5;
                    }
                    Object animatedValue = valueAnimator3.getAnimatedValue();
                    if (animatedValue instanceof Float) {
                        f4 = (Float) animatedValue;
                    } else {
                        f4 = null;
                    }
                    if (f4 != null) {
                        f5 = f4.floatValue();
                    } else {
                        f5 = 0.0f;
                    }
                    valueAnimator4.removeAllListeners();
                    valueAnimator5.removeAllListeners();
                    valueAnimator3.cancel();
                    valueAnimator4.removeAllListeners();
                    valueAnimator4.addListener(new d5c(f5c2));
                    valueAnimator5.removeAllListeners();
                    valueAnimator5.addListener(new e5c(f5c2));
                    if (z4) {
                        valueAnimator5.setFloatValues(f5, 1.0f);
                        valueAnimator4.start();
                        valueAnimator4.end();
                    } else {
                        valueAnimator4.setFloatValues(f5, 0.0f);
                        valueAnimator4.start();
                    }
                }
            }
            TabFragmentAdapter tabFragmentAdapter = this.h0;
            if (tabFragmentAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                tabFragmentAdapter = null;
            }
            ViewPager2 viewPager2 = this.g0;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            TemplateFragment z7 = tabFragmentAdapter.z(viewPager2.getCurrentItem());
            if (!(z7 == null || (linearLayout = this.j0) == null)) {
                ArrayList arrayList = new ArrayList();
                if (!N3(null)) {
                    list = CollectionsKt.filterNotNull(arrayList);
                } else {
                    if (O3() && P3()) {
                        arrayList.add(this.o0);
                        arrayList.add(this.t0);
                    }
                    if (!P3()) {
                        if (!hma.j(Z2()) || !hma.k(Z2()) || !hma.i(Z2())) {
                            arrayList.add(this.n0);
                        }
                        if (O3()) {
                            arrayList.add(this.r0);
                        }
                        arrayList.add(this.p0);
                    }
                    list = CollectionsKt.filterNotNull(arrayList);
                }
                BottomNavigationView Q2 = z7.Q2();
                if (!(Q2 == null || !(z7 instanceof xna) || (F1 = ((xna) z7).F1()) == null)) {
                    if (this.A0 == null) {
                        this.A0 = new oc2(F1, linearLayout, Q2);
                    }
                    oc2 oc2 = this.A0;
                    if (oc2 != null) {
                        oc2.j = list;
                        oc2.k = this.d1;
                        ValueAnimator valueAnimator6 = oc2.h;
                        valueAnimator6.removeAllListeners();
                        valueAnimator6.addListener(new mc2(oc2));
                        ValueAnimator valueAnimator7 = oc2.i;
                        valueAnimator7.removeAllListeners();
                        valueAnimator7.addListener(new nc2(oc2));
                        oc2.d = this.x0;
                        oc2.e = I1;
                        s sVar = new s(this);
                        Intrinsics.checkNotNullParameter(sVar, "listener");
                        oc2.g = sVar;
                        if (z5) {
                            oc2.c(oc2.d);
                            oc2.b(!oc2.d);
                            if (oc2.d) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            oc2.e(f2);
                            if (oc2.d) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            oc2.d(f3);
                            Function0<Unit> function03 = oc2.g;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        } else if (!oc2.a()) {
                            valueAnimator6.start();
                        } else if (oc2.a()) {
                            if (valueAnimator6.isStarted() || valueAnimator6.isRunning()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                valueAnimator2 = valueAnimator6;
                            } else {
                                valueAnimator2 = valueAnimator7;
                            }
                            Object animatedValue2 = valueAnimator2.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                            float floatValue = ((Float) animatedValue2).floatValue();
                            valueAnimator6.removeAllListeners();
                            valueAnimator7.removeAllListeners();
                            valueAnimator2.cancel();
                            valueAnimator6.removeAllListeners();
                            valueAnimator6.addListener(new mc2(oc2));
                            valueAnimator7.removeAllListeners();
                            valueAnimator7.addListener(new nc2(oc2));
                            if (z3) {
                                valueAnimator7.setFloatValues(floatValue, 1.0f);
                                valueAnimator6.start();
                                valueAnimator6.end();
                            } else {
                                valueAnimator6.setFloatValues(floatValue, 0.0f);
                                valueAnimator6.start();
                            }
                        }
                    }
                }
            }
            ValueAnimator valueAnimator8 = this.J0;
            if (valueAnimator8 != null) {
                valueAnimator8.cancel();
            }
            if (I1) {
                if (z) {
                    valueAnimator = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimator.setDuration(210L);
                    valueAnimator.setInterpolator(new ghh(s3c.f9748a));
                    Intrinsics.checkNotNullExpressionValue(valueAnimator, "apply(...)");
                } else {
                    valueAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimator.setDuration(288L);
                    valueAnimator.setInterpolator(new r3c(s3c.b));
                    Intrinsics.checkNotNullExpressionValue(valueAnimator, "apply(...)");
                }
                valueAnimator.setDuration(300L);
                valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.wpl
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator9) {
                        Float f6;
                        float f7;
                        int i2 = TabFragment.f1;
                        TabFragment tabFragment = TabFragment.this;
                        Intrinsics.checkNotNullParameter(tabFragment, "this$0");
                        Intrinsics.checkNotNullParameter(valueAnimator9, "it");
                        ImageView H3 = tabFragment.H3();
                        if (H3 != null) {
                            Object animatedValue3 = valueAnimator9.getAnimatedValue();
                            if (animatedValue3 instanceof Float) {
                                f6 = (Float) animatedValue3;
                            } else {
                                f6 = null;
                            }
                            if (f6 != null) {
                                f7 = f6.floatValue();
                            } else {
                                f7 = 0.0f;
                            }
                            H3.setAlpha(f7);
                        }
                    }
                });
                valueAnimator.addListener(new eql(this, z));
                valueAnimator.start();
                this.J0 = valueAnimator;
            }
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new f(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isChild() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isInBackground() {
        return yca.a.c(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isInForeground() {
        return yca.a.d(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnDestroy() {
        return yca.a.e(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnPause() {
        return yca.a.f(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnPreload() {
        return yca.a.g(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnStart() {
        return yca.a.h(this);
    }

    @Override // com.oplus.aiunit.vision.bda
    public final boolean l() {
        f5c f5c = this.D0;
        if (f5c != null) {
            return f5c.b();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.bda
    public final int l1() {
        MainTabToolbar mainTabToolbar = this.E0;
        if (mainTabToolbar != null) {
            return mainTabToolbar.getBottom();
        }
        return 0;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void m3(gnb gnb, wj5 wj5, ArrayList arrayList) {
        TextView textView;
        MultiLayerImageView multiLayerImageView;
        Drawable layerIcon;
        Intrinsics.checkNotNullParameter(gnb, "lightNightDriver");
        Intrinsics.checkNotNullParameter(wj5, "directionAnimDriver");
        Intrinsics.checkNotNullParameter(arrayList, "elementList");
        super.m3(gnb, wj5, arrayList);
        xna D3 = D3();
        if (D3 != null) {
            FragmentActivity activity = getActivity();
            boolean z = false;
            if (activity != null) {
                thm thm = new thm(activity, gnb, false);
                thm.f();
                arrayList.add(thm);
            }
            boolean u2 = D3.u();
            if (this.P0 != u2) {
                z = true;
            }
            this.P0 = u2;
            ImageView imageView = (ImageView) this.F0.getValue();
            if (imageView != null) {
                zhm zhm = new zhm(imageView, wj5, z, u2);
                zhm.f();
                arrayList.add(zhm);
            }
            ImageView imageView2 = (ImageView) this.G0.getValue();
            if (imageView2 != null) {
                vql vql = new vql(imageView2, wj5, z, u2);
                vql.f();
                arrayList.add(vql);
            }
            MainTabToolbar mainTabToolbar = this.E0;
            if (mainTabToolbar != null) {
                ajm ajm = new ajm(mainTabToolbar, gnb);
                ajm.f();
                arrayList.add(ajm);
                Context context = mainTabToolbar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                zim zim = new zim(context, mainTabToolbar, gnb);
                zim.f();
                arrayList.add(zim);
                BlurButtonWrapperView cancelButtonWrapperView = mainTabToolbar.getCancelButtonWrapperView();
                MultiLayerImageView multiLayerImageView2 = null;
                if (cancelButtonWrapperView.getButtonView() instanceof TextView) {
                    View buttonView = cancelButtonWrapperView.getButtonView();
                    if (buttonView != null) {
                        textView = (TextView) buttonView;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
                    }
                } else {
                    textView = null;
                }
                if (textView != null) {
                    View blurLayerView = cancelButtonWrapperView.getBlurLayerView();
                    Context context2 = mainTabToolbar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    xhm xhm = new xhm(context2, textView, gnb);
                    xhm.f();
                    arrayList.add(xhm);
                    Context context3 = mainTabToolbar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    Drawable background = blurLayerView.getBackground();
                    Intrinsics.checkNotNullExpressionValue(background, "getBackground(...)");
                    nhm nhm = new nhm(context3, background, wj5);
                    nhm.f();
                    arrayList.add(nhm);
                }
                if (!this.x0) {
                    BlurButtonWrapperView searchButtonWrapperView = mainTabToolbar.getSearchButtonWrapperView();
                    if (searchButtonWrapperView.getButtonView() instanceof MultiLayerImageView) {
                        View buttonView2 = searchButtonWrapperView.getButtonView();
                        if (buttonView2 != null) {
                            multiLayerImageView = (MultiLayerImageView) buttonView2;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.oplus.gallery.basebiz.widget.MultiLayerImageView");
                        }
                    } else {
                        multiLayerImageView = null;
                    }
                    if (!(multiLayerImageView == null || (layerIcon = multiLayerImageView.getLayerIcon()) == null)) {
                        View blurLayerView2 = searchButtonWrapperView.getBlurLayerView();
                        wql wql = new wql(mainTabToolbar, layerIcon, gnb);
                        wql.f();
                        arrayList.add(wql);
                        Context context4 = mainTabToolbar.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        Drawable background2 = blurLayerView2.getBackground();
                        Intrinsics.checkNotNullExpressionValue(background2, "getBackground(...)");
                        nhm nhm2 = new nhm(context4, background2, wj5);
                        nhm2.f();
                        arrayList.add(nhm2);
                    }
                    BlurButtonWrapperView overflowButtonWrapperView = mainTabToolbar.getOverflowButtonWrapperView();
                    if (overflowButtonWrapperView.getButtonView() instanceof MultiLayerImageView) {
                        View buttonView3 = overflowButtonWrapperView.getButtonView();
                        if (buttonView3 != null) {
                            multiLayerImageView2 = (MultiLayerImageView) buttonView3;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.oplus.gallery.basebiz.widget.MultiLayerImageView");
                        }
                    }
                    if (multiLayerImageView2 != null) {
                        View blurLayerView3 = overflowButtonWrapperView.getBlurLayerView();
                        Drawable layerIcon2 = multiLayerImageView2.getLayerIcon();
                        if (layerIcon2 != null) {
                            xql xql = new xql(mainTabToolbar, layerIcon2, gnb);
                            xql.f();
                            arrayList.add(xql);
                            Context context5 = mainTabToolbar.getContext();
                            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                            Drawable background3 = blurLayerView3.getBackground();
                            Intrinsics.checkNotNullExpressionValue(background3, "getBackground(...)");
                            nhm nhm3 = new nhm(context5, background3, wj5);
                            nhm3.f();
                            arrayList.add(nhm3);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            fragment.onActivityResult(i2, i3, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        GalleryApplication galleryApplication;
        Object obj;
        Context context = getContext();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(eoa.class);
            } else {
                obj = th;
            }
            eoa eoa = (eoa) obj;
            if (eoa != null) {
                try {
                    eoa.S4(this);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(eoa, th2);
                    }
                }
            }
        }
        super.onCreate(bundle);
        boolean z = true;
        this.O = true;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if ((activity.getResources().getConfiguration().uiMode & 48) != 32) {
                z = false;
            }
            this.S0 = z;
            this.Y0 = new b3j(activity);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment[] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v12, resolved type: android.os.Handler */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.coloros.gallery3d.app.tab.TabFragment$a, java.lang.Throwable, java.lang.Object] */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        super.onDestroy();
        Context context = getContext();
        th = 0;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(eoa.class);
            } else {
                autoCloseable = th;
            }
            eoa eoa = (eoa) autoCloseable;
            if (eoa != null) {
                try {
                    eoa.W3(this);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        oc2 oc2 = this.A0;
        if (oc2 != null) {
            oc2.h.cancel();
            oc2.i.cancel();
        }
        ic2 ic2 = this.B0;
        if (ic2 != null) {
            ic2.f.cancel();
            ic2.g.cancel();
            ic2.h.cancel();
            ic2.i.cancel();
            ic2.f5440a.removeCallbacksAndMessages(th);
            ic2.a aVar = ic2.p;
            if (aVar != null) {
                aVar.onCancel();
            }
        }
        h5c h5c = this.C0;
        if (h5c != null) {
            h5c.k.cancel();
            h5c.l.cancel();
        }
        f5c f5c = this.D0;
        if (f5c != null) {
            f5c.f.cancel();
            f5c.g.cancel();
        }
        ValueAnimator valueAnimator = this.J0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ArrayList arrayList = this.I0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((dk5) it.next()).g();
        }
        arrayList.clear();
        Lazy lazy = this.T0;
        ((gnb) lazy.getValue()).d();
        ((gnb) lazy.getValue()).c();
        Lazy lazy2 = this.U0;
        ((wj5) lazy2.getValue()).d();
        ((wj5) lazy2.getValue()).c();
        TabFragmentAdapter tabFragmentAdapter = this.h0;
        if (tabFragmentAdapter != null) {
            TemplateFragment[] templateFragmentArr = tabFragmentAdapter.d;
            int length = templateFragmentArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                int i4 = i3 + 1;
                if (templateFragmentArr[i2] != 0) {
                    templateFragmentArr[i3] = th;
                }
                i2++;
                i3 = i4;
            }
        }
        this.W0 = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onPause() {
        /*
            r3 = this;
            super.onPause()
            r0 = 0
            r3.X0 = r0
            androidx.viewpager2.widget.ViewPager2 r0 = r3.g0
            r1 = 0
            if (r0 != 0) goto L_0x0012
            java.lang.String r0 = "viewPager"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L_0x0012:
            r2 = -1
            r0.setOffscreenPageLimit(r2)
            android.content.Context r0 = r3.getContext()
            if (r0 == 0) goto L_0x0046
            android.content.Context r0 = r0.getApplicationContext()
            boolean r2 = r0 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r2 == 0) goto L_0x0027
            com.oplus.gallery.framework.app.GalleryApplication r0 = (com.oplus.gallery.framework.app.GalleryApplication) r0
            goto L_0x0028
        L_0x0027:
            r0 = r1
        L_0x0028:
            if (r0 == 0) goto L_0x0031
            java.lang.Class<com.oplus.aiunit.vision.eoa> r2 = com.oplus.aiunit.vision.eoa.class
            java.lang.AutoCloseable r0 = r0.a(r2)
            goto L_0x0032
        L_0x0031:
            r0 = r1
        L_0x0032:
            com.oplus.aiunit.vision.eoa r0 = (com.oplus.aiunit.vision.eoa) r0
            if (r0 == 0) goto L_0x0046
            r0.O6(r3)     // Catch: all -> 0x003f
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x003f
            kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r1)
            goto L_0x0046
        L_0x003f:
            r3 = move-exception
            throw r3     // Catch: all -> 0x0041
        L_0x0041:
            r1 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r3)
            throw r1
        L_0x0046:
            android.view.View r0 = r3.getView()
            boolean r2 = r0 instanceof android.view.ViewGroup
            if (r2 == 0) goto L_0x0051
            r1 = r0
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L_0x0051:
            java.util.ArrayList r3 = r3.y0
            com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.M2(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.tab.TabFragment.onPause():void");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        super.onResume();
        b3j b3j = this.Y0;
        if (b3j != null) {
            b3j.b();
        }
        if (!this.X0) {
            E3();
        }
        Context context = getContext();
        th = 0;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(eoa.class);
            } else {
                autoCloseable = th;
            }
            eoa eoa = (eoa) autoCloseable;
            if (eoa != null) {
                try {
                    eoa.L6(this);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        Context context2 = getContext();
        if (context2 != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new fql(context2, th), 2, null);
        }
        TemplateFragment.G2(this);
        S3();
        TemplateFragment.r3(this.y0);
        if (rfm.b == 2) {
            rfm.g = ogj.a(fo7.j("debug.check.extra.width.height.dp", 50));
        }
        jfj.a(1);
        this.a1 = false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.a1 = true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void p3() {
        MainTabToolbar mainTabToolbar;
        T3(this, 1);
        xna D3 = D3();
        if (D3 != null && (mainTabToolbar = this.E0) != null) {
            mainTabToolbar.setTitleShadowVisible(D3.j1());
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean q2() {
        TabFragmentAdapter tabFragmentAdapter = this.h0;
        if (tabFragmentAdapter != null) {
            ViewPager2 viewPager2 = null;
            if (tabFragmentAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                tabFragmentAdapter = null;
            }
            ViewPager2 viewPager22 = this.g0;
            if (viewPager22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager2 = viewPager22;
            }
            TemplateFragment z = tabFragmentAdapter.z(viewPager2.getCurrentItem());
            Intrinsics.checkNotNull(z);
            if (!z.q2()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.rla
    public final boolean s() {
        return this.x0;
    }

    @Override // com.oplus.aiunit.vision.bda
    public final void v1(boolean z, boolean z2) {
        K3(z, z2);
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (isResumed() && getContext() != null && ResourceUtils.e(getContext())) {
            C3("onSidePaneSliding");
        }
    }

    @Override // com.oplus.aiunit.vision.saa
    public final void z0() {
        if (this.x0) {
            exitSelectionMode();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final com.oplus.gallery.basebiz.sidepane.a K2() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.saa
    public final void S() {
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i2) {
    }
}
