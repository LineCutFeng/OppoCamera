package com.oplus.gallery.videoeditorpage.memories.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.oplus.aiunit.vision.g5j;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$styleable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class BottomActionBar extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f15682a;
    public final TextView b;
    public final TextView c;
    public CornerPoint d;
    public final int e;
    public boolean f;

    /* loaded from: classes11.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f15683a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(int i) {
            this.f15683a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.f15683a;
            BottomActionBar.this.setPadding(i, 0, i, 0);
        }
    }

    public BottomActionBar(Context context) {
        this(context, null);
    }

    public int getContentLayoutId() {
        return R$layout.videoeditor_video_editor_base_bottom_action_bar_layout;
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Context context = getContext();
        if (context instanceof BaseActivity) {
            BaseActivity baseActivity = (BaseActivity) context;
        }
    }

    public void setActionDoneEnable(boolean z) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setEnabled(z);
        }
    }

    public void setActionImageDoneEnable(boolean z) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setEnabled(z);
        }
    }

    public void setContentNarrowMode(boolean z) {
        int i;
        if (z != this.f) {
            this.f = z;
            if (z) {
                i = this.e;
            } else {
                i = 0;
            }
            post(new a(i));
        }
    }

    public void setIsDrawTips(boolean z) {
        this.d.setShowState(z);
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.f15682a;
        textView.setVisibility(0);
        textView.setText(charSequence);
        textView.setContentDescription(charSequence);
    }

    public void setTitleBackground(int i) {
        this.f15682a.setBackgroundResource(i);
    }

    public void setTitleContentDescription(String str) {
        this.f15682a.setContentDescription(str);
    }

    public void setTitleSelected(boolean z) {
        this.f15682a.setSelected(z);
    }

    public BottomActionBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomActionBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = 0;
        this.f = false;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(getContentLayoutId(), (ViewGroup) this, true);
        TextView textView = (TextView) viewGroup.findViewById(R$id.editor_id_title);
        this.f15682a = textView;
        TextView textView2 = (TextView) viewGroup.findViewById(R$id.editor_id_action_cancel);
        TextView textView3 = (TextView) viewGroup.findViewById(R$id.editor_id_action_done);
        this.b = textView3;
        TextView textView4 = (TextView) viewGroup.findViewById(R$id.editor_id_text_action_cancel);
        TextView textView5 = (TextView) viewGroup.findViewById(R$id.editor_id_text_action_done);
        this.c = textView5;
        this.e = getResources().getDimensionPixelSize(R$dimen.videoeditor_bottom_action_bar_adjust_padding);
        getResources().getDimensionPixelSize(R$dimen.videoeditor_bottom_action_bar_content_padding_bottom);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BottomActionBar, i, 0);
        textView.setBackground(null);
        String string = obtainStyledAttributes.getString(R$styleable.BottomActionBar_actionCancelDrawable);
        if (!TextUtils.isEmpty(string)) {
            textView4.setVisibility(0);
            textView4.setText(string);
            Intrinsics.checkNotNullParameter(textView4, "view");
            g5j.f(textView4);
            textView2.setVisibility(8);
        } else {
            String string2 = obtainStyledAttributes.getString(R$styleable.BottomActionBar_actionCancelText);
            if (!TextUtils.isEmpty(string2)) {
                textView2.setVisibility(0);
                textView2.setText(string2);
                textView2.setContentDescription(string2);
                textView4.setVisibility(4);
            }
        }
        String string3 = obtainStyledAttributes.getString(R$styleable.BottomActionBar_actionDoneDrawable);
        if (!TextUtils.isEmpty(string3)) {
            textView5.setVisibility(0);
            textView5.setText(string3);
            Intrinsics.checkNotNullParameter(textView5, "view");
            g5j.f(textView5);
            textView3.setVisibility(8);
        } else {
            String string4 = obtainStyledAttributes.getString(R$styleable.BottomActionBar_actionDoneText);
            if (!TextUtils.isEmpty(string4)) {
                textView3.setVisibility(0);
                textView3.setText(string4);
                textView3.setContentDescription(string4);
                textView5.setVisibility(4);
            }
        }
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(R$styleable.BottomActionBar_actionTintColor);
        if (colorStateList != null) {
            textView2.setTextColor(colorStateList);
            textView3.setTextColor(colorStateList);
        }
        obtainStyledAttributes.recycle();
        CornerPoint cornerPoint = (CornerPoint) viewGroup.findViewById(R$id.editor_id_action_done_corner_point);
        this.d = cornerPoint;
        if (textView3 != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) cornerPoint.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) textView3.getLayoutParams();
            layoutParams.topMargin = layoutParams2.topMargin - layoutParams.height;
            if (ResourceUtils.e(context)) {
                textView3.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                layoutParams.setMarginEnd(textView3.getMeasuredWidth() + layoutParams2.getMarginEnd());
            } else {
                layoutParams.setMarginEnd(layoutParams2.getMarginEnd() - layoutParams.width);
            }
            this.d.setLayoutParams(layoutParams);
        }
    }
}
