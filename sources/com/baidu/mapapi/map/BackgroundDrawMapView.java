package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class BackgroundDrawMapView extends TextureView implements TextureView.SurfaceTextureListener {
    private static final int DEFAULT_FPS = 30;
    private static final int MAX_FPS = 60;
    private static final int MIN_FPS = 10;
    private MapController mController;
    private c mDrawThread;
    private final Object mDrawThreadLock;
    private volatile int mFps;
    private final AtomicBoolean mIsReady;
    private final List<IBackgroundDrawLayer> mLayers;
    private MapSurfaceView mMapSurfaceView;
    private MapTextureView mMapTextureView;

    /* loaded from: classes.dex */
    public class b implements Comparator<IBackgroundDrawLayer> {
        public b() {
        }

        /* renamed from: a */
        public int compare(IBackgroundDrawLayer iBackgroundDrawLayer, IBackgroundDrawLayer iBackgroundDrawLayer2) {
            boolean z = iBackgroundDrawLayer instanceof BaseBackgroundDrawLayer;
            if (z && (iBackgroundDrawLayer2 instanceof BaseBackgroundDrawLayer)) {
                return ((BaseBackgroundDrawLayer) iBackgroundDrawLayer).mOrder - ((BaseBackgroundDrawLayer) iBackgroundDrawLayer2).mOrder;
            }
            if (z) {
                return 1;
            }
            return -1;
        }
    }

    /* loaded from: classes.dex */
    public class c extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicBoolean f609a;

        private c() {
            this.f609a = new AtomicBoolean(false);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            MapController mapController;
            AppBaseMap baseMap;
            super.run();
            synchronized (BackgroundDrawMapView.this.mDrawThreadLock) {
                this.f609a.set(true);
                CanvasProxy canvasProxy = new CanvasProxy(BackgroundDrawMapView.this);
                long j = 0;
                int i = 0;
                while (BackgroundDrawMapView.this.mIsReady.get() && !Thread.interrupted()) {
                    if (canvasProxy.lockCanvas() != null) {
                        try {
                            mapController = BackgroundDrawMapView.this.mController;
                        } catch (Exception unused) {
                            if (!isInterrupted() && i <= 3) {
                                try {
                                    BackgroundDrawMapView.this.mDrawThreadLock.wait(100);
                                } catch (InterruptedException unused2) {
                                    interrupt();
                                }
                                i++;
                            }
                        }
                        if (mapController != null && (baseMap = mapController.getBaseMap()) != null) {
                            baseMap.Draw();
                            a(canvasProxy, BackgroundDrawMapView.this.mLayers, baseMap);
                            if (!isInterrupted()) {
                                i = 0;
                                canvasProxy.unlockCanvasAndPost(null);
                                long currentTimeMillis = ((long) (1000 / BackgroundDrawMapView.this.mFps)) - (System.currentTimeMillis() - j);
                                if (currentTimeMillis > 0) {
                                    BackgroundDrawMapView.this.mDrawThreadLock.wait(currentTimeMillis);
                                }
                                j = System.currentTimeMillis();
                            }
                        }
                        canvasProxy.unlockCanvasAndPost(null);
                        break;
                    } else if (i > 3) {
                        break;
                    } else {
                        i++;
                        try {
                            BackgroundDrawMapView.this.mDrawThreadLock.wait(100);
                        } catch (InterruptedException unused3) {
                        }
                    }
                }
                this.f609a.set(false);
            }
        }

        private void a(CanvasProxy canvasProxy, List<IBackgroundDrawLayer> list, AppBaseMap appBaseMap) {
            for (IBackgroundDrawLayer iBackgroundDrawLayer : list) {
                if (iBackgroundDrawLayer instanceof a) {
                    ((a) iBackgroundDrawLayer).updateEntity(appBaseMap.getBaseRoadData());
                }
                iBackgroundDrawLayer.onDraw(canvasProxy);
            }
        }

        public /* synthetic */ c(BackgroundDrawMapView backgroundDrawMapView, a aVar) {
            this();
        }
    }

    public BackgroundDrawMapView(Context context) {
        this(context, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0023 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void setController(com.baidu.platform.comapi.map.MapController r5) {
        /*
            r4 = this;
            com.baidu.mapapi.map.BackgroundDrawMapView$c r0 = r4.mDrawThread
            if (r0 == 0) goto L_0x001c
            java.util.concurrent.atomic.AtomicBoolean r1 = com.baidu.mapapi.map.BackgroundDrawMapView.c.a(r0)
            boolean r1 = r1.get()
            if (r1 == 0) goto L_0x001c
            r0.interrupt()
        L_0x0011:
            java.util.concurrent.atomic.AtomicBoolean r1 = com.baidu.mapapi.map.BackgroundDrawMapView.c.a(r0)
            boolean r1 = r1.get()
            if (r1 == 0) goto L_0x001c
            goto L_0x0011
        L_0x001c:
            r0 = 0
            r4.mDrawThread = r0
            r4.mController = r0
            if (r5 != 0) goto L_0x0024
            return
        L_0x0024:
            r4.mController = r5
            java.util.concurrent.atomic.AtomicBoolean r1 = r4.mIsReady
            boolean r1 = r1.get()
            if (r1 != 0) goto L_0x002f
            return
        L_0x002f:
            java.util.List<com.baidu.mapapi.map.IBackgroundDrawLayer> r1 = r4.mLayers
            java.util.Iterator r1 = r1.iterator()
        L_0x0035:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x004c
            java.lang.Object r2 = r1.next()
            com.baidu.mapapi.map.IBackgroundDrawLayer r2 = (com.baidu.mapapi.map.IBackgroundDrawLayer) r2
            boolean r3 = r2 instanceof com.baidu.mapapi.map.b
            if (r3 != 0) goto L_0x0046
            goto L_0x0035
        L_0x0046:
            com.baidu.mapapi.map.b r2 = (com.baidu.mapapi.map.b) r2
            r2.updateMapController(r5)
            goto L_0x0035
        L_0x004c:
            com.baidu.mapapi.map.BackgroundDrawMapView$c r5 = new com.baidu.mapapi.map.BackgroundDrawMapView$c
            r5.<init>(r4, r0)
            r4.mDrawThread = r5
            r5.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapapi.map.BackgroundDrawMapView.setController(com.baidu.platform.comapi.map.MapController):void");
    }

    public void addLayer(BaseBackgroundDrawLayer baseBackgroundDrawLayer) {
        if (baseBackgroundDrawLayer != null && !this.mLayers.contains(baseBackgroundDrawLayer)) {
            this.mLayers.add(baseBackgroundDrawLayer);
            if (this.mIsReady.get()) {
                if (baseBackgroundDrawLayer instanceof b) {
                    ((b) baseBackgroundDrawLayer).updateMapController(this.mController);
                }
                baseBackgroundDrawLayer.onCreate();
                baseBackgroundDrawLayer.onSizeChanged(getWidth(), getHeight());
            }
            List asList = Arrays.asList(this.mLayers.toArray(new IBackgroundDrawLayer[0]));
            Collections.sort(asList, new b());
            this.mLayers.clear();
            this.mLayers.addAll(asList);
        }
    }

    public void bindView(MapSurfaceView mapSurfaceView) {
        c cVar = this.mDrawThread;
        if (cVar != null && cVar.f609a.get()) {
            cVar.interrupt();
        }
        this.mDrawThread = null;
        this.mController = null;
        this.mMapTextureView = null;
        this.mMapSurfaceView = mapSurfaceView;
    }

    public boolean closeBackgroundMap() {
        MapSurfaceView mapSurfaceView = this.mMapSurfaceView;
        if (mapSurfaceView != null) {
            mapSurfaceView.setSupBackgroundDraw(false);
            mapSurfaceView.onForeground(true);
        }
        MapTextureView mapTextureView = this.mMapTextureView;
        if (mapTextureView != null) {
            mapTextureView.setSupBackgroundDraw(false);
            mapTextureView.onForeground(true);
        }
        setController(null);
        return true;
    }

    public IBackgroundDrawBaseRouteLayer getBaseRouteLayer() {
        for (IBackgroundDrawLayer iBackgroundDrawLayer : this.mLayers) {
            if (iBackgroundDrawLayer instanceof a) {
                return (a) iBackgroundDrawLayer;
            }
        }
        return null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        for (IBackgroundDrawLayer iBackgroundDrawLayer : this.mLayers) {
            if (iBackgroundDrawLayer instanceof b) {
                ((b) iBackgroundDrawLayer).updateMapController(this.mController);
            }
            iBackgroundDrawLayer.onCreate();
            iBackgroundDrawLayer.onSizeChanged(i, i2);
        }
        this.mIsReady.set(true);
        setController(this.mController);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        c cVar = this.mDrawThread;
        if (cVar != null && cVar.f609a.get()) {
            cVar.interrupt();
        }
        for (IBackgroundDrawLayer iBackgroundDrawLayer : this.mLayers) {
            iBackgroundDrawLayer.onDestroy();
        }
        this.mIsReady.set(false);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        for (IBackgroundDrawLayer iBackgroundDrawLayer : this.mLayers) {
            iBackgroundDrawLayer.onSizeChanged(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        for (IBackgroundDrawLayer iBackgroundDrawLayer : this.mLayers) {
            iBackgroundDrawLayer.onUpdated();
        }
    }

    public boolean openBackgroundMap() {
        MapController mapController;
        MapSurfaceView mapSurfaceView = this.mMapSurfaceView;
        if (mapSurfaceView != null) {
            mapController = mapSurfaceView.getController();
            mapSurfaceView.setSupBackgroundDraw(true);
            mapSurfaceView.onBackground(true);
        } else {
            mapController = null;
        }
        MapTextureView mapTextureView = this.mMapTextureView;
        if (mapController == null && mapTextureView != null) {
            mapController = mapTextureView.getController();
            mapTextureView.setSupBackgroundDraw(true);
            mapTextureView.onBackground(true);
        }
        if (mapController == null) {
            return false;
        }
        setController(mapController);
        return true;
    }

    public void removeLayer(BaseBackgroundDrawLayer baseBackgroundDrawLayer) {
        if (baseBackgroundDrawLayer != null) {
            this.mLayers.remove(baseBackgroundDrawLayer);
            if (this.mIsReady.get()) {
                baseBackgroundDrawLayer.onDestroy();
            }
        }
    }

    public void setFps(int i) {
        this.mFps = Math.min(60, Math.max(10, i));
    }

    public BackgroundDrawMapView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BackgroundDrawMapView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsReady = new AtomicBoolean(false);
        this.mFps = 30;
        this.mDrawThreadLock = new Object();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.mLayers = copyOnWriteArrayList;
        copyOnWriteArrayList.add(new a(getContext()));
        setOnClickListener(new a());
        setSurfaceTextureListener(this);
    }

    /* loaded from: classes.dex */
    public static class CanvasProxy {

        /* renamed from: a  reason: collision with root package name */
        private final TextureView f606a;
        private Canvas b;

        public CanvasProxy(TextureView textureView) {
            this.f606a = textureView;
        }

        public void drawBitmap(Bitmap bitmap, float f, float f2, Paint paint) {
            Canvas canvas;
            TextureView textureView = this.f606a;
            if (textureView != null && (canvas = this.b) != null && !Thread.currentThread().isInterrupted() && textureView.isAvailable()) {
                canvas.drawBitmap(bitmap, f, f2, paint);
            }
        }

        public void drawColor(int i) {
            Canvas canvas;
            TextureView textureView = this.f606a;
            if (textureView != null && (canvas = this.b) != null && !Thread.currentThread().isInterrupted() && textureView.isAvailable()) {
                canvas.drawColor(i);
            }
        }

        public void drawPath(Path path, Paint paint) {
            Canvas canvas;
            TextureView textureView = this.f606a;
            if (textureView != null && (canvas = this.b) != null && !Thread.currentThread().isInterrupted() && textureView.isAvailable()) {
                canvas.drawPath(path, paint);
            }
        }

        public void drawPoint(float f, float f2, Paint paint) {
            Canvas canvas;
            TextureView textureView = this.f606a;
            if (textureView != null && (canvas = this.b) != null && !Thread.currentThread().isInterrupted() && textureView.isAvailable()) {
                canvas.drawPoint(f, f2, paint);
            }
        }

        public Canvas lockCanvas() {
            TextureView textureView = this.f606a;
            if (textureView == null || Thread.currentThread().isInterrupted()) {
                return null;
            }
            Canvas lockCanvas = textureView.lockCanvas();
            this.b = lockCanvas;
            return lockCanvas;
        }

        public void restore() {
            Canvas canvas;
            TextureView textureView = this.f606a;
            if (textureView != null && (canvas = this.b) != null && !Thread.currentThread().isInterrupted() && textureView.isAvailable()) {
                canvas.restore();
            }
        }

        public void rotate(float f) {
            Canvas canvas;
            TextureView textureView = this.f606a;
            if (textureView != null && (canvas = this.b) != null && !Thread.currentThread().isInterrupted() && textureView.isAvailable()) {
                canvas.rotate(f);
            }
        }

        public int save() {
            Canvas canvas;
            TextureView textureView = this.f606a;
            if (textureView != null && (canvas = this.b) != null && !Thread.currentThread().isInterrupted() && textureView.isAvailable()) {
                return canvas.save();
            }
            return -1;
        }

        public void scale(float f, float f2) {
            Canvas canvas;
            TextureView textureView = this.f606a;
            if (textureView != null && (canvas = this.b) != null && !Thread.currentThread().isInterrupted() && textureView.isAvailable()) {
                canvas.scale(f, f2);
            }
        }

        public void translate(float f, float f2) {
            Canvas canvas;
            TextureView textureView = this.f606a;
            if (textureView != null && (canvas = this.b) != null && !Thread.currentThread().isInterrupted() && textureView.isAvailable()) {
                canvas.translate(f, f2);
            }
        }

        public void unlockCanvasAndPost(Canvas canvas) {
            TextureView textureView = this.f606a;
            if (textureView != null) {
                if (canvas == null) {
                    canvas = this.b;
                }
                if (canvas != null && canvas == this.b && textureView.isAvailable()) {
                    textureView.unlockCanvasAndPost(canvas);
                    this.b = null;
                }
            }
        }

        public void rotate(float f, float f2, float f3) {
            Canvas canvas;
            TextureView textureView = this.f606a;
            if (textureView != null && (canvas = this.b) != null && !Thread.currentThread().isInterrupted() && textureView.isAvailable()) {
                canvas.rotate(f, f2, f3);
            }
        }

        public void scale(float f, float f2, float f3, float f4) {
            Canvas canvas;
            TextureView textureView = this.f606a;
            if (textureView != null && (canvas = this.b) != null && !Thread.currentThread().isInterrupted() && textureView.isAvailable()) {
                canvas.scale(f, f2, f3, f4);
            }
        }
    }

    public void bindView(MapTextureView mapTextureView) {
        c cVar = this.mDrawThread;
        if (cVar != null && cVar.f609a.get()) {
            cVar.interrupt();
        }
        this.mDrawThread = null;
        this.mController = null;
        this.mMapTextureView = mapTextureView;
        this.mMapSurfaceView = null;
    }

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}
