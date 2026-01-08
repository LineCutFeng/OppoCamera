package com.oplusos.vfxsdk.doodleengine.view;

import android.content.Context;
import android.os.Build;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AttachedSurfaceControl;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.oplus.aiunit.vision.al2;
import com.oplusos.vfxsdk.doodleengine.util.PaintInstance;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PaintSurfaceView.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011B\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0013J\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¨\u0006\u0014"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/view/PaintSurfaceView;", "Landroid/view/SurfaceView;", "Landroid/view/SurfaceHolder$Callback;", "Lcom/oplusos/vfxsdk/doodleengine/util/PaintInstance;", "instance", "", "setPaintInstance", "", "zOnTop", "setTransparent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "paint_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPaintSurfaceView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaintSurfaceView.kt\ncom/oplusos/vfxsdk/doodleengine/view/PaintSurfaceView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,203:1\n1#2:204\n*E\n"})
/* loaded from: classes4.dex */
public final class PaintSurfaceView extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a  reason: collision with root package name */
    public PaintInstance f16298a;
    public Surface b;
    public boolean c;
    public boolean d;
    public float e;
    public float f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PaintSurfaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = true;
        this.j = true;
        getHolder().addCallback(this);
    }

    public final void a() {
        boolean z;
        Surface surface;
        StringBuilder sb = new StringBuilder("Life Cycle, activate surface of SurfaceView, mActivated: ");
        sb.append(this.c);
        sb.append(", mSurface: ");
        if (this.b != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        Log.d("PAINT:PaintSurfaceView", sb.toString());
        Trace.beginSection("SurfaceView.activateSurface");
        if (!this.c && (surface = this.b) != null) {
            if (surface != null && surface.isValid()) {
                surface.setFrameRate(1473.0f, 0);
            }
            this.c = true;
            f();
            PaintInstance paintInstance = this.f16298a;
            if (paintInstance != null) {
                Surface surface2 = this.b;
                Intrinsics.checkNotNull(surface2);
                paintInstance.surfaceCreated(surface2, !this.i);
            }
        }
        Trace.endSection();
    }

    public final void b() {
        Trace.beginSection("SurfaceView.deactivateSurface");
        al2.a(new StringBuilder("Life Cycle, deactivate surface of SurfaceView, mActivated: "), this.c, "PAINT:PaintSurfaceView");
        if (this.c) {
            Surface surface = getHolder().getSurface();
            if (surface != null && surface.isValid()) {
                surface.setFrameRate(1472.0f, 0);
            }
            this.c = false;
            e();
        }
        Trace.endSection();
    }

    public final void c() {
        PaintInstance paintInstance;
        Trace.beginSection("SurfaceView.destroySurface");
        if (this.c) {
            Log.d("PAINT:PaintSurfaceView", "Life Cycle, destroy surface of SurfaceView");
            Surface surface = getHolder().getSurface();
            if (surface != null && surface.isValid()) {
                surface.setFrameRate(1472.0f, 0);
            }
            this.c = false;
        }
        Surface surface2 = this.b;
        if (!(surface2 == null || (paintInstance = this.f16298a) == null)) {
            paintInstance.destroySurfaceWithSurface(surface2);
        }
        Trace.endSection();
    }

    public final void d(boolean z) {
        this.d = z;
        al2.a(new StringBuilder("enableSurface;mEnabled: "), this.d, "PAINT:PaintSurfaceView");
    }

    public final void e() {
        int i = Build.VERSION.SDK_INT;
        if (getSurfaceControl() != null) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setAlpha(getSurfaceControl(), 0.0f);
            if (i > 33) {
                transaction.setPosition(getSurfaceControl(), this.e + ((float) 20000), this.f);
                setAlpha(0.0f);
            } else {
                transaction.setVisibility(getSurfaceControl(), false);
            }
            AttachedSurfaceControl rootSurfaceControl = getRootSurfaceControl();
            if (rootSurfaceControl != null) {
                rootSurfaceControl.applyTransactionOnDraw(transaction);
            }
            invalidate();
            Log.d("PAINT:PaintSurfaceView", "SurfaceView hide surface, and alpha = 0.0");
        }
    }

    public final void f() {
        int i = Build.VERSION.SDK_INT;
        if (getSurfaceControl() != null) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setAlpha(getSurfaceControl(), 1.0f);
            if (i > 33) {
                setAlpha(1.0f);
                transaction.setPosition(getSurfaceControl(), this.e, this.f);
            } else {
                transaction.setVisibility(getSurfaceControl(), true);
            }
            AttachedSurfaceControl rootSurfaceControl = getRootSurfaceControl();
            if (rootSurfaceControl != null) {
                rootSurfaceControl.applyTransactionOnDraw(transaction);
            }
            invalidate();
            Log.d("PAINT:PaintSurfaceView", "SurfaceView show surface, and alpha = 1.0");
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Log.d("PAINT:PaintSurfaceView", "Life Cycle, onAttachedToWindow");
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Log.d("PAINT:PaintSurfaceView", "Life Cycle, onDetachedFromWindow");
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.c) {
            f();
        } else {
            e();
        }
    }

    public final void setPaintInstance(PaintInstance paintInstance) {
        this.f16298a = paintInstance;
    }

    public final void setTransparent(boolean z) {
        getHolder().setFormat(-2);
        setZOrderOnTop(z);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        PaintInstance paintInstance;
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        if (this.g == i2 && this.h == i3) {
            Log.d("PAINT:PaintSurfaceView", "Life Cycle, SurfaceView surfaceChanged: size no change");
            return;
        }
        this.g = i2;
        this.h = i3;
        Trace.beginSection("SurfaceView.surfaceChanged");
        StringBuilder sb = new StringBuilder("Life Cycle, SurfaceView surfaceChanged: ");
        sb.append(i2);
        sb.append(' ');
        sb.append(i3);
        sb.append(",mEnabled: ");
        sb.append(this.d);
        sb.append(", mActivated: ");
        al2.a(sb, this.c, "PAINT:PaintSurfaceView");
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.e = (float) iArr[0];
        this.f = (float) iArr[1];
        this.b = surfaceHolder.getSurface();
        if (this.d && this.c && (paintInstance = this.f16298a) != null) {
            Surface surface = surfaceHolder.getSurface();
            Intrinsics.checkNotNullExpressionValue(surface, "holder.surface");
            paintInstance.surfaceChanged(surface, true ^ this.j);
        }
        this.j = false;
        Trace.endSection();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        Trace.beginSection("SurfaceView.surfaceCreated");
        Log.d("PAINT:PaintSurfaceView", "Life Cycle, surfaceView surfaceCreated, mEnabled: " + this.d);
        this.b = surfaceHolder.getSurface();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.e = (float) iArr[0];
        this.f = (float) iArr[1];
        if (this.d) {
            a();
        }
        this.i = false;
        this.g = getWidth();
        this.h = getHeight();
        Trace.endSection();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        Log.d("PAINT:PaintSurfaceView", "Life Cycle, surfaceDestroyed");
        c();
        this.b = null;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PaintSurfaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PaintSurfaceView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
