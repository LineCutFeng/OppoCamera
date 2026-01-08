package com.baidu.platform.comapi.bmsdk;

import android.util.Log;
import com.baidu.mapapi.map.Marker;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;

/* loaded from: classes.dex */
public class BmIconMarker extends BmBaseMarker {
    private int w = 0;
    private BmDrawableResource x;
    private Marker y;

    public BmIconMarker() {
        super(4, nativeCreate());
    }

    private static native long nativeCreate();

    private static native boolean nativeSetAnimationType(long j, int i);

    private static native boolean nativeSetBmpResId(long j, int i);

    private static native boolean nativeSetColor(long j, int i);

    private static native boolean nativeSetDrawableResource(long j, long j2);

    public void a(Marker marker) {
        this.y = marker;
    }

    @Override // com.baidu.platform.comapi.bmsdk.BmDrawItem, com.baidu.platform.comapi.bmsdk.BmObject, java.lang.AutoCloseable
    public void close() {
        super.close();
        try {
            BmDrawableResource bmDrawableResource = this.x;
            if (bmDrawableResource != null) {
                bmDrawableResource.close();
            }
        } catch (Exception unused) {
            Log.e("BmBitmapResource", "BmBitmapResource close failed");
        }
    }

    public Marker d() {
        return this.y;
    }

    public boolean o(int i) {
        return nativeSetAnimationType(getNativeInstance(), i);
    }

    public boolean a(BmDrawableResource bmDrawableResource) {
        if (bmDrawableResource == null) {
            return false;
        }
        BmDrawableResource bmDrawableResource2 = this.x;
        if (!(bmDrawableResource2 == null || bmDrawableResource2.getNativeInstance() == bmDrawableResource.getNativeInstance())) {
            try {
                this.x.close();
            } catch (Exception unused) {
                Log.e("BmBitmapResource", "BmBitmapResource close failed");
            }
        }
        this.x = bmDrawableResource;
        this.w = 0;
        return nativeSetDrawableResource(getNativeInstance(), this.x.getNativeInstance());
    }
}
