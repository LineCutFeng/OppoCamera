package com.baidu.platform.comapi.bmsdk.ui;

import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;
import com.baidu.platform.comapi.bmsdk.style.a;

/* loaded from: classes.dex */
public class BmImageUI extends BmBaseUI {
    public BmImageUI() {
        super(34, nativeCreate());
    }

    private static native long nativeCreate();

    private static native boolean nativeSetBmpResId(long j, int i);

    private static native boolean nativeSetColor(long j, int i);

    private static native boolean nativeSetDrawableResource(long j, long j2);

    private static native boolean nativeSetMaskResource(long j, long j2);

    public boolean b(BmDrawableResource bmDrawableResource) {
        if (bmDrawableResource != null) {
            return nativeSetDrawableResource(this.nativeInstance, bmDrawableResource.getNativeInstance());
        }
        return nativeSetDrawableResource(this.nativeInstance, 0);
    }

    public boolean c(BmDrawableResource bmDrawableResource) {
        if (bmDrawableResource != null) {
            return nativeSetMaskResource(this.nativeInstance, bmDrawableResource.getNativeInstance());
        }
        return nativeSetMaskResource(this.nativeInstance, 0);
    }

    public boolean j(int i) {
        return nativeSetColor(this.nativeInstance, a.a(i));
    }
}
