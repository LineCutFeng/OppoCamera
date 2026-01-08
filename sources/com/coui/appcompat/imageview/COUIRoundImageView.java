package com.coui.appcompat.imageview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.coui.appcompat.roundRect.COUIRoundRectUtil;
import com.oplus.aiunit.vision.mz4;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.appcompat.R$color;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$styleable;

/* loaded from: classes5.dex */
public class COUIRoundImageView extends AppCompatImageView {
    private static final int BORDER_CIRCLE_WIDTH = 5;
    private static final int CIRCLE = 0;
    private static final int DEFAULT_BORDER_RADIUS = 1;
    private static final int DEFAULT_STROKE_RADIUS = 1;
    private static final int DEFAULT_STROKE_WIDTH = 2;
    public static final int ICON_LARGE = 3;
    public static final int ICON_LARGE_RADIUS = 16;
    public static final int ICON_MEDIUM = 2;
    private static final int ICON_SIZE_TYPE_DEFAULT = 0;
    public static final int ICON_SMALL = 1;
    public static final int ICON_SMALL_RADIUS = 14;
    private static final float ONE = 1.0f;
    private static final float POINT_FIVE = 0.5f;
    private static final int ROUND = 1;
    private static final int SHADOW = 2;
    private static final float TWO = 2.0f;
    private static final int ZERO = 0;
    private Bitmap mBitmap;
    private int mBitmapHeight;
    private Paint mBitmapPaint;
    private BitmapShader mBitmapShader;
    private int mBitmapSize;
    private int mBitmapWidth;
    private Paint mBorderPaint;
    private int mBorderRadius;
    private final RectF mBorderRect;
    private int mBorderWidth;
    private Context mContext;
    private Drawable mDefaultDrawable;
    private Drawable mDrawable;
    private boolean mHasBorder;
    private boolean mHasDefaultPic;
    private boolean mIsImageView;
    private Matrix mMatrix;
    private RectF mOutBorderRect;
    private Paint mOutCircle;
    private int mOutCircleColor;
    private float mRadius;
    private int mRefreshStyle;
    private RectF mRoundRect;
    private float mScale;
    private Bitmap mShadowBitmap;
    private BitmapShader mShadowBitmapShader;
    private int mShadowBorderWidth;
    private Drawable mShadowDrawable;
    private int mShadowDrawableHeight;
    private int mShadowDrawableWidth;
    private final RectF mShadowInsideRect;
    private int mSourceDrawableHeight;
    private int mSourceDrawableWidth;
    private RectF mSourceRect;
    private int mType;
    private int mWidth;

    public COUIRoundImageView(Context context) {
        super(context);
        this.mShadowInsideRect = new RectF();
        this.mBorderRect = new RectF();
        this.mBorderWidth = 2;
        this.mMatrix = new Matrix();
        this.mContext = context;
        Paint paint = new Paint();
        this.mBitmapPaint = paint;
        paint.setAntiAlias(true);
        initBorderPaint();
        Paint paint2 = new Paint();
        this.mOutCircle = paint2;
        paint2.setAntiAlias(true);
        this.mOutCircle.setColor(getResources().getColor(R$color.coui_roundimageview_outcircle_color));
        this.mOutCircle.setStrokeWidth(1.0f);
        this.mOutCircle.setStyle(Paint.Style.STROKE);
        this.mType = 0;
        this.mWidth = getResources().getDimensionPixelSize(R$dimen.coui_roundimageview_default_radius);
        setupShader(getDrawable());
    }

    private Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int max = Math.max(1, drawable.getIntrinsicHeight());
        int max2 = Math.max(1, drawable.getIntrinsicWidth());
        Bitmap createBitmap = Bitmap.createBitmap(max2, max, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, max2, max);
        drawable.draw(canvas);
        return createBitmap;
    }

    private void initBorderPaint() {
        Paint paint = new Paint();
        this.mBorderPaint = paint;
        paint.setStrokeWidth((float) this.mBorderWidth);
        this.mBorderPaint.setStyle(Paint.Style.STROKE);
        this.mBorderPaint.setAntiAlias(true);
        this.mBorderPaint.setColor(getResources().getColor(R$color.coui_border));
    }

    private void setupShader(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        this.mDrawable = drawable2;
        if (drawable2 != null && drawable != null) {
            if (drawable2 != drawable) {
                this.mDrawable = drawable;
            }
            this.mBitmapWidth = this.mDrawable.getIntrinsicWidth();
            this.mBitmapHeight = this.mDrawable.getIntrinsicHeight();
            this.mBitmap = drawableToBitmap(this.mDrawable);
            if (this.mType == 2) {
                this.mShadowBitmap = createBitmapWithShadow();
                Bitmap bitmap = this.mShadowBitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.mShadowBitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            }
            Bitmap bitmap2 = this.mBitmap;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                Bitmap bitmap3 = this.mBitmap;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                this.mBitmapShader = new BitmapShader(bitmap3, tileMode2, tileMode2);
            }
        }
    }

    private void updateShaderMatrix() {
        this.mMatrix.reset();
        float f = 1.0f;
        float f2 = (((float) this.mSourceDrawableWidth) * 1.0f) / ((float) this.mBitmapWidth);
        float f3 = (((float) this.mSourceDrawableHeight) * 1.0f) / ((float) this.mBitmapHeight);
        if (f2 <= 1.0f) {
            f2 = 1.0f;
        }
        if (f3 > 1.0f) {
            f = f3;
        }
        float max = Math.max(f2, f);
        this.mMatrix.setScale(max, max);
        Matrix matrix = this.mMatrix;
        int i = this.mShadowBorderWidth;
        matrix.postTranslate((((float) i) / 2.0f) + ((float) ((int) (((((float) this.mSourceDrawableWidth) - (((float) this.mBitmapWidth) * max)) * 0.5f) + 0.5f))), (((float) i) / 2.0f) + ((float) ((int) (((((float) this.mSourceDrawableHeight) - (((float) this.mBitmapHeight) * max)) * 0.5f) + 0.5f))));
    }

    public Bitmap createBitmapWithShadow() {
        updateShaderMatrix();
        Bitmap bitmap = this.mBitmap;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.mShadowBitmapShader = bitmapShader;
        bitmapShader.setLocalMatrix(this.mMatrix);
        this.mBitmapPaint.setShader(this.mShadowBitmapShader);
        Bitmap createBitmap = Bitmap.createBitmap(this.mShadowDrawableWidth, this.mShadowDrawableHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        this.mBorderRadius = this.mSourceDrawableWidth / 2;
        canvas.drawPath(COUIRoundRectUtil.getInstance().getPath(this.mShadowInsideRect, (float) this.mBorderRadius), this.mBitmapPaint);
        this.mShadowDrawable.setBounds(0, 0, this.mShadowDrawableWidth, this.mShadowDrawableHeight);
        this.mShadowDrawable.draw(canvas);
        return createBitmap;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.mDrawable != null) {
            this.mDrawable.setState(getDrawableState());
            setupShader(this.mDrawable);
            invalidate();
        }
    }

    public void initShadow() {
        this.mBorderRect.set(0.0f, 0.0f, (float) this.mShadowDrawableWidth, (float) this.mShadowDrawableHeight);
        this.mShadowBorderWidth = this.mShadowDrawableWidth - this.mSourceDrawableWidth;
        this.mShadowInsideRect.set(this.mBorderRect);
        RectF rectF = this.mShadowInsideRect;
        int i = this.mShadowBorderWidth;
        rectF.inset((float) (i / 2), (float) (i / 2));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        float f2;
        this.mScale = 1.0f;
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            int i = this.mType;
            if (i == 0) {
                int min = Math.min(this.mBitmap.getWidth(), this.mBitmap.getHeight());
                this.mBitmapSize = min;
                this.mScale = (((float) this.mWidth) * 1.0f) / ((float) min);
            } else if (i == 1) {
                this.mScale = Math.max((((float) getWidth()) * 1.0f) / ((float) this.mBitmap.getWidth()), (((float) getHeight()) * 1.0f) / ((float) this.mBitmap.getHeight()));
            } else if (i == 2) {
                this.mScale = Math.max((((float) getWidth()) * 1.0f) / ((float) this.mShadowDrawableWidth), (((float) getHeight()) * 1.0f) / ((float) this.mShadowDrawableHeight));
                this.mMatrix.reset();
                Matrix matrix = this.mMatrix;
                float f3 = this.mScale;
                matrix.setScale(f3, f3);
                this.mShadowBitmapShader.setLocalMatrix(this.mMatrix);
                this.mBitmapPaint.setShader(this.mShadowBitmapShader);
                canvas.drawRect(this.mRoundRect, this.mBitmapPaint);
                return;
            }
            if (((float) getWidth()) < ((float) this.mBitmap.getWidth()) * this.mScale) {
                f = mz4.a((float) this.mBitmap.getWidth(), this.mScale, (float) getWidth(), 2.0f);
            } else {
                f = 0.0f;
            }
            if (((float) getHeight()) < ((float) this.mBitmap.getHeight()) * this.mScale) {
                f2 = mz4.a((float) this.mBitmap.getHeight(), this.mScale, (float) getHeight(), 2.0f);
            } else {
                f2 = 0.0f;
            }
            Matrix matrix2 = this.mMatrix;
            float f4 = this.mScale;
            matrix2.setScale(f4, f4);
            this.mMatrix.postTranslate(f, f2);
            BitmapShader bitmapShader = this.mBitmapShader;
            if (bitmapShader != null) {
                bitmapShader.setLocalMatrix(this.mMatrix);
                this.mBitmapPaint.setShader(this.mBitmapShader);
            }
        }
        int i2 = this.mType;
        if (i2 == 0) {
            if (this.mHasBorder) {
                float f5 = this.mRadius;
                canvas.drawCircle(f5, f5, f5, this.mBitmapPaint);
                float f6 = this.mRadius;
                canvas.drawCircle(f6, f6, f6 - 0.5f, this.mOutCircle);
                return;
            }
            float f7 = this.mRadius;
            canvas.drawCircle(f7, f7, f7, this.mBitmapPaint);
        } else if (i2 == 1) {
            if (this.mRoundRect == null) {
                this.mRoundRect = new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
            }
            if (this.mOutBorderRect == null) {
                int i3 = this.mBorderWidth;
                this.mOutBorderRect = new RectF(((float) i3) / 2.0f, ((float) i3) / 2.0f, ((float) getWidth()) - (((float) this.mBorderWidth) / 2.0f), ((float) getHeight()) - (((float) this.mBorderWidth) / 2.0f));
            }
            if (this.mHasBorder) {
                canvas.drawPath(COUIRoundRectUtil.getInstance().getPath(this.mRoundRect, (float) this.mBorderRadius), this.mBitmapPaint);
                canvas.drawPath(COUIRoundRectUtil.getInstance().getPath(this.mOutBorderRect, ((float) this.mBorderRadius) - (((float) this.mBorderWidth) / 2.0f)), this.mOutCircle);
                return;
            }
            canvas.drawPath(COUIRoundRectUtil.getInstance().getPath(this.mRoundRect, (float) this.mBorderRadius), this.mBitmapPaint);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mType == 0) {
            int min = Math.min(getMeasuredHeight(), getMeasuredWidth());
            if (min == 0) {
                min = this.mWidth;
            }
            this.mWidth = min;
            this.mRadius = ((float) min) / 2.0f;
            setMeasuredDimension(min, min);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = this.mType;
        if (i5 == 1 || i5 == 2) {
            this.mRoundRect = new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
            int i6 = this.mBorderWidth;
            this.mOutBorderRect = new RectF(((float) i6) / 2.0f, ((float) i6) / 2.0f, ((float) getWidth()) - (((float) this.mBorderWidth) / 2.0f), ((float) getHeight()) - (((float) this.mBorderWidth) / 2.0f));
        }
    }

    public void refresh() {
        TypedArray typedArray = null;
        if (this.mRefreshStyle == 0) {
            typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUIRoundImageView, 0, 0);
        } else {
            String resourceTypeName = getResources().getResourceTypeName(this.mRefreshStyle);
            if ("attr".equals(resourceTypeName)) {
                typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUIRoundImageView, this.mRefreshStyle, 0);
            } else if (TtmlNode.TAG_STYLE.equals(resourceTypeName)) {
                typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUIRoundImageView, 0, this.mRefreshStyle);
            }
        }
        if (typedArray != null) {
            int color = typedArray.getColor(R$styleable.COUIRoundImageView_couiRoundImageViewOutCircleColor, getResources().getColor(R$color.coui_roundimageview_outcircle_color_dark));
            this.mOutCircleColor = color;
            this.mOutCircle.setColor(color);
            typedArray.recycle();
            invalidate();
        }
    }

    public void setBorderRectRadius(int i) {
        this.mBorderRadius = i;
        invalidate();
    }

    public void setHasBorder(boolean z) {
        this.mHasBorder = z;
    }

    public void setHasDefaultPic(boolean z) {
        this.mHasDefaultPic = z;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        setupShader(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        setupShader(AppCompatResources.getDrawable(this.mContext, i));
    }

    public void setOutCircleColor(int i) {
        this.mOutCircleColor = i;
        this.mOutCircle.setColor(i);
        invalidate();
    }

    public void setType(int i) {
        if (this.mType != i) {
            this.mType = i;
            if (i == 0) {
                int min = Math.min(getMeasuredHeight(), getMeasuredWidth());
                if (min == 0) {
                    min = this.mWidth;
                }
                this.mWidth = min;
                this.mRadius = ((float) min) / 2.0f;
            }
            invalidate();
        }
    }

    public COUIRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mShadowInsideRect = new RectF();
        this.mBorderRect = new RectF();
        this.mBorderWidth = 2;
        if (attributeSet != null) {
            this.mRefreshStyle = attributeSet.getStyleAttribute();
        }
        this.mMatrix = new Matrix();
        this.mContext = context;
        Paint paint = new Paint();
        this.mBitmapPaint = paint;
        paint.setAntiAlias(true);
        this.mBitmapPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        initBorderPaint();
        Paint paint2 = new Paint();
        this.mOutCircle = paint2;
        paint2.setAntiAlias(true);
        this.mOutCircle.setStrokeWidth((float) this.mBorderWidth);
        this.mOutCircle.setStyle(Paint.Style.STROKE);
        Drawable drawable = context.getResources().getDrawable(R$drawable.coui_round_image_view_shadow);
        this.mShadowDrawable = drawable;
        this.mShadowDrawableWidth = drawable.getIntrinsicWidth();
        this.mShadowDrawableHeight = this.mShadowDrawable.getIntrinsicHeight();
        int dimension = (int) context.getResources().getDimension(R$dimen.coui_roundimageView_src_width);
        this.mSourceDrawableWidth = dimension;
        this.mSourceDrawableHeight = dimension;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIRoundImageView);
        this.mBorderRadius = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIRoundImageView_couiBorderRadius, (int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics()));
        this.mType = obtainStyledAttributes.getInt(R$styleable.COUIRoundImageView_couiType, 0);
        this.mHasBorder = obtainStyledAttributes.getBoolean(R$styleable.COUIRoundImageView_couiHasBorder, false);
        this.mHasDefaultPic = obtainStyledAttributes.getBoolean(R$styleable.COUIRoundImageView_couiHasDefaultPic, true);
        int color = obtainStyledAttributes.getColor(R$styleable.COUIRoundImageView_couiRoundImageViewOutCircleColor, getResources().getColor(R$color.coui_roundimageview_outcircle_color_dark));
        this.mOutCircleColor = color;
        this.mOutCircle.setColor(color);
        initShadow();
        setupShader(getDrawable());
        obtainStyledAttributes.recycle();
    }

    public COUIRoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mShadowInsideRect = new RectF();
        this.mBorderRect = new RectF();
        this.mBorderWidth = 2;
        initShadow();
    }
}
