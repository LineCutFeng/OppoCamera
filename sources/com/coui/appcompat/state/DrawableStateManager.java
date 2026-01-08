package com.coui.appcompat.state;

import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import com.coui.appcompat.log.COUILog;
import com.oplus.tblplayer.misc.MediaInfo;

/* loaded from: classes5.dex */
public final class DrawableStateManager implements DrawableStateProxy {
    private final SparseIntArray STATE_MAP;
    private final String TAG;
    private final DrawableStateProxy mCallback;
    private int mTouchType = 0;
    private int mNativeStateDisabledFlag = 0;
    private boolean mDrawableEnabled = true;
    int mStateFlag = 0;
    int mStateLockedFlag = 0;

    public DrawableStateManager(String str, @NonNull DrawableStateProxy drawableStateProxy) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.STATE_MAP = sparseIntArray;
        this.TAG = str;
        this.mCallback = drawableStateProxy;
        sparseIntArray.put(DrawableStateProxy.STATE_FOCUSED, 2);
        sparseIntArray.put(DrawableStateProxy.STATE_HOVERED, 4);
        sparseIntArray.put(1, 1);
        sparseIntArray.put(DrawableStateProxy.STATE_SELECTED, 8);
        sparseIntArray.put(DrawableStateProxy.STATE_PRESSED, 16);
        sparseIntArray.put(DrawableStateProxy.STATE_ENABLED, 32);
    }

    private void checkOnViewStateChanged(int[] iArr, int i) {
        int length = iArr.length;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            } else if (iArr[i2] == i) {
                z = true;
                break;
            } else {
                i2++;
            }
        }
        if ((z && (this.mStateFlag & this.STATE_MAP.get(i)) == 0) || (!z && (this.mStateFlag & this.STATE_MAP.get(i)) != 0)) {
            notifyStateChanged(i, z);
        }
    }

    private String getTouchTypeName() {
        int i = this.mTouchType;
        if (i == 0) {
            return "pressed";
        }
        if (i != 1) {
            return MediaInfo.RENDERER_TYPE_UNKNOWN;
        }
        return "selected";
    }

    private void notifyStateChanged(int i, boolean z) {
        int i2;
        boolean z2 = true;
        if (((this.mStateFlag & this.STATE_MAP.get(i)) != 0 && z) || ((this.mStateFlag & this.STATE_MAP.get(i)) == 0 && !z)) {
            String str = this.TAG;
            COUILog.i(str, "state " + getStateName(i) + " not changed: " + z);
            if (i != 1) {
                return;
            }
        }
        if ((this.mStateFlag & this.STATE_MAP.get(i)) == 0) {
            z2 = false;
        }
        int i3 = this.mStateFlag;
        int i4 = this.STATE_MAP.get(i);
        if (z) {
            i2 = i3 | i4;
        } else {
            i2 = i3 & (~i4);
        }
        this.mStateFlag = i2;
        onViewStateChanged(i);
        String str2 = this.TAG;
        COUILog.d(str2, "state " + getStateName(i) + " changed from " + z2 + " to " + z);
    }

    public String getStateName(int i) {
        switch (i) {
            case 1:
                return "touch entered #" + getTouchTypeName();
            case DrawableStateProxy.STATE_FOCUSED:
                return "focused";
            case DrawableStateProxy.STATE_ENABLED:
                return "enabled";
            case DrawableStateProxy.STATE_SELECTED:
                return "selected";
            case DrawableStateProxy.STATE_PRESSED:
                return "pressed";
            case DrawableStateProxy.STATE_HOVERED:
                return "hovered";
            default:
                return MediaInfo.RENDERER_TYPE_UNKNOWN;
        }
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public int getTouchType() {
        return this.mTouchType;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public boolean isDrawableEnabled() {
        return this.mDrawableEnabled;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public boolean isEnabled() {
        if ((this.STATE_MAP.get(DrawableStateProxy.STATE_ENABLED) & this.mStateFlag) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public boolean isFocused() {
        if ((this.STATE_MAP.get(DrawableStateProxy.STATE_FOCUSED) & this.mStateFlag) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public boolean isHovered() {
        if ((this.STATE_MAP.get(DrawableStateProxy.STATE_HOVERED) & this.mStateFlag) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public boolean isNativeStateEnabled(int i) {
        if ((this.mNativeStateDisabledFlag & i) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public boolean isPressed() {
        if ((this.STATE_MAP.get(DrawableStateProxy.STATE_PRESSED) & this.mStateFlag) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public boolean isSelected() {
        if ((this.STATE_MAP.get(DrawableStateProxy.STATE_SELECTED) & this.mStateFlag) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public boolean isStateLocked(int i) {
        if ((this.STATE_MAP.get(i) & this.mStateLockedFlag) != 0) {
            return true;
        }
        return false;
    }

    public boolean isStateful() {
        return true;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public boolean isTouchEntered() {
        if ((this.STATE_MAP.get(1) & this.mStateFlag) != 0) {
            return true;
        }
        return false;
    }

    public void onStateChange(int[] iArr) {
        if (isNativeStateEnabled(32)) {
            checkOnViewStateChanged(iArr, DrawableStateProxy.STATE_ENABLED);
        }
        if (isNativeStateEnabled(2)) {
            checkOnViewStateChanged(iArr, DrawableStateProxy.STATE_FOCUSED);
        }
        if (isNativeStateEnabled(4)) {
            checkOnViewStateChanged(iArr, DrawableStateProxy.STATE_HOVERED);
        }
        if (isNativeStateEnabled(8)) {
            checkOnViewStateChanged(iArr, DrawableStateProxy.STATE_SELECTED);
        }
        if (isNativeStateEnabled(16)) {
            checkOnViewStateChanged(iArr, DrawableStateProxy.STATE_PRESSED);
        }
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void onViewStateChanged(int i) {
        this.mCallback.onViewStateChanged(i);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setDrawableEnabled(boolean z) {
        this.mDrawableEnabled = z;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setFocusEntered() {
        notifyStateChanged(DrawableStateProxy.STATE_FOCUSED, true);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setFocusExited() {
        notifyStateChanged(DrawableStateProxy.STATE_FOCUSED, false);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setHoverEntered() {
        notifyStateChanged(DrawableStateProxy.STATE_HOVERED, true);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setHoverExited() {
        notifyStateChanged(DrawableStateProxy.STATE_HOVERED, false);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setNativeStateEnabled(int i, boolean z) {
        if (i != 2 && i != 4 && i != 8 && i != 16 && i != 32) {
            COUILog.e(this.TAG, "wrong state flag");
        } else if (z) {
            this.mNativeStateDisabledFlag = i | this.mNativeStateDisabledFlag;
        } else {
            this.mNativeStateDisabledFlag = (~i) & this.mNativeStateDisabledFlag;
        }
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setSelectedEntered() {
        notifyStateChanged(DrawableStateProxy.STATE_SELECTED, true);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setSelectedExited() {
        notifyStateChanged(DrawableStateProxy.STATE_SELECTED, false);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setStateLocked(int i, boolean z, boolean z2, boolean z3) {
        if (z) {
            this.mStateLockedFlag = this.STATE_MAP.get(i) | this.mStateLockedFlag;
            return;
        }
        this.mStateLockedFlag = (~this.STATE_MAP.get(i)) & this.mStateLockedFlag;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setTouchEntered() {
        this.mTouchType = 0;
        notifyStateChanged(1, true);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setTouchExited() {
        this.mTouchType = 0;
        notifyStateChanged(1, false);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setTouchSelectEntered() {
        this.mTouchType = 1;
        notifyStateChanged(1, true);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setTouchSelectExited() {
        this.mTouchType = 1;
        notifyStateChanged(1, false);
    }
}
