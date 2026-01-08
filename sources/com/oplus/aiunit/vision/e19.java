package com.oplus.aiunit.vision;

import android.util.Log;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* compiled from: GifConverter.java */
/* loaded from: classes8.dex */
public final class e19 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3504a;
    public FileOutputStream d;
    public bx0 e;
    public int b = -1;
    public int c = -1;
    public final Object f = new Object();

    public e19(String str, float f, boolean z) {
        if (f <= 0.0f) {
            Log.e("TBL_GifConverter", "illegal input params");
            return;
        }
        this.f3504a = (int) (1000.0f / f);
        this.e = new bx0(Boolean.valueOf(z).booleanValue());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            this.d = fileOutputStream;
            bx0 bx0 = this.e;
            bx0.getClass();
            fileOutputStream.write("GIF89a".getBytes());
            bx0.n = -1;
            bx0.o = -1;
            bx0.p = true;
        } catch (FileNotFoundException e) {
            Log.e("TBL_GifConverter", "initGifEncoder exception:" + e.getMessage());
        } catch (Exception e2) {
            df1.a(e2, new StringBuilder("initGifEncoder exception:"), "TBL_GifConverter");
        }
    }

    public final void a() {
        if (this.e == null || this.d == null) {
            Log.e("TBL_GifConverter", "finish encode bitmap error,invalid input params!!!");
            return;
        }
        try {
            synchronized (this.f) {
                bx0 bx0 = this.e;
                FileOutputStream fileOutputStream = this.d;
                bx0.getClass();
                fileOutputStream.write(59);
                fileOutputStream.close();
            }
        } catch (Exception e) {
            df1.a(e, new StringBuilder("finishBitmapEncode exception:"), "TBL_GifConverter");
        }
    }
}
