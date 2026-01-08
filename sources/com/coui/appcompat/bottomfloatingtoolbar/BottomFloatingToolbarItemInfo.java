package com.coui.appcompat.bottomfloatingtoolbar;

import com.oplus.aiunit.vision.tue;

/* loaded from: classes5.dex */
class BottomFloatingToolbarItemInfo {
    private boolean mAnimChange;
    private int mGroupId;
    private int mItemId;
    private float mPositionX;
    private float mPositionY;
    private boolean mRedDot;
    private CharSequence mTitle;
    private boolean mVisible = false;
    private boolean mChangeMoreItem = false;
    private float mScale = 1.0f;

    public int getGroupId() {
        return this.mGroupId;
    }

    public int getItemId() {
        return this.mItemId;
    }

    public float getPositionX() {
        return this.mPositionX;
    }

    public float getPositionY() {
        return this.mPositionY;
    }

    public float getScale() {
        return this.mScale;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public boolean isAnimChange() {
        return this.mAnimChange;
    }

    public boolean isChangeMoreItem() {
        return this.mChangeMoreItem;
    }

    public boolean isVisible() {
        return this.mVisible;
    }

    public boolean ismRedDot() {
        return this.mRedDot;
    }

    public void setAnimChange(boolean z) {
        this.mAnimChange = z;
    }

    public void setChangeMoreItem(boolean z) {
        this.mChangeMoreItem = z;
    }

    public void setGroupId(int i) {
        this.mGroupId = i;
    }

    public void setItemId(int i) {
        this.mItemId = i;
    }

    public void setPositionX(float f) {
        this.mPositionX = f;
    }

    public void setPositionY(float f) {
        this.mPositionY = f;
    }

    public void setRedDot(boolean z) {
        this.mRedDot = z;
    }

    public void setScale(float f) {
        this.mScale = f;
    }

    public void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
    }

    public void setVisible(boolean z) {
        this.mVisible = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BottomFloatingToolbarItemInfo{mAnimChange=");
        sb.append(this.mAnimChange);
        sb.append(", mGroupId=");
        sb.append(this.mGroupId);
        sb.append(", mItemId=");
        sb.append(this.mItemId);
        sb.append(", mTitle='");
        sb.append((Object) this.mTitle);
        sb.append("', mRedDot=");
        sb.append(this.mRedDot);
        sb.append(", mVisible=");
        sb.append(this.mVisible);
        sb.append(", mChangeMoreItem=");
        sb.append(this.mChangeMoreItem);
        sb.append(", mPositionX=");
        sb.append(this.mPositionX);
        sb.append(", mPositionY=");
        sb.append(this.mPositionY);
        sb.append(", mScale=");
        return tue.b(sb, this.mScale, '}');
    }
}
