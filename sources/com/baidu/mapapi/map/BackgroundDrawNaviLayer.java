package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer;
import com.baidu.mapapi.map.BackgroundDrawMapView;
import com.baidu.mapapi.map.entity.BackgroundNaviEntity;
import com.baidu.mapapi.map.entity.BackgroundNaviLocEntity;
import com.baidu.mapapi.map.entity.BackgroundNaviRealTimeInfoEntity;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class BackgroundDrawNaviLayer extends AbsBackgroundDrawNaviLayer {

    /* renamed from: a  reason: collision with root package name */
    private Paint f610a;
    private Paint b;
    private Point c;
    private Path d;
    private Bitmap e;
    private Bitmap g;
    private Bitmap i;
    private volatile a k;
    private volatile a l;
    private volatile a m;
    private volatile double n;
    private final Object f = new Object();
    private final Object h = new Object();
    private final Object j = new Object();
    private volatile boolean o = true;
    private volatile boolean r = false;
    private volatile int p = Color.parseColor("#50D27D");
    private volatile int s = Color.parseColor("#E7F1F6");
    private volatile int q = 10;
    private AbsBackgroundDrawNaviLayer.EraseEffect t = AbsBackgroundDrawNaviLayer.EraseEffect.NONE;

    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        private final BackgroundNaviRealTimeInfoEntity f611a;
        private final BackgroundNaviLocEntity b;
        private final double c;
        private final double d;
        private int e = -1;
        private int f = -1;
        private final long g;

        public a(BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity, BackgroundNaviLocEntity backgroundNaviLocEntity, BackgroundNaviEntity backgroundNaviEntity) {
            LatLng latLng;
            ArrayList<LatLng> routeShapePoints;
            this.f611a = backgroundNaviRealTimeInfoEntity;
            this.b = backgroundNaviLocEntity;
            if (backgroundNaviEntity == null || (routeShapePoints = backgroundNaviEntity.getRouteShapePoints()) == null || routeShapePoints.isEmpty()) {
                latLng = null;
            } else {
                latLng = routeShapePoints.get(0);
            }
            if (latLng != null) {
                this.c = latLng.longitude;
                this.d = latLng.latitude;
            } else {
                this.c = 0.0d;
                this.d = 0.0d;
            }
            this.g = System.currentTimeMillis();
        }

        public void a() {
            if (this.f611a.isbIsNearOrFarawayStatus()) {
                BackgroundDrawNaviLayer.this.toScreenLocation((int) this.f611a.getStPosX(), (int) this.f611a.getStPosY(), BackgroundDrawNaviLayer.this.c);
            } else {
                BackgroundDrawNaviLayer.this.toScreenLocation((int) this.f611a.getStCurStartPosX(), (int) this.f611a.getStCurStartPosY(), BackgroundDrawNaviLayer.this.c);
            }
            this.e = BackgroundDrawNaviLayer.this.c.x;
            this.f = BackgroundDrawNaviLayer.this.c.y;
        }

        public boolean a(BackgroundNaviEntity backgroundNaviEntity) {
            ArrayList<LatLng> routeShapePoints;
            if (backgroundNaviEntity == null || (routeShapePoints = backgroundNaviEntity.getRouteShapePoints()) == null || routeShapePoints.isEmpty()) {
                return false;
            }
            LatLng latLng = routeShapePoints.get(0);
            if (latLng.latitude == this.d && latLng.longitude == this.c) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f612a;
        private final float b;
        private final float c;

        public b(int i, float f, float f2) {
            this.f612a = i;
            this.b = f;
            this.c = f2;
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final List<Float> f613a;
        private final a b;

        public c(List<Float> list, a aVar) {
            this.f613a = list;
            this.b = aVar;
        }
    }

    public BackgroundDrawNaviLayer(Context context) {
        super(context, 1);
    }

    private void b(BackgroundDrawMapView.CanvasProxy canvasProxy, c cVar) {
        ArrayList<LatLng> routeShapePoints;
        int size;
        int i;
        BackgroundNaviEntity backgroundNaviEntity = (BackgroundNaviEntity) this.mEntity;
        if (backgroundNaviEntity != null && (routeShapePoints = backgroundNaviEntity.getRouteShapePoints()) != null && !routeShapePoints.isEmpty() && (size = routeShapePoints.size()) >= 2) {
            this.f610a.setStrokeWidth((float) this.q);
            b a2 = a(cVar);
            Point point = null;
            if (this.t == AbsBackgroundDrawNaviLayer.EraseEffect.NONE) {
                a2 = null;
            }
            if (a2 != null) {
                i = a2.f612a;
                point = new Point((double) a2.b, (double) a2.c);
            } else {
                i = 0;
            }
            int min = Math.min(i, size);
            if (min > 0 && this.t == AbsBackgroundDrawNaviLayer.EraseEffect.ALREADY_PASSED_CHANGE_COLOR) {
                this.d.reset();
                toScreenLocation(routeShapePoints.get(0), this.c);
                Path path = this.d;
                Point point2 = this.c;
                path.moveTo((float) point2.x, (float) point2.y);
                for (int i2 = 1; i2 < min; i2++) {
                    toScreenLocation(routeShapePoints.get(i2), this.c);
                    Path path2 = this.d;
                    Point point3 = this.c;
                    path2.lineTo((float) point3.x, (float) point3.y);
                }
                if (point != null) {
                    this.d.lineTo((float) point.x, (float) point.y);
                }
                this.f610a.setColor(this.s);
                canvasProxy.drawPath(this.d, this.f610a);
            }
            int max = Math.max(0, min - 1);
            this.d.reset();
            if (point != null) {
                this.d.moveTo((float) point.x, (float) point.y);
                max = Math.max(0, this.l.f611a.getnCurRouteShapeIdx() - 1);
            } else {
                toScreenLocation(routeShapePoints.get(max), this.c);
                Path path3 = this.d;
                Point point4 = this.c;
                path3.moveTo((float) point4.x, (float) point4.y);
            }
            for (int i3 = max + 1; i3 < size; i3++) {
                toScreenLocation(routeShapePoints.get(i3), this.c);
                Path path4 = this.d;
                Point point5 = this.c;
                path4.lineTo((float) point5.x, (float) point5.y);
            }
            this.f610a.setColor(this.p);
            canvasProxy.drawPath(this.d, this.f610a);
            if (this.o) {
                synchronized (this.f) {
                    Bitmap bitmap = this.e;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        toScreenLocation(routeShapePoints.get(0), this.c);
                        canvasProxy.drawBitmap(bitmap, ((float) this.c.x) - (((float) bitmap.getWidth()) / 2.0f), (float) (this.c.y - bitmap.getHeight()), this.b);
                    }
                }
                synchronized (this.h) {
                    Bitmap bitmap2 = this.g;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        toScreenLocation(routeShapePoints.get(size - 1), this.c);
                        canvasProxy.drawBitmap(bitmap2, ((float) this.c.x) - (((float) bitmap2.getWidth()) / 2.0f), (float) (this.c.y - bitmap2.getHeight()), this.b);
                    }
                }
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 1, insn: 0x0078: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:13:0x0078
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer, com.baidu.mapapi.map.BaseBackgroundDrawLayer, com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onCreate() {
        /*
            r4 = this;
            super.onCreate()
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r4.f610a = r0
            int r1 = r4.p
            r0.setColor(r1)
            android.graphics.Paint r0 = r4.f610a
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.STROKE
            r0.setStyle(r1)
            android.graphics.Paint r0 = r4.f610a
            int r1 = r4.q
            float r1 = (float) r1
            r0.setStrokeWidth(r1)
            android.graphics.Paint r0 = r4.f610a
            android.graphics.CornerPathEffect r1 = new android.graphics.CornerPathEffect
            r2 = 1075838976(0x40200000, float:2.5)
            r1.<init>(r2)
            r0.setPathEffect(r1)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r4.b = r0
            android.graphics.Path r0 = new android.graphics.Path
            r0.<init>()
            r4.d = r0
            com.baidu.platform.comapi.basestruct.Point r0 = new com.baidu.platform.comapi.basestruct.Point
            r0.<init>()
            r4.c = r0
            r0 = 0
            android.graphics.Bitmap r1 = r4.e     // Catch: IOException -> 0x007c, all -> 0x007a
            if (r1 != 0) goto L_0x005a
            android.content.Context r1 = r4.mContext     // Catch: IOException -> 0x007c, all -> 0x007a
            android.content.res.AssetManager r1 = r1.getAssets()     // Catch: IOException -> 0x007c, all -> 0x007a
            java.lang.String r2 = "SDK_Default_Icon_Start.png"
            java.io.InputStream r1 = r1.open(r2)     // Catch: IOException -> 0x007c, all -> 0x007a
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeStream(r1)     // Catch: IOException -> 0x007d, all -> 0x0077
            r4.e = r2     // Catch: IOException -> 0x007d, all -> 0x0077
            r1.close()     // Catch: IOException -> 0x007d, all -> 0x0077
            goto L_0x005b
        L_0x005a:
            r1 = r0
        L_0x005b:
            android.graphics.Bitmap r2 = r4.g     // Catch: IOException -> 0x007d, all -> 0x0077
            if (r2 != 0) goto L_0x0074
            android.content.Context r2 = r4.mContext     // Catch: IOException -> 0x007d, all -> 0x0077
            android.content.res.AssetManager r2 = r2.getAssets()     // Catch: IOException -> 0x007d, all -> 0x0077
            java.lang.String r3 = "SDK_Default_Icon_End.png"
            java.io.InputStream r1 = r2.open(r3)     // Catch: IOException -> 0x007d, all -> 0x0077
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeStream(r1)     // Catch: IOException -> 0x007d, all -> 0x0077
            r4.g = r2     // Catch: IOException -> 0x007d, all -> 0x0077
            r1.close()     // Catch: IOException -> 0x007d, all -> 0x0077
        L_0x0074:
            if (r1 == 0) goto L_0x0086
            goto L_0x0083
        L_0x0077:
            r4 = move-exception
            r0 = r1
            goto L_0x00b8
        L_0x007a:
            r4 = move-exception
            goto L_0x00b8
        L_0x007c:
            r1 = r0
        L_0x007d:
            r4.e = r0     // Catch: all -> 0x0077
            r4.g = r0     // Catch: all -> 0x0077
            if (r1 == 0) goto L_0x0086
        L_0x0083:
            r1.close()     // Catch: IOException -> 0x0086
        L_0x0086:
            java.lang.Object r0 = r4.j
            monitor-enter(r0)
            android.graphics.Bitmap r1 = r4.i     // Catch: all -> 0x00b5
            if (r1 != 0) goto L_0x00b3
            android.content.Context r1 = r4.mContext     // Catch: IOException -> 0x00b3, all -> 0x00b5
            android.content.res.AssetManager r1 = r1.getAssets()     // Catch: IOException -> 0x00b3, all -> 0x00b5
            java.lang.String r2 = "SDK_Default_Icon_Passenger.png"
            java.io.InputStream r1 = r1.open(r2)     // Catch: IOException -> 0x00b3, all -> 0x00b5
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeStream(r1)     // Catch: all -> 0x00a5
            r4.i = r2     // Catch: all -> 0x00a5
            if (r1 == 0) goto L_0x00b3
            r1.close()     // Catch: IOException -> 0x00b3, all -> 0x00b5
            goto L_0x00b3
        L_0x00a5:
            r4 = move-exception
            throw r4     // Catch: all -> 0x00a7
        L_0x00a7:
            r2 = move-exception
            if (r1 == 0) goto L_0x00b2
            r1.close()     // Catch: all -> 0x00ae
            goto L_0x00b2
        L_0x00ae:
            r1 = move-exception
            r4.addSuppressed(r1)     // Catch: IOException -> 0x00b3, all -> 0x00b5
        L_0x00b2:
            throw r2     // Catch: IOException -> 0x00b3, all -> 0x00b5
        L_0x00b3:
            monitor-exit(r0)     // Catch: all -> 0x00b5
            return
        L_0x00b5:
            r4 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x00b5
            throw r4
        L_0x00b8:
            if (r0 == 0) goto L_0x00bd
            r0.close()     // Catch: IOException -> 0x00bd
        L_0x00bd:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapapi.map.BackgroundDrawNaviLayer.onCreate():void");
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer, com.baidu.mapapi.map.BaseBackgroundDrawLayer, com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.e;
        Bitmap bitmap2 = this.g;
        Bitmap bitmap3 = this.i;
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            bitmap2.recycle();
        }
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            bitmap3.recycle();
        }
        this.e = null;
        this.g = null;
        this.i = null;
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onDraw(BackgroundDrawMapView.CanvasProxy canvasProxy) {
        MapStatus mapStatus;
        MapStatus.WinRound winRound;
        int i;
        float f;
        int min;
        MapController mapController = this.mController;
        if (mapController != null && (mapStatus = mapController.getMapStatus()) != null && (winRound = mapStatus.winRound) != null) {
            int abs = Math.abs(winRound.right - winRound.left);
            int abs2 = Math.abs(winRound.bottom - winRound.top);
            if (abs2 > 0 && abs > 0 && this.mWidth > 0 && this.mHeight > 0) {
                canvasProxy.save();
                canvasProxy.translate(((float) (this.mWidth - abs)) / 2.0f, ((float) (this.mHeight - abs2)) / 2.0f);
                int i2 = this.mWidth;
                if (!(i2 == abs || (i = this.mHeight) == abs2)) {
                    if (i2 >= abs && i >= abs2) {
                        min = Math.min(i2 / abs, i / abs2);
                    } else if (i2 > abs || i > abs2) {
                        if (i2 <= abs) {
                            f = ((float) i) / ((float) abs2);
                        } else {
                            f = ((float) i2) / ((float) abs);
                        }
                        canvasProxy.scale(f, f, ((float) this.mWidth) / 2.0f, ((float) this.mHeight) / 2.0f);
                    } else {
                        min = Math.min(abs / i2, abs2 / i);
                    }
                    f = (float) min;
                    canvasProxy.scale(f, f, ((float) this.mWidth) / 2.0f, ((float) this.mHeight) / 2.0f);
                }
                c a2 = a();
                b(canvasProxy, a2);
                a(canvasProxy, a2);
                canvasProxy.restore();
            }
        }
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setEraseColor(int i) {
        this.s = this.mContext.getResources().getColor(i);
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setEraseEffect(AbsBackgroundDrawNaviLayer.EraseEffect eraseEffect) {
        this.t = eraseEffect;
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setIsLocationDirectionFollowPhone(boolean z) {
        this.r = z;
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setIsNeedShowStartAndEndMark(boolean z) {
        this.o = z;
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviEndMark(Bitmap bitmap) {
        synchronized (this.h) {
            Bitmap bitmap2 = this.g;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            this.g = bitmap;
        }
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviLocationMark(Bitmap bitmap) {
        synchronized (this.j) {
            Bitmap bitmap2 = this.i;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            this.i = bitmap;
        }
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviRouteColor(int i) {
        this.p = this.mContext.getResources().getColor(i);
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviRouteWidth(int i) {
        this.q = Math.min(30, Math.max(1, i));
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviStartMark(Bitmap bitmap) {
        synchronized (this.f) {
            Bitmap bitmap2 = this.e;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            this.e = bitmap;
        }
    }

    public void updateHeading(double d) {
        this.n = d;
    }

    public void updateNaviRealTimeInfo(BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity, BackgroundNaviLocEntity backgroundNaviLocEntity) {
        if (backgroundNaviRealTimeInfoEntity != null && backgroundNaviLocEntity != null) {
            a aVar = this.l;
            if (aVar != null) {
                BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity2 = aVar.f611a;
                BackgroundNaviLocEntity backgroundNaviLocEntity2 = aVar.b;
                if (backgroundNaviLocEntity2.getGpsLatitude() != backgroundNaviLocEntity.getGpsLatitude() || backgroundNaviLocEntity2.getGpsLongitude() != backgroundNaviLocEntity.getPostLongitude()) {
                    if (backgroundNaviRealTimeInfoEntity2.getStPosY() == backgroundNaviRealTimeInfoEntity.getStPosY() && backgroundNaviRealTimeInfoEntity2.getStPosX() == backgroundNaviRealTimeInfoEntity.getStPosX()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.k = aVar;
            this.l = new a(backgroundNaviRealTimeInfoEntity, backgroundNaviLocEntity, (BackgroundNaviEntity) this.mEntity);
        }
    }

    private void a(BackgroundDrawMapView.CanvasProxy canvasProxy, c cVar) {
        Bitmap bitmap;
        MapController mapController;
        MapStatus mapStatus;
        List list;
        float f;
        a aVar = this.l;
        if (aVar != null && (bitmap = this.i) != null && !bitmap.isRecycled() && (mapController = this.mController) != null && (mapStatus = mapController.getMapStatus()) != null && cVar != null && (list = cVar.f613a) != null && list.size() == 2) {
            float floatValue = ((Float) list.get(0)).floatValue();
            float floatValue2 = ((Float) list.get(1)).floatValue();
            if (!this.r) {
                f = aVar.b.getGpsDirection() - ((float) mapStatus.rotation);
            } else {
                f = (float) (this.n - ((double) mapStatus.rotation));
            }
            canvasProxy.save();
            canvasProxy.rotate(f, floatValue, floatValue2);
            canvasProxy.drawBitmap(bitmap, floatValue - (((float) bitmap.getWidth()) / 2.0f), floatValue2 - (((float) bitmap.getHeight()) / 2.0f), this.b);
            canvasProxy.restore();
        }
    }

    private c a() {
        a aVar = this.l;
        if (aVar == null) {
            return null;
        }
        aVar.a();
        ArrayList arrayList = new ArrayList(2);
        a aVar2 = this.k;
        if (aVar2 == null) {
            arrayList.add(Float.valueOf((float) aVar.e));
            arrayList.add(Float.valueOf((float) aVar.f));
            return new c(arrayList, aVar);
        }
        long j = aVar.g - aVar2.g;
        if (j <= 0) {
            arrayList.add(Float.valueOf((float) aVar.e));
            arrayList.add(Float.valueOf((float) aVar.f));
            return new c(arrayList, aVar);
        }
        long currentTimeMillis = System.currentTimeMillis() - aVar.g;
        if (currentTimeMillis >= j) {
            arrayList.add(Float.valueOf((float) aVar.e));
            arrayList.add(Float.valueOf((float) aVar.f));
            return new c(arrayList, aVar);
        }
        aVar2.a();
        float f = (float) j;
        arrayList.add(Float.valueOf((((float) (((long) (aVar.e - aVar2.e)) * currentTimeMillis)) / f) + ((float) aVar2.e)));
        arrayList.add(Float.valueOf((((float) (((long) (aVar.f - aVar2.f)) * currentTimeMillis)) / f) + ((float) aVar2.f)));
        return new c(arrayList, aVar2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0029, code lost:
        if (r3.l.f611a.isbIsNearOrFarawayStatus() != false) goto L_0x002b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.baidu.mapapi.map.BackgroundDrawNaviLayer.b a(com.baidu.mapapi.map.BackgroundDrawNaviLayer.c r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.util.List r1 = com.baidu.mapapi.map.BackgroundDrawNaviLayer.c.a(r4)
            com.baidu.mapapi.map.BackgroundDrawNaviLayer$a r4 = com.baidu.mapapi.map.BackgroundDrawNaviLayer.c.b(r4)
            if (r1 == 0) goto L_0x0084
            if (r4 != 0) goto L_0x0011
            goto L_0x0084
        L_0x0011:
            com.baidu.mapapi.map.entity.BackgroundNaviRealTimeInfoEntity r2 = com.baidu.mapapi.map.BackgroundDrawNaviLayer.a.a(r4)
            boolean r2 = r2.isbIsNearOrFarawayStatus()
            if (r2 != 0) goto L_0x002b
            com.baidu.mapapi.map.BackgroundDrawNaviLayer$a r2 = r3.l
            if (r2 == 0) goto L_0x0050
            com.baidu.mapapi.map.BackgroundDrawNaviLayer$a r2 = r3.l
            com.baidu.mapapi.map.entity.BackgroundNaviRealTimeInfoEntity r2 = com.baidu.mapapi.map.BackgroundDrawNaviLayer.a.a(r2)
            boolean r2 = r2.isbIsNearOrFarawayStatus()
            if (r2 == 0) goto L_0x0050
        L_0x002b:
            com.baidu.mapapi.map.BackgroundDrawNaviLayer$a r4 = r3.m
            if (r4 == 0) goto L_0x0050
            r4.a()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 2
            r1.<init>(r2)
            int r2 = com.baidu.mapapi.map.BackgroundDrawNaviLayer.a.c(r4)
            float r2 = (float) r2
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r1.add(r2)
            int r2 = com.baidu.mapapi.map.BackgroundDrawNaviLayer.a.d(r4)
            float r2 = (float) r2
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r1.add(r2)
        L_0x0050:
            if (r4 != 0) goto L_0x0053
            return r0
        L_0x0053:
            T r2 = r3.mEntity
            com.baidu.mapapi.map.entity.BackgroundNaviEntity r2 = (com.baidu.mapapi.map.entity.BackgroundNaviEntity) r2
            boolean r2 = r4.a(r2)
            if (r2 != 0) goto L_0x005e
            return r0
        L_0x005e:
            r3.m = r4
            com.baidu.mapapi.map.BackgroundDrawNaviLayer$b r3 = new com.baidu.mapapi.map.BackgroundDrawNaviLayer$b
            com.baidu.mapapi.map.entity.BackgroundNaviRealTimeInfoEntity r4 = com.baidu.mapapi.map.BackgroundDrawNaviLayer.a.a(r4)
            int r4 = r4.getnCurRouteShapeIdx()
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r2 = 1
            java.lang.Object r1 = r1.get(r2)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            r3.<init>(r4, r0, r1)
            return r3
        L_0x0084:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapapi.map.BackgroundDrawNaviLayer.a(com.baidu.mapapi.map.BackgroundDrawNaviLayer$c):com.baidu.mapapi.map.BackgroundDrawNaviLayer$b");
    }
}
