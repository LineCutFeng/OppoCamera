package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.annotation.VisibleForTesting;

/* compiled from: BlurHelper.java */
/* loaded from: classes9.dex */
public final class s72 {
    public static final Object d = new Object();
    public static volatile s72 e;

    /* renamed from: a  reason: collision with root package name */
    public final Context f9780a;
    public RenderScript b = null;
    public ScriptIntrinsicBlur c = null;

    @VisibleForTesting(otherwise = 2)
    public s72(Context context) {
        this.f9780a = context.getApplicationContext();
    }

    public static s72 b(Context context) {
        if (e == null) {
            synchronized (d) {
                if (e == null) {
                    e = new s72(context);
                }
            }
        }
        return e;
    }

    public final Bitmap a(Bitmap bitmap, float f) {
        boolean z;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        if (f <= 0.0f || f > 25.0f) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            kg8.n("BlurHelper", "Radius out of range (0 < r <= 25).");
            return null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.c;
        RenderScript renderScript = this.b;
        synchronized (d) {
            if (renderScript == null) {
                try {
                    renderScript = RenderScript.create(this.f9780a);
                    this.b = renderScript;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (scriptIntrinsicBlur == null) {
                this.c = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
            }
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur2 = this.c;
        RenderScript renderScript2 = this.b;
        if (renderScript2 == null || scriptIntrinsicBlur2 == null) {
            return null;
        }
        scriptIntrinsicBlur2.setRadius(f);
        Bitmap j = w52.j(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Allocation createFromBitmap = Allocation.createFromBitmap(renderScript2, bitmap);
        Allocation createFromBitmap2 = Allocation.createFromBitmap(renderScript2, j);
        scriptIntrinsicBlur2.setInput(createFromBitmap);
        scriptIntrinsicBlur2.forEach(createFromBitmap2);
        createFromBitmap2.copyTo(j);
        createFromBitmap.destroy();
        createFromBitmap2.destroy();
        return j;
    }
}
