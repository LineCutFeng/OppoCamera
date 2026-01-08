package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import java.lang.ref.WeakReference;
import java.util.List;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: MapRenderer.java */
/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j implements SurfaceRenderer {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1141a = false;
    private u d;
    private WeakReference<MapSurfaceView> e;
    private WeakReference<MapTextureView> f;
    private CaptureMapViewListener g;
    private int i;
    private int j;
    private int k;
    private int l;
    private Bitmap.Config m;
    private d n;
    private boolean o;
    private int p;
    private int q;
    private int r;
    public int v;
    public int w;
    private AppBaseMap b = null;
    private boolean c = false;
    private volatile boolean h = false;
    private long s = 0;
    private boolean t = false;
    private volatile boolean u = false;
    public int x = 0;

    /* compiled from: MapRenderer.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MapSurfaceView f1142a;

        public a(MapSurfaceView mapSurfaceView) {
            this.f1142a = mapSurfaceView;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapSurfaceView mapSurfaceView = this.f1142a;
            if (mapSurfaceView != null) {
                mapSurfaceView.setBackgroundResource(0);
            }
        }
    }

    /* compiled from: MapRenderer.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Bitmap f1143a;

        public b(Bitmap bitmap) {
            this.f1143a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.g.onCompleted(this.f1143a);
        }
    }

    /* compiled from: MapRenderer.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Bitmap f1144a;

        public c(Bitmap bitmap) {
            this.f1144a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.g.onCompleted(this.f1144a);
        }
    }

    public j(WeakReference<MapSurfaceView> weakReference, u uVar) {
        this.d = uVar;
        this.e = weakReference;
    }

    public void b() {
        this.u = true;
    }

    public void c() {
        this.u = false;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onDrawFrame(Object obj) {
        com.baidu.mapsdkplatform.comapi.map.b bVar;
        com.baidu.mapsdkplatform.comapi.map.b bVar2;
        List<v> list;
        List<v> list2;
        d dVar;
        MapTextureView mapTextureView;
        MapSurfaceView mapSurfaceView;
        MapSurfaceView mapSurfaceView2;
        if (a()) {
            boolean z = true;
            if (!this.t) {
                this.t = true;
                WeakReference<MapSurfaceView> weakReference = this.e;
                if (!(weakReference == null || (mapSurfaceView2 = weakReference.get()) == null)) {
                    try {
                        mapSurfaceView2.post(new a(mapSurfaceView2));
                    } catch (Exception unused) {
                    }
                }
            }
            if (f1141a) {
                f1141a = false;
            } else if (!this.u) {
                int Draw = this.b.Draw();
                WeakReference<MapSurfaceView> weakReference2 = this.e;
                if (!(weakReference2 == null || (mapSurfaceView = weakReference2.get()) == null)) {
                    if (Draw == 1) {
                        mapSurfaceView.requestRender();
                    } else if (mapSurfaceView.getRenderMode() != 0) {
                        mapSurfaceView.setRenderMode(0);
                    }
                }
                WeakReference<MapTextureView> weakReference3 = this.f;
                if (!(weakReference3 == null || (mapTextureView = weakReference3.get()) == null)) {
                    if (Draw == 1) {
                        mapTextureView.requestRender();
                    } else if (mapTextureView.getRenderMode() != 0) {
                        mapTextureView.setRenderMode(0);
                    }
                }
                if (this.h) {
                    this.h = false;
                    if (this.g != null) {
                        a(obj);
                    }
                }
                if (!this.o) {
                    int i = this.p + 1;
                    this.p = i;
                    if (i == 2 && (dVar = this.n) != null) {
                        dVar.a();
                        if (OpenLogUtil.isMapLogEnable()) {
                            com.baidu.mapsdkplatform.comapi.commonutils.a.a().a("BasicMap onDrawFirstFrame");
                        }
                    }
                    if (this.p != 2) {
                        z = false;
                    }
                    this.o = z;
                }
                WeakReference<MapSurfaceView> weakReference4 = this.e;
                if (weakReference4 == null || weakReference4.get() == null) {
                    bVar = null;
                } else {
                    bVar = this.e.get().getBaseMap();
                }
                if (!(bVar == null || (list2 = bVar.v) == null)) {
                    for (v vVar : list2) {
                        s n = bVar.n();
                        if (vVar != null) {
                            vVar.a((GL10) null, n);
                        }
                    }
                }
                WeakReference<MapTextureView> weakReference5 = this.f;
                if (weakReference5 == null || weakReference5.get() == null) {
                    bVar2 = null;
                } else {
                    bVar2 = this.f.get().getBaseMap();
                }
                if (!(bVar2 == null || (list = bVar2.v) == null)) {
                    for (v vVar2 : list) {
                        s n2 = bVar2.n();
                        if (vVar2 != null) {
                            vVar2.a((GL10) null, n2);
                        }
                    }
                }
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceChanged(int i, int i2) {
        AppBaseMap appBaseMap = this.b;
        if (appBaseMap != null) {
            appBaseMap.renderResize(i, i2);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.a a2 = com.baidu.mapsdkplatform.comapi.commonutils.a.a();
            a2.a("BasicMap onSurfaceChanged width = " + i + "; height = " + i2);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceCreated(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Surface surface;
        this.o = false;
        this.p = 0;
        this.r = 0;
        this.q = 0;
        if (a()) {
            if (surfaceHolder != null) {
                surface = surfaceHolder.getSurface();
            } else {
                surface = null;
            }
            this.b.renderInit(i, i2, surface, i3);
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.a.a().a("BasicMap onSurfaceCreated ok");
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
        Surface surface;
        if (surfaceHolder != null) {
            surface = surfaceHolder.getSurface();
        } else {
            surface = null;
        }
        AppBaseMap appBaseMap = this.b;
        if (appBaseMap != null) {
            appBaseMap.surfaceDestroyed(surface);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.a.a().a("BasicMap onSurfaceDestroyed");
        }
    }

    public void a(AppBaseMap appBaseMap) {
        this.b = appBaseMap;
    }

    public void a(boolean z) {
        this.c = z;
    }

    private boolean a() {
        return this.b != null && this.c;
    }

    private void a(Object obj) {
        MapTextureView mapTextureView;
        int i;
        int i2;
        MapSurfaceView mapSurfaceView;
        int i3;
        int i4;
        if (this.g != null) {
            WeakReference<MapSurfaceView> weakReference = this.e;
            if (weakReference != null && (mapSurfaceView = weakReference.get()) != null && (i3 = this.i) > 0 && (i4 = this.j) > 0) {
                MapTaskManager.postToMainThread(new b(mapSurfaceView.captureImageFromSurface(this.k, this.l, i3, i4, obj, this.m)), 0);
            }
            WeakReference<MapTextureView> weakReference2 = this.f;
            if (weakReference2 != null && (mapTextureView = weakReference2.get()) != null && (i = this.i) > 0 && (i2 = this.j) > 0) {
                MapTaskManager.postToMainThread(new c(mapTextureView.captureImageFromSurface(this.k, this.l, i, i2, obj, this.m)), 0);
            }
        }
    }

    public j(MapTextureView mapTextureView, u uVar) {
        this.f = new WeakReference<>(mapTextureView);
        this.d = uVar;
    }

    public void a(CaptureMapViewListener captureMapViewListener, int i, int i2) {
        this.h = true;
        this.g = captureMapViewListener;
        this.i = i;
        this.j = i2;
        this.m = null;
    }

    public void a(CaptureMapViewListener captureMapViewListener, int i, int i2, Bitmap.Config config) {
        this.h = true;
        this.g = captureMapViewListener;
        this.i = i;
        this.j = i2;
        this.m = config;
    }

    public void a(CaptureMapViewListener captureMapViewListener, int i, int i2, int i3, int i4, Bitmap.Config config) {
        this.h = true;
        this.g = captureMapViewListener;
        this.k = i;
        this.l = i2;
        this.i = i3;
        this.j = i4;
        this.m = config;
    }

    public void a(d dVar) {
        this.n = dVar;
    }
}
