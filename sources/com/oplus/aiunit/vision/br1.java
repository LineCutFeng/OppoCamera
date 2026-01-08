package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseListFragment.kt */
/* loaded from: classes8.dex */
public final class br1 extends Lambda implements Function3<Float, Float, Boolean, Integer> {
    final /* synthetic */ RecyclerView $recyclerView;
    final /* synthetic */ BaseListFragment<MediaObject, uln> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public br1(RecyclerView recyclerView, BaseListFragment<MediaObject, uln> baseListFragment) {
        super(3);
        this.$recyclerView = recyclerView;
        this.this$0 = baseListFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Integer invoke(Float f, Float f2, Boolean bool) {
        return invoke(f.floatValue(), f2.floatValue(), bool.booleanValue());
    }

    public final Integer invoke(float f, float f2, boolean z) {
        int i;
        View findChildViewUnder = this.$recyclerView.findChildViewUnder(f, f2);
        if (findChildViewUnder != null) {
            i = this.$recyclerView.getChildLayoutPosition(findChildViewUnder);
        } else {
            BaseListFragment<MediaObject, uln> baseListFragment = this.this$0;
            RecyclerView recyclerView = baseListFragment.j0;
            int childCount = recyclerView != null ? recyclerView.getChildCount() : 0;
            View view = null;
            if (childCount > 0) {
                boolean e = ResourceUtils.e(baseListFragment.getContext());
                for (int i2 = childCount - 1; -1 < i2; i2--) {
                    RecyclerView recyclerView2 = baseListFragment.j0;
                    View childAt = recyclerView2 != null ? recyclerView2.getChildAt(i2) : null;
                    if (childAt == null) {
                        break;
                    }
                    if (!(childAt.getVisibility() == 4)) {
                        float translationX = childAt.getTranslationX();
                        float translationY = childAt.getTranslationY();
                        if (e) {
                            if (f <= ((float) childAt.getLeft()) + translationX && f2 >= ((float) childAt.getTop()) + translationY && f2 <= ((float) childAt.getBottom()) + translationY) {
                                view = childAt;
                                break;
                            }
                        } else if (f >= ((float) childAt.getRight()) + translationX && f2 >= ((float) childAt.getTop()) + translationY && f2 <= ((float) childAt.getBottom()) + translationY) {
                            view = childAt;
                            break;
                        }
                    }
                }
            }
            i = view != null ? this.$recyclerView.getChildLayoutPosition(view) : -1;
        }
        return Integer.valueOf(i);
    }
}
