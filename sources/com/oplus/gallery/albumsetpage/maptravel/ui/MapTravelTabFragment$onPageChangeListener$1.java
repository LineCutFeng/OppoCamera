package com.oplus.gallery.albumsetpage.maptravel.ui;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.aiunit.vision.dae;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l58;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.s8c;
import com.oplus.aiunit.vision.t8c;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapTravelTabFragment.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/albumsetpage/maptravel/ui/MapTravelTabFragment$onPageChangeListener$1", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MapTravelTabFragment$onPageChangeListener$1 extends ViewPager2.OnPageChangeCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MapTravelTabFragment f13359a;

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ MapTravelTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, MapTravelTabFragment mapTravelTabFragment) {
            super(0);
            this.$position = i;
            this.this$0 = mapTravelTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onPageSelected: position: ");
            sb.append(this.$position);
            sb.append(" not in tabMenuIds.indices, viewpager size: ");
            ViewPager2 viewPager2 = this.this$0.h0;
            Integer num = null;
            sb.append(viewPager2 != null ? Integer.valueOf(viewPager2.getWidth()) : null);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            ViewPager2 viewPager22 = this.this$0.h0;
            if (viewPager22 != null) {
                num = Integer.valueOf(viewPager22.getHeight());
            }
            sb.append(num);
            return sb.toString();
        }
    }

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ MapTravelTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, MapTravelTabFragment mapTravelTabFragment) {
            super(0);
            this.$position = i;
            this.this$0 = mapTravelTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPageSelected: position: " + this.$position + ", currentTabIndex " + this.this$0.q0;
        }
    }

    public MapTravelTabFragment$onPageChangeListener$1(MapTravelTabFragment mapTravelTabFragment) {
        this.f13359a = mapTravelTabFragment;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        TemplateFragment z;
        View view;
        TemplateFragment z2;
        View view2;
        FragmentActivity activity;
        super.onPageSelected(i);
        MapTravelTabFragment mapTravelTabFragment = this.f13359a;
        if (i == -1) {
            kg8.s("MapTravelTabFragment", 3, null, new a(i, mapTravelTabFragment), 4);
            return;
        }
        boolean z3 = false;
        mapTravelTabFragment.H = false;
        kg8.H("MapTravelTabFragment", 3, new b(i, mapTravelTabFragment));
        int i2 = mapTravelTabFragment.s0;
        if (i2 != 0 && i2 != 1) {
            kg8.b("MapTravelTabFragment", 3, "no map supported, do not need to checkAndProcessMapNotAuthorized");
        } else if (i == 0 && mapTravelTabFragment.q0 != -1 && !mapTravelTabFragment.w0 && (activity = mapTravelTabFragment.getActivity()) != null) {
            int i3 = mwe.f7357a;
            mwe.e(activity, new s8c(activity, mapTravelTabFragment), new t8c(mapTravelTabFragment));
        }
        COUISegmentButtonLayout cOUISegmentButtonLayout = mapTravelTabFragment.d0;
        if (cOUISegmentButtonLayout != null) {
            cOUISegmentButtonLayout.onPageSelected(i);
        }
        int i4 = mapTravelTabFragment.q0;
        if (i4 != i) {
            MapTravelTabFragmentAdapter mapTravelTabFragmentAdapter = mapTravelTabFragment.n0;
            if (!(mapTravelTabFragmentAdapter == null || (z2 = mapTravelTabFragmentAdapter.z(i4)) == null)) {
                l58 l58 = z2.q;
                if (l58 != null) {
                    l58.b();
                }
                if ((z2 instanceof dae) && (view2 = mapTravelTabFragment.v) != null) {
                    ((dae) z2).j0(view2, false);
                }
            }
            MapTravelTabFragmentAdapter mapTravelTabFragmentAdapter2 = mapTravelTabFragment.n0;
            if (!(mapTravelTabFragmentAdapter2 == null || (z = mapTravelTabFragmentAdapter2.z(i)) == null)) {
                String tag = z.getTag();
                if (tag == null) {
                    kg8.K("MapTravelTabFragment", "onPageSelected: fragment tag is null, fragment may destroyed, return", null);
                } else {
                    Intrinsics.checkNotNull(tag);
                    l58 l582 = z.q;
                    if (l582 != null) {
                        Lifecycle.State state = Lifecycle.State.RESUMED;
                        l582.c(tag, state, mapTravelTabFragment.getTag(), state);
                    }
                    if ((z instanceof dae) && (view = mapTravelTabFragment.v) != null) {
                        ((dae) z).j0(view, true);
                    }
                }
            }
            mapTravelTabFragment.q0 = i;
        }
        mapTravelTabFragment.g(0, true, false);
        if (mapTravelTabFragment.q0 == 1) {
            z3 = true;
        }
        ViewPager2 viewPager2 = mapTravelTabFragment.h0;
        if (viewPager2 != null) {
            viewPager2.setUserInputEnabled(z3);
        }
    }
}
