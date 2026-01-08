package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.text.TextUtils;

/* compiled from: BitmapInfo.java */
/* loaded from: classes9.dex */
public final class o42 {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f7882a;
    public final String b;
    public final long c;

    public o42(long j, Bitmap bitmap, String str) {
        this.f7882a = bitmap;
        this.b = str;
        this.c = j;
    }

    public final boolean a() {
        Bitmap bitmap = this.f7882a;
        if (bitmap == null || bitmap.isRecycled()) {
            kg8.d("BitmapInfo", "checkValidInfo bitmap is invalid:" + bitmap);
            return false;
        } else if (!TextUtils.isEmpty(this.b)) {
            return true;
        } else {
            kg8.d("BitmapInfo", "checkValidInfo filePath is invalid");
            return false;
        }
    }
}
