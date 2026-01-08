package com.oplus.gallery.photoeditor.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.tj2;
import com.oplus.aiunit.vision.vzl;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.R$drawable;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$styleable;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.photoeditor.widget.layout.InterceptableLinearLayout;

/* loaded from: classes10.dex */
public class EditorBottomActionBar extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f15149a;
    public final RelativeLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final ImageView g;
    public final ImageView h;
    public final ImageView i;
    public final View j;
    public final InterceptableLinearLayout k;
    public final AlphaAnimation l;
    public final AlphaAnimation m;
    public int n;
    public boolean o;
    public c p;
    public d q;
    public boolean r;
    public boolean s;
    public int t;
    public int u;

    /* loaded from: classes10.dex */
    public interface c {
        void b(View view);
    }

    /* loaded from: classes10.dex */
    public interface d {
    }

    public EditorBottomActionBar(Context context) {
        this(context, null);
    }

    public static void a(EditorBottomActionBar editorBottomActionBar) {
        if (editorBottomActionBar.r) {
            editorBottomActionBar.g.setVisibility(8);
        } else {
            editorBottomActionBar.f15149a.setVisibility(8);
        }
    }

    public static void e(int i, TextView textView, boolean z) {
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setMarqueeRepeatLimit(1);
        textView.setSelected(true);
        textView.setSingleLine();
        if (z) {
            textView.setMaxWidth(i);
        }
    }

    private int getMaxWidthWhenLandscape() {
        return ogj.g / 3;
    }

    private int getMaxWidthWhenPortrait() {
        return (ogj.g - (getResources().getDimensionPixelSize(R$dimen.picture3d_bottom_action_bar_text_button_margin_start) * 4)) / 3;
    }

    public final void b() {
        int i = this.n;
        TextView textView = this.f;
        TextView textView2 = this.c;
        View view = this.j;
        TextView textView3 = this.e;
        TextView textView4 = this.d;
        if (i == 0) {
            if (view != null) {
                view.setVisibility(8);
            }
            textView4.setVisibility(8);
            textView3.setVisibility(8);
            textView2.setVisibility(0);
            textView.setVisibility(0);
        } else if (i == 1) {
            if (view != null) {
                view.setVisibility(8);
            }
            if (this.s) {
                textView3.setVisibility(0);
                textView4.setVisibility(8);
            } else {
                textView3.setVisibility(8);
                textView4.setVisibility(0);
            }
            textView2.setVisibility(0);
            textView.setVisibility(8);
        } else if (i != 2) {
            if (view != null) {
                view.setVisibility(8);
            }
            textView4.setVisibility(8);
            textView3.setVisibility(8);
            textView2.setVisibility(0);
            textView.setVisibility(0);
        } else {
            if (view != null) {
                view.setVisibility(0);
            }
            textView4.setVisibility(8);
            textView3.setVisibility(8);
            textView2.setVisibility(8);
            textView.setVisibility(8);
        }
    }

    public final void c(boolean z) {
        boolean z2 = !z;
        this.r = z2;
        AlphaAnimation alphaAnimation = this.m;
        AlphaAnimation alphaAnimation2 = this.l;
        TextView textView = this.f15149a;
        ImageView imageView = this.g;
        if (z2) {
            if (this.t != 1) {
                if (textView.getVisibility() == 8) {
                    textView.setVisibility(0);
                    textView.startAnimation(alphaAnimation2);
                }
                if (imageView.getVisibility() == 0) {
                    imageView.startAnimation(alphaAnimation);
                }
                this.t = 1;
            }
        } else if (this.t != 2) {
            if (imageView.getVisibility() == 8) {
                imageView.setVisibility(0);
                imageView.startAnimation(alphaAnimation2);
            }
            if (textView.getVisibility() == 0) {
                textView.startAnimation(alphaAnimation);
            }
            this.t = 2;
        }
        if (z) {
            InterceptableLinearLayout interceptableLinearLayout = this.k;
            if (interceptableLinearLayout.getVisibility() == 0) {
                interceptableLinearLayout.setVisibility(8);
            }
        }
    }

    public final void d(boolean z, boolean z2) {
        float f;
        boolean z3;
        int i;
        ImageView imageView = this.h;
        imageView.setClickable(z);
        float f2 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        imageView.setAlpha(f);
        ImageView imageView2 = this.i;
        imageView2.setClickable(z2);
        if (!z2) {
            f2 = 0.3f;
        }
        imageView2.setAlpha(f2);
        int i2 = 0;
        if (z || z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i = 0;
        } else {
            i = 8;
        }
        this.k.setVisibility(i);
        if (z3) {
            i2 = 8;
        }
        this.f15149a.setVisibility(i2);
        if (z3) {
            ImageView imageView3 = this.g;
            if (imageView3.getVisibility() == 0) {
                imageView3.setVisibility(8);
            }
        }
    }

    public final void f() {
        e(0, this.f15149a, false);
        RelativeLayout relativeLayout = this.b;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.removeRule(16);
        layoutParams.removeRule(17);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.picture3d_bottom_action_bar_text_button_max_width);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.picture3d_bottom_action_bar_text_button_margin_start) + dimensionPixelSize;
        layoutParams.setMarginStart(dimensionPixelSize2);
        layoutParams.setMarginEnd(dimensionPixelSize2);
        relativeLayout.setLayoutParams(layoutParams);
        e(dimensionPixelSize, this.c, true);
        e(dimensionPixelSize, this.d, true);
        e(dimensionPixelSize, this.e, true);
        e(dimensionPixelSize, this.f, true);
    }

    public final void g(int i, TextView textView, boolean z) {
        if (!z) {
            i = R$drawable.common_editor_text_ripple_bg;
        }
        textView.setBackground(ResourcesCompat.getDrawable(getResources(), i, null));
    }

    public final void h(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.d.setText(str);
            this.n = 1;
            b();
        }
    }

    public final void i(TextView textView, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        if (z) {
            i = getResources().getDimensionPixelSize(R$dimen.picture3d_editor_title_bar_btn_background_padding_horizontal);
            i4 = getResources().getDimensionPixelSize(R$dimen.picture3d_editor_title_bar_btn_background_padding_bottom);
            i3 = getResources().getDimensionPixelSize(R$dimen.picture3d_editor_title_bar_btn_background_padding_top);
            i2 = getResources().getDimensionPixelSize(R$dimen.picture3d_bottom_action_bar_text_button_text_size_with_background);
        } else {
            i = getResources().getDimensionPixelSize(R$dimen.picture3d_editor_title_bar_btn_padding_horizontal);
            i4 = getResources().getDimensionPixelSize(R$dimen.picture3d_editor_title_bar_btn_padding_bottom);
            i3 = getResources().getDimensionPixelSize(R$dimen.picture3d_editor_title_bar_btn_padding_top);
            i2 = getResources().getDimensionPixelSize(R$dimen.picture3d_bottom_action_bar_text_button_text_size);
        }
        textView.setTextSize((float) i2);
        textView.setPadding(i, i3, i, i4);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        c cVar = this.p;
        if (cVar != null) {
            cVar.b(view);
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AlphaAnimation alphaAnimation = this.l;
        alphaAnimation.cancel();
        alphaAnimation.setAnimationListener(null);
        AlphaAnimation alphaAnimation2 = this.m;
        alphaAnimation2.cancel();
        alphaAnimation2.setAnimationListener(null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.o || super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public void setActionBarTextColor(ColorStateList colorStateList) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setTextColor(colorStateList);
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.setTextColor(colorStateList);
        }
    }

    public void setActionType(int i) {
        this.n = i;
        b();
    }

    public void setButtonsClickable(boolean z) {
        this.o = z;
    }

    public void setCancelContentDescription(String str) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setContentDescription(str);
        }
    }

    public void setCancelTextBackgroundEnable(boolean z) {
        ColorStateList colorStateList;
        TextView textView = this.c;
        if (textView != null) {
            if (z) {
                colorStateList = getResources().getColorStateList(R$color.photo_editor_title_bar_save_btn_text_selector, null);
            } else {
                colorStateList = getResources().getColorStateList(vzl.a(), null);
            }
            textView.setTextColor(colorStateList);
            g(com.oplus.gallery.photoeditor.R$drawable.photo_editor_title_bar_cancel_btn_bg_selector, textView, z);
            i(textView, z);
        }
    }

    public void setCancelTextClickable(boolean z) {
        TextView textView = this.c;
        if (textView != null && z != textView.isClickable()) {
            textView.setClickable(z);
        }
    }

    public void setCancelTextEnable(boolean z) {
        TextView textView = this.c;
        if (textView != null && z != textView.isEnabled()) {
            textView.setEnabled(z);
        }
    }

    public void setDoneContentDescription(String str) {
        TextView textView = this.f;
        if (textView != null) {
            textView.setContentDescription(str);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setContentDescription(str);
        }
        TextView textView3 = this.e;
        if (textView3 != null) {
            textView3.setContentDescription(str);
        }
    }

    public void setDoneText(String str) {
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setDoneTextClickable(boolean z) {
        TextView textView = this.f;
        if (textView != null && z != textView.isClickable()) {
            textView.setClickable(z);
        }
    }

    public void setDoneTextEnable(boolean z) {
        TextView textView = this.f;
        if (textView != null && z != textView.isEnabled()) {
            textView.setEnabled(z);
        }
    }

    public void setOnActionItemClickListener(c cVar) {
        this.p = cVar;
    }

    public void setOnItemTouchListener(d dVar) {
        this.q = dVar;
    }

    public void setRecoverTextBackgroundEnable(boolean z) {
        ColorStateList colorStateList;
        TextView textView = this.e;
        if (textView != null) {
            if (z) {
                colorStateList = getResources().getColorStateList(R$color.picture3d_editor_recover_text, null);
            } else {
                colorStateList = getResources().getColorStateList(R$color.picture3d_editor_recover_text_selector, null);
            }
            textView.setTextColor(colorStateList);
            g(com.oplus.gallery.photoeditor.R$drawable.photo_editor_title_bar_recover_btn_bg_selector, textView, z);
            i(textView, z);
        }
    }

    public void setRecoverTextEnable(boolean z) {
        TextView textView = this.e;
        if (textView != null && z != textView.isEnabled()) {
            textView.setEnabled(z);
        }
    }

    public void setRecoverTextVisible(boolean z) {
        if (this.s != z) {
            this.s = z;
            b();
        }
    }

    public void setRedoViewEnable(boolean z) {
        ImageView imageView = this.i;
        if (z != imageView.isEnabled()) {
            imageView.setEnabled(z);
        }
    }

    public void setRestoreViewEnable(boolean z) {
        ImageView imageView = this.g;
        if (imageView != null && z != imageView.isEnabled()) {
            imageView.setEnabled(z);
        }
    }

    public void setSaveButtonVisible(boolean z) {
        TextView textView = this.d;
        if (textView != null) {
            if (z) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
        TextView textView2 = this.f;
        if (textView2 == null) {
            return;
        }
        if (z) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
    }

    public void setSaveText(String str) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSaveTextBackgroundEnable(boolean z) {
        ColorStateList colorStateList;
        int i;
        TextView textView = this.d;
        if (textView != null) {
            if (z) {
                colorStateList = getResources().getColorStateList(R$color.photo_editor_text_color_black, null);
            } else {
                colorStateList = getResources().getColorStateList(vzl.a(), null);
            }
            textView.setTextColor(colorStateList);
            if (bq4.e("feature_is_support_hassel_device", false, 6)) {
                i = com.oplus.gallery.photoeditor.R$drawable.photo_editor_title_bar_save_btn_bg_selector_hassel;
            } else {
                i = com.oplus.gallery.photoeditor.R$drawable.photo_editor_title_bar_save_btn_bg_selector;
            }
            g(i, textView, z);
            i(textView, z);
        }
    }

    public void setSaveTextEnable(boolean z) {
        TextView textView = this.d;
        if (textView != null && z != textView.isEnabled()) {
            textView.setEnabled(z);
        }
    }

    public void setTextViewMaxWidth(int i) {
        this.u = i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x009f, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.coui.component.responsiveui.window.WindowHeightSizeClass.Companion.fromHeight(r6, r6.getResources().getDisplayMetrics().heightPixels), com.coui.component.responsiveui.window.WindowHeightSizeClass.Expanded) != false) goto L_0x00a1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setTextViewStyle(boolean r10) {
        /*
            r9 = this;
            r0 = 1
            r1 = 2
            android.widget.TextView r2 = r9.f
            android.widget.TextView r3 = r9.c
            android.widget.TextView r4 = r9.f15149a
            if (r10 == 0) goto L_0x0060
            if (r4 == 0) goto L_0x001e
            int r10 = r4.getVisibility()
            if (r10 != 0) goto L_0x001e
            java.lang.CharSequence r10 = r4.getText()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 != 0) goto L_0x001e
            r10 = r0
            goto L_0x001f
        L_0x001e:
            r10 = 0
        L_0x001f:
            if (r10 == 0) goto L_0x0060
            int r10 = r9.getMaxWidthWhenPortrait()
            r3.setMaxWidth(r10)
            r2.setMaxWidth(r10)
            r4.setMaxWidth(r10)
            android.text.TextUtils$TruncateAt r10 = android.text.TextUtils.TruncateAt.END
            r3.setEllipsize(r10)
            r3.setMaxLines(r1)
            android.text.TextUtils$TruncateAt r10 = android.text.TextUtils.TruncateAt.END
            r2.setEllipsize(r10)
            r2.setMaxLines(r1)
            r4.setSingleLine()
            android.text.TextUtils$TruncateAt r10 = android.text.TextUtils.TruncateAt.END
            r4.setEllipsize(r10)
            android.view.ViewGroup$LayoutParams r10 = r4.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r10 = (android.widget.RelativeLayout.LayoutParams) r10
            android.content.res.Resources r9 = r9.getResources()
            int r0 = com.oplus.gallery.photoeditor.R$dimen.picture3d_bottom_action_bar_text_button_margin_start
            int r9 = r9.getDimensionPixelSize(r0)
            r10.setMarginStart(r9)
            r10.setMarginEnd(r9)
            r4.setLayoutParams(r10)
            goto L_0x00c9
        L_0x0060:
            int r10 = r9.getMaxWidthWhenLandscape()
            int r5 = r10 * 2
            int r6 = r9.u
            if (r6 <= 0) goto L_0x00a6
            android.content.Context r6 = r9.getContext()
            boolean r6 = com.oplus.aiunit.vision.ogj.l(r6)
            if (r6 != 0) goto L_0x00a6
            int r5 = r9.u
            android.content.Context r6 = r9.getContext()
            boolean r6 = com.oplus.aiunit.vision.ogj.m(r6)
            if (r6 != 0) goto L_0x00a1
            android.content.Context r6 = r9.getContext()
            java.lang.String r7 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
            com.coui.component.responsiveui.window.WindowHeightSizeClass$Companion r7 = com.coui.component.responsiveui.window.WindowHeightSizeClass.Companion
            android.content.res.Resources r8 = r6.getResources()
            android.util.DisplayMetrics r8 = r8.getDisplayMetrics()
            int r8 = r8.heightPixels
            com.coui.component.responsiveui.window.WindowHeightSizeClass r6 = r7.fromHeight(r6, r8)
            com.coui.component.responsiveui.window.WindowHeightSizeClass r7 = com.coui.component.responsiveui.window.WindowHeightSizeClass.Expanded
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L_0x00a2
        L_0x00a1:
            r0 = r1
        L_0x00a2:
            android.text.TextUtils$TruncateAt r1 = android.text.TextUtils.TruncateAt.END
            r6 = r5
            goto L_0x00a8
        L_0x00a6:
            r1 = 0
            r6 = r10
        L_0x00a8:
            r3.setMaxWidth(r5)
            r2.setMaxWidth(r6)
            r4.setMaxWidth(r10)
            r3.setMaxLines(r0)
            r3.setEllipsize(r1)
            r2.setMaxLines(r0)
            r2.setEllipsize(r1)
            r4.setEllipsize(r1)
            com.oplus.aiunit.vision.wn4 r10 = new com.oplus.aiunit.vision.wn4
            r0 = 5
            r10.<init>(r9, r0)
            r9.post(r10)
        L_0x00c9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.EditorBottomActionBar.setTextViewStyle(boolean):void");
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.f15149a;
        if (((int) textView.getPaint().measureText((String) charSequence)) > textView.getMaxWidth()) {
            textView.setTextSize((float) getResources().getDimensionPixelSize(R$dimen.picture3d_edit_bottom_action_bar_two_line_tittle_text_size));
        }
        textView.setText(charSequence);
        textView.setVisibility(0);
    }

    public void setTitleVisible(boolean z) {
        TextView textView = this.f15149a;
        if (z) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    public void setUndoRedoBarVisible(boolean z) {
        TextView textView = this.f15149a;
        InterceptableLinearLayout interceptableLinearLayout = this.k;
        if (z) {
            interceptableLinearLayout.setVisibility(0);
            textView.setVisibility(8);
        } else {
            interceptableLinearLayout.setVisibility(8);
            textView.setVisibility(0);
        }
        ImageView imageView = this.g;
        if (imageView.getVisibility() == 0) {
            imageView.setVisibility(8);
        }
    }

    public void setUndoViewEnable(boolean z) {
        ImageView imageView = this.h;
        if (z != imageView.isEnabled()) {
            imageView.setEnabled(z);
        }
    }

    public EditorBottomActionBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EditorBottomActionBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2;
        ViewStub viewStub;
        this.j = null;
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.l = alphaAnimation;
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.m = alphaAnimation2;
        this.o = true;
        this.r = true;
        this.s = false;
        this.t = 0;
        this.u = 0;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R$layout.picture3d_editor_bottom_action_bar_layout, (ViewGroup) this, true);
        TextView textView = (TextView) viewGroup.findViewById(R$id.editor_id_title);
        this.f15149a = textView;
        this.b = (RelativeLayout) viewGroup.findViewById(R$id.editor_id_center_view);
        TextView textView2 = (TextView) viewGroup.findViewById(R$id.editor_id_text_action_cancel);
        this.c = textView2;
        TextView textView3 = (TextView) viewGroup.findViewById(R$id.editor_id_text_action_save);
        this.d = textView3;
        TextView textView4 = (TextView) viewGroup.findViewById(R$id.editor_id_text_action_recover);
        this.e = textView4;
        TextView textView5 = (TextView) viewGroup.findViewById(R$id.editor_id_text_action_done);
        this.f = textView5;
        textView5.setTextSize((float) getResources().getDimensionPixelSize(R$dimen.picture3d_bottom_action_bar_text_button_text_size));
        textView5.setTextColor(ContextCompat.getColorStateList(context, R$color.photo_editor_theme_color_text_selector));
        this.k = (InterceptableLinearLayout) viewGroup.findViewById(R$id.editor_id_undo_redo_bar);
        ImageView imageView = (ImageView) viewGroup.findViewById(R$id.editor_id_action_undo);
        this.h = imageView;
        ImageView imageView2 = (ImageView) viewGroup.findViewById(R$id.editor_id_action_redo);
        this.i = imageView2;
        ImageView imageView3 = (ImageView) viewGroup.findViewById(R$id.editor_id_action_restore);
        this.g = imageView3;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.picture3d_EditorBottomActionBar, i, 0);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(R$styleable.picture3d_EditorBottomActionBar_picture3d_titleTintColor);
        if (colorStateList != null) {
            textView.setBackgroundTintList(colorStateList);
            textView.setTextColor(colorStateList);
        }
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.picture3d_EditorBottomActionBar_picture3d_titleDrawable);
        if (drawable != null) {
            textView.setBackground(drawable);
            textView.setVisibility(0);
        } else {
            textView.setBackground(null);
            String string = obtainStyledAttributes.getString(R$styleable.picture3d_EditorBottomActionBar_picture3d_titleText);
            if (!TextUtils.isEmpty(string)) {
                setTitle(string);
            }
        }
        int i3 = obtainStyledAttributes.getInt(R$styleable.picture3d_EditorBottomActionBar_picture3d_actionType, 0);
        this.n = i3;
        if (i3 == 2 && (viewStub = (ViewStub) viewGroup.findViewById(R$id.editor_id_menu_stub)) != null) {
            viewStub.setLayoutResource(R$layout.photo_editor_navigation_view);
            this.j = viewStub.inflate();
        }
        b();
        obtainStyledAttributes.recycle();
        if (context instanceof BaseActivity) {
            i2 = 1;
            setTextViewStyle(!kw6.t(((BaseActivity) context).k()));
        } else {
            i2 = 1;
        }
        textView2.setOnClickListener(this);
        textView3.setOnClickListener(this);
        textView4.setOnClickListener(this);
        textView5.setOnClickListener(this);
        imageView.setOnClickListener(this);
        imageView2.setOnClickListener(this);
        imageView.setOnTouchListener(new tj2(this, i2));
        imageView2.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.df6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                EditorBottomActionBar editorBottomActionBar = EditorBottomActionBar.this;
                if (editorBottomActionBar.q == null || motionEvent.getAction() != 0) {
                    return false;
                }
                ((hs6) editorBottomActionBar.q).i();
                return false;
            }
        });
        imageView3.setOnClickListener(this);
        alphaAnimation.setStartOffset(150);
        alphaAnimation.setDuration(300);
        alphaAnimation.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        alphaAnimation.setAnimationListener(new a());
        alphaAnimation2.setDuration(300);
        alphaAnimation2.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        alphaAnimation2.setAnimationListener(new b());
    }

    /* loaded from: classes10.dex */
    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            EditorBottomActionBar.this.t = 0;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
            EditorBottomActionBar.a(EditorBottomActionBar.this);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    /* loaded from: classes10.dex */
    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            EditorBottomActionBar.a(EditorBottomActionBar.this);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
            EditorBottomActionBar.a(EditorBottomActionBar.this);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }
}
