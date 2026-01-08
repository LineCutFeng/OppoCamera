package com.oplus.gallery.videoeditorpage.video.business.caption.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.backup.sdk.common.utils.ModuleType;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.widget.base.IntercepableBaseView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditTextPreviewView.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R*\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/widget/EditTextPreviewView;", "Lcom/oplus/gallery/videoeditorpage/widget/base/IntercepableBaseView;", "", RequestParamConstant.PARAM_KEY_FLAG, "", "setDrawLineFlag", "Landroid/view/View$OnGenericMotionListener;", "listener", "setOnGenericMotionListener", "", "value", "C", "I", "getDrawFlag", "()I", "setDrawFlag", "(I)V", "drawFlag", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", com.baidu.mapauto.auth.net.a.b, "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditTextPreviewView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditTextPreviewView.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/widget/EditTextPreviewView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,801:1\n1855#2,2:802\n1855#2,2:804\n1855#2,2:806\n1855#2,2:808\n1855#2,2:810\n1855#2,2:812\n1855#2,2:814\n1855#2,2:816\n1855#2,2:818\n*S KotlinDebug\n*F\n+ 1 EditTextPreviewView.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/widget/EditTextPreviewView\n*L\n495#1:802,2\n506#1:804,2\n510#1:806,2\n512#1:808,2\n516#1:810,2\n520#1:812,2\n543#1:814,2\n552#1:816,2\n610#1:818,2\n*E\n"})
/* loaded from: classes11.dex */
public final class EditTextPreviewView extends IntercepableBaseView {
    public float A;
    public final PointF B;
    public int C;
    public boolean D;
    public boolean E;
    public int b;
    public final ArrayList c;
    public final PointF d;
    public final RectF e;
    public final RectF f;
    public List<? extends PointF> g;
    public List<? extends PointF> h;
    public final Path i;
    public final Path j;
    public final Path k;
    public final Drawable l;
    public final Drawable m;
    public final int n;
    public final int o;
    public final int p;
    public double q;
    public double r;
    public final PointF s;
    public boolean t;
    public long u;
    public double v;
    public final Paint w;
    public final Paint x;
    public final Paint y;
    public float z;

    /* compiled from: EditTextPreviewView.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void D(PointF pointF);

        void E(PointF pointF, PointF pointF2);

        void F(PointF pointF);

        void d(PointF pointF);

        void f();

        void g(float f, float f2);

        void j(PointF pointF);

        void t();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditTextPreviewView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int a(float f, float f2) {
        List<? extends PointF> list = this.g;
        if (list != null && list.size() >= 4) {
            if (this.e.contains(f, f2)) {
                return ModuleType.TYPE_CLOCK;
            }
            if (this.f.contains(f, f2)) {
                return ModuleType.TYPE_CALLRECORD;
            }
            if (b((int) f, (int) f2)) {
                return 304;
            }
        }
        return 320;
    }

    public final boolean b(int i, int i2) {
        List<? extends PointF> list = this.h;
        if (list == null) {
            return false;
        }
        RectF rectF = new RectF();
        Path path = new Path();
        path.moveTo(((PointF) list.get(0)).x, ((PointF) list.get(0)).y);
        path.lineTo(((PointF) list.get(1)).x, ((PointF) list.get(1)).y);
        path.lineTo(((PointF) list.get(2)).x, ((PointF) list.get(2)).y);
        path.lineTo(((PointF) list.get(3)).x, ((PointF) list.get(3)).y);
        path.close();
        path.computeBounds(rectF, true);
        Region region = new Region();
        region.setPath(path, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
        return region.contains(i, i2);
    }

    public final int getDrawFlag() {
        return this.C;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        List<? extends PointF> list = this.g;
        if (list != null && list.size() >= 4) {
            Path path = this.i;
            path.reset();
            path.moveTo(((PointF) list.get(0)).x, ((PointF) list.get(0)).y);
            path.lineTo(((PointF) list.get(1)).x, ((PointF) list.get(1)).y);
            path.lineTo(((PointF) list.get(2)).x, ((PointF) list.get(2)).y);
            path.lineTo(((PointF) list.get(3)).x, ((PointF) list.get(3)).y);
            path.close();
            Path path2 = this.j;
            path2.reset();
            float f = ((PointF) list.get(0)).x;
            Paint paint = this.w;
            path2.moveTo(f - paint.getStrokeWidth(), ((PointF) list.get(0)).y - paint.getStrokeWidth());
            path2.lineTo(((PointF) list.get(1)).x - paint.getStrokeWidth(), paint.getStrokeWidth() + ((PointF) list.get(1)).y);
            path2.lineTo(paint.getStrokeWidth() + ((PointF) list.get(2)).x, paint.getStrokeWidth() + ((PointF) list.get(2)).y);
            path2.lineTo(paint.getStrokeWidth() + ((PointF) list.get(3)).x, ((PointF) list.get(3)).y - paint.getStrokeWidth());
            path2.close();
            Path path3 = this.k;
            path3.reset();
            path3.moveTo(paint.getStrokeWidth() + ((PointF) list.get(0)).x, paint.getStrokeWidth() + ((PointF) list.get(0)).y);
            path3.lineTo(paint.getStrokeWidth() + ((PointF) list.get(1)).x, ((PointF) list.get(1)).y - paint.getStrokeWidth());
            path3.lineTo(((PointF) list.get(2)).x - paint.getStrokeWidth(), ((PointF) list.get(2)).y - paint.getStrokeWidth());
            path3.lineTo(((PointF) list.get(3)).x - paint.getStrokeWidth(), paint.getStrokeWidth() + ((PointF) list.get(3)).y);
            path3.close();
            if (this.D) {
                canvas.drawPath(path, paint);
                canvas.drawPath(path2, this.x);
                canvas.drawPath(path3, this.y);
            }
            int i = this.C & 1;
            int i2 = this.n;
            if (i != 0) {
                PointF pointF = (PointF) list.get(0);
                float f2 = ((float) i2) / 2.0f;
                Drawable drawable = this.l;
                if (drawable != null) {
                    float f3 = pointF.x;
                    float f4 = pointF.y;
                    drawable.setBounds((int) (f3 - f2), (int) (f4 - f2), (int) (f3 + f2), (int) (f4 + f2));
                    drawable.draw(canvas);
                }
                RectF rectF = this.f;
                float f5 = pointF.x;
                float f6 = pointF.y;
                rectF.set(f5 - f2, f6 - f2, f5 + f2, f6 + f2);
            }
            if ((this.C & 2) != 0) {
                PointF pointF2 = (PointF) list.get(2);
                float f7 = ((float) i2) / 2.0f;
                Drawable drawable2 = this.m;
                if (drawable2 != null) {
                    float f8 = pointF2.x;
                    float f9 = pointF2.y;
                    drawable2.setBounds((int) (f8 - f7), (int) (f9 - f7), (int) (f8 + f7), (int) (f9 + f7));
                    drawable2.draw(canvas);
                }
                RectF rectF2 = this.e;
                float f10 = pointF2.x;
                float f11 = pointF2.y;
                rectF2.set(f10 - f7, f11 - f7, f10 + f7, f11 + f7);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:76:0x02b6  */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
        // Method dump skipped, instructions count: 803
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setDrawFlag(int i) {
        if (this.C != i) {
            this.C = i;
            invalidate();
        }
    }

    public final void setDrawLineFlag(boolean z) {
        this.D = z;
        invalidate();
    }

    @Override // android.view.View
    public void setOnGenericMotionListener(View.OnGenericMotionListener onGenericMotionListener) {
        Intrinsics.checkNotNullParameter(onGenericMotionListener, "listener");
        super.setOnGenericMotionListener(onGenericMotionListener);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditTextPreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ EditTextPreviewView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditTextPreviewView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new ArrayList();
        this.d = new PointF(0.0f, 0.0f);
        this.e = new RectF();
        this.f = new RectF();
        this.i = new Path();
        this.j = new Path();
        this.k = new Path();
        this.o = getResources().getDimensionPixelSize(R$dimen.videoeditor_caption_edit_text_preview_rect_padding_left_right);
        this.p = getResources().getDimensionPixelSize(R$dimen.videoeditor_caption_edit_text_preview_rect_padding_top_bottom);
        this.s = new PointF();
        this.B = new PointF();
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(R$color.white, null));
        paint.setAntiAlias(true);
        paint.setStrokeWidth(getResources().getDimension(R$dimen.videoeditor_caption_edit_text_preview_rect_stroke_width));
        paint.setStyle(Paint.Style.STROKE);
        Resources resources = getResources();
        int i2 = R$dimen.videoeditor_caption_edit_text_preview_rect_radius;
        paint.setPathEffect(new CornerPathEffect(resources.getDimension(i2)));
        this.w = paint;
        this.n = getResources().getDimensionPixelSize(R$dimen.videoeditor_caption_edit_text_preview_icon_width);
        this.l = AppCompatResources.getDrawable(context, R$drawable.videoeditor_caption_edit_text_delete);
        this.m = AppCompatResources.getDrawable(context, R$drawable.videoeditor_caption_edit_text_arrow);
        Paint paint2 = new Paint();
        Resources resources2 = getResources();
        int i3 = R$color.videoeditor_edit_text_preview_stroke_color;
        paint2.setColor(resources2.getColor(i3, null));
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(1.0f);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setPathEffect(new CornerPathEffect(getResources().getDimension(i2) + 1.0f));
        this.x = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(getResources().getColor(i3, null));
        paint3.setAntiAlias(true);
        paint3.setStrokeWidth(1.0f);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setPathEffect(new CornerPathEffect(getResources().getDimension(i2) - 1.0f));
        this.y = paint3;
    }
}
