package com.oplus.gallery.sharepage.sendbyapp;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.oplus.aiunit.vision.eqe;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pi;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.y41;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.sharepage.R$dimen;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$layout;
import com.oplus.gallery.sharepage.widget.HorizontalScrollPageAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PagerSendByAppsFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharepage/sendbyapp/PagerSendByAppsFragment;", "Lcom/oplus/gallery/sharepage/sendbyapp/SendByAppsFragment;", "<init>", "()V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPagerSendByAppsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerSendByAppsFragment.kt\ncom/oplus/gallery/sharepage/sendbyapp/PagerSendByAppsFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,430:1\n329#2,4:431\n329#2,4:435\n329#2,4:439\n329#2,4:443\n262#2,2:447\n262#2,2:449\n1#3:451\n*S KotlinDebug\n*F\n+ 1 PagerSendByAppsFragment.kt\ncom/oplus/gallery/sharepage/sendbyapp/PagerSendByAppsFragment\n*L\n115#1:431,4\n127#1:435,4\n136#1:439,4\n145#1:443,4\n192#1:447,2\n194#1:449,2\n*E\n"})
/* loaded from: classes10.dex */
public final class PagerSendByAppsFragment extends SendByAppsFragment {
    public COUIPageIndicator S;
    public ViewPager2 T;
    public HorizontalScrollPageAdapter U;
    public final PagerSendByAppsFragment$onPageChangeListener$1 V = new PagerSendByAppsFragment$onPageChangeListener$1(this);

    @Override // com.oplus.aiunit.vision.rs
    public final void H1() {
        SendByAppsFragment.N2(this);
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment
    public final ResolveInfo H2(int i) {
        HorizontalScrollPageAdapter horizontalScrollPageAdapter = this.U;
        if (horizontalScrollPageAdapter != null) {
            return horizontalScrollPageAdapter.b;
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v15, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0120  */
    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void J2() {
        /*
        // Method dump skipped, instructions count: 600
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.sendbyapp.PagerSendByAppsFragment.J2():void");
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment
    public final void K2(Intent intent, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        if (pi.b()) {
            pi.g(intent);
        }
        HorizontalScrollPageAdapter horizontalScrollPageAdapter = this.U;
        if (horizontalScrollPageAdapter != null) {
            horizontalScrollPageAdapter.h = intent;
        }
        if (z || z2) {
            SendByAppsFragment.N2(this);
        }
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment
    public final void L2(List<? extends ResolveInfo> list) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(list, "list");
        if (pi.b()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            List<? extends ResolveInfo> list2 = pi.d;
            if (list2 == null) {
                list2 = CollectionsKt.emptyList();
            }
            List<? extends ResolveInfo> list3 = list2;
            if (!list3.isEmpty()) {
                if (list.size() >= 8) {
                    i2 = 8;
                } else {
                    i2 = list.size();
                }
                arrayList.addAll(i2, list3);
            }
            HorizontalScrollPageAdapter horizontalScrollPageAdapter = this.U;
            if (horizontalScrollPageAdapter != null) {
                horizontalScrollPageAdapter.z(arrayList);
            }
        } else {
            HorizontalScrollPageAdapter horizontalScrollPageAdapter2 = this.U;
            if (horizontalScrollPageAdapter2 != null) {
                horizontalScrollPageAdapter2.z(list);
            }
        }
        HorizontalScrollPageAdapter horizontalScrollPageAdapter3 = this.U;
        if (horizontalScrollPageAdapter3 != null) {
            i = horizontalScrollPageAdapter3.getItemCount();
        } else {
            i = 0;
        }
        COUIPageIndicator cOUIPageIndicator = this.S;
        if (cOUIPageIndicator == null) {
            return;
        }
        if (i > 1) {
            cOUIPageIndicator.setDotsCount(i);
            cOUIPageIndicator.setVisibility(0);
            return;
        }
        cOUIPageIndicator.setVisibility(8);
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment
    public final void M2(boolean z) {
        float f;
        View view = getView();
        if (view != null) {
            kg8.b("PagerSendByAppsFragment", 3, "[setTouchable]. old=" + view.isEnabled() + ", new=" + z);
            if (view.isEnabled() != z) {
                view.setEnabled(z);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.3f;
                }
                view.setAlpha(f);
            }
        }
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.T = (ViewPager2) view.findViewById(R$id.apps_viewpager);
        HorizontalScrollPageAdapter horizontalScrollPageAdapter = new HorizontalScrollPageAdapter();
        this.U = horizontalScrollPageAdapter;
        horizontalScrollPageAdapter.h = this.G;
        Intrinsics.checkNotNullParameter(this, "actionListener");
        horizontalScrollPageAdapter.c = this;
        ViewPager2 viewPager2 = this.T;
        if (viewPager2 != null) {
            viewPager2.setAdapter(this.U);
        }
        this.S = (COUIPageIndicator) view.findViewById(R$id.resolver_dot_view);
        ViewPager2 viewPager22 = this.T;
        if (viewPager22 != null) {
            viewPager22.registerOnPageChangeCallback(this.V);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.f(Dispatchers.INSTANCE), null, new eqe(this, null), 2, null);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.sharepage_pager_send_apps_fragment;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        int i;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        Context context = getContext();
        if (context == null) {
            kg8.G(3, "PagerSendByAppsFragment", "[refreshViewpagerLayout] context is null. ");
            return;
        }
        boolean m = ogj.m(context);
        AppUiResponder.c<Boolean> cVar = bVar.i;
        if (m && cVar.f14056a.booleanValue() && bVar.c.f14056a.intValue() < 360) {
            ViewPager2 viewPager2 = this.T;
            if (viewPager2 != null) {
                ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
                if (layoutParams != null) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                    layoutParams2.height = getResources().getDimensionPixelSize(R$dimen.main_resolver_share_recycle_view_height);
                    viewPager2.setLayoutParams(layoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                }
            }
            HorizontalScrollPageAdapter horizontalScrollPageAdapter = this.U;
            if (horizontalScrollPageAdapter != null) {
                horizontalScrollPageAdapter.e = 2;
                horizontalScrollPageAdapter.f = 3;
            }
        } else if (ogj.k(context)) {
            ViewPager2 viewPager22 = this.T;
            if (viewPager22 != null) {
                ViewGroup.LayoutParams layoutParams3 = viewPager22.getLayoutParams();
                if (layoutParams3 != null) {
                    RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                    layoutParams4.height = getResources().getDimensionPixelSize(R$dimen.main_resolver_share_recycle_view_height);
                    viewPager22.setLayoutParams(layoutParams4);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                }
            }
            HorizontalScrollPageAdapter horizontalScrollPageAdapter2 = this.U;
            if (horizontalScrollPageAdapter2 != null) {
                horizontalScrollPageAdapter2.e = 2;
                horizontalScrollPageAdapter2.f = 4;
            }
        } else if (bVar.e.f14056a.intValue() == 2 || cVar.f14056a.booleanValue()) {
            ViewPager2 viewPager23 = this.T;
            if (viewPager23 != null) {
                ViewGroup.LayoutParams layoutParams5 = viewPager23.getLayoutParams();
                if (layoutParams5 != null) {
                    RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                    layoutParams6.height = getResources().getDimensionPixelSize(R$dimen.main_resolver_share_recycle_view_item_height);
                    viewPager23.setLayoutParams(layoutParams6);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                }
            }
            HorizontalScrollPageAdapter horizontalScrollPageAdapter3 = this.U;
            if (horizontalScrollPageAdapter3 != null) {
                horizontalScrollPageAdapter3.e = 1;
                horizontalScrollPageAdapter3.f = 4;
            }
        } else {
            ViewPager2 viewPager24 = this.T;
            if (viewPager24 != null) {
                ViewGroup.LayoutParams layoutParams7 = viewPager24.getLayoutParams();
                if (layoutParams7 != null) {
                    RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
                    layoutParams8.height = getResources().getDimensionPixelSize(R$dimen.main_resolver_share_recycle_view_height);
                    viewPager24.setLayoutParams(layoutParams8);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                }
            }
            HorizontalScrollPageAdapter horizontalScrollPageAdapter4 = this.U;
            if (horizontalScrollPageAdapter4 != null) {
                horizontalScrollPageAdapter4.e = 2;
                horizontalScrollPageAdapter4.f = 4;
            }
        }
        HorizontalScrollPageAdapter horizontalScrollPageAdapter5 = this.U;
        if (horizontalScrollPageAdapter5 != null) {
            horizontalScrollPageAdapter5.notifyDataSetChanged();
        }
        HorizontalScrollPageAdapter horizontalScrollPageAdapter6 = this.U;
        if (horizontalScrollPageAdapter6 != null) {
            i = horizontalScrollPageAdapter6.getItemCount();
        } else {
            i = 0;
        }
        COUIPageIndicator cOUIPageIndicator = this.S;
        if (cOUIPageIndicator == null) {
            return;
        }
        if (i > 1) {
            cOUIPageIndicator.setDotsCount(i);
            cOUIPageIndicator.setVisibility(0);
            return;
        }
        cOUIPageIndicator.setVisibility(8);
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ViewPager2 viewPager2 = this.T;
        if (viewPager2 != null) {
            viewPager2.unregisterOnPageChangeCallback(this.V);
        }
        if (pi.b()) {
            pi.f();
        }
    }

    @Override // com.oplus.aiunit.vision.rs
    public final void C(int i) {
    }
}
