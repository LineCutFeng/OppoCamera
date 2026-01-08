package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ViewHolderAnimator.kt */
@SourceDebugExtension({"SMAP\nViewHolderAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewHolderAnimator.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/adapter/viewholder/ViewHolderAnimator\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,74:1\n46#2,3:75\n*S KotlinDebug\n*F\n+ 1 ViewHolderAnimator.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/adapter/viewholder/ViewHolderAnimator\n*L\n39#1:75,3\n*E\n"})
/* loaded from: classes11.dex */
public final class gmn {
    public static ValueAnimator a(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        int measuredHeight = viewHolder.itemView.getMeasuredHeight();
        View view = viewHolder.itemView;
        ValueAnimator valueAnimator = null;
        if (view == null) {
            kg8.K("ViewHolderAnimator", "getOrLog: [ofItemViewHeight],parent is null is null.", null);
            view = null;
        }
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight2 = viewHolder.itemView.getMeasuredHeight();
            View view2 = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            Intrinsics.checkNotNullParameter(view2, "view");
            ValueAnimator ofInt = ValueAnimator.ofInt(measuredHeight, measuredHeight2);
            ofInt.setDuration(300L);
            ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(view2) { // from class: com.oplus.aiunit.vision.flb

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ View f4190a;

                {
                    this.f4190a = r1;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    View view3 = this.f4190a;
                    Intrinsics.checkNotNullParameter(view3, "$view");
                    Intrinsics.checkNotNullParameter(valueAnimator2, "it");
                    ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                    Object animatedValue = valueAnimator2.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    layoutParams.height = ((Integer) animatedValue).intValue();
                    view3.setLayoutParams(layoutParams);
                }
            });
            Intrinsics.checkNotNull(ofInt);
            valueAnimator = ofInt;
        }
        if (valueAnimator != null) {
            valueAnimator.addListener(new fmn(viewHolder));
        }
        return valueAnimator;
    }
}
