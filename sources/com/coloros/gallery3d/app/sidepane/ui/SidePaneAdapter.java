package com.coloros.gallery3d.app.sidepane.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.MarginLayoutParamsCompat;
import com.oplus.aiunit.vision.bob;
import com.oplus.aiunit.vision.dmk;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.fei;
import com.oplus.aiunit.vision.gei;
import com.oplus.aiunit.vision.iei;
import com.oplus.aiunit.vision.jei;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kei;
import com.oplus.aiunit.vision.rmn;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.wlk;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.drag.DraggableListAdapter;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SidePaneAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lcom/coloros/gallery3d/app/sidepane/ui/SidePaneAdapter;", "Lcom/oplus/aiunit/vision/uln;", "TViewData", "Lcom/oplus/gallery/business_lib/drag/DraggableListAdapter;", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes5.dex */
public final class SidePaneAdapter<TViewData extends uln> extends DraggableListAdapter<TViewData> {
    public static final /* synthetic */ int T = 0;
    public boolean R;
    public boolean S;

    public SidePaneAdapter() {
        throw null;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SidePaneAdapter(jlb jlb, wlk wlk) {
        super(jlb, wlk, null);
        Intrinsics.checkNotNullParameter(jlb, "layoutDetail");
        Intrinsics.checkNotNullParameter(wlk, "configProvider");
    }

    @Override // com.oplus.gallery.business_lib.drag.DraggableListAdapter, com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter, com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter
    public final String K() {
        return "SidePaneAdapter";
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter
    public final void V() {
        U(null, new a(this));
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.R) {
            return super.getItemCount() - this.Q;
        }
        return super.getItemCount();
    }

    /* compiled from: SidePaneAdapter.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function2<Integer, BaseListViewHolder<TViewData>, Unit> {
        final /* synthetic */ SidePaneAdapter<TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SidePaneAdapter<TViewData> sidePaneAdapter) {
            super(2);
            this.this$0 = sidePaneAdapter;
        }

        public final void invoke(int i, BaseListViewHolder<TViewData> baseListViewHolder) {
            AppCompatImageView appCompatImageView;
            TextView textView;
            Bundle supportedAbilities;
            AnimatorSet animatorSet;
            Intrinsics.checkNotNullParameter(baseListViewHolder, "viewHolder");
            bob<TViewData> bob = baseListViewHolder.c;
            BaseListAdapter baseListAdapter = this.this$0;
            int i2 = SidePaneAdapter.T;
            bob.n(baseListAdapter.t);
            if (bob instanceof a) {
                a aVar = (a) bob;
                aVar.r();
                aVar.s();
                boolean b = rmn.b(aVar.h());
                AppCompatImageView appCompatImageView2 = aVar.k;
                AppCompatImageView appCompatImageView3 = null;
                if (appCompatImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sortIconView");
                    appCompatImageView2 = null;
                }
                AppCompatImageView appCompatImageView4 = aVar.j;
                if (appCompatImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iconView");
                    appCompatImageView = null;
                } else {
                    appCompatImageView = appCompatImageView4;
                }
                TextView textView2 = aVar.l;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleTxtView");
                    textView = null;
                } else {
                    textView = textView2;
                }
                gei gei = aVar.g;
                gei.getClass();
                boolean z = true;
                if (!(appCompatImageView2 == null || appCompatImageView == null || textView == null)) {
                    HashMap<View, AnimatorSet> hashMap = gei.i;
                    AnimatorSet animatorSet2 = hashMap.get(appCompatImageView2);
                    if ((animatorSet2 != null && animatorSet2.isRunning()) && (animatorSet = hashMap.get(appCompatImageView2)) != null) {
                        animatorSet.end();
                    }
                    if (b) {
                        appCompatImageView2.setAlpha(0.0f);
                        appCompatImageView2.setVisibility(0);
                    } else {
                        appCompatImageView2.setAlpha(1.0f);
                    }
                    float f = b ? 0.0f : 1.0f;
                    float f2 = b ? 1.0f : 0.0f;
                    ObjectAnimator b2 = gei.b(appCompatImageView2, "alpha", f, f2, 200, gei.m, new jei(appCompatImageView2, f2));
                    int width = appCompatImageView.getWidth();
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    float marginStart = (float) (width + (layoutParams instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams) : 0));
                    float f3 = b ? -marginStart : 0.0f;
                    float f4 = b ? 0.0f : -marginStart;
                    if (ResourceUtils.e(appCompatImageView.getContext())) {
                        f3 = -f3;
                        f4 = -f4;
                    }
                    ObjectAnimator c = gei.c(appCompatImageView, f3, f4, new iei(b, appCompatImageView2, appCompatImageView));
                    ObjectAnimator c2 = gei.c(textView, f3, f4, new kei(b, textView));
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    animatorSet3.playTogether(b2, c, c2);
                    animatorSet3.start();
                    hashMap.put(appCompatImageView2, animatorSet3);
                }
                if (b) {
                    Object tag = aVar.i().getTag();
                    AlbumViewData albumViewData = tag instanceof AlbumViewData ? (AlbumViewData) tag : null;
                    if (!(albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null)) {
                        z = supportedAbilities.getBoolean("isSupportDelete", true);
                    }
                    if (z) {
                        AppCompatImageView appCompatImageView5 = aVar.m;
                        if (appCompatImageView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deleteView");
                        } else {
                            appCompatImageView3 = appCompatImageView5;
                        }
                        gei.e(appCompatImageView3);
                        return;
                    }
                    return;
                }
                AppCompatImageView appCompatImageView6 = aVar.m;
                if (appCompatImageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteView");
                } else {
                    appCompatImageView3 = appCompatImageView6;
                }
                gei.d(appCompatImageView3);
                er4 er4 = aVar.p;
                if (er4 != null && er4.f()) {
                    er4.b();
                }
            } else if (bob instanceof dmk) {
                dmk dmk = (dmk) bob;
                dmk.q();
                dmk.r();
                boolean b3 = rmn.b(dmk.h());
                gei gei2 = dmk.f;
                if (b3) {
                    RelativeLayout relativeLayout = dmk.g;
                    gei2.getClass();
                    gei.a(relativeLayout);
                    gei.a(dmk.h);
                    return;
                }
                RelativeLayout relativeLayout2 = dmk.g;
                gei2.getClass();
                if (relativeLayout2 != null) {
                    relativeLayout2.animate().alpha(1.0f).setDuration(150).setListener(new fei(relativeLayout2));
                }
                RelativeLayout relativeLayout3 = dmk.h;
                if (relativeLayout3 != null) {
                    relativeLayout3.animate().alpha(1.0f).setDuration(150).setListener(new fei(relativeLayout3));
                }
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Object obj) {
            invoke(num.intValue(), (BaseListViewHolder) obj);
            return Unit.INSTANCE;
        }
    }
}
