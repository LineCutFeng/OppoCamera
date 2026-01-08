package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.View;
import android.view.WindowInsets;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.customer.feedback.sdk.widget.ContainerView;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class qeo implements View.OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f8960a;
    public final /* synthetic */ ContainerView b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ qeo(Activity activity, ContainerView containerView, boolean z) {
        this.f8960a = activity;
        this.b = containerView;
        this.c = z;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        boolean z;
        int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        Activity activity = this.f8960a;
        if (systemWindowInsetBottom <= seo.g(activity)) {
            seo.f = systemWindowInsetBottom;
        }
        if (systemWindowInsetBottom - seo.f > 0) {
            z = true;
        } else {
            z = false;
        }
        if (seo.e != z && (activity instanceof FeedbackActivity)) {
            ((FeedbackActivity) activity).setWebEvaluateJS("javascript:setWebInputState(" + z + ")");
        }
        seo.e = z;
        ContainerView containerView = this.b;
        if (z) {
            if (seo.k(activity)) {
                view.setPadding(0, view.getPaddingTop(), 0, 0);
            } else {
                view.setPadding(windowInsets.getSystemWindowInsetLeft(), view.getPaddingTop(), windowInsets.getSystemWindowInsetRight(), 0);
            }
            containerView.setNavigationBarViewHeight(systemWindowInsetBottom);
        } else if (seo.k(activity)) {
            view.setPadding(0, view.getPaddingTop(), 0, 0);
            if (!this.c) {
                systemWindowInsetBottom = 0;
            }
            containerView.setNavigationBarViewHeight(systemWindowInsetBottom);
        } else {
            view.setPadding(windowInsets.getSystemWindowInsetLeft(), view.getPaddingTop(), windowInsets.getSystemWindowInsetRight(), 0);
            containerView.setNavigationBarViewHeight(systemWindowInsetBottom);
        }
        return windowInsets;
    }
}
