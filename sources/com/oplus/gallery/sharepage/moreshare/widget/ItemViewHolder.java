package com.oplus.gallery.sharepage.moreshare.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.fb5;
import com.oplus.aiunit.vision.j26;
import com.oplus.aiunit.vision.k26;
import com.oplus.aiunit.vision.ybb;
import com.oplus.aiunit.vision.ys;
import com.oplus.gallery.sharepage.R$id;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ItemViewHolder.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/sharepage/moreshare/widget/ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/recyclerview/widget/COUIRecyclerView$ICOUIDividerDecorationInterface;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nItemViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemViewHolder.kt\ncom/oplus/gallery/sharepage/moreshare/widget/ItemViewHolder\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,275:1\n32#2:276\n95#2,14:277\n*S KotlinDebug\n*F\n+ 1 ItemViewHolder.kt\ncom/oplus/gallery/sharepage/moreshare/widget/ItemViewHolder\n*L\n270#1:276\n270#1:277,14\n*E\n"})
/* loaded from: classes10.dex */
public final class ItemViewHolder extends RecyclerView.ViewHolder implements COUIRecyclerView.ICOUIDividerDecorationInterface {
    public static final /* synthetic */ int m = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f15474a;
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> b;
    public final int c;
    public final FrameLayout d;
    public final LinearLayout e;
    public final TextView f;
    public final ImageView g;
    public final FrameLayout h;
    public final ImageView i;
    public final ImageView j;
    public AnimatorSet k;
    public AnimatorSet l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ItemViewHolder(View view, Context context, RecyclerView.Adapter<RecyclerView.ViewHolder> adapter, int i) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.f15474a = context;
        this.b = adapter;
        this.c = i;
        View findViewById = view.findViewById(R$id.handle);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.d = (FrameLayout) findViewById;
        View findViewById2 = view.findViewById(R$id.name_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.e = (LinearLayout) findViewById2;
        View findViewById3 = view.findViewById(R$id.app_name);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.f = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R$id.resolver_name);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        TextView textView = (TextView) findViewById4;
        View findViewById5 = view.findViewById(R$id.icon);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.g = (ImageView) findViewById5;
        View findViewById6 = view.findViewById(R$id.touch_area);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.h = (FrameLayout) findViewById6;
        View findViewById7 = view.findViewById(R$id.unSubscribe);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
        this.i = (ImageView) findViewById7;
        View findViewById8 = view.findViewById(R$id.subscribe);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
        this.j = (ImageView) findViewById8;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.itemView, "elevation", 0.0f, 16.0f);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f));
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.itemView, "scaleX", 1.0f, 1.1f);
        ofFloat2.setDuration(300L);
        ofFloat2.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.itemView, "scaleY", 1.0f, 1.1f);
        ofFloat3.setDuration(300L);
        ofFloat3.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3);
        this.k = animatorSet;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.itemView, "elevation", 0.0f, 16.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.itemView, "scaleX", 1.1f, 1.0f);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.itemView, "scaleY", 1.1f, 1.0f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(400L);
        animatorSet2.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.0f, 0.0f, 1.0f));
        animatorSet2.playTogether(ofFloat4, ofFloat5, ofFloat6);
        animatorSet2.addListener(new ybb(this));
        this.l = animatorSet2;
    }

    public final void D(ys ysVar, j26 j26, k26 k26, Function0 function0) {
        Intrinsics.checkNotNullParameter(ysVar, MapController.ITEM_LAYER_TAG);
        if (function0 != null) {
            function0.invoke();
        }
        FrameLayout frameLayout = this.d;
        ImageView imageView = this.j;
        ImageView imageView2 = this.i;
        int i = this.c;
        if (i != 0) {
            FrameLayout frameLayout2 = this.h;
            if (i != 1) {
                if (i == 2) {
                    frameLayout.setVisibility(8);
                    frameLayout2.setVisibility(0);
                    imageView2.setVisibility(8);
                    imageView.setVisibility(0);
                    imageView.setOnClickListener(j26);
                }
            } else if (fb5.a(ysVar.e)) {
                frameLayout.setVisibility(8);
                frameLayout2.setVisibility(0);
                imageView2.setVisibility(8);
                imageView.setVisibility(8);
                this.itemView.setOnLongClickListener(null);
                imageView2.setOnClickListener(null);
            } else {
                frameLayout2.setVisibility(0);
                frameLayout.setVisibility(0);
                imageView2.setVisibility(0);
                imageView.setVisibility(8);
                this.itemView.setOnLongClickListener(k26);
                imageView2.setOnClickListener(j26);
            }
        } else {
            frameLayout.setVisibility(8);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        }
        this.g.setImageDrawable(ysVar.c);
        this.f.setText(ysVar.b);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public final boolean drawDivider() {
        return true;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public final View getDividerEndAlignView() {
        return this.h;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public final View getDividerStartAlignView() {
        return this.e;
    }
}
