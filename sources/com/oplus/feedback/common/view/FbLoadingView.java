package com.oplus.feedback.common.view;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.customer.feedback.sdk.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/feedback/common/view/FbLoadingView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class FbLoadingView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public final View f13291a;

    public FbLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Rect rect;
        Drawable indeterminateDrawable;
        View.inflate(context, R.layout.fb_loading_view, this);
        View findViewById = findViewById(R.id.rl_loading);
        this.f13291a = findViewById;
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.pb_loading);
        TextView textView = (TextView) findViewById(R.id.tv_loading);
        Drawable drawable = getContext().getDrawable(R.drawable.fb_progress_anim);
        Drawable drawable2 = null;
        if (progressBar == null || (indeterminateDrawable = progressBar.getIndeterminateDrawable()) == null) {
            rect = null;
        } else {
            rect = indeterminateDrawable.getBounds();
        }
        if (findViewById != null) {
            findViewById.setBackgroundColor(getContext().getColor(R.color.fb_loading_container_background_color));
        }
        if (progressBar != null) {
            progressBar.setIndeterminateDrawable(drawable);
        }
        drawable2 = progressBar != null ? progressBar.getIndeterminateDrawable() : drawable2;
        if (drawable2 != null) {
            drawable2.setBounds(rect == null ? new Rect() : rect);
        }
    }
}
