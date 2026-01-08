package com.coui.appcompat.tips.def;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.tips.COUICustomTopTips;
import com.support.appcompat.R$attr;

/* loaded from: classes5.dex */
public class COUIDefaultTopTips extends COUICustomTopTips implements IDefaultTopTips {
    private IDefaultTopTips mDefaultTopTips;

    public COUIDefaultTopTips(@NonNull Context context) {
        this(context, null);
    }

    public IDefaultTopTips generateView() {
        COUIDefaultTopTipsView cOUIDefaultTopTipsView = new COUIDefaultTopTipsView(getContext());
        cOUIDefaultTopTipsView.setOnLinesChangedListener(new OnLinesChangedListener() { // from class: com.coui.appcompat.tips.def.COUIDefaultTopTips.1
            @Override // com.coui.appcompat.tips.def.OnLinesChangedListener
            public void onLinesChanged(int i) {
            }
        });
        cOUIDefaultTopTipsView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        setContentView(cOUIDefaultTopTipsView);
        return cOUIDefaultTopTipsView;
    }

    @Override // com.coui.appcompat.tips.COUICustomTopTips
    public int getContentViewId() {
        return 0;
    }

    @Override // com.coui.appcompat.tips.COUICustomTopTips
    public void init() {
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        this.mDefaultTopTips = generateView();
        if (RoundCornerUtil.isVersionSupport()) {
            setRadius((float) COUIContextUtil.getAttrDimens(getContext(), R$attr.couiRoundCornerMRadius));
            setWeight(COUIContextUtil.getAttrFloat(getContext(), R$attr.couiRoundCornerMWeight));
        } else {
            setRadius((float) COUIContextUtil.getAttrDimens(getContext(), R$attr.couiRoundCornerM));
        }
        setCardBackgroundColor(ColorStateList.valueOf(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorContainer4)));
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setCloseBtnListener(View.OnClickListener onClickListener) {
        this.mDefaultTopTips.setCloseBtnListener(onClickListener);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setCloseDrawable(Drawable drawable) {
        this.mDefaultTopTips.setCloseDrawable(drawable);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setNegativeButton(CharSequence charSequence) {
        this.mDefaultTopTips.setNegativeButton(charSequence);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setNegativeButtonColor(int i) {
        this.mDefaultTopTips.setNegativeButtonColor(i);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setNegativeButtonListener(View.OnClickListener onClickListener) {
        this.mDefaultTopTips.setNegativeButtonListener(onClickListener);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setPositiveButton(CharSequence charSequence) {
        this.mDefaultTopTips.setPositiveButton(charSequence);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setPositiveButtonColor(int i) {
        this.mDefaultTopTips.setPositiveButtonColor(i);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setPositiveButtonListener(View.OnClickListener onClickListener) {
        this.mDefaultTopTips.setPositiveButtonListener(onClickListener);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setStartIcon(Drawable drawable) {
        this.mDefaultTopTips.setStartIcon(drawable);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setTipsText(CharSequence charSequence) {
        this.mDefaultTopTips.setTipsText(charSequence);
    }

    @Override // com.coui.appcompat.tips.def.IDefaultTopTips
    public void setTipsTextColor(int i) {
        this.mDefaultTopTips.setTipsTextColor(i);
    }

    public COUIDefaultTopTips(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIDefaultTopTips(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
