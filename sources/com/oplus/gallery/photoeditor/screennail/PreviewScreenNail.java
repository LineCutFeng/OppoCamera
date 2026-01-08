package com.oplus.gallery.photoeditor.screennail;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.egj;
import com.oplus.aiunit.vision.q52;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;

/* loaded from: classes10.dex */
public class PreviewScreenNail implements Parcelable {
    public static final Parcelable.Creator<PreviewScreenNail> CREATOR = new a();
    private static final int DESCRIPTION = 270836800;
    private Bitmap mBitmap;
    private int mRotation;
    private q52 mTexture;
    private RectF mVisibleRect;

    /* loaded from: classes10.dex */
    public class a implements Parcelable.Creator<PreviewScreenNail> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PreviewScreenNail createFromParcel(Parcel parcel) {
            return new PreviewScreenNail(parcel, (a) null);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PreviewScreenNail[] newArray(int i) {
            return new PreviewScreenNail[i];
        }
    }

    public /* synthetic */ PreviewScreenNail(Parcel parcel, a aVar) {
        this(parcel);
    }

    private void ensureTexture() {
        if (this.mTexture == null && this.mBitmap != null) {
            this.mTexture = new q52(this.mBitmap);
        }
    }

    @Override // android.os.Parcelable
    @SuppressLint({"WrongConstant"})
    public int describeContents() {
        return DESCRIPTION;
    }

    public void draw(GLCanvas gLCanvas) {
        int i = this.mRotation;
        boolean z = true;
        boolean z2 = i % 360 != 0;
        if (i % 180 == 0) {
            z = false;
        }
        int width = getWidth();
        int height = getHeight();
        float f = ((float) width) / 2.0f;
        float f2 = ((float) height) / 2.0f;
        if (this.mTexture != null) {
            if (z2) {
                gLCanvas.l(2);
                gLCanvas.e(f, f2);
                gLCanvas.m((float) this.mRotation);
                gLCanvas.e(z ? -f2 : -f, z ? -f : -f2);
            }
            this.mTexture.l(gLCanvas, 0, 0, z ? height : width, z ? width : height);
            if (z2) {
                gLCanvas.j();
            }
        }
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public final int getHeight() {
        if (this.mRotation % 180 == 0) {
            return getTextureHeight();
        }
        return getTextureWidth();
    }

    public final int getRotation() {
        return this.mRotation;
    }

    public final int getTextureHeight() {
        ensureTexture();
        q52 q52 = this.mTexture;
        if (q52 != null) {
            return q52.getHeight();
        }
        return 0;
    }

    public final int getTextureWidth() {
        ensureTexture();
        q52 q52 = this.mTexture;
        if (q52 != null) {
            return q52.getWidth();
        }
        return 0;
    }

    public RectF getVisibleRect() {
        return this.mVisibleRect;
    }

    public final int getWidth() {
        if (this.mRotation % 180 == 0) {
            return getTextureWidth();
        }
        return getTextureHeight();
    }

    public void readFromParcel(Parcel parcel) {
        this.mRotation = parcel.readInt();
        this.mVisibleRect = new RectF(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        this.mBitmap = (Bitmap) Bitmap.CREATOR.createFromParcel(parcel);
        this.mTexture = new q52(this.mBitmap);
    }

    public void recycle() {
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.mBitmap.recycle();
            this.mBitmap = null;
        }
        q52 q52 = this.mTexture;
        if (q52 != null) {
            q52.o();
            this.mTexture = null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mRotation);
        RectF rectF = this.mVisibleRect;
        if (rectF != null) {
            parcel.writeFloat(rectF.left);
            parcel.writeFloat(this.mVisibleRect.top);
            parcel.writeFloat(this.mVisibleRect.right);
            parcel.writeFloat(this.mVisibleRect.bottom);
        }
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.mBitmap.writeToParcel(parcel, i);
        }
    }

    private PreviewScreenNail(Parcel parcel) {
        this.mBitmap = null;
        this.mVisibleRect = null;
        this.mTexture = null;
        this.mRotation = 0;
        readFromParcel(parcel);
    }

    public PreviewScreenNail(Bitmap bitmap) {
        this.mVisibleRect = null;
        this.mTexture = null;
        this.mRotation = 0;
        this.mBitmap = bitmap;
    }

    public void draw(GLCanvas gLCanvas, int i, int i2, int i3, int i4) {
        ensureTexture();
        q52 q52 = this.mTexture;
        if (q52 != null) {
            q52.l(gLCanvas, i, i2, i3, i4);
        }
    }

    public PreviewScreenNail(Bitmap bitmap, Rect rect) {
        this.mVisibleRect = null;
        this.mTexture = null;
        this.mRotation = 0;
        this.mBitmap = bitmap;
        this.mVisibleRect = new RectF(rect);
    }

    public void draw(GLCanvas gLCanvas, RectF rectF, RectF rectF2) {
        ensureTexture();
        q52 q52 = this.mTexture;
        if (q52 != null) {
            q52.m(gLCanvas, rectF, rectF2);
        }
    }

    public PreviewScreenNail(egj egj, boolean z, Rect rect, int i) {
        this.mBitmap = null;
        this.mVisibleRect = null;
        this.mTexture = null;
        this.mRotation = 0;
        this.mVisibleRect = new RectF(rect);
        this.mRotation = i;
        Bitmap bitmap = egj.getBitmap();
        if (bitmap != null) {
            synchronized (bitmap) {
                ColorSpace colorSpace = bitmap.getColorSpace();
                if (!bitmap.isRecycled() && colorSpace != null) {
                    Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                    this.mBitmap = copy;
                    copy.setColorSpace(colorSpace);
                }
            }
            q52 q52 = new q52(this.mBitmap);
            this.mTexture = q52;
            q52.v = z;
        }
    }
}
