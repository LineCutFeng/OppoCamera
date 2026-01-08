package com.oplus.aiunit.vision;

import android.graphics.BitmapRegionDecoder;
import java.io.FileDescriptor;
import java.io.FileInputStream;

/* compiled from: OriginalRegionDecoder.java */
/* loaded from: classes10.dex */
public final class uke extends kni {
    public final BitmapRegionDecoder b;

    public uke(String str) {
        this.b = BitmapRegionDecoder.newInstance(str, false);
    }

    public final void finalize() {
        BitmapRegionDecoder bitmapRegionDecoder = this.b;
        if (bitmapRegionDecoder != null) {
            bitmapRegionDecoder.recycle();
        }
        super.finalize();
    }

    public uke(byte[] bArr, int i) {
        this.b = BitmapRegionDecoder.newInstance(bArr, 0, i, false);
    }

    public uke(FileDescriptor fileDescriptor) {
        this.b = BitmapRegionDecoder.newInstance(fileDescriptor, false);
    }

    public uke(FileInputStream fileInputStream) {
        this.b = BitmapRegionDecoder.newInstance(fileInputStream);
    }
}
