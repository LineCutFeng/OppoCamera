package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ResourceTexture.java */
/* loaded from: classes10.dex */
public class cyi extends w6n {
    public final int u;
    public final Context v;
    public final boolean w = true;

    public cyi(Context context, int i) {
        super(0);
        this.v = context;
        this.u = i;
        this.q = false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: android.graphics.Bitmap */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: android.graphics.Bitmap */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: android.graphics.Bitmap */
    /* JADX WARN: Multi-variable type inference failed */
    public static Bitmap z(Context context, int i) {
        Bitmap bitmap;
        Throwable th;
        Bitmap createBitmap;
        kg8.F("ResourceTexture", "readBitMap");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        InputStream inputStream = null;
        try {
            TypedValue typedValue = new TypedValue();
            InputStream openRawResource = context.getResources().openRawResource(i, typedValue);
            try {
                options.inDensity = typedValue.density;
                options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
                Bitmap decodeStream = BitmapFactory.decodeStream(openRawResource, null, options);
                Bitmap bitmap2 = decodeStream;
                if (decodeStream == null) {
                    try {
                        Drawable drawable = context.getDrawable(i);
                        bitmap2 = decodeStream;
                        if (drawable != null) {
                            int intrinsicWidth = drawable.getIntrinsicWidth();
                            int intrinsicHeight = drawable.getIntrinsicHeight();
                            createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                            drawable.draw(new Canvas(createBitmap));
                            bitmap2 = createBitmap;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = createBitmap;
                        bitmap = inputStream;
                        inputStream = openRawResource;
                        try {
                            kg8.o("ResourceTexture", "ResourceTexture open raw resource", th);
                            return bitmap;
                        } finally {
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e) {
                                    kg8.o("ResourceTexture", "", e);
                                }
                            }
                        }
                    }
                }
                if (openRawResource == null) {
                    return bitmap2;
                }
                try {
                    openRawResource.close();
                    return bitmap2;
                } catch (IOException e2) {
                    kg8.o("ResourceTexture", "", e2);
                    return bitmap2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            bitmap = 0;
        }
    }

    @Override // com.oplus.aiunit.vision.w6n
    public Bitmap w() {
        boolean z = this.w;
        int i = this.u;
        Context context = this.v;
        if (z) {
            return z(context, i);
        }
        return z(context, i);
    }

    @Override // com.oplus.aiunit.vision.w6n
    public final void v(Bitmap bitmap) {
    }
}
