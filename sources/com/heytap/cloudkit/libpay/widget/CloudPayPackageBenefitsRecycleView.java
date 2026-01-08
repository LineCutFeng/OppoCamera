package com.heytap.cloudkit.libpay.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.cloudkit.libpay.R$dimen;

/* loaded from: classes6.dex */
public class CloudPayPackageBenefitsRecycleView extends RecyclerView {

    /* loaded from: classes6.dex */
    public class a extends RecyclerView.ItemDecoration {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int i;
            if (recyclerView.getAdapter() != null) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                int itemCount = recyclerView.getAdapter().getItemCount() - 1;
                CloudPayPackageBenefitsRecycleView cloudPayPackageBenefitsRecycleView = CloudPayPackageBenefitsRecycleView.this;
                if (childAdapterPosition == itemCount) {
                    i = cloudPayPackageBenefitsRecycleView.getResources().getDimensionPixelSize(R$dimen.cloudkit_pay_package_benefits_padding_right);
                } else {
                    i = 0;
                }
                if (cloudPayPackageBenefitsRecycleView.getLayoutDirection() == 0) {
                    rect.set(0, 0, i, 0);
                } else {
                    rect.set(i, 0, 0, 0);
                }
            }
        }
    }

    public CloudPayPackageBenefitsRecycleView(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        if (getLayoutDirection() == 0) {
            return super.getLeftFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        if (getLayoutDirection() == 0) {
            return 0.0f;
        }
        return super.getRightFadingEdgeStrength();
    }

    public CloudPayPackageBenefitsRecycleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudPayPackageBenefitsRecycleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        addItemDecoration(new a());
    }
}
