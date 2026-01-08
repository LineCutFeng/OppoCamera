package com.coui.appcompat.panel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.panel.COUIPanelContentLayout;
import com.coui.appcompat.poplist.PopupMenuConfigRule;
import com.support.panel.R$dimen;
import com.support.panel.R$drawable;
import com.support.panel.R$id;

/* loaded from: classes5.dex */
public class COUIPanelContentLayout extends LinearLayout implements PopupMenuConfigRule {
    private static final Rect PANEL_OUTSETS = new Rect();
    private COUIPanelPressHelper mCOUIPanelPressHelper;
    private Rect mDisplayFrame;
    private boolean mIsLayoutAtMaxHeight;
    public boolean mIsTurnOnAnim;
    private int mPaddingBottomTemp;
    private final int mPanelHorizontalPadding;
    private boolean mPopupRuleEnable;

    public COUIPanelContentLayout(Context context) {
        this(context, null);
    }

    private int getNavigationBarHeight(WindowInsets windowInsets, Configuration configuration) {
        if (windowInsets != null) {
            return windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        }
        int identifier = getContext().getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (configuration != null) {
            return getContext().createConfigurationContext(configuration).getResources().getDimensionPixelSize(identifier);
        }
        return getContext().getResources().getDimensionPixelSize(identifier);
    }

    private void initButton(Button button, String str, View.OnClickListener onClickListener) {
        if (button == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            button.setVisibility(8);
            return;
        }
        button.setVisibility(0);
        button.setText(str);
        button.setOnClickListener(onClickListener);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setDragViewPressAnim$0(View view, boolean z, View view2, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (view != null) {
                view.setVisibility(0);
            }
            if (z) {
                this.mIsTurnOnAnim = true;
                this.mCOUIPanelPressHelper.startAnim(view);
            }
        }
        return true;
    }

    private void setSpecifyViewPaddingButton(boolean z, int i) {
        View findViewById = getRootView().findViewById(R$id.coui_need_set_paddingbottom_id);
        if (findViewById == null) {
            return;
        }
        if (z) {
            if (i > 0) {
                if (this.mPaddingBottomTemp == -1) {
                    this.mPaddingBottomTemp = findViewById.getPaddingBottom();
                    findViewById.setPadding(findViewById.getPaddingStart(), findViewById.getPaddingTop(), findViewById.getPaddingEnd(), i + this.mPaddingBottomTemp);
                }
            } else if (this.mPaddingBottomTemp != -1) {
                findViewById.setPadding(findViewById.getPaddingStart(), findViewById.getPaddingTop(), findViewById.getPaddingEnd(), this.mPaddingBottomTemp);
                this.mPaddingBottomTemp = -1;
            }
        } else if (this.mPaddingBottomTemp != -1) {
            findViewById.setPadding(findViewById.getPaddingStart(), findViewById.getPaddingTop(), findViewById.getPaddingEnd(), this.mPaddingBottomTemp);
            this.mPaddingBottomTemp = -1;
        }
    }

    public void addContentView(View view) {
        if (view != null) {
            ((LinearLayout) findViewById(R$id.panel_content)).addView(view, new LinearLayout.LayoutParams(-1, -1));
        }
    }

    public void dragBgEndAnim() {
        this.mCOUIPanelPressHelper.endAnim(findViewById(R$id.tv_drag_press_bg));
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public int getBarrierDirection() {
        return 4;
    }

    public COUIButtonBarLayout getBtnBarLayout() {
        return (COUIButtonBarLayout) findViewById(R$id.bottom_bar);
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    @NonNull
    public Rect getDisplayFrame() {
        if (this.mDisplayFrame == null) {
            this.mDisplayFrame = new Rect();
        }
        getGlobalVisibleRect(this.mDisplayFrame);
        Rect rect = this.mDisplayFrame;
        int i = rect.left;
        int i2 = this.mPanelHorizontalPadding;
        rect.left = i + i2;
        rect.right -= i2;
        return rect;
    }

    public View getDivider() {
        return findViewById(R$id.divider_line);
    }

    public View getDragBgView() {
        return findViewById(R$id.tv_drag_press_bg);
    }

    public ImageView getDragView() {
        return (ImageView) findViewById(R$id.drag_img);
    }

    public FrameLayout getDrawLayout() {
        return (FrameLayout) findViewById(R$id.drag_layout);
    }

    public boolean getLayoutAtMaxHeight() {
        return this.mIsLayoutAtMaxHeight;
    }

    public int getMaxHeight() {
        return COUIPanelMultiWindowUtils.getPanelMaxHeight(getContext(), null);
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    @NonNull
    public Rect getOutsets() {
        return PANEL_OUTSETS;
    }

    public COUIPanelBarView getPanelBarView() {
        return (COUIPanelBarView) findViewById(R$id.panel_drag_bar);
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public boolean getPopupMenuRuleEnabled() {
        return this.mPopupRuleEnable;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public int getType() {
        return 2;
    }

    public void refresh() {
        findViewById(R$id.tv_drag_press_bg).setBackground(AppCompatResources.getDrawable(getContext(), R$drawable.coui_pannel_press_shadow_bg));
    }

    public void removeContentView() {
        ((LinearLayout) findViewById(R$id.panel_content)).removeAllViews();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void removeDragViewPressAnim() {
        View findViewById = findViewById(R$id.tv_drag_press_bg);
        if (findViewById != null) {
            findViewById.setOnTouchListener(null);
        }
    }

    public void setCenterButton(String str, View.OnClickListener onClickListener) {
        initButton((Button) findViewById(16908315), str, onClickListener);
    }

    public void setDividerVisibility(boolean z) {
        View findViewById = findViewById(R$id.divider_line);
        if (z) {
            findViewById.setVisibility(0);
        } else {
            findViewById.setVisibility(8);
        }
    }

    public void setDragViewDrawable(Drawable drawable) {
        if (drawable != null) {
            ((ImageView) findViewById(R$id.drag_img)).setImageDrawable(drawable);
        }
    }

    public void setDragViewDrawableTintColor(int i) {
        ((AppCompatImageView) findViewById(R$id.drag_img)).getDrawable().setTint(i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setDragViewPressAnim(boolean z) {
        View findViewById = findViewById(R$id.tv_drag_press_bg);
        if (findViewById != null) {
            findViewById.setOnTouchListener(null);
            findViewById.setOnTouchListener(new View.OnTouchListener(findViewById, z) { // from class: com.oplus.aiunit.vision.sk2
                public final /* synthetic */ View b;
                public final /* synthetic */ boolean c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return COUIPanelContentLayout.this.lambda$setDragViewPressAnim$0(this.b, this.c, view, motionEvent);
                }
            });
        }
    }

    public void setLayoutAtMaxHeight(boolean z) {
        this.mIsLayoutAtMaxHeight = z;
        if (z) {
            getLayoutParams().height = -1;
        } else {
            getLayoutParams().height = -2;
        }
        requestLayout();
    }

    public void setLeftButton(String str, View.OnClickListener onClickListener) {
        initButton((Button) findViewById(16908314), str, onClickListener);
    }

    @Deprecated
    public void setNavigationMargin(Configuration configuration, int i, WindowInsets windowInsets) {
        setNavigationMargin(configuration, windowInsets, true, false);
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public void setPopupMenuRuleEnabled(boolean z) {
        this.mPopupRuleEnable = z;
    }

    public void setRightButton(String str, View.OnClickListener onClickListener) {
        initButton((Button) findViewById(16908313), str, onClickListener);
    }

    public void setUpBottomBar(boolean z, String str, View.OnClickListener onClickListener, String str2, View.OnClickListener onClickListener2, String str3, View.OnClickListener onClickListener3) {
        setDividerVisibility(z);
        COUIButtonBarLayout cOUIButtonBarLayout = (COUIButtonBarLayout) findViewById(R$id.bottom_bar);
        if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
            cOUIButtonBarLayout.setVisibility(0);
            cOUIButtonBarLayout.setVerButDividerVerMargin(getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_bottom_bar_padding_top));
            cOUIButtonBarLayout.setVerButVerPadding(getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_bottom_button_vertical_padding));
            cOUIButtonBarLayout.setVerPaddingBottom(getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_bottom_bar_padding_bottom));
            cOUIButtonBarLayout.setVerButPaddingOffset(0);
            initButton((Button) findViewById(16908314), str, onClickListener);
            initButton((Button) findViewById(16908315), str2, onClickListener2);
            initButton((Button) findViewById(16908313), str3, onClickListener3);
            return;
        }
        cOUIButtonBarLayout.setVisibility(8);
    }

    public COUIPanelContentLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0064  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setNavigationMargin(android.content.res.Configuration r8, android.view.WindowInsets r9, boolean r10, boolean r11) {
        /*
            r7 = this;
            android.content.Context r0 = r7.getContext()
            android.app.Activity r0 = com.coui.appcompat.panel.COUIPanelMultiWindowUtils.contextToActivity(r0)
            boolean r0 = com.coui.appcompat.panel.COUIPanelMultiWindowUtils.isDisplayInUpperWindow(r0)
            android.content.Context r1 = r7.getContext()
            android.app.Activity r1 = com.coui.appcompat.panel.COUIPanelMultiWindowUtils.contextToActivity(r1)
            boolean r1 = com.coui.appcompat.panel.COUIPanelMultiWindowUtils.isInMultiWindowMode(r1)
            android.content.Context r2 = r7.getContext()
            r3 = 0
            boolean r2 = com.coui.appcompat.panel.COUIPanelMultiWindowUtils.isSmallScreen(r2, r3)
            r2 = r2 ^ 1
            int r8 = r7.getNavigationBarHeight(r9, r8)
            android.view.View r9 = r7.getRootView()
            int r3 = com.support.panel.R$id.coordinator
            android.view.View r9 = r9.findViewById(r3)
            r3 = 0
            if (r9 == 0) goto L_0x0045
            int r4 = com.support.appcompat.R$id.design_bottom_sheet
            android.view.View r4 = r9.findViewById(r4)
            boolean r5 = r4 instanceof com.coui.appcompat.panel.COUIPanelPercentFrameLayout
            if (r5 == 0) goto L_0x0045
            com.coui.appcompat.panel.COUIPanelPercentFrameLayout r4 = (com.coui.appcompat.panel.COUIPanelPercentFrameLayout) r4
            boolean r4 = r4.isIsHandlePanel()
            goto L_0x0046
        L_0x0045:
            r4 = r3
        L_0x0046:
            if (r0 == 0) goto L_0x004b
            if (r1 == 0) goto L_0x004b
            goto L_0x004f
        L_0x004b:
            if (r2 == 0) goto L_0x004f
            if (r4 == 0) goto L_0x0052
        L_0x004f:
            r6 = r3
            r3 = r8
            r8 = r6
        L_0x0052:
            android.content.Context r0 = r7.getContext()
            boolean r0 = com.coui.appcompat.panel.COUINavigationBarUtil.isGestureNavigation(r0)
            if (r0 == 0) goto L_0x0064
            r11 = 3
            com.coui.appcompat.panel.COUIViewMarginUtil.setMargin(r9, r11, r8)
            r7.setSpecifyViewPaddingButton(r10, r3)
            goto L_0x0069
        L_0x0064:
            if (r11 == 0) goto L_0x0069
            r7.setSpecifyViewPaddingButton(r10, r3)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.panel.COUIPanelContentLayout.setNavigationMargin(android.content.res.Configuration, android.view.WindowInsets, boolean, boolean):void");
    }

    public COUIPanelContentLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPopupRuleEnable = true;
        this.mCOUIPanelPressHelper = new COUIPanelPressHelper();
        this.mPanelHorizontalPadding = context.getResources().getDimensionPixelOffset(R$dimen.coui_bottom_sheet_content_horizontal_padding_with_card);
        this.mPaddingBottomTemp = -1;
    }
}
