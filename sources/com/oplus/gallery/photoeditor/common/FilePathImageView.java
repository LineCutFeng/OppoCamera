package com.oplus.gallery.photoeditor.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.coui.appcompat.state.DrawableStateProxy;
import com.oplus.aiunit.vision.p42;

/* loaded from: classes10.dex */
public class FilePathImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public String f14680a;
    public String b;
    public BitmapDrawable c;
    public BitmapDrawable d;
    public int e;
    public int f;
    public float g;

    public FilePathImageView(Context context) {
        this(context, null);
    }

    public final BitmapDrawable c(Context context, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = (int) ((1.0f - this.g) * ((float) this.f));
        if (width < i && height < i) {
            return new BitmapDrawable(context.getResources(), bitmap);
        }
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFlags(1);
        RectF rectF = new RectF(0.0f, 0.0f, (float) width, (float) height);
        float f = (float) this.e;
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return new BitmapDrawable(context.getResources(), createBitmap);
    }

    public void setNormalDrawablePath(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f14680a)) {
            this.f14680a = str;
            BitmapDrawable bitmapDrawable = this.c;
            BitmapDrawable bitmapDrawable2 = null;
            if (bitmapDrawable != null) {
                bitmapDrawable.setCallback(null);
            }
            Context context = getContext();
            if (!TextUtils.isEmpty(str)) {
                bitmapDrawable2 = c(context, p42.b(context, str));
            }
            this.c = bitmapDrawable2;
            if (bitmapDrawable2 != null) {
                BitmapDrawable bitmapDrawable3 = this.d;
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[]{DrawableStateProxy.STATE_SELECTED}, bitmapDrawable3);
                stateListDrawable.addState(new int[0], bitmapDrawable2);
                setImageDrawable(stateListDrawable);
            }
        }
    }

    public void setSelectedDrawablePath(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.b)) {
            this.b = str;
            BitmapDrawable bitmapDrawable = this.d;
            BitmapDrawable bitmapDrawable2 = null;
            if (bitmapDrawable != null) {
                bitmapDrawable.setCallback(null);
            }
            Context context = getContext();
            if (!TextUtils.isEmpty(str)) {
                bitmapDrawable2 = c(context, p42.b(context, str));
            }
            this.d = bitmapDrawable2;
            if (bitmapDrawable2 != null) {
                BitmapDrawable bitmapDrawable3 = this.c;
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[]{DrawableStateProxy.STATE_SELECTED}, bitmapDrawable2);
                stateListDrawable.addState(new int[0], bitmapDrawable3);
                setImageDrawable(stateListDrawable);
            }
        }
    }

    public FilePathImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FilePathImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14680a = null;
        this.b = null;
        this.e = 0;
        this.f = 1;
        this.g = 0.0f;
    }
}
