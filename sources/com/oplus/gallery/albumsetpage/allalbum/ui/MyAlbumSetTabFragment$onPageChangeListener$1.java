package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.dae;
import com.oplus.aiunit.vision.kg8;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumSetTabFragment.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/albumsetpage/allalbum/ui/MyAlbumSetTabFragment$onPageChangeListener$1", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MyAlbumSetTabFragment$onPageChangeListener$1 extends ViewPager2.OnPageChangeCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MyAlbumSetTabFragment f13324a;

    /* compiled from: MyAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ MyAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, MyAlbumSetTabFragment myAlbumSetTabFragment) {
            super(0);
            this.$position = i;
            this.this$0 = myAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onPageSelected: position: ");
            sb.append(this.$position);
            sb.append(" not in tabMenuIds.indices ");
            sb.append(this.$position);
            sb.append(", viewpager size: ");
            COUIViewPager2 cOUIViewPager2 = this.this$0.g0;
            Integer num = null;
            sb.append(cOUIViewPager2 != null ? Integer.valueOf(cOUIViewPager2.getWidth()) : null);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            COUIViewPager2 cOUIViewPager22 = this.this$0.g0;
            if (cOUIViewPager22 != null) {
                num = Integer.valueOf(cOUIViewPager22.getHeight());
            }
            sb.append(num);
            return sb.toString();
        }
    }

    public MyAlbumSetTabFragment$onPageChangeListener$1(MyAlbumSetTabFragment myAlbumSetTabFragment) {
        this.f13324a = myAlbumSetTabFragment;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        View view;
        View view2;
        super.onPageSelected(i);
        MyAlbumSetTabFragment myAlbumSetTabFragment = this.f13324a;
        if (i < 0 || i > 1) {
            kg8.H("MyAlbumSetTabFragment", 3, new a(i, myAlbumSetTabFragment));
        } else if (myAlbumSetTabFragment.i0 != i) {
            BaseFragment z = myAlbumSetTabFragment.C3().z(myAlbumSetTabFragment.i0);
            if (!(z == null || !(z instanceof dae) || (view2 = myAlbumSetTabFragment.v) == null)) {
                ((dae) z).j0(view2, false);
            }
            BaseFragment z2 = myAlbumSetTabFragment.C3().z(i);
            if (!(z2 == null || !(z2 instanceof dae) || (view = myAlbumSetTabFragment.v) == null)) {
                ((dae) z2).j0(view, true);
            }
            myAlbumSetTabFragment.i0 = i;
        }
    }
}
