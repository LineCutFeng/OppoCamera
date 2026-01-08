package com.baidu.platform.comapi.map;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.baidu.platform.comapi.map.s;

/* compiled from: RenderSurfaceView.java */
/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class t extends SurfaceView implements SurfaceHolder.Callback2 {

    /* renamed from: a  reason: collision with root package name */
    protected r f1149a;

    public t(Context context) {
        super(context);
        a(context, s.a.OPENGL_ES, true);
    }

    public void a(Context context, s.a aVar, boolean z) {
        if (this.f1149a == null) {
            this.f1149a = a(aVar, z, context);
            getHolder().addCallback(this);
        }
    }

    public Bitmap captureImageFromSurface(int i, int i2, int i3, int i4, Object obj, Bitmap.Config config) {
        return this.f1149a.captureImageFromSurface(i, i2, i3, i4, obj, config);
    }

    public int getDebugFlags() {
        return this.f1149a.getDebugFlags();
    }

    public r getRenderControl() {
        return this.f1149a;
    }

    public int getRenderMode() {
        return this.f1149a.getRenderMode();
    }

    public s.a getViewType() {
        r rVar = this.f1149a;
        if (rVar != null) {
            return rVar.getViewType();
        }
        return s.a.AUTO;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1149a.onAttachedToWindow();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        this.f1149a.onDetachedFromWindow();
        super.onDetachedFromWindow();
    }

    public void onPause() {
        this.f1149a.onPause();
    }

    public void onResume() {
        this.f1149a.onResume();
    }

    public void queueEvent(Runnable runnable) {
        this.f1149a.queueEvent(runnable);
    }

    public void requestRender() {
        this.f1149a.requestRender();
    }

    public void setDebugFlags(int i) {
        this.f1149a.setDebugFlags(i);
    }

    public void setRenderMode(int i) {
        this.f1149a.setRenderMode(i);
    }

    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        this.f1149a.setRenderer(surfaceRenderer);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.f1149a.surfaceChanged(surfaceHolder, i, i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f1149a.surfaceCreated(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f1149a.surfaceDestroyed(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback2
    @TargetApi(26)
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        this.f1149a.surfaceRedrawNeededAsync(surfaceHolder, runnable);
    }

    public t(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, s.a.OPENGL_ES, true);
    }

    public t(Context context, s.a aVar) {
        super(context);
        a(context, aVar, true);
    }

    public r a(s.a aVar, boolean z, Context context) {
        return s.a(this, aVar, z, context);
    }

    public t(Context context, s.a aVar, boolean z) {
        super(context);
        a(context, aVar, z);
    }

    public t(Context context, boolean z) {
        super(context);
        a(context, s.a.OPENGL_ES, z);
    }

    @Override // android.view.SurfaceHolder.Callback2
    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
