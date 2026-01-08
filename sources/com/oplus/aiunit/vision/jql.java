package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.coloros.gallery3d.app.tab.TabFragment;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import com.oplus.gallery.basebiz.widget.MultiLayerImageView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TabFragment.kt */
/* loaded from: classes5.dex */
public final class jql extends Lambda implements Function0<Unit> {
    final /* synthetic */ nda $it;
    final /* synthetic */ TabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jql(TabFragment tabFragment, nda nda) {
        super(0);
        this.this$0 = tabFragment;
        this.$it = nda;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Object obj;
        BlurButtonWrapperView blurButtonWrapperView;
        BlurButtonWrapperView blurButtonWrapperView2;
        MultiLayerImageView multiLayerImageView;
        COUISegmentButtonLayout cOUISegmentButtonLayout;
        TabFragment tabFragment = this.this$0;
        if (tabFragment.k0 == null || tabFragment.t0 == null || tabFragment.o0 == null) {
            BlurButtonWrapperView blurButtonWrapperView3 = null;
            nbd nbd = null;
            blurButtonWrapperView3 = null;
            try {
                Result.Companion companion = Result.Companion;
                ViewStub viewStub = tabFragment.i0;
                View inflate = viewStub != null ? viewStub.inflate() : null;
                Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
                tabFragment.k0 = (LinearLayout) inflate;
                tabFragment.a4();
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.H("TabFragment", 3, new mql(r1));
                ViewStub viewStub2 = tabFragment.i0;
                if (viewStub2 != null) {
                    viewStub2.setVisibility(0);
                }
                tabFragment.a4();
            }
            LinearLayout linearLayout = tabFragment.k0;
            if (linearLayout == null || (blurButtonWrapperView = (BlurButtonWrapperView) linearLayout.findViewById(R$id.picked_segment_wrapper_view)) == null) {
                blurButtonWrapperView = null;
            } else {
                if (blurButtonWrapperView.getButtonView() instanceof COUISegmentButtonLayout) {
                    View buttonView = blurButtonWrapperView.getButtonView();
                    if (buttonView != null) {
                        cOUISegmentButtonLayout = (COUISegmentButtonLayout) buttonView;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.coui.appcompat.segmentbutton.COUISegmentButtonLayout");
                    }
                } else {
                    cOUISegmentButtonLayout = null;
                }
                if (cOUISegmentButtonLayout != null) {
                    tabFragment.Y3(cOUISegmentButtonLayout);
                    cOUISegmentButtonLayout.setSegmentButtons(new String[]{blurButtonWrapperView.getResources().getString(R$string.main_timeline_tab_button_year), blurButtonWrapperView.getResources().getString(R$string.main_timeline_tab_button_month), blurButtonWrapperView.getResources().getString(R$string.main_timeline_tab_button_day)});
                    cOUISegmentButtonLayout.setOnSelectedSegmentChangeListener(new mok(tabFragment, 2));
                    tabFragment.M3(cOUISegmentButtonLayout, true, false);
                }
            }
            tabFragment.o0 = blurButtonWrapperView;
            LinearLayout linearLayout2 = tabFragment.k0;
            tabFragment.s0 = linearLayout2 != null ? (LinearLayout) linearLayout2.findViewById(R$id.picked_exit_button_parent) : null;
            LinearLayout linearLayout3 = tabFragment.k0;
            if (!(linearLayout3 == null || (blurButtonWrapperView2 = (BlurButtonWrapperView) linearLayout3.findViewById(R$id.picked_exit_button_wrapper_view)) == null)) {
                if (blurButtonWrapperView2.getButtonView() instanceof MultiLayerImageView) {
                    View buttonView2 = blurButtonWrapperView2.getButtonView();
                    if (buttonView2 != null) {
                        multiLayerImageView = (MultiLayerImageView) buttonView2;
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
                }
                TabFragment.U3(tabFragment, blurButtonWrapperView2, false, nbd, new nql(tabFragment), 1);
                blurButtonWrapperView3 = blurButtonWrapperView2;
            }
            tabFragment.t0 = blurButtonWrapperView3;
            tabFragment.B3(true, false);
        }
        this.$it.L1(R$id.picked_button_wrapper_view);
    }
}
