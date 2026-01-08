package com.coui.appcompat.statelistutil;

import android.content.res.ColorStateList;
import com.coui.appcompat.state.DrawableStateProxy;

/* loaded from: classes5.dex */
public class COUIStateListUtil {
    private static final int[] EMPTY_STATE_SET = new int[0];

    public static ColorStateList createColorStateList(int i, int i2) {
        return new ColorStateList(new int[][]{new int[]{-16842910}, EMPTY_STATE_SET}, new int[]{i2, i});
    }

    public static ColorStateList createColorStateList(int i, int i2, int i3, int i4) {
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{DrawableStateProxy.STATE_ENABLED, DrawableStateProxy.STATE_SELECTED}, new int[]{DrawableStateProxy.STATE_ENABLED, DrawableStateProxy.STATE_PRESSED}, EMPTY_STATE_SET}, new int[]{i2, i3, i4, i});
    }
}
