package com.oplus.gallery.basebiz.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.jz9;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.ou8;
import com.oplus.aiunit.vision.so0;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: EditorMenuItemView.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0007\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b(\u0018\u00002\u00020\u0001:\u0001\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012R(\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010&\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\"\u0010-\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00101\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R*\u00106\u001a\u00020\t2\u0006\u00102\u001a\u00020\t8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b3\u0010(\u001a\u0004\b4\u0010*\"\u0004\b5\u0010,R*\u0010=\u001a\u0002072\u0006\u00102\u001a\u0002078\u0006@FX\u000e¢\u0006\u0012\n\u0004\b8\u0010.\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010A\u001a\u00020\t2\u0006\u00102\u001a\u00020\t8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b>\u0010(\u001a\u0004\b?\u0010*\"\u0004\b@\u0010,R*\u0010E\u001a\u00020\t2\u0006\u00102\u001a\u00020\t8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bB\u0010(\u001a\u0004\bC\u0010*\"\u0004\bD\u0010,R*\u0010I\u001a\u00020\t2\u0006\u00102\u001a\u00020\t8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bF\u0010(\u001a\u0004\bG\u0010*\"\u0004\bH\u0010,R.\u0010N\u001a\u0004\u0018\u00010\u00152\b\u00102\u001a\u0004\u0018\u00010\u00158\u0006@FX\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u0018\u001a\u0004\bK\u0010\u001a\"\u0004\bL\u0010MR*\u0010R\u001a\u00020\t2\u0006\u00102\u001a\u00020\t8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bO\u0010(\u001a\u0004\bP\u0010*\"\u0004\bQ\u0010,R*\u0010V\u001a\u00020\t2\u0006\u00102\u001a\u00020\t8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bS\u0010(\u001a\u0004\bT\u0010*\"\u0004\bU\u0010,R*\u0010Z\u001a\u00020\t2\u0006\u00102\u001a\u00020\t8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bW\u0010(\u001a\u0004\bX\u0010*\"\u0004\bY\u0010,R.\u0010b\u001a\u0004\u0018\u00010[2\b\u00102\u001a\u0004\u0018\u00010[8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR.\u0010j\u001a\u0004\u0018\u00010c2\b\u00102\u001a\u0004\u0018\u00010c8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR.\u0010n\u001a\u0004\u0018\u00010c2\b\u00102\u001a\u0004\u0018\u00010c8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bk\u0010e\u001a\u0004\bl\u0010g\"\u0004\bm\u0010iR*\u0010p\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\bo\u0010\u001d\u001a\u0004\bp\u0010\u001f\"\u0004\bq\u0010!R*\u0010s\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\br\u0010\u001d\u001a\u0004\bs\u0010\u001f\"\u0004\bt\u0010!R*\u0010v\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\bu\u0010\u001d\u001a\u0004\bv\u0010\u001f\"\u0004\bw\u0010!R*\u0010y\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\bx\u0010\u001d\u001a\u0004\by\u0010\u001f\"\u0004\bz\u0010!R*\u0010|\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b{\u0010\u001d\u001a\u0004\b|\u0010\u001f\"\u0004\b}\u0010!R+\u0010\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0013\n\u0004\b~\u0010\u001d\u001a\u0004\b\u0010\u001f\"\u0005\b\u0001\u0010!R.\u0010\u0001\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010\u001d\u001a\u0005\b\u0001\u0010\u001f\"\u0005\b\u0001\u0010!R.\u0010\u0001\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010\u001d\u001a\u0005\b\u0001\u0010\u001f\"\u0005\b\u0001\u0010!R.\u0010\u0001\u001a\u0002072\u0006\u00102\u001a\u0002078\u0006@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010.\u001a\u0005\b\u0001\u0010:\"\u0005\b\u0001\u0010<¨\u0006\u0001"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/EditorMenuItemView;", "Landroid/view/View;", "", "enabled", "", "setEnabled", "Landroid/graphics/Bitmap;", "bitmap", "setImageIcon", "", "resId", "setIconResource", "tintColor", "setIconDrawableTintColor", "color", "setPaintColorFilter", "textColor", "setTextColor", "Landroid/graphics/Typeface;", "typeFace", "setCenterTextTypeface", "Landroid/graphics/drawable/Drawable;", "<set-?>", com.baidu.mapauto.auth.net.a.b, "Landroid/graphics/drawable/Drawable;", "getIconDrawable", "()Landroid/graphics/drawable/Drawable;", "iconDrawable", "x", "Z", "getForceDrawOutBorder", "()Z", "setForceDrawOutBorder", "(Z)V", "forceDrawOutBorder", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "getForceDrawIconShadow", "setForceDrawIconShadow", "forceDrawIconShadow", ExifInterface.LONGITUDE_EAST, "I", "getNormalDrawFlag", "()I", "setNormalDrawFlag", "(I)V", "normalDrawFlag", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getSelectedDrawFlag", "setSelectedDrawFlag", "selectedDrawFlag", "value", "G", "getDefaultShadowColor", "setDefaultShadowColor", "defaultShadowColor", "", "H", "getShadowDy", "()F", "setShadowDy", "(F)V", "shadowDy", "O", "getRounderBorderColor", "setRounderBorderColor", "rounderBorderColor", "P", "getImageMarginTop", "setImageMarginTop", "imageMarginTop", "Q", "getItemBackgroundColor", "setItemBackgroundColor", "itemBackgroundColor", "R", "getItemBackgroundDrawable", "setItemBackgroundDrawable", "(Landroid/graphics/drawable/Drawable;)V", "itemBackgroundDrawable", ExifInterface.LATITUDE_SOUTH, "getOutBorderStrokeColor", "setOutBorderStrokeColor", "outBorderStrokeColor", ExifInterface.GPS_DIRECTION_TRUE, "getProgressUndoneColor", "setProgressUndoneColor", "progressUndoneColor", "U", "getProgressDoneColor", "setProgressDoneColor", "progressDoneColor", "Landroid/graphics/Paint$Cap;", "V", "Landroid/graphics/Paint$Cap;", "getProgressPaintCap", "()Landroid/graphics/Paint$Cap;", "setProgressPaintCap", "(Landroid/graphics/Paint$Cap;)V", "progressPaintCap", "", ExifInterface.LONGITUDE_WEST, "Ljava/lang/String;", "getCenterText", "()Ljava/lang/String;", "setCenterText", "(Ljava/lang/String;)V", "centerText", "a0", "getSymbolText", "setSymbolText", "symbolText", "b0", "isDrawForegroundColor", "setDrawForegroundColor", "c0", "isDrawBackgroundColor", "setDrawBackgroundColor", "d0", "isDrawCenterIcon", "setDrawCenterIcon", "e0", "isDrawProgress", "setDrawProgress", "f0", "isDrawZeroProgress", "setDrawZeroProgress", "g0", "isDrawBorder", "setDrawBorder", "h0", "isBorderDashed", "setBorderDashed", "i0", "isDrawImage", "setDrawImage", "j0", "getProgress", "setProgress", "progress", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class EditorMenuItemView extends View {
    public static final /* synthetic */ int k0 = 0;
    public final float A;
    public final int B;
    public final a C;
    public Function0<Unit> D;
    public int E;
    public int F;
    public int G;
    public float H;
    public int O;
    public int P;
    public int Q;
    public Drawable R;
    public int S;
    public int T;
    public int U;
    public Paint.Cap V;
    public String W;

    /* renamed from: a  reason: collision with root package name */
    public Drawable f13509a;
    public String a0;
    public final Paint b;
    public boolean b0;
    public final Paint c;
    public boolean c0;
    public final int d;
    public boolean d0;
    public final Paint e;
    public boolean e0;
    public BitmapShader f;
    public boolean f0;
    public final float g;
    public boolean g0;
    public final float h;
    public boolean h0;
    public final float i;
    public boolean i0;
    public final int j;
    public float j0;
    public final int k;
    public final int l;
    public final float m;
    public int n;
    public final int o;
    public RectF p;
    public RectF q;
    public final Rect r;
    public final RectF s;
    public final int t;
    public RectF u;
    public final int v;
    public final int w;
    public boolean x;
    public final boolean y;
    public boolean z;

    /* compiled from: EditorMenuItemView.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f13510a;
        public final int b;
        public final int c;
        public final int d;
        public final RectF e;

        public a(float f, int i, int i2, int i3, RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "progressRectF");
            this.f13510a = f;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = rectF;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f13510a, aVar.f13510a) == 0 && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && Intrinsics.areEqual(this.e, aVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.e.hashCode() + l65.a(this.d, l65.a(this.c, l65.a(this.b, Float.hashCode(this.f13510a) * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ProgressStyle(progressRadius=");
            sb.append(this.f13510a);
            sb.append(", progressStrokeWidth=");
            sb.append(this.b);
            sb.append(", progressUndoneColor=");
            sb.append(this.c);
            sb.append(", progressDoneColor=");
            sb.append(this.d);
            sb.append(", progressRectF=");
            return ou8.a(sb, this.e, ')');
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditorMenuItemView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final RectF a() {
        RectF rectF = new RectF();
        RectF rectF2 = this.p;
        float f = rectF2.left;
        int i = this.l;
        rectF.left = f - (((float) i) / 2.0f);
        rectF.top = rectF2.top - (((float) i) / 2.0f);
        rectF.right = (((float) i) / 2.0f) + rectF2.right;
        rectF.bottom = (((float) i) / 2.0f) + rectF2.bottom;
        return rectF;
    }

    public final RectF b() {
        RectF rectF = new RectF();
        RectF rectF2 = this.p;
        float f = rectF2.left;
        int i = this.w;
        int i2 = this.t;
        rectF.left = (f - ((float) i)) - (((float) i2) / 2.0f);
        rectF.top = (rectF2.top - ((float) i)) - (((float) i2) / 2.0f);
        rectF.right = (((float) i2) / 2.0f) + rectF2.right + ((float) i);
        rectF.bottom = (((float) i2) / 2.0f) + rectF2.bottom + ((float) i);
        return rectF;
    }

    public final void c(Bitmap bitmap, Function0<Unit> function0) {
        if (bitmap == null || bitmap.isRecycled()) {
            this.f = null;
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setScale(((float) this.j) / ((float) bitmap.getWidth()), ((float) this.k) / ((float) bitmap.getHeight()));
        bitmapShader.setLocalMatrix(matrix);
        this.f = bitmapShader;
        this.D = function0;
        postInvalidate();
    }

    public final void d(float f, float f2) {
        boolean z;
        if (f == f2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
            ofFloat.addUpdateListener(new so0(this, 2));
            ofFloat.setDuration(300L);
            ofFloat.setInterpolator(new COUIMoveEaseInterpolator());
            ofFloat.start();
        }
    }

    public final RectF e() {
        RectF rectF = new RectF();
        int i = this.B;
        float f = (float) i;
        rectF.left = f;
        float f2 = (float) (i + this.P);
        rectF.top = f2;
        rectF.right = f + ((float) this.j);
        rectF.bottom = f2 + ((float) this.k);
        return rectF;
    }

    public final String getCenterText() {
        return this.W;
    }

    public final int getDefaultShadowColor() {
        return this.G;
    }

    public final boolean getForceDrawIconShadow() {
        return this.z;
    }

    public final boolean getForceDrawOutBorder() {
        return this.x;
    }

    public final Drawable getIconDrawable() {
        return this.f13509a;
    }

    public final int getImageMarginTop() {
        return this.P;
    }

    public final int getItemBackgroundColor() {
        return this.Q;
    }

    public final Drawable getItemBackgroundDrawable() {
        return this.R;
    }

    public final int getNormalDrawFlag() {
        return this.E;
    }

    public final int getOutBorderStrokeColor() {
        return this.S;
    }

    public final float getProgress() {
        return this.j0;
    }

    public final int getProgressDoneColor() {
        return this.U;
    }

    public final Paint.Cap getProgressPaintCap() {
        return this.V;
    }

    public final int getProgressUndoneColor() {
        return this.T;
    }

    public final int getRounderBorderColor() {
        return this.O;
    }

    public final int getSelectedDrawFlag() {
        return this.F;
    }

    public final float getShadowDy() {
        return this.H;
    }

    public final String getSymbolText() {
        return this.a0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        DashPathEffect dashPathEffect;
        boolean z;
        float f2;
        int i3;
        int i4;
        boolean z2;
        String str;
        boolean z3;
        float f3;
        Drawable drawable;
        StateListDrawable stateListDrawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int save = canvas.save();
        if (isSelected()) {
            i = this.F;
        } else {
            i = this.E;
        }
        boolean c = jz9.c(i, 1);
        Paint paint = this.c;
        float f4 = this.g;
        if (c && this.c0) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.Q);
            canvas.drawRoundRect(this.p, f4, f4, paint);
        }
        if (jz9.c(i, 256)) {
            Drawable drawable2 = this.R;
            if (drawable2 != null) {
                RectF rectF = this.p;
                drawable2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            }
            Drawable drawable3 = this.R;
            if (drawable3 != null) {
                drawable3.draw(canvas);
            }
        }
        boolean c2 = jz9.c(i, 32);
        Paint paint2 = this.b;
        int i5 = this.v;
        if (c2 && this.i0 && this.f != null) {
            paint2.setColor(-1);
            paint2.setShader(this.f);
            int i6 = this.B;
            float f5 = (float) i6;
            canvas.translate(f5, (float) (this.P + i6));
            RectF rectF2 = this.s;
            if (this.y) {
                float f6 = this.i;
                canvas.drawRoundRect(rectF2, f6, f6, paint2);
            } else {
                float f7 = (float) i5;
                canvas.drawRoundRect(rectF2, f7, f7, paint2);
            }
            Function0<Unit> function0 = this.D;
            if (function0 != null) {
                function0.invoke();
            }
            canvas.translate(-f5, -((float) (i6 + this.P)));
        }
        if (jz9.c(i, 4) && this.b0) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.o);
            canvas.drawRoundRect(this.p, f4, f4, paint);
        }
        if (jz9.c(i, 2) && this.d0 && this.n != 0 && (drawable = this.f13509a) != null) {
            drawable.setState(getDrawableState());
            if (drawable instanceof StateListDrawable) {
                stateListDrawable = (StateListDrawable) drawable;
            } else {
                stateListDrawable = null;
            }
            Rect rect = this.r;
            if (stateListDrawable != null) {
                Drawable stateDrawable = stateListDrawable.getStateDrawable(RangesKt.coerceAtLeast(stateListDrawable.findStateDrawableIndex(stateListDrawable.getState()), 0));
                if (stateDrawable != null) {
                    stateDrawable.setBounds(rect);
                    stateDrawable.draw(canvas);
                } else {
                    stateDrawable = null;
                }
                if (stateDrawable == null) {
                    ((StateListDrawable) drawable).setBounds(rect);
                    drawable.draw(canvas);
                }
            } else {
                drawable.setBounds(rect);
                drawable.draw(canvas);
            }
        }
        if (jz9.c(i, 16)) {
            String str2 = this.W;
            if (str2 == null || str2.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && (str = this.W) != null) {
                if (str.length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    Paint paint3 = this.e;
                    paint3.setTextAlign(Paint.Align.CENTER);
                    Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
                    float f8 = fontMetrics.top;
                    float f9 = fontMetrics.bottom;
                    String str3 = this.a0;
                    if (!TextUtils.isEmpty(str3)) {
                        f3 = paint3.measureText(str3);
                    } else {
                        f3 = 0.0f;
                    }
                    canvas.drawText(str, (f3 / ((float) 2)) + this.p.centerX(), (float) ((int) ((this.p.centerY() - (f8 / 2.0f)) - (f9 / 2.0f))), paint3);
                }
            }
        }
        if (!jz9.c(i, 128) || !this.e0) {
            f = 0.0f;
            i2 = 0;
        } else {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            a aVar = this.C;
            paint.setStrokeWidth((float) aVar.b);
            paint.setPathEffect(null);
            Paint.Cap cap = this.V;
            if (cap != null) {
                paint.setStrokeCap(cap);
            }
            float f10 = this.j0;
            float f11 = (float) 360;
            float f12 = f10 * f11;
            if (f10 == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                paint.setColor(this.U);
                f = 0.0f;
                f2 = f11;
                i2 = 0;
                canvas.drawArc(aVar.e, -90.0f, f12, false, paint);
            } else {
                f = 0.0f;
                f2 = f11;
                i2 = 0;
            }
            float f13 = this.j0;
            if (f13 < 1.0f) {
                if (!this.f0) {
                    if (f13 == f) {
                        i4 = 1;
                    } else {
                        i4 = i2;
                    }
                    if (i4 != 0) {
                        i3 = i2;
                        paint.setColor(i3);
                        canvas.drawArc(aVar.e, f12 - 0.049804688f, f2 - f12, false, paint);
                    }
                }
                i3 = this.T;
                paint.setColor(i3);
                canvas.drawArc(aVar.e, f12 - 0.049804688f, f2 - f12, false, paint);
            }
        }
        boolean c3 = jz9.c(i, 8);
        float f14 = this.A;
        if (c3 && this.g0) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth((float) this.l);
            paint.setColor(this.O);
            if (this.h0) {
                float[] fArr = new float[2];
                float f15 = this.m;
                fArr[i2] = f15;
                fArr[1] = f15;
                dashPathEffect = new DashPathEffect(fArr, f);
            } else {
                dashPathEffect = null;
            }
            paint.setPathEffect(dashPathEffect);
            if (this.z) {
                paint.setShadowLayer(f14, f, this.H, this.G);
            }
            if (this.q == null) {
                this.q = a();
                Unit unit = Unit.INSTANCE;
            }
            RectF rectF3 = this.q;
            if (rectF3 != null) {
                float f16 = this.h;
                canvas.drawRoundRect(rectF3, f16, f16, paint);
            }
        }
        if (this.x || jz9.c(i, 64)) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth((float) this.t);
            paint.setColor(this.S);
            paint.setPathEffect(null);
            paint.setShadowLayer(f14, f, f, this.G);
            if (this.u == null) {
                this.u = b();
                Unit unit2 = Unit.INSTANCE;
            }
            RectF rectF4 = this.u;
            if (rectF4 != null) {
                float f17 = (float) i5;
                canvas.drawRoundRect(rectF4, f17, f17, paint);
                paint.clearShadowLayer();
            }
        }
        canvas.restoreToCount(save);
        paint2.setShader(null);
    }

    public final void setBorderDashed(boolean z) {
        if (this.h0 != z) {
            this.h0 = z;
            postInvalidate();
        }
    }

    public final void setCenterText(String str) {
        if (!Intrinsics.areEqual(this.W, str)) {
            this.W = str;
            postInvalidate();
        }
    }

    public final void setCenterTextTypeface(Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeFace");
        this.e.setTypeface(typeface);
        postInvalidate();
    }

    public final void setDefaultShadowColor(int i) {
        if (this.G != i) {
            this.G = i;
        }
    }

    public final void setDrawBackgroundColor(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            postInvalidate();
        }
    }

    public final void setDrawBorder(boolean z) {
        if (this.g0 != z) {
            this.g0 = z;
            postInvalidate();
        }
    }

    public final void setDrawCenterIcon(boolean z) {
        if (this.d0 != z) {
            this.d0 = z;
            postInvalidate();
        }
    }

    public final void setDrawForegroundColor(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            postInvalidate();
        }
    }

    public final void setDrawImage(boolean z) {
        if (this.i0 != z) {
            this.i0 = z;
        }
    }

    public final void setDrawProgress(boolean z) {
        if (this.e0 != z) {
            this.e0 = z;
        }
    }

    public final void setDrawZeroProgress(boolean z) {
        if (this.f0 != z) {
            this.f0 = z;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        int i;
        super.setEnabled(z);
        Paint paint = this.e;
        if (z) {
            i = this.d;
        } else {
            i = -7829368;
        }
        paint.setColor(i);
        postInvalidate();
    }

    public final void setForceDrawIconShadow(boolean z) {
        this.z = z;
    }

    public final void setForceDrawOutBorder(boolean z) {
        this.x = z;
    }

    public final void setIconDrawableTintColor(int i) {
        Drawable drawable = this.f13509a;
        if (drawable != null) {
            drawable.setTint(i);
        }
        postInvalidate();
    }

    public final void setIconResource(int i) {
        if (i != 0 && this.n != i) {
            this.n = i;
            this.f13509a = getContext().getResources().getDrawable(this.n, null);
            postInvalidate();
        }
    }

    public final void setImageIcon(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            this.f = null;
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, 1.0f);
        float f = (float) 2;
        matrix.postTranslate((((float) this.j) - ((float) bitmap.getWidth())) / f, (((float) this.k) - ((float) bitmap.getHeight())) / f);
        bitmapShader.setLocalMatrix(matrix);
        this.f = bitmapShader;
        postInvalidate();
    }

    public final void setImageMarginTop(int i) {
        if (this.P != i) {
            this.P = i;
            this.p = e();
            postInvalidate();
        }
    }

    public final void setItemBackgroundColor(int i) {
        if (this.Q != i) {
            this.Q = i;
            postInvalidate();
        }
    }

    public final void setItemBackgroundDrawable(Drawable drawable) {
        if (!Intrinsics.areEqual(this.R, drawable)) {
            this.R = drawable;
            postInvalidate();
        }
    }

    public final void setNormalDrawFlag(int i) {
        this.E = i;
    }

    public final void setOutBorderStrokeColor(int i) {
        if (this.S != i) {
            this.S = i;
            postInvalidate();
        }
    }

    public final void setPaintColorFilter(int i) {
        this.b.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP));
        postInvalidate();
    }

    public final void setProgress(float f) {
        boolean z;
        if (this.j0 == f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.j0 = f;
            postInvalidate();
        }
    }

    public final void setProgressDoneColor(int i) {
        if (this.U != i) {
            this.U = i;
        }
    }

    public final void setProgressPaintCap(Paint.Cap cap) {
        if (this.V != cap) {
            this.V = cap;
        }
    }

    public final void setProgressUndoneColor(int i) {
        if (this.T != i) {
            this.T = i;
        }
    }

    public final void setRounderBorderColor(int i) {
        if (this.O != i) {
            this.O = i;
        }
    }

    public final void setSelectedDrawFlag(int i) {
        this.F = i;
    }

    public final void setShadowDy(float f) {
        boolean z;
        if (this.H == f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.H = f;
        }
    }

    public final void setSymbolText(String str) {
        if (!Intrinsics.areEqual(this.a0, str)) {
            this.a0 = str;
            postInvalidate();
        }
    }

    public final void setTextColor(int i) {
        if (i != 0) {
            this.e.setColor(i);
            postInvalidate();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditorMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditorMenuItemView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public EditorMenuItemView(android.content.Context r24, android.util.AttributeSet r25, int r26, int r27) {
        /*
        // Method dump skipped, instructions count: 591
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.widget.EditorMenuItemView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
