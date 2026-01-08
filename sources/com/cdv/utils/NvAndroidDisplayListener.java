package com.cdv.utils;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.df1;
import com.oplus.dmp.sdk.index.IndexProtocol;

/* loaded from: classes5.dex */
public class NvAndroidDisplayListener implements DisplayManager.DisplayListener {
    private int m_id;

    private NvAndroidDisplayListener(int i) {
        this.m_id = i;
    }

    private static native void notifyDisplayChanged(int i, int i2);

    public boolean Register(Context context) {
        Object systemService;
        if (context == null || (systemService = context.getSystemService(IndexProtocol.CONFIG_DISPLAY)) == null) {
            return false;
        }
        try {
            ((DisplayManager) systemService).registerDisplayListener(this, new Handler(Looper.getMainLooper()));
            return true;
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), "NvAndroidDisplayListener");
            return false;
        }
    }

    public void Unregister(Context context) {
        Object systemService;
        if (context != null && (systemService = context.getSystemService(IndexProtocol.CONFIG_DISPLAY)) != null) {
            ((DisplayManager) systemService).unregisterDisplayListener(this);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i) {
        notifyDisplayChanged(this.m_id, i);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i) {
    }
}
