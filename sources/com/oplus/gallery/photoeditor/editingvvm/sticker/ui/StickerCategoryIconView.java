package com.oplus.gallery.photoeditor.editingvvm.sticker.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$styleable;

/* loaded from: classes10.dex */
public class StickerCategoryIconView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable f15030a;
    public final Drawable b;
    public String c;
    public String d;
    public Drawable e;
    public Drawable f;

    public StickerCategoryIconView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public StickerCategoryIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StickerCategoryIconView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = null;
        this.d = null;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.picture3d_RedPoint, i, 0);
        int color = obtainStyledAttributes.getColor(R$styleable.picture3d_RedPoint_picture3d_redPointColor, -65536);
        obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RedPoint_picture3d_redPointRadius, 0);
        obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RedPoint_picture3d_redPointTopMargin, 0);
        obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RedPoint_picture3d_redPointRightMargin, 0);
        obtainStyledAttributes.recycle();
        int i2 = R$drawable.picture3d_editor_ic_sticker_category_normal;
        Drawable drawable = context.getDrawable(i2);
        this.f15030a = drawable;
        drawable.setAlpha(179);
        Drawable drawable2 = context.getDrawable(i2);
        this.b = drawable2;
        drawable2.setAlpha(77);
        Paint paint = new Paint();
        paint.setColor(color);
        paint.setAntiAlias(true);
    }
}
