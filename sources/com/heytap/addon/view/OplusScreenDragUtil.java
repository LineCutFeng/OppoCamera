package com.heytap.addon.view;

import android.view.OppoScreenDragUtil;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusScreenDragUtil {
    public static int getHeight() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.view.OplusScreenDragUtil.getHeight();
        }
        return OppoScreenDragUtil.getHeight();
    }

    public static float getOffsetPosX(float f) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.view.OplusScreenDragUtil.getOffsetPosX(f);
        }
        return OppoScreenDragUtil.getOffsetPosX(f);
    }

    public static float getOffsetPosY(float f) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.view.OplusScreenDragUtil.getOffsetPosY(f);
        }
        return OppoScreenDragUtil.getOffsetPosY(f);
    }

    public static int getOffsetX() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.view.OplusScreenDragUtil.getOffsetX();
        }
        return OppoScreenDragUtil.getOffsetX();
    }

    public static int getOffsetY() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.view.OplusScreenDragUtil.getOffsetY();
        }
        return OppoScreenDragUtil.getOffsetY();
    }

    public static float getScale() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.view.OplusScreenDragUtil.getScale();
        }
        return OppoScreenDragUtil.getScale();
    }

    public static int getWidth() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.view.OplusScreenDragUtil.getWidth();
        }
        return OppoScreenDragUtil.getWidth();
    }

    public static boolean isDragState() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.view.OplusScreenDragUtil.isDragState();
        }
        return OppoScreenDragUtil.isDragState();
    }
}
