package com.oplus.photoeditor.aifilter.segment;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.f10;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.t30;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes11.dex */
public class LocalSegmentProcessor {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15992a;
    public Bitmap b;
    public byte[] c;
    public long d = -1;
    public boolean e = false;

    public LocalSegmentProcessor(Context context) {
        this.f15992a = context;
    }

    private native void destroy(long j);

    private native long init(String str, String str2, String str3);

    private native void segment(long j, Bitmap bitmap, char[] cArr);

    public final void a() {
        kg8.e("LocalSegmentProcessor", "initialize: ", null);
        StringBuilder sb = new StringBuilder();
        sb.append(f10.b.d());
        String str = tt7.c;
        String a2 = vdo.a(sb, str, "model.data");
        StringBuilder sb2 = new StringBuilder();
        Context context = this.f15992a;
        sb2.append(context.getFilesDir().getAbsolutePath());
        sb2.append(str);
        sb2.append(t30.l);
        String sb3 = sb2.toString();
        String str2 = context.getFilesDir().getAbsolutePath() + str + t30.m;
        pv7.r(new tt7(sb3));
        pv7.r(new tt7(str2));
        try {
            this.d = init(a2, sb3, str2);
            this.e = true;
        } catch (Throwable th) {
            this.e = false;
            kg8.o("LocalSegmentProcessor", "initialize: ", th);
        }
    }

    public final void b() {
        this.b = null;
        this.c = null;
        if (this.d != -1) {
            kg8.d("LocalSegmentProcessor", "release: ");
            try {
                destroy(this.d);
            } catch (Throwable th) {
                kg8.o("LocalSegmentProcessor", "release: ", th);
            }
        }
    }

    public final byte[] c(Bitmap bitmap) {
        boolean z;
        byte[] bArr;
        if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            kg8.n("LocalSegmentProcessor", "transform: contentBmp is invalid!");
            return null;
        }
        if (bitmap != this.b) {
            z = true;
        } else {
            z = false;
        }
        kg8.d("LocalSegmentProcessor", "segment: hasChanged = " + z);
        if (!(z || (bArr = this.c) == null)) {
            return bArr;
        }
        this.b = bitmap;
        int height = bitmap.getHeight() * bitmap.getWidth();
        char[] cArr = new char[height];
        try {
            segment(this.d, bitmap, cArr);
            this.c = new byte[height];
            for (int i = 0; i < height; i++) {
                this.c[i] = (byte) cArr[i];
            }
            return this.c;
        } catch (Throwable th) {
            kg8.o("LocalSegmentProcessor", "segment: throwable = ", th);
            return null;
        }
    }
}
