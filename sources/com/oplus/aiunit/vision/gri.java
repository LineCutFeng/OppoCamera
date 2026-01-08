package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.baidu.platform.comapi.bmsdk.BmLocated;

/* compiled from: RenderEngine.java */
/* loaded from: classes10.dex */
public final class gri {

    /* renamed from: a  reason: collision with root package name */
    public int f4720a = 0;
    public int b = 0;
    public boolean c = false;
    public int d;

    public static int a(Bitmap bitmap) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        pe8.q();
        int i = iArr[0];
        if (i != 0) {
            GLES20.glBindTexture(3553, i);
            pe8.q();
            GLES20.glTexParameterf(3553, 10241, 9728.0f);
            GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9728.0f);
            GLUtils.texImage2D(3553, 0, 6408, bitmap, 0);
            GLES20.glBindTexture(3553, 0);
            pe8.q();
        } else {
            kg8.I("RenderEngine", "uploadPaintTexture, invalid Texture!");
        }
        return i;
    }
}
