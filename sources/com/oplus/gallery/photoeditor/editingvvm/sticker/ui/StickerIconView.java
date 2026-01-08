package com.oplus.gallery.photoeditor.editingvvm.sticker.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.DrawableKt;
import com.oplus.aiunit.vision.h3a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$styleable;

/* loaded from: classes10.dex */
public class StickerIconView extends View implements h3a {
    public boolean A;

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f15031a;
    public final Bitmap b;
    public final Rect c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final PaintFlagsDrawFilter i;
    public final Paint j;
    public final Matrix k;
    public final Rect l;
    public final Rect m;
    public boolean n;
    public Drawable o;
    public Drawable p;
    public Drawable q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public Bitmap w;
    public Bitmap x;
    public Bitmap y;
    public DownloadState z;

    /* loaded from: classes10.dex */
    public enum DownloadState {
        DOWNLOADED,
        UN_DOWNLOADED,
        DOWNLOADING,
        UPDATE
    }

    /* loaded from: classes10.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15032a;

        static {
            int[] iArr = new int[DownloadState.values().length];
            f15032a = iArr;
            try {
                iArr[DownloadState.UN_DOWNLOADED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15032a[DownloadState.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15032a[DownloadState.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public StickerIconView(Context context) {
        this(context, null);
    }

    public final void a() {
        float f;
        if (this.x == null) {
            kg8.I("StickerIconView", "initThumbnail, thumbnail is null!");
        } else if (getWidth() != 0 && getHeight() != 0) {
            int width = this.x.getWidth();
            int height = this.x.getHeight();
            if (height != this.v || width != this.u) {
                Matrix matrix = this.k;
                matrix.reset();
                this.u = width;
                this.v = height;
                int width2 = (getWidth() - (this.r * 2)) - this.t;
                int height2 = (getHeight() - (this.s * 2)) - this.t;
                if (width > width2 || height > height2) {
                    f = Math.min(((float) width2) / ((float) width), ((float) height2) / ((float) height));
                } else {
                    f = 1.0f;
                }
                matrix.setScale(f, f);
                matrix.postTranslate((float) Math.round((((float) getWidth()) - (((float) width) * f)) / 2.0f), (float) Math.round((((float) getHeight()) - (((float) height) * f)) / 2.0f));
            }
        }
    }

    public final void b(Canvas canvas) {
        Bitmap bitmap = this.b;
        if (bitmap != null) {
            int i = this.g + this.h;
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Rect rect = this.l;
            rect.set(0, 0, width, height);
            Rect rect2 = this.m;
            rect2.set(i, i, getWidth() - i, getHeight() - i);
            canvas.drawBitmap(bitmap, rect, rect2, this.j);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.setDrawFilter(this.i);
        canvas.getClipBounds(this.c);
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Bitmap bitmap = this.x;
        Paint paint = this.j;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(this.x, this.k, paint);
        }
        if (this.A || isSelected()) {
            Drawable drawable2 = this.q;
            if (drawable2 != null) {
                drawable2.draw(canvas);
            }
        } else {
            Drawable drawable3 = this.o;
            if (drawable3 != null) {
                drawable3.draw(canvas);
            }
        }
        if (this.n) {
            int i = this.d;
            int i2 = i / 2;
            canvas.drawCircle((float) ((getWidth() - this.f) - i2), (float) (this.e + i2), (float) i, paint);
        }
        int i3 = a.f15032a[this.z.ordinal()];
        if (i3 == 1) {
            b(canvas);
            Bitmap bitmap2 = this.f15031a;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                canvas.drawBitmap(bitmap2, (float) ((getWidth() - bitmap2.getWidth()) / 2), (float) ((getHeight() - bitmap2.getHeight()) / 2), paint);
            }
        } else if (i3 == 2) {
            if (this.w == null) {
                this.w = BitmapFactory.decodeResource(getResources(), R$drawable.picture3d_editor_ic_sticker_need_update);
            }
            Bitmap bitmap3 = this.w;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                int width = this.w.getWidth();
                int height = this.w.getHeight();
                canvas.drawBitmap(this.w, (float) (getWidth() - width), (float) (getHeight() - height), paint);
            }
        } else if (i3 == 3) {
            b(canvas);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a();
        if (z) {
            if (this.p != null) {
                int i5 = this.g + this.h;
                this.p.setBounds(new Rect(i5, i5, getWidth() - i5, getHeight() - i5));
            }
            Drawable drawable = this.q;
            if (drawable != null) {
                drawable.setBounds(new Rect(0, 0, getWidth(), getHeight()));
            }
            Drawable drawable2 = this.o;
            if (drawable2 != null) {
                drawable2.setBounds(new Rect(0, 0, getWidth(), getHeight()));
            }
        }
    }

    public void setDefaultThumbnail(Bitmap bitmap) {
        this.y = bitmap;
    }

    public void setDownloadState(DownloadState downloadState) {
        if (this.z != downloadState) {
            this.z = downloadState;
            invalidate();
        }
    }

    public void setDrawable(Drawable drawable) {
        this.p = drawable;
    }

    public void setForceDrawSelectedDrawable(boolean z) {
        this.A = z;
    }

    public void setNormalDrawable(Drawable drawable) {
        this.o = drawable;
    }

    public void setSelectedDrawable(Drawable drawable) {
        this.q = drawable;
    }

    public void setThumbnailHorizontalPadding(int i) {
        this.r = i;
    }

    public void setThumbnailVerticalPadding(int i) {
        this.s = i;
    }

    public void setViewOutlineRadius(int i) {
        this.t = i;
    }

    @Override // com.oplus.aiunit.vision.h3a
    public final void z(@NonNull Object obj) {
        Drawable drawable = this.q;
        if (drawable != null && (obj instanceof Integer)) {
            drawable.setAlpha(((Integer) obj).intValue());
            invalidate();
        }
    }

    public StickerIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StickerIconView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new Rect();
        this.k = new Matrix();
        this.l = new Rect();
        this.m = new Rect();
        this.n = false;
        this.z = DownloadState.DOWNLOADED;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.picture3d_RedPoint, i, 0);
        int color = obtainStyledAttributes.getColor(R$styleable.picture3d_RedPoint_picture3d_redPointColor, -65536);
        this.d = obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RedPoint_picture3d_redPointRadius, 0);
        this.e = obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RedPoint_picture3d_redPointTopMargin, 0);
        this.f = obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RedPoint_picture3d_redPointRightMargin, 0);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.picture3d_StickerIconView, i, 0);
        this.r = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.picture3d_StickerIconView_picture3d_thumbnailHorizontalPadding, 0);
        this.s = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.picture3d_StickerIconView_picture3d_thumbnailVerticalPadding, 0);
        this.t = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.picture3d_StickerIconView_picture3d_viewOutlineRadius, 0);
        this.g = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.picture3d_StickerIconView_picture3d_selectedGap, 0);
        this.h = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.picture3d_StickerIconView_picture3d_selectedLineWidth, 0);
        int resourceId = obtainStyledAttributes2.getResourceId(R$styleable.picture3d_StickerIconView_picture3d_thumbnail, 0);
        if (resourceId != 0) {
            this.x = BitmapFactory.decodeResource(getResources(), resourceId);
        }
        this.o = obtainStyledAttributes2.getDrawable(R$styleable.picture3d_StickerIconView_picture3d_normalDrawable);
        this.q = obtainStyledAttributes2.getDrawable(R$styleable.picture3d_StickerIconView_picture3d_selectedDrawable);
        this.p = obtainStyledAttributes2.getDrawable(R$styleable.picture3d_StickerIconView_picture3d_backgroundDrawable);
        this.A = obtainStyledAttributes2.getBoolean(R$styleable.picture3d_StickerIconView_picture3d_forceDrawSelectedDrawable, false);
        obtainStyledAttributes2.recycle();
        Drawable drawable = getResources().getDrawable(R$drawable.picture3d_sticker_item_download_icon, null);
        this.f15031a = DrawableKt.toBitmap(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), null);
        Drawable drawable2 = getResources().getDrawable(R$drawable.picture3d_sticker_item_no_download_foreground, null);
        this.b = DrawableKt.toBitmap(drawable2, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), null);
        Paint paint = new Paint();
        this.j = paint;
        paint.setColor(color);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setFlags(1);
        this.i = new PaintFlagsDrawFilter(0, 3);
    }
}
