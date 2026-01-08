package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.mapapi.NetworkUpdate2MapListener;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.HexagonMap;
import com.baidu.mapapi.map.InfoWindow;
import com.baidu.mapapi.map.MapBaseIndoorMapInfo;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapViewLayoutParams;
import com.baidu.mapapi.map.MyLocationConfiguration;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.bmsdk.ui.BaseUI;
import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.map.track.TraceOptions;
import com.baidu.mapapi.map.track.TraceOverlay;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.q;
import com.baidu.mapsdkplatform.comapi.map.r;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.mapsdkplatform.comapi.util.IAdvPermissionUpdateListener;
import com.baidu.mapsdkplatform.comapi.util.MapSDKAdvancedPermission;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.Bm3DModel;
import com.baidu.platform.comapi.bmsdk.BmArc;
import com.baidu.platform.comapi.bmsdk.BmBaseLine;
import com.baidu.platform.comapi.bmsdk.BmCircle;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGround;
import com.baidu.platform.comapi.bmsdk.BmIconMarker;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.bmsdk.BmMultiPoint;
import com.baidu.platform.comapi.bmsdk.BmPolygon;
import com.baidu.platform.comapi.bmsdk.BmPrism;
import com.baidu.platform.comapi.bmsdk.BmTextMarker;
import com.baidu.platform.comapi.bmsdk.ui.BmBaseUI;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.map.CaptureMapViewListener;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.OverlayLocationData;
import com.baidu.platform.comapi.map.v;
import com.baidu.platform.comapi.map.w;
import com.baidu.platform.comapi.store.MapLanguageRecord;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.uic;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class BaiduMap implements IAdvPermissionUpdateListener {
    public static final int MAP_TYPE_NONE = 3;
    public static final int MAP_TYPE_NORMAL = 1;
    public static final int MAP_TYPE_SATELLITE = 2;
    public static final float REAL_MAX_ZOOM_LEVEL = 22.0f;
    public static final float REAL_MIN_ZOOM_LEVEL = 4.0f;

    /* renamed from: a  reason: collision with root package name */
    private static final String f614a = "BaiduMap";
    private static volatile boolean b = false;
    private static volatile boolean c = false;
    public static int mapStatusReason = 256;
    private OnMapDoubleClickListener A;
    private OnMapLongClickListener B;
    private OnMarkerDragListener L;
    private OnMyLocationClickListener M;
    private SnapshotReadyCallback N;
    private Building3DListener O;
    private CopyOnWriteArrayList<Building> P;
    private OnMapDrawFrameCallback Q;
    private OnBaseIndoorMapListener R;
    private OnMapRenderValidDataListener S;
    private OnHeatMapDrawFrameCallBack T;
    private OnSynchronizationListener U;
    NetworkUpdate2MapListener V;
    private TileOverlay W;
    private HeatMap X;
    private HexagonMap Y;
    private Map<String, InfoWindow> c0;
    private Projection d;
    private Map<InfoWindow, Marker> d0;
    private UiSettings e;
    private Marker e0;
    private MapSurfaceView f;
    private MyLocationData f0;
    private MapTextureView g;
    private MyLocationConfiguration g0;
    private NaviMapExpand h;
    private OnLocationModeChangeListener h0;
    private final com.baidu.mapsdkplatform.comapi.map.b i;
    MapView i0;
    private BmLayer j;
    TextureMapView j0;
    private List<Overlay> k;
    WearMapView k0;
    private List<Marker> l;
    r l0;
    private List<Marker> m;
    private boolean m0;
    private List<InfoWindow> n;
    private boolean n0;
    private Overlay.a o;
    private boolean o0;
    private BaseUI.onBaseUIListener p;
    private boolean p0;
    private HexagonMap.b q;
    private Point q0;
    private InfoWindow.a r;
    private InfoWindowAdapter s;
    private OnMapStatusChangeListener t;
    private com.baidu.mapsdkplatform.comapi.map.z.c t0;
    private OnMapTouchListener u;
    private onMapGestureListener v;
    private OnMapClickListener w;
    private OnMapLoadedCallback x;
    private OnMapTileLoadedCallback y;
    private OnMapRenderCallback z;
    private CopyOnWriteArrayList<OnMarkerClickListener> C = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnMarkerWithBaseUIClickListener> D = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnPolylineClickListener> E = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnMultiPointClickListener> F = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnCircleClickListener> G = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnPolygonClickListener> H = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnGroundOverlayClickListener> I = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnTextClickListener> J = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnArcClickListener> K = new CopyOnWriteArrayList<>();
    private Lock Z = new ReentrantLock();
    private Lock a0 = new ReentrantLock();
    private Lock b0 = new ReentrantLock();
    private volatile boolean r0 = false;
    private boolean s0 = false;
    private boolean u0 = false;

    /* loaded from: classes.dex */
    public interface OnArcClickListener {
        boolean onArcClick(Arc arc);
    }

    /* loaded from: classes.dex */
    public interface OnBaseIndoorMapListener {
        void onBaseIndoorMapMode(boolean z, MapBaseIndoorMapInfo mapBaseIndoorMapInfo);
    }

    /* loaded from: classes.dex */
    public interface OnCircleClickListener {
        boolean onCircleClick(Circle circle);
    }

    /* loaded from: classes.dex */
    public interface OnGroundOverlayClickListener {
        boolean onGroundOverlayClick(GroundOverlay groundOverlay);
    }

    /* loaded from: classes.dex */
    public interface OnHeatMapDrawFrameCallBack {
        void frameIndex(int i);
    }

    /* loaded from: classes.dex */
    public interface OnLocationModeChangeListener {
        void onLocationModeChange(MyLocationConfiguration.LocationMode locationMode);
    }

    /* loaded from: classes.dex */
    public interface OnMapClickListener {
        void onMapClick(LatLng latLng);

        void onMapPoiClick(MapPoi mapPoi);
    }

    /* loaded from: classes.dex */
    public interface OnMapDoubleClickListener {
        void onMapDoubleClick(LatLng latLng);
    }

    /* loaded from: classes.dex */
    public interface OnMapDrawFrameCallback {
        void onMapDrawFrame(MapStatus mapStatus);

        @Deprecated
        void onMapDrawFrame(GL10 gl10, MapStatus mapStatus);
    }

    /* loaded from: classes.dex */
    public interface OnMapLoadedCallback {
        void onMapLoaded();
    }

    /* loaded from: classes.dex */
    public interface OnMapLongClickListener {
        void onMapLongClick(LatLng latLng);
    }

    /* loaded from: classes.dex */
    public interface OnMapRenderCallback {
        void onMapRenderFinished();
    }

    /* loaded from: classes.dex */
    public interface OnMapRenderValidDataListener {
        void onMapRenderValidData(boolean z, int i, String str);
    }

    /* loaded from: classes.dex */
    public interface OnMapStatusChangeListener {
        public static final int REASON_API_ANIMATION = 2;
        public static final int REASON_DEVELOPER_ANIMATION = 3;
        public static final int REASON_GESTURE = 1;

        void onMapStatusChange(MapStatus mapStatus);

        void onMapStatusChangeFinish(MapStatus mapStatus);

        void onMapStatusChangeStart(MapStatus mapStatus);

        void onMapStatusChangeStart(MapStatus mapStatus, int i);
    }

    /* loaded from: classes.dex */
    public interface OnMapTileLoadedCallback {
        void onFirstMapTileLoaded();
    }

    /* loaded from: classes.dex */
    public interface OnMapTouchListener {
        void onTouch(MotionEvent motionEvent);
    }

    /* loaded from: classes.dex */
    public interface OnMarkerClickListener {
        boolean onMarkerClick(Marker marker);
    }

    /* loaded from: classes.dex */
    public interface OnMarkerDragListener {
        void onMarkerDrag(Marker marker);

        void onMarkerDragEnd(Marker marker);

        void onMarkerDragStart(Marker marker);
    }

    /* loaded from: classes.dex */
    public interface OnMarkerWithBaseUIClickListener {
        void onMarkerClick(Marker marker);

        void onMarkerClick(Marker marker, BaseUI baseUI);
    }

    /* loaded from: classes.dex */
    public interface OnMultiPointClickListener {
        boolean onMultiPointClick(MultiPoint multiPoint, MultiPointItem multiPointItem);
    }

    /* loaded from: classes.dex */
    public interface OnMyLocationClickListener {
        boolean onMyLocationClick();
    }

    /* loaded from: classes.dex */
    public interface OnPolygonClickListener {
        boolean onPolygonClick(Polygon polygon);
    }

    /* loaded from: classes.dex */
    public interface OnPolylineClickListener {
        boolean onPolylineClick(Polyline polyline);
    }

    /* loaded from: classes.dex */
    public interface OnSynchronizationListener {
        void onMapStatusChangeReason(int i);
    }

    /* loaded from: classes.dex */
    public interface OnTextClickListener {
        boolean onTextClick(Text text);
    }

    /* loaded from: classes.dex */
    public interface SnapshotReadyCallback {
        void onSnapshotReady(Bitmap bitmap);
    }

    /* loaded from: classes.dex */
    public class a implements BaseUI.onBaseUIListener {
        public a() {
        }

        @Override // com.baidu.mapapi.map.bmsdk.ui.BaseUI.onBaseUIListener
        public void onBaseUIRemove(BaseUI baseUI) {
            if (BaiduMap.this.j != null) {
                BaiduMap.this.j.b();
            }
        }

        @Override // com.baidu.mapapi.map.bmsdk.ui.BaseUI.onBaseUIListener
        public void onBaseUIUpdate(BaseUI baseUI) {
            if (BaiduMap.this.j != null) {
                BaiduMap.this.j.b();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements CaptureMapViewListener {
        public b() {
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            BaiduMap.this.N.onSnapshotReady(bitmap);
        }
    }

    /* loaded from: classes.dex */
    public class c implements CaptureMapViewListener {
        public c() {
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            BaiduMap.this.N.onSnapshotReady(bitmap);
        }
    }

    /* loaded from: classes.dex */
    public class d implements CaptureMapViewListener {
        public d() {
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            BaiduMap.this.N.onSnapshotReady(bitmap);
        }
    }

    /* loaded from: classes.dex */
    public class e implements CaptureMapViewListener {
        public e() {
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            BaiduMap.this.N.onSnapshotReady(bitmap);
        }
    }

    /* loaded from: classes.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = g.b[BaiduMap.this.l0.ordinal()];
            if (i != 1) {
                if (i == 2 && BaiduMap.this.f != null) {
                    BaiduMap.this.f.requestRender();
                }
            } else if (BaiduMap.this.g != null) {
                BaiduMap.this.g.requestRender();
            }
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f621a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[r.values().length];
            b = iArr;
            try {
                iArr[r.TextureView.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[r.GLSurfaceView.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[MyLocationConfiguration.LocationMode.values().length];
            f621a = iArr2;
            try {
                iArr2[MyLocationConfiguration.LocationMode.COMPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f621a[MyLocationConfiguration.LocationMode.FOLLOWING.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f621a[MyLocationConfiguration.LocationMode.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class h implements NetworkUpdate2MapListener {
        public h() {
        }

        @Override // com.baidu.mapapi.NetworkUpdate2MapListener
        public void networkUpdate() {
            if (BaiduMap.this.i != null && BaiduMap.this.i.L()) {
                BaiduMap.this.i.Z();
            }
        }
    }

    /* loaded from: classes.dex */
    public class j implements Overlay.a {
        public j() {
        }

        @Override // com.baidu.mapapi.map.Overlay.a
        public void a(Overlay overlay) {
            if (!BaiduMap.this.r0) {
                if (overlay != null && BaiduMap.this.k.contains(overlay)) {
                    if (!OverlayUtil.isOverlayUpgrade() || (overlay instanceof Dot)) {
                        Bundle a2 = overlay.a();
                        if (BaiduMap.this.i != null) {
                            BaiduMap.this.i.i(a2);
                        }
                    }
                    BaiduMap.this.k.remove(overlay);
                }
                if (overlay != null && BaiduMap.this.m.contains(overlay)) {
                    BaiduMap.this.m.remove(overlay);
                }
                if (overlay != null && BaiduMap.this.P.contains(overlay)) {
                    BaiduMap.this.P.remove(overlay);
                }
                if (overlay != null && BaiduMap.this.l.contains(overlay)) {
                    Marker marker = (Marker) overlay;
                    if (marker.G != null) {
                        BaiduMap.this.l.remove(marker);
                        if (BaiduMap.this.l.size() == 0 && BaiduMap.this.i != null) {
                            BaiduMap.this.i.s(false);
                        }
                    }
                }
            }
        }

        @Override // com.baidu.mapapi.map.Overlay.a
        public boolean b(Overlay overlay) {
            if (BaiduMap.this.k == null || BaiduMap.this.k.contains(overlay)) {
                return false;
            }
            return true;
        }

        /* JADX WARNING: Removed duplicated region for block: B:39:0x00b3  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x00d0  */
        @Override // com.baidu.mapapi.map.Overlay.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void c(com.baidu.mapapi.map.Overlay r5) {
            /*
            // Method dump skipped, instructions count: 300
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapapi.map.BaiduMap.j.c(com.baidu.mapapi.map.Overlay):void");
        }

        @Override // com.baidu.mapapi.map.Overlay.a
        public LatLngBounds d(Overlay overlay) {
            if (BaiduMap.this.i == null || overlay == null) {
                return null;
            }
            Bundle bundle = new Bundle();
            overlay.a(bundle);
            return BaiduMap.this.i.f(bundle);
        }
    }

    /* loaded from: classes.dex */
    public class k implements InfoWindow.a {
        public k() {
        }

        @Override // com.baidu.mapapi.map.InfoWindow.a
        public void a(InfoWindow infoWindow) {
            BaiduMap.this.hideInfoWindow(infoWindow);
        }

        @Override // com.baidu.mapapi.map.InfoWindow.a
        public void b(InfoWindow infoWindow) {
            BaiduMap.this.b(infoWindow);
        }
    }

    /* loaded from: classes.dex */
    public class l implements w {
        public l() {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void a(int i) {
            for (int i2 = 0; i2 < BaiduMap.this.P.size(); i2++) {
                if (((Building) BaiduMap.this.P.get(i2)).getBuildingId() == i) {
                    BaiduMap.this.O.onBuildingFloorAnimationStop((Building) BaiduMap.this.P.get(i2));
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class m implements v {

        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ InfoWindow f628a;

            public a(InfoWindow infoWindow) {
                this.f628a = infoWindow;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f628a.c.setLayoutParams(new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(this.f628a.d).yOffset(this.f628a.j).build());
            }
        }

        public m() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(s sVar) {
            MapStatus a2 = MapStatus.a(sVar);
            if (BaiduMap.this.t != null) {
                BaiduMap.this.t.onMapStatusChangeFinish(a2);
            }
            if (BaiduMap.this.v != null) {
                BaiduMap.this.v.onMapStatusChangeFinish(a2);
            }
            BaiduMap.mapStatusReason = 0;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b(s sVar) {
            if (BaiduMap.this.t != null) {
                BaiduMap.this.t.onMapStatusChange(MapStatus.a(sVar));
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void c() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean d(Point point, Point point2, s sVar) {
            MapStatus a2 = MapStatus.a(sVar);
            if (BaiduMap.this.v == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.v.onMapKneading(point, point2, a2);
        }

        @Override // com.baidu.platform.comapi.map.v
        public void e(GeoPoint geoPoint) {
            if (BaiduMap.this.e0 != null && BaiduMap.this.e0.o) {
                Point screenLocation = BaiduMap.this.d.toScreenLocation(CoordUtil.mc2ll(geoPoint));
                BaiduMap.this.e0.setPosition(BaiduMap.this.d.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
                if (BaiduMap.this.L != null && BaiduMap.this.e0.o) {
                    BaiduMap.this.L.onMarkerDragEnd(BaiduMap.this.e0);
                }
                BaiduMap.this.e0 = null;
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void f(GeoPoint geoPoint) {
            if (BaiduMap.this.e0 != null && BaiduMap.this.e0.o) {
                Point screenLocation = BaiduMap.this.d.toScreenLocation(CoordUtil.mc2ll(geoPoint));
                BaiduMap.this.e0.setPosition(BaiduMap.this.d.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
                if (BaiduMap.this.L != null && BaiduMap.this.e0.o) {
                    BaiduMap.this.L.onMarkerDragEnd(BaiduMap.this.e0);
                }
                BaiduMap.this.e0 = null;
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void g(GeoPoint geoPoint) {
            if (BaiduMap.this.e0 != null && BaiduMap.this.e0.o) {
                Point screenLocation = BaiduMap.this.d.toScreenLocation(CoordUtil.mc2ll(geoPoint));
                BaiduMap.this.e0.setPosition(BaiduMap.this.d.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
                if (BaiduMap.this.L != null && BaiduMap.this.e0.o) {
                    BaiduMap.this.L.onMarkerDrag(BaiduMap.this.e0);
                }
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void onFirstMapTileLoaded() {
            if (BaiduMap.this.y != null) {
                BaiduMap.this.y.onFirstMapTileLoaded();
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void c(s sVar) {
            int i = BaiduMap.mapStatusReason;
            int i2 = (i & 256) == 256 ? 3 : (i & 16) == 16 ? 2 : 1;
            if (BaiduMap.this.t != null) {
                MapStatus a2 = MapStatus.a(sVar);
                BaiduMap.this.t.onMapStatusChangeStart(a2);
                BaiduMap.this.t.onMapStatusChangeStart(a2, i2);
            }
            if (BaiduMap.this.U != null) {
                BaiduMap.this.U.onMapStatusChangeReason(i2);
            }
            BaiduMap.mapStatusReason = 0;
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean b(Point point, Point point2, s sVar) {
            MapStatus a2 = MapStatus.a(sVar);
            if (BaiduMap.this.v == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.v.onMapOverLooking(point, point2, a2);
        }

        @Override // com.baidu.platform.comapi.map.v
        public void d(GeoPoint geoPoint) {
            if (BaiduMap.this.B != null) {
                BaiduMap.this.B.onMapLongClick(CoordUtil.mc2ll(geoPoint));
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(MotionEvent motionEvent) {
            if (BaiduMap.this.u != null) {
                BaiduMap.this.u.onTouch(motionEvent);
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b(GeoPoint geoPoint) {
            if (BaiduMap.this.w != null) {
                BaiduMap.this.w.onMapClick(CoordUtil.mc2ll(geoPoint));
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void d() {
            BaiduMap baiduMap = BaiduMap.this;
            baiduMap.d = new Projection(baiduMap.i);
            BaiduMap.this.p0 = true;
            if (BaiduMap.this.x != null) {
                BaiduMap.this.x.onMapLoaded();
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(Point point, Point point2, s sVar) {
            MapStatus a2 = MapStatus.a(sVar);
            if (BaiduMap.this.v == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.v.onMapTwoClick(point, point2, a2);
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean c(Point point, Point point2, s sVar) {
            MapStatus a2 = MapStatus.a(sVar);
            if (BaiduMap.this.v == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.v.onMapScroll(point, point2, a2);
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b() {
            if (BaiduMap.this.z != null) {
                BaiduMap.this.z.onMapRenderFinished();
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(MotionEvent motionEvent, float f, float f2, s sVar) {
            MapStatus a2 = MapStatus.a(sVar);
            if (BaiduMap.this.v == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.v.onMapFling(motionEvent, f, f2, a2);
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b(String str) {
            JSONObject jSONObject;
            InfoWindow.OnInfoWindowClickListener onInfoWindowClickListener;
            s y;
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                GeoPoint a2 = BaiduMap.this.i.a(jSONObject2.optInt("px"), jSONObject2.optInt("py"));
                JSONArray optJSONArray = jSONObject2.optJSONArray("dataset");
                int i = -1;
                if (optJSONArray != null) {
                    jSONObject = optJSONArray.optJSONObject(0);
                    if (jSONObject != null) {
                        i = jSONObject.optInt(MapBundleKey.MapObjKey.OBJ_TYPE);
                    }
                } else {
                    jSONObject = null;
                }
                if (i == 17) {
                    if (BaiduMap.this.w != null) {
                        MapPoi mapPoi = new MapPoi();
                        mapPoi.a(jSONObject);
                        BaiduMap.this.w.onMapPoiClick(mapPoi);
                    }
                } else if (i == 18) {
                    if (BaiduMap.this.M != null) {
                        BaiduMap.this.M.onMyLocationClick();
                    } else {
                        b(a2);
                    }
                } else if (i == 19) {
                    if (!(BaiduMap.this.i == null || (y = BaiduMap.this.i.y()) == null)) {
                        y.c = 0;
                        y.b = 0;
                        BaiduMap.mapStatusReason |= 16;
                        BaiduMap.this.i.a(y, 300);
                    }
                } else if (i != 6002) {
                    String str2 = "";
                    if (i == 90909) {
                        if (jSONObject != null) {
                            str2 = jSONObject.optString("marker_id");
                        }
                        Set<String> keySet = BaiduMap.this.c0.keySet();
                        if (keySet.isEmpty() || !keySet.contains(str2)) {
                            for (Overlay overlay : BaiduMap.this.k) {
                                if ((overlay instanceof Marker) && overlay.f690a.equals(str2)) {
                                    if (!BaiduMap.this.C.isEmpty()) {
                                        Iterator it = BaiduMap.this.C.iterator();
                                        while (it.hasNext()) {
                                            ((OnMarkerClickListener) it.next()).onMarkerClick((Marker) overlay);
                                        }
                                        return;
                                    }
                                    b(a2);
                                }
                            }
                            return;
                        }
                        for (String str3 : keySet) {
                            if (str3 != null && str3.equals(str2)) {
                                InfoWindow infoWindow = (InfoWindow) BaiduMap.this.c0.get(str3);
                                if (infoWindow == null || (onInfoWindowClickListener = infoWindow.h) == null) {
                                    b(a2);
                                    return;
                                } else {
                                    onInfoWindowClickListener.onInfoWindowClick();
                                    return;
                                }
                            }
                        }
                    } else if (i == 90910) {
                        if (jSONObject != null) {
                            str2 = jSONObject.optString("polyline_id");
                        }
                        for (Overlay overlay2 : BaiduMap.this.k) {
                            if ((overlay2 instanceof Polyline) && overlay2.f690a.equals(str2)) {
                                if (!BaiduMap.this.E.isEmpty()) {
                                    Iterator it2 = BaiduMap.this.E.iterator();
                                    while (it2.hasNext()) {
                                        ((OnPolylineClickListener) it2.next()).onPolylineClick((Polyline) overlay2);
                                    }
                                } else {
                                    b(a2);
                                }
                            }
                        }
                    } else if (i == 90911) {
                        if (jSONObject != null) {
                            str2 = jSONObject.optString("multipoint_id");
                        }
                        for (Overlay overlay3 : BaiduMap.this.k) {
                            if ((overlay3 instanceof MultiPoint) && overlay3.f690a.equals(str2)) {
                                if (!BaiduMap.this.F.isEmpty()) {
                                    Iterator it3 = BaiduMap.this.F.iterator();
                                    while (it3.hasNext()) {
                                        OnMultiPointClickListener onMultiPointClickListener = (OnMultiPointClickListener) it3.next();
                                        MultiPoint multiPoint = (MultiPoint) overlay3;
                                        List<MultiPointItem> multiPointItems = multiPoint.getMultiPointItems();
                                        if (jSONObject != null) {
                                            int optInt = jSONObject.optInt("multipoint_index");
                                            if (multiPointItems != null && optInt >= 0 && multiPointItems.size() > optInt) {
                                                onMultiPointClickListener.onMultiPointClick(multiPoint, multiPointItems.get(optInt));
                                            }
                                        }
                                    }
                                } else {
                                    b(a2);
                                }
                            }
                        }
                    } else if (i == 90912) {
                        if (jSONObject != null) {
                            str2 = jSONObject.optString("overlay_id");
                        }
                        for (Overlay overlay4 : BaiduMap.this.k) {
                            if ((overlay4 instanceof Polygon) && overlay4.f690a.equals(str2)) {
                                if (!BaiduMap.this.H.isEmpty()) {
                                    Iterator it4 = BaiduMap.this.H.iterator();
                                    while (it4.hasNext()) {
                                        OnPolygonClickListener onPolygonClickListener = (OnPolygonClickListener) it4.next();
                                        if (jSONObject != null && jSONObject.has("hole_clicked_index")) {
                                            ((Polygon) overlay4).w = jSONObject.optInt("hole_clicked_index");
                                        }
                                        onPolygonClickListener.onPolygonClick((Polygon) overlay4);
                                    }
                                } else {
                                    b(a2);
                                }
                            }
                        }
                    } else if (i == 90914) {
                        if (jSONObject != null) {
                            String optString = jSONObject.optString("overlay_id");
                            for (Overlay overlay5 : BaiduMap.this.k) {
                                if (!(overlay5 instanceof Circle) || !overlay5.f690a.equals(optString)) {
                                    b(a2);
                                } else if (!BaiduMap.this.G.isEmpty()) {
                                    Iterator it5 = BaiduMap.this.G.iterator();
                                    while (it5.hasNext()) {
                                        OnCircleClickListener onCircleClickListener = (OnCircleClickListener) it5.next();
                                        if (jSONObject.has("hole_clicked_index")) {
                                            ((Circle) overlay5).q = jSONObject.optInt("hole_clicked_index");
                                        }
                                        onCircleClickListener.onCircleClick((Circle) overlay5);
                                    }
                                }
                            }
                        }
                    } else if (i == 90915) {
                        if (jSONObject != null) {
                            str2 = jSONObject.optString("overlay_id");
                        }
                        for (Overlay overlay6 : BaiduMap.this.k) {
                            if ((overlay6 instanceof GroundOverlay) && overlay6.f690a.equals(str2)) {
                                if (!BaiduMap.this.I.isEmpty()) {
                                    Iterator it6 = BaiduMap.this.I.iterator();
                                    while (it6.hasNext()) {
                                        ((OnGroundOverlayClickListener) it6.next()).onGroundOverlayClick((GroundOverlay) overlay6);
                                    }
                                } else {
                                    b(a2);
                                }
                            }
                        }
                    } else if (i == 90916) {
                        if (jSONObject != null) {
                            str2 = jSONObject.optString("overlay_id");
                        }
                        for (Overlay overlay7 : BaiduMap.this.k) {
                            if ((overlay7 instanceof Text) && overlay7.f690a.equals(str2)) {
                                if (!BaiduMap.this.J.isEmpty()) {
                                    Iterator it7 = BaiduMap.this.J.iterator();
                                    while (it7.hasNext()) {
                                        ((OnTextClickListener) it7.next()).onTextClick((Text) overlay7);
                                    }
                                } else {
                                    b(a2);
                                }
                            }
                        }
                    } else if (i == 90917) {
                        if (jSONObject != null) {
                            str2 = jSONObject.optString("overlay_id");
                        }
                        for (Overlay overlay8 : BaiduMap.this.k) {
                            if ((overlay8 instanceof Arc) && overlay8.f690a.equals(str2)) {
                                if (!BaiduMap.this.K.isEmpty()) {
                                    Iterator it8 = BaiduMap.this.K.iterator();
                                    while (it8.hasNext()) {
                                        ((OnArcClickListener) it8.next()).onArcClick((Arc) overlay8);
                                    }
                                } else {
                                    b(a2);
                                }
                            }
                        }
                    } else if (i == 90918) {
                        if (jSONObject != null) {
                            str2 = jSONObject.optString("overlay_id");
                        }
                        for (Overlay overlay9 : BaiduMap.this.k) {
                            if ((overlay9 instanceof Polyline) && overlay9.f690a.equals(str2)) {
                                if (!BaiduMap.this.E.isEmpty()) {
                                    Iterator it9 = BaiduMap.this.E.iterator();
                                    while (it9.hasNext()) {
                                        ((OnPolylineClickListener) it9.next()).onPolylineClick((Polyline) overlay9);
                                    }
                                } else {
                                    b(a2);
                                }
                            }
                        }
                    }
                } else if (BaiduMap.this.w != null) {
                    MapPoi mapPoi2 = new MapPoi();
                    mapPoi2.a(jSONObject);
                    BaiduMap.this.w.onMapPoiClick(mapPoi2);
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void c(GeoPoint geoPoint) {
            if (BaiduMap.this.e0 != null && BaiduMap.this.e0.o) {
                Point screenLocation = BaiduMap.this.d.toScreenLocation(CoordUtil.mc2ll(geoPoint));
                BaiduMap.this.e0.setPosition(BaiduMap.this.d.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
                if (BaiduMap.this.L != null && BaiduMap.this.e0.o) {
                    BaiduMap.this.L.onMarkerDrag(BaiduMap.this.e0);
                }
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(Point point, s sVar) {
            MapStatus a2 = MapStatus.a(sVar);
            if (BaiduMap.this.v == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.v.onMapDoubleTouch(point, a2);
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(GeoPoint geoPoint) {
            if (BaiduMap.this.A != null) {
                LatLng mc2ll = CoordUtil.mc2ll(geoPoint);
                BaiduMap.mapStatusReason |= 1;
                BaiduMap.this.A.onMapDoubleClick(mc2ll);
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(BmDrawItem bmDrawItem) {
            if (bmDrawItem == null) {
                return false;
            }
            Boolean bool = Boolean.FALSE;
            Iterator it = BaiduMap.this.k.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Overlay overlay = (Overlay) it.next();
                if ((overlay instanceof Marker) && overlay.getName().equals(bmDrawItem.getName())) {
                    Marker marker = (Marker) overlay;
                    if (marker.o) {
                        BaiduMap.this.e0 = marker;
                        BaiduMap.this.e0.setAnimateType(0);
                        Point screenLocation = BaiduMap.this.d.toScreenLocation(BaiduMap.this.e0.g);
                        BaiduMap.this.e0.setPosition(BaiduMap.this.d.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
                        if (BaiduMap.this.L != null) {
                            BaiduMap.this.L.onMarkerDragStart(BaiduMap.this.e0);
                        }
                        bool = Boolean.TRUE;
                    }
                }
            }
            return bool.booleanValue();
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(String str) {
            JSONObject optJSONObject;
            try {
                JSONArray optJSONArray = new JSONObject(str).optJSONArray("dataset");
                if (optJSONArray == null || (optJSONObject = optJSONArray.optJSONObject(0)) == null || optJSONObject.optInt(MapBundleKey.MapObjKey.OBJ_TYPE) != 90909) {
                    return false;
                }
                String optString = optJSONObject.optString("marker_id");
                Set keySet = BaiduMap.this.c0.keySet();
                if (!keySet.isEmpty() && keySet.contains(optString)) {
                    return false;
                }
                for (Overlay overlay : BaiduMap.this.k) {
                    if ((overlay instanceof Marker) && overlay.f690a.equals(optString)) {
                        Marker marker = (Marker) overlay;
                        if (!marker.o) {
                            return false;
                        }
                        BaiduMap.this.e0 = marker;
                        Point screenLocation = BaiduMap.this.d.toScreenLocation(BaiduMap.this.e0.g);
                        BaiduMap.this.e0.setPosition(BaiduMap.this.d.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
                        if (BaiduMap.this.L != null) {
                            BaiduMap.this.L.onMarkerDragStart(BaiduMap.this.e0);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(GL10 gl10, s sVar) {
            View view;
            if (BaiduMap.this.c0 != null && !BaiduMap.this.c0.values().isEmpty()) {
                for (InfoWindow infoWindow : BaiduMap.this.c0.values()) {
                    if (!(infoWindow == null || (view = infoWindow.c) == null)) {
                        view.post(new a(infoWindow));
                    }
                }
            }
            if (BaiduMap.this.Q != null) {
                BaiduMap.this.Q.onMapDrawFrame(MapStatus.a(sVar));
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(boolean z) {
            if (BaiduMap.this.R == null) {
                return;
            }
            if (z) {
                BaiduMap.this.R.onBaseIndoorMapMode(z, BaiduMap.this.getFocusedBaseIndoorMapInfo());
                BaiduMap.this.u0 = true;
            } else if (BaiduMap.this.u0) {
                BaiduMap.this.R.onBaseIndoorMapMode(z, null);
                BaiduMap.this.u0 = false;
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a() {
            if (BaiduMap.this.i != null) {
                BaiduMap.this.i.s(false);
            }
            BaiduMap.this.Z.lock();
            try {
                if (BaiduMap.this.X != null) {
                    BaiduMap baiduMap = BaiduMap.this;
                    baiduMap.a(baiduMap.X);
                }
            } finally {
                BaiduMap.this.Z.unlock();
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(boolean z, int i) {
            if (BaiduMap.this.S != null) {
                BaiduMap.this.S.onMapRenderValidData(z, i, BaiduMap.this.a(i));
            }
        }
    }

    /* loaded from: classes.dex */
    public class n implements com.baidu.mapsdkplatform.comapi.map.h {
        public n() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.h
        public Bundle a(int i, int i2) {
            BaiduMap.this.Z.lock();
            try {
                if (BaiduMap.this.X == null) {
                    return null;
                }
                if (BaiduMap.this.T != null) {
                    BaiduMap.this.T.frameIndex(i);
                }
                HeatMapData data = BaiduMap.this.X.getData(i, i2);
                if (data == null) {
                    return null;
                }
                return data.toBundle();
            } finally {
                BaiduMap.this.Z.unlock();
            }
        }
    }

    /* loaded from: classes.dex */
    public class o implements com.baidu.mapsdkplatform.comapi.map.w {
        public o() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.w
        public Bundle a(int i, int i2, int i3, Context context) {
            boolean z;
            BaiduMap.this.b0.lock();
            try {
                if (BaiduMap.this.W != null) {
                    Tile a2 = BaiduMap.this.W.a(i, i2, i3);
                    StringBuilder sb = new StringBuilder("mapLayerDataReq tile t == null = ");
                    if (a2 == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Log.e("SDKTileLayer", sb.toString());
                    if (a2 != null) {
                        return a2.toBundle();
                    }
                }
                BaiduMap.this.b0.unlock();
                return null;
            } finally {
                BaiduMap.this.b0.unlock();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface onMapGestureListener {
        boolean onMapDoubleTouch(Point point, MapStatus mapStatus);

        boolean onMapFling(MotionEvent motionEvent, float f, float f2, MapStatus mapStatus);

        boolean onMapKneading(Point point, Point point2, MapStatus mapStatus);

        boolean onMapOverLooking(Point point, Point point2, MapStatus mapStatus);

        boolean onMapScroll(Point point, Point point2, MapStatus mapStatus);

        void onMapStatusChangeFinish(MapStatus mapStatus);

        boolean onMapTwoClick(Point point, Point point2, MapStatus mapStatus);
    }

    public BaiduMap(Context context, MapTextureView mapTextureView, q qVar) {
        this.g = mapTextureView;
        com.baidu.mapsdkplatform.comapi.map.b bVar = new com.baidu.mapsdkplatform.comapi.map.b(context, mapTextureView, qVar, (String) null, 0);
        this.i = bVar;
        mapTextureView.setBaseMap(bVar);
        r rVar = r.TextureView;
        this.l0 = rVar;
        this.h = new NaviMapExpand(bVar, rVar, this.i0, null, this.j0, this.g);
        b();
    }

    /* access modifiers changed from: private */
    public String a(int i2) {
        if (i2 == 0) {
            return "数据请求成功";
        }
        switch (i2) {
            case 1004:
                return "网络连接错误";
            case 1005:
                return "请求发送错误";
            case 1006:
                return "响应数据读取失败";
            case 1007:
                return "返回响应数据过大，数据溢出";
            case 1008:
                return "当前网络类型有问题";
            case 1009:
                return "数据不一致";
            case 1010:
                return "请求取消";
            case 1011:
                return "网络超时错误";
            case 1012:
                return "网络连接超时";
            case 1013:
                return "网络发送超时";
            case 1014:
                return "网络接收超时";
            case 1015:
                return "DNS解析错误";
            case 1016:
                return "DNS解析超时";
            case 1017:
                return "网络写错误";
            case 1018:
                return "SSL握手错误";
            case 1019:
                return "SSL握手超时";
            default:
                return "";
        }
    }

    public void addHeatMap(HeatMap heatMap) {
        if (heatMap != null && this.i != null) {
            this.Z.lock();
            try {
                HeatMap heatMap2 = this.X;
                if (heatMap != heatMap2) {
                    if (heatMap2 != null) {
                        heatMap2.a();
                        this.X.c();
                        this.X.C = null;
                        this.i.e();
                    }
                    this.X = heatMap;
                    heatMap.C = this;
                    Bundle bundle = heatMap.toBundle();
                    this.i.n(true);
                    this.i.g(bundle);
                    HashMap hashMap = new HashMap();
                    HeatMap heatMap3 = this.X;
                    if (heatMap3 != null) {
                        hashMap.put("H", Integer.valueOf(heatMap3.getMaxHigh()));
                        hashMap.put("I", Integer.valueOf(this.X.isInitAnimation() ? 1 : 0));
                        hashMap.put(Const.IPU_FILTER_RANG_TYPE_DEFAULT, Integer.valueOf(this.X.isFrameAnimation() ? 1 : 0));
                    }
                    SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "H", "0", hashMap);
                }
            } finally {
                this.Z.unlock();
            }
        }
    }

    public void addHexagonMap(HexagonMap hexagonMap) {
        if (hexagonMap != null && this.i != null) {
            this.a0.lock();
            if (this.Y != null) {
                this.i.f();
            }
            this.Y = hexagonMap;
            hexagonMap.hexagonMapLayerListener = this.q;
            Bundle bundle = hexagonMap.toBundle();
            this.i.o(true);
            this.i.b(bundle);
            this.a0.unlock();
        }
    }

    public final Overlay addOverlay(OverlayOptions overlayOptions) {
        if (overlayOptions != null && !this.r0) {
            if (OverlayUtil.isOverlayUpgrade()) {
                c();
            }
            Overlay overlay = overlayOptions.getOverlay();
            if (overlay != null) {
                overlay.listener = this.o;
                if (!OverlayUtil.isOverlayUpgrade() || (overlay instanceof Dot)) {
                    if (overlay instanceof Marker) {
                        Marker marker = (Marker) overlay;
                        marker.Q = this.r;
                        ArrayList<BitmapDescriptor> arrayList = marker.G;
                        if (!(arrayList == null || arrayList.size() == 0)) {
                            this.l.add(marker);
                            com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
                            if (bVar != null) {
                                bVar.s(true);
                            }
                        }
                        this.m.add(marker);
                        InfoWindow infoWindow = marker.P;
                        if (infoWindow != null) {
                            showInfoWindow(infoWindow, false);
                        }
                    } else if (overlay instanceof Building) {
                        this.P.add((Building) overlay);
                    }
                    Bundle bundle = new Bundle();
                    overlay.a(bundle);
                    if (this.i != null && !this.r0) {
                        this.i.d(bundle);
                    }
                    this.k.add(overlay);
                    return overlay;
                }
                a(overlay);
                if (overlay instanceof Marker) {
                    Marker marker2 = (Marker) overlay;
                    marker2.Q = this.r;
                    InfoWindowAdapter infoWindowAdapter = this.s;
                    if (infoWindowAdapter != null) {
                        marker2.X = infoWindowAdapter;
                    }
                    ArrayList<BitmapDescriptor> arrayList2 = marker2.G;
                    if (!(arrayList2 == null || arrayList2.size() == 0)) {
                        this.l.add(marker2);
                        com.baidu.mapsdkplatform.comapi.map.b bVar2 = this.i;
                        if (bVar2 != null) {
                            bVar2.s(true);
                        }
                    }
                    this.m.add(marker2);
                    InfoWindow infoWindow2 = marker2.P;
                    if (infoWindow2 != null) {
                        showInfoWindow(infoWindow2, false);
                    }
                }
                if (overlay instanceof Building) {
                    this.P.add((Building) overlay);
                }
                return overlay;
            }
        }
        return null;
    }

    public final List<Overlay> addOverlays(List<OverlayOptions> list) {
        if (list == null || this.r0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        if (OverlayUtil.isOverlayUpgrade()) {
            c();
            for (int i2 = 0; i2 < size; i2++) {
                OverlayOptions overlayOptions = list.get(i2);
                if (overlayOptions != null) {
                    Overlay overlay = overlayOptions.getOverlay();
                    overlay.listener = this.o;
                    if (!(overlay instanceof Dot)) {
                        if (overlay instanceof Marker) {
                            Marker marker = (Marker) overlay;
                            marker.Q = this.r;
                            InfoWindowAdapter infoWindowAdapter = this.s;
                            if (infoWindowAdapter != null) {
                                marker.X = infoWindowAdapter;
                            }
                            ArrayList<BitmapDescriptor> arrayList2 = marker.G;
                            if (!(arrayList2 == null || arrayList2.size() == 0)) {
                                this.l.add(marker);
                                com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
                                if (bVar != null) {
                                    bVar.s(true);
                                }
                            }
                            this.m.add(marker);
                            InfoWindow infoWindow = marker.P;
                            if (infoWindow != null) {
                                showInfoWindow(infoWindow, false);
                            }
                        }
                        if (overlay instanceof Building) {
                            this.P.add((Building) overlay);
                        }
                        this.k.add(overlay);
                        arrayList.add(overlay);
                        overlay.setBmLayer(this.j);
                        BmDrawItem drawItem = overlay.toDrawItem();
                        this.j.a(drawItem, drawItem.b());
                    }
                }
            }
            this.j.b();
        } else {
            Bundle[] bundleArr = new Bundle[size];
            for (int i3 = 0; i3 < size; i3++) {
                OverlayOptions overlayOptions2 = list.get(i3);
                if (overlayOptions2 != null) {
                    Overlay overlay2 = overlayOptions2.getOverlay();
                    overlay2.listener = this.o;
                    if (overlay2 instanceof Marker) {
                        Marker marker2 = (Marker) overlay2;
                        marker2.Q = this.r;
                        InfoWindowAdapter infoWindowAdapter2 = this.s;
                        if (infoWindowAdapter2 != null) {
                            marker2.X = infoWindowAdapter2;
                        }
                        ArrayList<BitmapDescriptor> arrayList3 = marker2.G;
                        if (!(arrayList3 == null || arrayList3.size() == 0)) {
                            this.l.add(marker2);
                            com.baidu.mapsdkplatform.comapi.map.b bVar2 = this.i;
                            if (bVar2 != null) {
                                bVar2.s(true);
                            }
                        }
                        this.m.add(marker2);
                        InfoWindow infoWindow2 = marker2.P;
                        if (infoWindow2 != null) {
                            showInfoWindow(infoWindow2, false);
                        }
                    }
                    if (overlay2 instanceof Building) {
                        this.P.add((Building) overlay2);
                    }
                    this.k.add(overlay2);
                    arrayList.add(overlay2);
                    Bundle bundle = new Bundle();
                    com.baidu.mapsdkplatform.comapi.map.b bVar3 = this.i;
                    if (bVar3 != null) {
                        bVar3.c(bundle);
                        this.i.a(bundle);
                    }
                    overlay2.a(bundle);
                    bundleArr[i3] = bundle;
                }
            }
            com.baidu.mapsdkplatform.comapi.map.b bVar4 = this.i;
            if (bVar4 != null) {
                bVar4.a(bundleArr);
            }
        }
        return arrayList;
    }

    public TileOverlay addTileLayer(TileOverlayOptions tileOverlayOptions) {
        if (tileOverlayOptions == null) {
            return null;
        }
        TileOverlay tileOverlay = this.W;
        if (tileOverlay != null) {
            tileOverlay.c();
            this.W.c = null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(ExifInterface.GPS_DIRECTION_TRUE, Integer.valueOf(tileOverlayOptions.datasource));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", ExifInterface.GPS_DIRECTION_TRUE, "0", hashMap);
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null || !bVar.e(tileOverlayOptions.a())) {
            return null;
        }
        TileOverlay a2 = tileOverlayOptions.a(this);
        this.W = a2;
        return a2;
    }

    public final TraceOverlay addTraceOverlay(TraceOptions traceOptions, TraceAnimationListener traceAnimationListener) {
        if (traceOptions == null) {
            return null;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "TO", "0", null);
        com.baidu.mapsdkplatform.comapi.map.z.c cVar = this.t0;
        if (cVar == null || cVar.d()) {
            r rVar = this.l0;
            if (rVar == r.GLSurfaceView) {
                this.t0 = new com.baidu.mapsdkplatform.comapi.map.z.c(this.f);
            } else if (rVar != r.TextureView) {
                return null;
            } else {
                this.t0 = new com.baidu.mapsdkplatform.comapi.map.z.c(this.g);
            }
            this.t0.c();
            this.i.a(this.t0.b());
        }
        this.t0.a(traceAnimationListener);
        return this.t0.a(traceOptions);
    }

    public final void animateMapStatus(MapStatusUpdate mapStatusUpdate, int i2) {
        if (mapStatusUpdate != null && i2 >= 0) {
            s a2 = a(mapStatusUpdate);
            com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
            if (bVar != null) {
                mapStatusReason |= 256;
                if (!this.p0) {
                    bVar.a(a2);
                } else {
                    bVar.a(a2, i2);
                }
            }
        }
    }

    public void changeLocationLayerOrder(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.a(z);
        }
    }

    public void cleanCache(int i2) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.a(i2);
        }
    }

    public final void clear() {
        if (!this.r0) {
            BmLayer bmLayer = this.j;
            if (bmLayer != null) {
                bmLayer.a();
                this.j.b();
                for (Overlay overlay : this.k) {
                    try {
                        overlay.mDrawItem.close();
                    } catch (Exception unused) {
                        Log.e("DrawItem", "DrawItem close failed");
                    }
                }
            }
            this.k.clear();
            this.l.clear();
            this.m.clear();
            this.P.clear();
            com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
            if (bVar != null) {
                bVar.s(false);
                this.i.d();
            }
            hideInfoWindow();
            if (this.h != null) {
                this.h = null;
            }
        }
    }

    public void closeParticleEffectByType(ParticleEffectType particleEffectType) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.a(particleEffectType);
        }
    }

    public boolean customParticleEffectByType(ParticleEffectType particleEffectType, ParticleOptions particleOptions) {
        if (this.i == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (particleOptions != null) {
            if (particleOptions.getParticleImgs() != null) {
                int size = particleOptions.getParticleImgs().size();
                bundle.putInt("total", size);
                for (int i2 = 0; i2 < size; i2++) {
                    if (particleOptions.getParticleImgs().get(i2) != null) {
                        bundle.putBundle(String.format("texture_%d", Integer.valueOf(i2)), particleOptions.getParticleImgs().get(i2).a());
                    }
                }
            }
            if (particleOptions.getParticlePos() != null) {
                GeoPoint ll2mc = CoordUtil.ll2mc(particleOptions.getParticlePos());
                bundle.putDouble("location_x", ll2mc.getLongitudeE6());
                bundle.putDouble("location_y", ll2mc.getLatitudeE6());
            }
        }
        return this.i.a(particleEffectType, bundle);
    }

    public boolean downloadMapStyle(String str) {
        return this.i.a(str);
    }

    public List<InfoWindow> getAllInfoWindows() {
        return this.n;
    }

    public final Point getCompassPosition() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            return a(bVar.l());
        }
        return null;
    }

    public boolean getCustomTrafficColorEnable() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return false;
        }
        return bVar.m();
    }

    public MapBaseIndoorMapInfo getFocusedBaseIndoorMapInfo() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return null;
        }
        return bVar.o();
    }

    public final int getFontSizeLevel() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            return bVar.p();
        }
        return 1;
    }

    public MapSurfaceView getGLMapView() {
        return this.f;
    }

    public OnHeatMapDrawFrameCallBack getHeatMapDrawFrameCallBack() {
        return this.T;
    }

    public boolean getIsSDKLayerBelowBmLayer() {
        return this.s0;
    }

    @Deprecated
    public final MyLocationConfiguration getLocationConfigeration() {
        return getLocationConfiguration();
    }

    public final MyLocationConfiguration getLocationConfiguration() {
        return this.g0;
    }

    public final MyLocationData getLocationData() {
        return this.f0;
    }

    public final String getMapApprovalNumber() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return "";
        }
        return bVar.t();
    }

    public final String getMapCopyrightInfo() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return "";
        }
        return bVar.u();
    }

    public MapLanguage getMapLanguage() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return MapLanguage.CHINESE;
        }
        return MapLanguage.values()[bVar.w()];
    }

    public final String getMapMappingQualificationInfo() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return "";
        }
        return bVar.x();
    }

    public final MapStatus getMapStatus() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return null;
        }
        return MapStatus.a(bVar.y());
    }

    public final LatLngBounds getMapStatusLimit() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return null;
        }
        return bVar.z();
    }

    public MapTextureView getMapTextureView() {
        return this.g;
    }

    public final int getMapType() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return 1;
        }
        if (!bVar.L()) {
            return 3;
        }
        if (this.i.P()) {
            return 2;
        }
        return 1;
    }

    public List<Marker> getMarkersInBounds(LatLngBounds latLngBounds) {
        if (getMapStatus() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.m.size() == 0) {
            return null;
        }
        for (Marker marker : this.m) {
            if (latLngBounds.contains(marker.getPosition())) {
                arrayList.add(marker);
            }
        }
        return arrayList;
    }

    public final float getMaxZoomLevel() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return 0.0f;
        }
        return bVar.A();
    }

    public final float getMinZoomLevel() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return 0.0f;
        }
        return bVar.e;
    }

    public NaviMapExpand getNaviMap() {
        return this.h;
    }

    public LatLngBounds getOverlayLatLngBounds(OverlayOptions overlayOptions) {
        if (overlayOptions == null || this.i == null) {
            return null;
        }
        Overlay overlay = overlayOptions.getOverlay();
        Bundle bundle = new Bundle();
        overlay.a(bundle);
        return this.i.f(bundle);
    }

    public boolean getPoiTagEnable(PoiTagType poiTagType) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            return bVar.a(poiTagType);
        }
        return false;
    }

    public final Projection getProjection() {
        return this.d;
    }

    public float[] getProjectionMatrix() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return null;
        }
        return bVar.B();
    }

    public final UiSettings getUiSettings() {
        return this.e;
    }

    public float[] getViewMatrix() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return null;
        }
        return bVar.C();
    }

    public float getZoomToBound(int i2, int i3, int i4, int i5, int i6, int i7) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return 0.0f;
        }
        return bVar.a(i2, i3, i4, i5, i6, i7);
    }

    @Deprecated
    public MapSurfaceView getmGLMapView() {
        return this.f;
    }

    public void hideInfoWindow() {
        View view;
        MapView mapView;
        Collection<InfoWindow> values = this.c0.values();
        if (!values.isEmpty()) {
            for (InfoWindow infoWindow : values) {
                if (!(infoWindow == null || (view = infoWindow.c) == null)) {
                    int i2 = g.b[this.l0.ordinal()];
                    if (i2 == 1) {
                        TextureMapView textureMapView = this.j0;
                        if (textureMapView != null) {
                            textureMapView.removeView(view);
                        }
                    } else if (i2 == 2 && (mapView = this.i0) != null) {
                        mapView.removeView(view);
                    }
                }
            }
        }
        for (Overlay overlay : this.k) {
            Set<String> keySet = this.c0.keySet();
            String str = overlay.f690a;
            if ((overlay instanceof Marker) && !keySet.isEmpty() && keySet.contains(str)) {
                overlay.remove();
            }
        }
        this.c0.clear();
        this.d0.clear();
        this.n.clear();
    }

    public void hideSDKLayer() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.F();
        }
    }

    public final boolean isBaiduHeatMapEnabled() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return false;
        }
        return bVar.J();
    }

    public boolean isBaseIndoorMapMode() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return false;
        }
        return bVar.K();
    }

    public final boolean isBuildingsEnabled() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return false;
        }
        return bVar.M();
    }

    public final boolean isMyLocationEnabled() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return false;
        }
        return bVar.s();
    }

    public final boolean isShowMapPoi() {
        return this.m0;
    }

    public final boolean isSupportBaiduHeatMap() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return false;
        }
        return bVar.j();
    }

    public final boolean isTrafficEnabled() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return false;
        }
        return bVar.R();
    }

    public final void mapRefresh(int i2) {
        if (i2 >= 0) {
            MapTaskManager.postToMainThread(new f(), (long) i2);
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.IAdvPermissionUpdateListener
    public void onAdvPermissionUpdate(int i2) {
        if (MapLanguageRecord.newInstance().getMapLanguage() == MapLanguage.ENGLISH && !PermissionUtils.getInstance().isEnglishMapAuthorized()) {
            setMapLanguage(MapLanguage.CHINESE, true);
        }
        MapSDKAdvancedPermission.getInstance().removeListener(this);
    }

    public final void removeMarkerClickListener(OnMarkerClickListener onMarkerClickListener) {
        if (this.C.contains(onMarkerClickListener)) {
            this.C.remove(onMarkerClickListener);
        }
    }

    public final void removeMarkerWithBaseUIClickListener(OnMarkerWithBaseUIClickListener onMarkerWithBaseUIClickListener) {
        if (this.D.contains(onMarkerWithBaseUIClickListener)) {
            this.D.remove(onMarkerWithBaseUIClickListener);
        }
    }

    public void removeOverLays(List<Overlay> list) {
        int i2;
        com.baidu.mapsdkplatform.comapi.map.b bVar;
        if (!(list == null || this.r0)) {
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            int i3 = size / 400;
            int i4 = 0;
            while (i4 < i3 + 1) {
                int i5 = 0;
                while (i5 < 400 && (i2 = (i4 * 400) + i5) < size) {
                    if (!this.r0) {
                        Overlay overlay = list.get(i2);
                        if (overlay != null) {
                            if (OverlayUtil.isOverlayUpgrade()) {
                                b(overlay);
                            } else {
                                Bundle a2 = overlay.a();
                                com.baidu.mapsdkplatform.comapi.map.b bVar2 = this.i;
                                if (bVar2 != null) {
                                    bVar2.c(a2);
                                }
                                arrayList.add(a2);
                            }
                            List<Marker> list2 = this.m;
                            if (list2 != null && list2.contains(overlay)) {
                                this.m.remove(overlay);
                            }
                            CopyOnWriteArrayList<Building> copyOnWriteArrayList = this.P;
                            if (copyOnWriteArrayList != null && copyOnWriteArrayList.contains(overlay)) {
                                this.P.remove(overlay);
                            }
                            if (this.l.contains(overlay)) {
                                Marker marker = (Marker) overlay;
                                if (marker.G != null) {
                                    this.l.remove(marker);
                                    if (this.l.size() == 0 && (bVar = this.i) != null) {
                                        bVar.s(false);
                                    }
                                }
                            }
                        }
                        i5++;
                    } else {
                        return;
                    }
                }
                if (this.i != null && !arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    Bundle[] bundleArr = new Bundle[size2];
                    for (int i6 = 0; i6 < size2; i6++) {
                        bundleArr[i6] = (Bundle) arrayList.get(i6);
                    }
                    this.i.b(bundleArr);
                }
                i4++;
            }
            this.k.removeAll(list);
        }
    }

    public final void setBaiduHeatMapEnabled(boolean z) {
        if (this.i != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "H", "0", null);
            this.i.d(z);
        }
    }

    public final void setBuildingsEnabled(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.b(z);
        }
    }

    public void setCompassEnable(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.c(z);
        }
    }

    public void setCompassIcon(Bitmap bitmap) {
        if (bitmap != null) {
            com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
            if (bVar != null) {
                bVar.a(bitmap);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("BDMapSDKException: compass's icon can not be null");
    }

    public void setCompassPosition(Point point) {
        if (this.i != null) {
            if (this.i.a(new Point(point.x, point.y))) {
                this.q0 = point;
            }
        }
    }

    @Deprecated
    public boolean setCustomTrafficColor(String str, String str2, String str3, String str4) {
        if (this.i == null) {
            return false;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4)) {
                return true;
            }
            this.i.a(Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), false);
            return true;
        } else if (!str.matches("^#[0-9a-fA-F]{8}$") || !str2.matches("^#[0-9a-fA-F]{8}$") || !str3.matches("^#[0-9a-fA-F]{8}$") || !str4.matches("^#[0-9a-fA-F]{8}$")) {
            Log.e(f614a, "the string of the input customTrafficColor is error");
            return false;
        } else {
            this.i.a(Color.parseColor(str), Color.parseColor(str2), Color.parseColor(str3), Color.parseColor(str4), true);
            return true;
        }
    }

    public void setCustomTrafficColorEnable(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.g(z);
        }
    }

    public void setDEMEnable(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.h(z);
        }
    }

    public final void setFontSizeLevel(int i2) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.c(i2);
        }
    }

    public void setHeatMapFrameAnimationIndex(int i2) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.d(i2);
        }
    }

    public final void setIndoorEnable(boolean z) {
        if (this.i != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3", null);
            this.o0 = z;
            this.i.D(z);
        }
        OnBaseIndoorMapListener onBaseIndoorMapListener = this.R;
        if (onBaseIndoorMapListener != null && !z) {
            onBaseIndoorMapListener.onBaseIndoorMapMode(false, null);
        }
    }

    public final void setInfoWindowAdapter(InfoWindowAdapter infoWindowAdapter) {
        this.s = infoWindowAdapter;
    }

    public void setLayerClickable(MapLayer mapLayer, boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.a(mapLayer, z);
        }
    }

    public void setMapBackgroundColor(int i2) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.b(i2);
        }
    }

    public void setMapBackgroundImage(BitmapDescriptor bitmapDescriptor) {
        if (this.i != null) {
            if (bitmapDescriptor == null) {
                this.i.j(uic.a("reset", 1));
            } else if (bitmapDescriptor.getBitmap().getByteCount() <= 10240000) {
                Bundle a2 = bitmapDescriptor.a();
                a2.putInt("reset", 0);
                this.i.j(a2);
            }
        }
    }

    public final void setMapLanguage(MapLanguage mapLanguage) {
        setMapLanguage(mapLanguage, MapLanguageRecord.newInstance().getMapLanguage() != mapLanguage);
    }

    public final void setMapStatus(MapStatusUpdate mapStatusUpdate) {
        if (mapStatusUpdate != null) {
            s a2 = a(mapStatusUpdate);
            com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
            if (bVar != null) {
                mapStatusReason |= 256;
                bVar.a(a2);
                OnMapStatusChangeListener onMapStatusChangeListener = this.t;
                if (onMapStatusChangeListener != null) {
                    onMapStatusChangeListener.onMapStatusChange(getMapStatus());
                }
            }
        }
    }

    public final void setMapStatusLimits(LatLngBounds latLngBounds) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.a(latLngBounds);
            setMapStatus(MapStatusUpdateFactory.newLatLngBounds(latLngBounds));
        }
    }

    public final void setMapType(int i2) {
        if (this.i != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(ExifInterface.GPS_DIRECTION_TRUE, Integer.valueOf(i2));
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "M", "4", hashMap);
            if (i2 == 1) {
                this.i.x(false);
                this.i.H(this.m0);
                this.i.E(this.n0);
                this.i.e(true);
                this.i.D(this.o0);
            } else if (i2 == 2) {
                this.i.x(true);
                this.i.H(this.m0);
                this.i.E(this.n0);
                this.i.e(true);
            } else if (i2 == 3) {
                if (this.i.U()) {
                    this.i.H(false);
                }
                if (this.i.G()) {
                    this.i.E(false);
                }
                this.i.e(false);
                this.i.D(false);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.a a2 = com.baidu.mapsdkplatform.comapi.commonutils.a.a();
                a2.a("BasicMap setMapType type = " + i2);
            }
        }
    }

    public final void setMaxAndMinZoomLevel(float f2, float f3) {
        com.baidu.mapsdkplatform.comapi.map.b bVar;
        if (f2 <= 22.0f && f3 >= 4.0f && f2 >= f3 && (bVar = this.i) != null) {
            bVar.a(f2, f3);
        }
    }

    @Deprecated
    public final void setMyLocationConfigeration(MyLocationConfiguration myLocationConfiguration) {
        setMyLocationConfiguration(myLocationConfiguration);
    }

    public final void setMyLocationConfiguration(MyLocationConfiguration myLocationConfiguration) {
        OnLocationModeChangeListener onLocationModeChangeListener;
        this.g0 = myLocationConfiguration;
        a(this.f0, myLocationConfiguration);
        a(this.g0);
        if (myLocationConfiguration != null && isMyLocationEnabled() && (onLocationModeChangeListener = this.h0) != null) {
            onLocationModeChangeListener.onLocationModeChange(myLocationConfiguration.locationMode);
        }
    }

    public final void setMyLocationData(MyLocationData myLocationData) {
        this.f0 = myLocationData;
        if (this.g0 == null) {
            this.g0 = new MyLocationConfiguration(MyLocationConfiguration.LocationMode.NORMAL, false, null);
        }
        a(myLocationData, this.g0);
    }

    public final void setMyLocationEnabled(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.q(z);
        }
    }

    public final void setOn3DBuildingListener(Building3DListener building3DListener) {
        this.O = building3DListener;
    }

    public final void setOnArcClickListener(OnArcClickListener onArcClickListener) {
        if (onArcClickListener != null) {
            this.K.add(onArcClickListener);
        }
    }

    public final void setOnBaseIndoorMapListener(OnBaseIndoorMapListener onBaseIndoorMapListener) {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.2", null);
        this.R = onBaseIndoorMapListener;
    }

    public final void setOnCircleClickListener(OnCircleClickListener onCircleClickListener) {
        if (onCircleClickListener != null) {
            this.G.add(onCircleClickListener);
        }
    }

    public final void setOnGroundOverlayClickListener(OnGroundOverlayClickListener onGroundOverlayClickListener) {
        if (onGroundOverlayClickListener != null) {
            this.I.add(onGroundOverlayClickListener);
        }
    }

    public void setOnHeatMapDrawFrameCallBack(OnHeatMapDrawFrameCallBack onHeatMapDrawFrameCallBack) {
        this.T = onHeatMapDrawFrameCallBack;
    }

    public final void setOnLocationModeChangeListener(OnLocationModeChangeListener onLocationModeChangeListener) {
        this.h0 = onLocationModeChangeListener;
    }

    public final void setOnMapClickListener(OnMapClickListener onMapClickListener) {
        this.w = onMapClickListener;
    }

    public final void setOnMapDoubleClickListener(OnMapDoubleClickListener onMapDoubleClickListener) {
        this.A = onMapDoubleClickListener;
    }

    public final void setOnMapDrawFrameCallback(OnMapDrawFrameCallback onMapDrawFrameCallback) {
        this.Q = onMapDrawFrameCallback;
    }

    public final void setOnMapGestureListener(onMapGestureListener onmapgesturelistener) {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "GD", "0", null);
        this.v = onmapgesturelistener;
    }

    public void setOnMapLoadedCallback(OnMapLoadedCallback onMapLoadedCallback) {
        this.x = onMapLoadedCallback;
    }

    public final void setOnMapLongClickListener(OnMapLongClickListener onMapLongClickListener) {
        this.B = onMapLongClickListener;
    }

    public void setOnMapRenderCallbadk(OnMapRenderCallback onMapRenderCallback) {
        this.z = onMapRenderCallback;
    }

    public final void setOnMapRenderValidDataListener(OnMapRenderValidDataListener onMapRenderValidDataListener) {
        this.S = onMapRenderValidDataListener;
    }

    public final void setOnMapStatusChangeListener(OnMapStatusChangeListener onMapStatusChangeListener) {
        this.t = onMapStatusChangeListener;
    }

    public void setOnMapTileLoadedCallback(OnMapTileLoadedCallback onMapTileLoadedCallback) {
        this.y = onMapTileLoadedCallback;
    }

    public final void setOnMapTouchListener(OnMapTouchListener onMapTouchListener) {
        this.u = onMapTouchListener;
    }

    public final void setOnMarkerClickListener(OnMarkerClickListener onMarkerClickListener) {
        if (onMarkerClickListener != null && !this.C.contains(onMarkerClickListener)) {
            this.C.add(onMarkerClickListener);
        }
    }

    public final void setOnMarkerDragListener(OnMarkerDragListener onMarkerDragListener) {
        this.L = onMarkerDragListener;
    }

    public final void setOnMarkerWithBaseUIClickListener(OnMarkerWithBaseUIClickListener onMarkerWithBaseUIClickListener) {
        if (onMarkerWithBaseUIClickListener != null && !this.D.contains(onMarkerWithBaseUIClickListener)) {
            this.D.add(onMarkerWithBaseUIClickListener);
        }
    }

    public final void setOnMultiPointClickListener(OnMultiPointClickListener onMultiPointClickListener) {
        if (onMultiPointClickListener != null) {
            this.F.add(onMultiPointClickListener);
        }
    }

    public final void setOnMyLocationClickListener(OnMyLocationClickListener onMyLocationClickListener) {
        this.M = onMyLocationClickListener;
    }

    public final void setOnPolygonClickListener(OnPolygonClickListener onPolygonClickListener) {
        if (onPolygonClickListener != null) {
            this.H.add(onPolygonClickListener);
        }
    }

    public final void setOnPolylineClickListener(OnPolylineClickListener onPolylineClickListener) {
        if (onPolylineClickListener != null) {
            this.E.add(onPolylineClickListener);
        }
    }

    public final void setOnSynchronizationListener(OnSynchronizationListener onSynchronizationListener) {
        this.U = onSynchronizationListener;
    }

    public final void setOnTextClickListener(OnTextClickListener onTextClickListener) {
        if (onTextClickListener != null) {
            this.J.add(onTextClickListener);
        }
    }

    public void setOverlayUnderPoi(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.t(z);
        }
    }

    @Deprecated
    public final void setPadding(int i2, int i3, int i4, int i5) {
        setViewPadding(i2, i3, i4, i5);
    }

    public void setPixelFormatTransparent(boolean z) {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView != null) {
            if (z) {
                mapSurfaceView.setPixelFormatTransparent(true);
            } else {
                mapSurfaceView.setPixelFormatTransparent(false);
            }
        }
    }

    public void setPoiTagEnable(PoiTagType poiTagType, boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.a(poiTagType, z);
        }
    }

    public final void setTrafficEnabled(boolean z) {
        if (this.i != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "1", null);
            this.i.z(z);
        }
    }

    public final void setViewPadding(int i2, int i3, int i4, int i5) {
        MapView mapView;
        if (i2 >= 0 && i3 >= 0 && i4 >= 0 && i5 >= 0 && this.i != null) {
            int i6 = g.b[this.l0.ordinal()];
            if (i6 == 1) {
                TextureMapView textureMapView = this.j0;
                if (textureMapView != null) {
                    float width = ((float) ((textureMapView.getWidth() - i2) - i4)) / ((float) this.j0.getWidth());
                    float height = ((float) ((this.j0.getHeight() - i3) - i5)) / ((float) this.j0.getHeight());
                    com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
                    Point point = this.q0;
                    bVar.a(new Point((int) ((((float) point.x) * width) + ((float) i2)), (int) ((((float) point.y) * height) + ((float) i3))));
                    this.j0.setPadding(i2, i3, i4, i5);
                    this.j0.invalidate();
                }
            } else if (i6 == 2 && (mapView = this.i0) != null) {
                float width2 = ((float) ((mapView.getWidth() - i2) - i4)) / ((float) this.i0.getWidth());
                float height2 = ((float) ((this.i0.getHeight() - i3) - i5)) / ((float) this.i0.getHeight());
                com.baidu.mapsdkplatform.comapi.map.b bVar2 = this.i;
                Point point2 = this.q0;
                bVar2.a(new Point((int) ((((float) point2.x) * width2) + ((float) i2)), (int) ((((float) point2.y) * height2) + ((float) i3))));
                this.i0.setPadding(i2, i3, i4, i5);
                this.i0.invalidate();
            }
        }
    }

    public void showInfoWindow(InfoWindow infoWindow) {
        showInfoWindow(infoWindow, true);
    }

    public void showInfoWindows(List<InfoWindow> list) {
        if (!(list == null || list.isEmpty())) {
            for (InfoWindow infoWindow : list) {
                showInfoWindow(infoWindow, false);
            }
        }
    }

    public final void showMapIndoorPoi(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.E(z);
            this.n0 = z;
        }
    }

    public final void showMapPoi(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.H(z);
            this.m0 = z;
        }
    }

    public void showOperateLayer(boolean z) {
        if (this.i != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "2", null);
            this.i.F(z);
        }
    }

    public void showOperatePoiLayer(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.G(z);
        }
    }

    public boolean showParticleEffectByType(ParticleEffectType particleEffectType) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            return bVar.b(particleEffectType);
        }
        return false;
    }

    public void showSDKLayer() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.W();
        }
    }

    public void showTrafficUGCMap(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.I(z);
        }
    }

    public final void snapshot(SnapshotReadyCallback snapshotReadyCallback) {
        MapSurfaceView mapSurfaceView;
        this.N = snapshotReadyCallback;
        int i2 = g.b[this.l0.ordinal()];
        if (i2 == 1) {
            MapTextureView mapTextureView = this.g;
            if (mapTextureView != null && mapTextureView.getController() != null) {
                this.g.doCaptureMapView(new b(), new Rect(0, 0, this.g.getController().getScreenWidth(), this.g.getController().getScreenHeight()), Bitmap.Config.ARGB_8888);
                this.g.requestRender();
            }
        } else if (i2 == 2 && (mapSurfaceView = this.f) != null && mapSurfaceView.getController() != null) {
            this.f.doCaptureMapView(new c(), new Rect(0, 0, this.f.getController().getScreenWidth(), this.f.getController().getScreenHeight()), Bitmap.Config.ARGB_8888);
            this.f.requestRender();
        }
    }

    public final void snapshotScope(Rect rect, SnapshotReadyCallback snapshotReadyCallback) {
        MapSurfaceView mapSurfaceView;
        if (this.i != null) {
            this.N = snapshotReadyCallback;
            int i2 = g.b[this.l0.ordinal()];
            if (i2 == 1) {
                MapTextureView mapTextureView = this.g;
                if (mapTextureView != null) {
                    mapTextureView.doCaptureMapView(new d(), rect, Bitmap.Config.ARGB_8888);
                    this.g.requestRender();
                }
            } else if (i2 == 2 && (mapSurfaceView = this.f) != null) {
                mapSurfaceView.doCaptureMapView(new e(), rect, Bitmap.Config.ARGB_8888);
                this.f.requestRender();
            }
        }
    }

    public void startHeatMapFrameAnimation() {
        if (this.i != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "H", "1", null);
            this.i.X();
        }
    }

    public void stopHeatMapFrameAnimation() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.Y();
        }
    }

    public MapBaseIndoorMapInfo.SwitchFloorError switchBaseIndoorMapFloor(String str, String str2) {
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError = MapBaseIndoorMapInfo.SwitchFloorError.FLOOR_INFO_ERROR;
            hashMap.put(ExifInterface.LATITUDE_SOUTH, switchFloorError.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", hashMap);
            return switchFloorError;
        }
        MapBaseIndoorMapInfo focusedBaseIndoorMapInfo = getFocusedBaseIndoorMapInfo();
        if (focusedBaseIndoorMapInfo == null) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError2 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_ERROR;
            hashMap.put(ExifInterface.LATITUDE_SOUTH, switchFloorError2.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", hashMap);
            return switchFloorError2;
        } else if (!str2.equals(focusedBaseIndoorMapInfo.f661a)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError3 = MapBaseIndoorMapInfo.SwitchFloorError.FOCUSED_ID_ERROR;
            hashMap.put(ExifInterface.LATITUDE_SOUTH, switchFloorError3.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", hashMap);
            return switchFloorError3;
        } else {
            ArrayList<String> floors = focusedBaseIndoorMapInfo.getFloors();
            if (floors == null || !floors.contains(str)) {
                MapBaseIndoorMapInfo.SwitchFloorError switchFloorError4 = MapBaseIndoorMapInfo.SwitchFloorError.FLOOR_OVERLFLOW;
                hashMap.put(ExifInterface.LATITUDE_SOUTH, switchFloorError4.name());
                SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", hashMap);
                return switchFloorError4;
            }
            com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
            if (bVar == null || !bVar.b(str, str2)) {
                MapBaseIndoorMapInfo.SwitchFloorError switchFloorError5 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_ERROR;
                hashMap.put(ExifInterface.LATITUDE_SOUTH, switchFloorError5.name());
                SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", hashMap);
                return switchFloorError5;
            }
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError6 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_OK;
            hashMap.put(ExifInterface.LATITUDE_SOUTH, switchFloorError6.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", hashMap);
            return switchFloorError6;
        }
    }

    public void switchLayerOrder(MapLayer mapLayer, MapLayer mapLayer2) {
        if (this.i != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", TrackHelper.VALUE_SOURCE_QQ_0, null);
            if ((this.i.a(mapLayer, mapLayer2) && mapLayer == MapLayer.BM_LAYER_OVERLAY && mapLayer2 == MapLayer.MAP_LAYER_OVERLAY) || (mapLayer == MapLayer.MAP_LAYER_OVERLAY && mapLayer2 == MapLayer.BM_LAYER_OVERLAY)) {
                boolean z = !this.s0;
                this.s0 = z;
                this.i.w(z);
            }
        }
    }

    public boolean switchOverlayLayerAndNavigationLayer(boolean z) {
        if (this.i == null) {
            return false;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "4", null);
        return this.i.J(z);
    }

    public void updateBaseLayers() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null && bVar.L()) {
            this.i.Z();
        }
    }

    public void updateHeatMap(HeatMap heatMap) {
        if (heatMap != null && this.i != null) {
            this.Z.lock();
            try {
                this.X = heatMap;
                heatMap.C = this;
                this.i.k(heatMap.toBundle());
            } finally {
                this.Z.unlock();
            }
        }
    }

    private synchronized void c() {
        if (OverlayUtil.isOverlayUpgrade()) {
            if (this.j == null) {
                r rVar = this.l0;
                r rVar2 = r.GLSurfaceView;
                if (rVar != rVar2 || this.f != null) {
                    r rVar3 = r.TextureView;
                    if (rVar != rVar3 || this.g != null) {
                        if (this.i != null) {
                            BmLayer bmLayer = new BmLayer(true);
                            this.j = bmLayer;
                            bmLayer.setLayerTag("DefaultBmLayer");
                            r rVar4 = this.l0;
                            if (rVar4 == rVar2) {
                                this.f.addBmLayer(this.j);
                            } else if (rVar4 == rVar3) {
                                this.g.addBmLayer(this.j);
                            }
                            this.i.a(this.j);
                            this.j.a(new p());
                            this.p = new a();
                        }
                    }
                }
            }
        }
    }

    private void e() {
        if (getMapLanguage() == MapLanguage.ENGLISH) {
            Context cachedContext = JNIInitializer.getCachedContext();
            if (cachedContext != null && this.i != null) {
                this.i.a(eq.a(cachedContext.getFilesDir().getAbsolutePath(), "/cfg/a/mode_1/englishmap.sty"), "");
                AppBaseMap i2 = this.i.i();
                if (i2 != null) {
                    i2.setCustomStyleEnable(true);
                    return;
                }
                return;
            }
            return;
        }
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null && !bVar.v()) {
            this.i.r(false);
        }
    }

    public void d() {
        this.r0 = true;
        com.baidu.mapsdkplatform.comapi.map.z.c cVar = this.t0;
        if (cVar != null) {
            cVar.e();
            this.t0 = null;
        }
        NetworkUtil.unregisterNetworkCallback();
        NetworkUtil.setNetworkUpdate2MapListener(null);
        hideInfoWindow();
        BmLayer bmLayer = this.j;
        if (bmLayer != null) {
            try {
                bmLayer.close();
            } catch (Exception unused) {
                Log.i("BmLayer", "BmLayer close failed");
            }
            this.j = null;
        }
    }

    public final void setMapLanguage(MapLanguage mapLanguage, boolean z) {
        TextureMapView textureMapView;
        MapTextureView mapTextureView;
        MapView mapView;
        MapSurfaceView mapSurfaceView;
        MapLanguage mapLanguage2 = MapLanguage.ENGLISH;
        boolean z2 = true;
        if (mapLanguage == mapLanguage2 && !PermissionUtils.getInstance().isEnglishMapAuthorized()) {
            Log.e("baidumapsdk", " No advanced permission to set English map");
            if (MapLanguageRecord.newInstance().getMapLanguage() == mapLanguage2) {
                if (PermissionUtils.getInstance().getAdvancedPermission() != -1 && !PermissionUtils.getInstance().isEnglishMapAuthorized()) {
                    this.i.a(mapLanguage2.ordinal(), true);
                    setMapLanguage(MapLanguage.CHINESE, true);
                    MapLanguageRecord.newInstance().clearMapLanguage();
                    return;
                } else if (PermissionUtils.getInstance().getAdvancedPermission() == -1) {
                    MapSDKAdvancedPermission.getInstance().addListener(this);
                }
            }
        }
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.a(mapLanguage.ordinal(), z);
            if (mapLanguage == mapLanguage2) {
                z2 = false;
            }
            showOperatePoiLayer(z2);
            r rVar = this.l0;
            if (rVar == r.GLSurfaceView && (mapView = this.i0) != null && (mapSurfaceView = this.f) != null) {
                mapView.updateScaleUI(mapSurfaceView.getZoomLevel());
            } else if (!(rVar != r.TextureView || (textureMapView = this.j0) == null || (mapTextureView = this.g) == null)) {
                textureMapView.updateScaleUI(mapTextureView.getZoomLevel());
            }
            MapLanguageRecord.newInstance().setMapLanguage(mapLanguage);
        }
        e();
    }

    public void showInfoWindow(InfoWindow infoWindow, boolean z) {
        boolean z2;
        MarkerOptions markerOptions;
        MapView mapView;
        Set<InfoWindow> keySet = this.d0.keySet();
        if (infoWindow != null && !keySet.contains(infoWindow) && !this.r0) {
            if (z) {
                hideInfoWindow();
            }
            infoWindow.i = this.r;
            View view = infoWindow.c;
            if (view == null || !infoWindow.n) {
                z2 = true;
            } else {
                view.destroyDrawingCache();
                MapViewLayoutParams build = new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(infoWindow.d).yOffset(infoWindow.j).build();
                int i2 = g.b[this.l0.ordinal()];
                if (i2 == 1) {
                    TextureMapView textureMapView = this.j0;
                    if (textureMapView != null) {
                        textureMapView.addView(view, build);
                    }
                } else if (i2 == 2 && (mapView = this.i0) != null) {
                    mapView.addView(view, build);
                }
                z2 = false;
            }
            BitmapDescriptor a2 = a(infoWindow);
            if (a2 != null) {
                if (!infoWindow.e) {
                    markerOptions = new MarkerOptions().perspective(false).icon(a2).position(infoWindow.d).zIndex(Integer.MAX_VALUE).yOffset(infoWindow.j).infoWindow(infoWindow);
                } else {
                    markerOptions = new MarkerOptions().perspective(false).icon(a2).position(infoWindow.d).fixedScreenPosition(new Point(infoWindow.f, infoWindow.g)).zIndex(Integer.MAX_VALUE).yOffset(infoWindow.j).infoWindow(infoWindow);
                }
                Overlay overlay = markerOptions.getOverlay();
                overlay.listener = this.o;
                if (!infoWindow.e) {
                    overlay.type = com.baidu.mapsdkplatform.comapi.map.d.b;
                }
                overlay.c = 32767;
                Bundle bundle = new Bundle();
                overlay.a(bundle);
                if (infoWindow.c != null) {
                    bundle.putInt("draw_with_view", 1);
                } else {
                    bundle.putInt("draw_with_view", 0);
                }
                Marker marker = (Marker) overlay;
                if (this.i != null && z2 && !this.r0) {
                    if (OverlayUtil.isOverlayUpgrade()) {
                        a(marker);
                    } else {
                        this.i.d(bundle);
                    }
                    this.k.add(overlay);
                }
                marker.Q = this.r;
                this.c0.put(marker.f690a, infoWindow);
                this.d0.put(infoWindow, marker);
                this.n.add(infoWindow);
            }
        }
    }

    private void b() {
        this.r0 = false;
        this.k = new CopyOnWriteArrayList();
        this.l = new CopyOnWriteArrayList();
        this.m = new CopyOnWriteArrayList();
        this.P = new CopyOnWriteArrayList<>();
        this.c0 = new ConcurrentHashMap();
        this.d0 = new ConcurrentHashMap();
        this.n = new CopyOnWriteArrayList();
        this.q0 = new Point((int) (SysOSUtil.getDensity() * 40.0f), (int) (SysOSUtil.getDensity() * 40.0f));
        h hVar = new h();
        this.V = hVar;
        NetworkUtil.setNetworkUpdate2MapListener(hVar);
        this.e = new UiSettings(this.i);
        this.q = new i();
        this.o = new j();
        this.r = new k();
        this.i.a(new l());
        this.i.a(new m());
        this.i.a(new n());
        this.i.a(new o());
        this.m0 = this.i.U();
        this.n0 = this.i.G();
    }

    /* loaded from: classes.dex */
    public class i implements HexagonMap.b {
        public i() {
        }

        @Override // com.baidu.mapapi.map.HexagonMap.b
        public void a(HexagonMap hexagonMap) {
            if (BaiduMap.this.i != null && hexagonMap != null) {
                BaiduMap.this.a0.lock();
                if (BaiduMap.this.Y != null && hexagonMap == BaiduMap.this.Y) {
                    BaiduMap.this.i.f();
                    BaiduMap.this.Y = null;
                    BaiduMap.this.i.n(false);
                }
                BaiduMap.this.a0.unlock();
            }
        }

        @Override // com.baidu.mapapi.map.HexagonMap.b
        public void a(HexagonMap hexagonMap, boolean z) {
            if (BaiduMap.this.i != null && hexagonMap != null) {
                BaiduMap.this.a0.lock();
                BaiduMap.this.i.o(z);
                BaiduMap.this.a0.unlock();
            }
        }
    }

    public final void animateMapStatus(MapStatusUpdate mapStatusUpdate) {
        animateMapStatus(mapStatusUpdate, 300);
    }

    public void setCustomTrafficColor(int i2, int i3, int i4, int i5) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar != null) {
            bVar.a(i2, i3, i4, i5);
        }
    }

    private Overlay a(Overlay overlay) {
        if (overlay == null || this.r0 || this.j == null || this.i == null) {
            return null;
        }
        this.k.add(overlay);
        overlay.setBmLayer(this.j);
        BmDrawItem drawItem = overlay.toDrawItem();
        this.j.a(drawItem, drawItem.b());
        this.j.b();
        return overlay;
    }

    /* access modifiers changed from: private */
    public void c(Overlay overlay) {
        BmLayer bmLayer;
        BmDrawItem bmDrawItem;
        if (overlay != null && !this.r0 && (bmLayer = this.j) != null && (bmDrawItem = overlay.mDrawItem) != null) {
            bmLayer.a(bmDrawItem);
            try {
                bmDrawItem.close();
            } catch (Exception unused) {
                Log.e("DrawItem", "DrawItem close failed");
            }
            BmDrawItem drawItem = overlay.toDrawItem();
            this.j.a(drawItem, drawItem.b());
            this.j.b();
        }
    }

    private s a(MapStatusUpdate mapStatusUpdate) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return null;
        }
        s y = bVar.y();
        MapStatus a2 = mapStatusUpdate.a(this.i, getMapStatus());
        if (a2 == null) {
            return null;
        }
        return a2.b(y);
    }

    public void hideInfoWindow(InfoWindow infoWindow) {
        MapView mapView;
        Set<InfoWindow> keySet = this.d0.keySet();
        if (infoWindow != null && !keySet.isEmpty() && keySet.contains(infoWindow)) {
            View view = infoWindow.c;
            if (view != null) {
                int i2 = g.b[this.l0.ordinal()];
                if (i2 == 1) {
                    TextureMapView textureMapView = this.j0;
                    if (textureMapView != null) {
                        textureMapView.removeView(view);
                    }
                } else if (i2 == 2 && (mapView = this.i0) != null) {
                    mapView.removeView(view);
                }
            }
            Marker marker = this.d0.get(infoWindow);
            if (marker != null) {
                marker.remove();
                this.c0.remove(marker.f690a);
            }
            this.d0.remove(infoWindow);
            this.n.remove(infoWindow);
        }
    }

    private final void a(MyLocationConfiguration myLocationConfiguration) {
        com.baidu.mapsdkplatform.comapi.map.b bVar;
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        com.baidu.mapsdkplatform.comapi.map.b bVar2 = this.i;
        if (bVar2 != null) {
            bVar2.g();
        }
        ArrayList arrayList = new ArrayList();
        if (myLocationConfiguration.isEnableCustom()) {
            if (!(myLocationConfiguration.getArrow() == null || (bitmap3 = myLocationConfiguration.getArrow().getBitmap()) == null || bitmap3.isRecycled())) {
                OverlayLocationData overlayLocationData = new OverlayLocationData();
                overlayLocationData.setImage(bitmap3);
                overlayLocationData.setImgHeight(bitmap3.getHeight());
                overlayLocationData.setImgWidth(bitmap3.getWidth());
                overlayLocationData.setImgType("arrowicon");
                overlayLocationData.setImgName("arrowicon_" + bitmap3.hashCode());
                overlayLocationData.setArrowSize(myLocationConfiguration.getArrowSize());
                overlayLocationData.setRotation(1);
                arrayList.add(overlayLocationData);
            }
            if (!(myLocationConfiguration.getCustomMarker() == null || (bitmap2 = myLocationConfiguration.getCustomMarker().getBitmap()) == null || bitmap2.isRecycled())) {
                OverlayLocationData overlayLocationData2 = new OverlayLocationData();
                overlayLocationData2.setImage(bitmap2);
                overlayLocationData2.setImgHeight(bitmap2.getHeight());
                overlayLocationData2.setImgWidth(bitmap2.getWidth());
                overlayLocationData2.setImgType("icon");
                overlayLocationData2.setImgName("icon_" + bitmap2.hashCode());
                overlayLocationData2.setMarkerSize(myLocationConfiguration.getMarkerSize());
                overlayLocationData2.setRotation(myLocationConfiguration.isEnableRotation() ? 1 : 0);
                overlayLocationData2.setAnimation(myLocationConfiguration.isNeedAnimation() ? 1 : 0);
                arrayList.add(overlayLocationData2);
            }
            if (myLocationConfiguration.getGifMarker() != null) {
                OverlayLocationData overlayLocationData3 = new OverlayLocationData();
                overlayLocationData3.setImgType("gificon");
                overlayLocationData3.setImgName("gificon");
                overlayLocationData3.setGIFImgPath(myLocationConfiguration.getGifMarker());
                overlayLocationData3.setMarkerSize(myLocationConfiguration.getMarkerSize());
                overlayLocationData3.setRotation(myLocationConfiguration.isEnableRotation() ? 1 : 0);
                overlayLocationData3.setAnimation(myLocationConfiguration.isNeedAnimation() ? 1 : 0);
                arrayList.add(overlayLocationData3);
            }
        } else if (!(myLocationConfiguration.getCustomMarker() == null || (bitmap = myLocationConfiguration.getCustomMarker().getBitmap()) == null || bitmap.isRecycled())) {
            OverlayLocationData overlayLocationData4 = new OverlayLocationData();
            overlayLocationData4.setImage(bitmap);
            overlayLocationData4.setImgHeight(bitmap.getHeight());
            overlayLocationData4.setImgWidth(bitmap.getWidth());
            overlayLocationData4.setImgName("icon");
            overlayLocationData4.setRotation(myLocationConfiguration.enableDirection ? 1 : 0);
            arrayList.add(overlayLocationData4);
        }
        if (arrayList.size() > 0 && (bVar = this.i) != null) {
            bVar.a(arrayList);
        }
    }

    public BaiduMap(Context context, MapSurfaceView mapSurfaceView, q qVar) {
        this.f = mapSurfaceView;
        com.baidu.mapsdkplatform.comapi.map.b bVar = new com.baidu.mapsdkplatform.comapi.map.b(context, mapSurfaceView, qVar, (String) null, 0);
        this.i = bVar;
        mapSurfaceView.setBaseMap(bVar);
        r rVar = r.GLSurfaceView;
        this.l0 = rVar;
        this.h = new NaviMapExpand(bVar, rVar, this.i0, mapSurfaceView, null, this.g);
        b();
    }

    private void b(Overlay overlay) {
        BmLayer bmLayer;
        BmDrawItem bmDrawItem;
        if (overlay != null && !this.r0 && (bmLayer = this.j) != null && (bmDrawItem = overlay.mDrawItem) != null) {
            bmLayer.a(bmDrawItem);
            this.j.b();
            try {
                bmDrawItem.close();
            } catch (Exception unused) {
                Log.e("DrawItem", "DrawItem close failed");
            }
        }
    }

    /* access modifiers changed from: private */
    public void b(InfoWindow infoWindow) {
        boolean z;
        Marker marker;
        MapView mapView;
        if (infoWindow != null && !this.r0) {
            Set<InfoWindow> keySet = this.d0.keySet();
            if (keySet.isEmpty() || !keySet.contains(infoWindow)) {
                showInfoWindow(infoWindow, false);
                return;
            }
            View view = infoWindow.c;
            if (view != null && infoWindow.n) {
                view.destroyDrawingCache();
                MapViewLayoutParams build = new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(infoWindow.d).yOffset(infoWindow.j).build();
                int i2 = g.b[this.l0.ordinal()];
                if (i2 == 1) {
                    TextureMapView textureMapView = this.j0;
                    if (textureMapView != null) {
                        textureMapView.addView(view, build);
                        view.setLayoutParams(build);
                    }
                } else if (i2 == 2 && (mapView = this.i0) != null) {
                    mapView.addView(view, build);
                }
                if (infoWindow.m) {
                    z = false;
                    BitmapDescriptor a2 = a(infoWindow);
                    marker = this.d0.get(infoWindow);
                    if (marker != null && this.i != null && z && !this.r0) {
                        if (OverlayUtil.isOverlayUpgrade()) {
                            marker.setPosition(infoWindow.d);
                            marker.setYOffset(infoWindow.j);
                            marker.setIcon(a2);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        if (infoWindow.b != null) {
                            marker.type = com.baidu.mapsdkplatform.comapi.map.d.b;
                            marker.h = a2;
                            if (infoWindow.c != null) {
                                bundle.putInt("draw_with_view", 1);
                            } else {
                                bundle.putInt("draw_with_view", 0);
                            }
                        }
                        marker.g = infoWindow.d;
                        marker.t = infoWindow.j;
                        marker.a(bundle);
                        this.i.l(bundle);
                        return;
                    }
                    return;
                }
            }
            z = true;
            BitmapDescriptor a2 = a(infoWindow);
            marker = this.d0.get(infoWindow);
            if (marker != null) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class p implements com.baidu.platform.comapi.bmsdk.c {
        public p() {
        }

        @Override // com.baidu.platform.comapi.bmsdk.c
        public void a(BmDrawItem bmDrawItem) {
            InfoWindow.OnInfoWindowClickListener onInfoWindowClickListener;
            if (bmDrawItem instanceof BmArc) {
                BmArc bmArc = (BmArc) bmDrawItem;
                Iterator it = BaiduMap.this.K.iterator();
                while (it.hasNext()) {
                    ((OnArcClickListener) it.next()).onArcClick(bmArc.c());
                }
            } else if (bmDrawItem instanceof BmBaseLine) {
                BmBaseLine bmBaseLine = (BmBaseLine) bmDrawItem;
                Iterator it2 = BaiduMap.this.E.iterator();
                while (it2.hasNext()) {
                    ((OnPolylineClickListener) it2.next()).onPolylineClick(bmBaseLine.d());
                }
            } else if (bmDrawItem instanceof BmCircle) {
                BmCircle bmCircle = (BmCircle) bmDrawItem;
                bmCircle.e().q = (int) bmCircle.a();
                Iterator it3 = BaiduMap.this.G.iterator();
                while (it3.hasNext()) {
                    ((OnCircleClickListener) it3.next()).onCircleClick(bmCircle.e());
                }
            } else if (bmDrawItem instanceof BmPolygon) {
                BmPolygon bmPolygon = (BmPolygon) bmDrawItem;
                bmPolygon.d().w = (int) bmPolygon.a();
                Iterator it4 = BaiduMap.this.H.iterator();
                while (it4.hasNext()) {
                    ((OnPolygonClickListener) it4.next()).onPolygonClick(bmPolygon.d());
                }
            } else if (bmDrawItem instanceof BmIconMarker) {
                BmIconMarker bmIconMarker = (BmIconMarker) bmDrawItem;
                String name = bmIconMarker.getName();
                Set<String> keySet = BaiduMap.this.c0.keySet();
                if (keySet.isEmpty() || !keySet.contains(name)) {
                    Iterator it5 = BaiduMap.this.C.iterator();
                    while (it5.hasNext()) {
                        ((OnMarkerClickListener) it5.next()).onMarkerClick(bmIconMarker.d());
                    }
                    Iterator it6 = BaiduMap.this.D.iterator();
                    while (it6.hasNext()) {
                        ((OnMarkerWithBaseUIClickListener) it6.next()).onMarkerClick(bmIconMarker.d());
                    }
                    return;
                }
                for (String str : keySet) {
                    if (str != null && str.equals(name)) {
                        InfoWindow infoWindow = (InfoWindow) BaiduMap.this.c0.get(str);
                        if (!(infoWindow == null || (onInfoWindowClickListener = infoWindow.h) == null)) {
                            onInfoWindowClickListener.onInfoWindowClick();
                            return;
                        }
                        return;
                    }
                }
            } else if (bmDrawItem instanceof BmTextMarker) {
                BmTextMarker bmTextMarker = (BmTextMarker) bmDrawItem;
                Iterator it7 = BaiduMap.this.J.iterator();
                while (it7.hasNext()) {
                    ((OnTextClickListener) it7.next()).onTextClick(bmTextMarker.d());
                }
            } else if (bmDrawItem instanceof BmGround) {
                BmGround bmGround = (BmGround) bmDrawItem;
                Iterator it8 = BaiduMap.this.I.iterator();
                while (it8.hasNext()) {
                    ((OnGroundOverlayClickListener) it8.next()).onGroundOverlayClick(bmGround.c());
                }
            } else if (bmDrawItem instanceof BmPrism) {
                BmPrism bmPrism = (BmPrism) bmDrawItem;
            } else if (bmDrawItem instanceof BmMultiPoint) {
                BmMultiPoint bmMultiPoint = (BmMultiPoint) bmDrawItem;
                int d = bmMultiPoint.d();
                MultiPoint e = bmMultiPoint.e();
                if (e != null) {
                    Iterator it9 = BaiduMap.this.F.iterator();
                    while (it9.hasNext()) {
                        ((OnMultiPointClickListener) it9.next()).onMultiPointClick(bmMultiPoint.e(), e.getMultiPointItem(d));
                    }
                }
            }
        }

        @Override // com.baidu.platform.comapi.bmsdk.c
        public void a(BmDrawItem bmDrawItem, BmBaseUI bmBaseUI) {
            if (bmDrawItem instanceof BmIconMarker) {
                BmIconMarker bmIconMarker = (BmIconMarker) bmDrawItem;
                Iterator it = BaiduMap.this.D.iterator();
                while (it.hasNext()) {
                    OnMarkerWithBaseUIClickListener onMarkerWithBaseUIClickListener = (OnMarkerWithBaseUIClickListener) it.next();
                    if (!(bmIconMarker.d() == null || bmBaseUI == null || bmBaseUI.a() == null)) {
                        onMarkerWithBaseUIClickListener.onMarkerClick(bmIconMarker.d(), bmBaseUI.a());
                    }
                }
                return;
            }
            boolean z = bmDrawItem instanceof Bm3DModel;
        }
    }

    private final void a(MyLocationData myLocationData, MyLocationConfiguration myLocationConfiguration) {
        float f2;
        if (myLocationData != null && myLocationConfiguration != null && isMyLocationEnabled()) {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            LatLng latLng = new LatLng(myLocationData.latitude, myLocationData.longitude);
            GeoPoint ll2mc = CoordUtil.ll2mc(latLng);
            try {
                jSONObject.put("type", 0);
                jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, ll2mc.getLongitudeE6());
                jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, ll2mc.getLatitudeE6());
                jSONObject2.put(StoryBoardUtils.VALUE_RADIUS, (double) ((float) CoordUtil.getMCDistanceByOneLatLngAndRadius(latLng, (int) myLocationData.accuracy)));
                float f3 = myLocationData.direction;
                if (myLocationConfiguration.enableDirection) {
                    f2 = f3 % 360.0f;
                    if (f2 > 180.0f) {
                        f2 -= 360.0f;
                    } else if (f2 < -180.0f) {
                        f2 += 360.0f;
                    }
                } else {
                    f2 = -1001.0f;
                }
                jSONObject2.put(MasterWatermarkJsonReader.BitmapChild.DIRECTION, (double) f2);
                jSONObject2.put("iconarrownor", "NormalLocArrow");
                if (!myLocationConfiguration.isEnableCustom()) {
                    jSONObject2.put("iconarrownorid", 28);
                    jSONObject2.put("iconarrowfocid", 29);
                }
                jSONObject2.put("iconarrowfoc", "FocusLocArrow");
                jSONObject2.put("lineid", myLocationConfiguration.accuracyCircleStrokeColor);
                jSONObject2.put("areaid", myLocationConfiguration.accuracyCircleFillColor);
                jSONObject2.put("width", myLocationConfiguration.width);
                jSONArray.put(jSONObject2);
                if (myLocationConfiguration.locationMode == MyLocationConfiguration.LocationMode.COMPASS) {
                    jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, ll2mc.getLongitudeE6());
                    jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, ll2mc.getLatitudeE6());
                    jSONObject3.put(StoryBoardUtils.VALUE_RADIUS, 0);
                    jSONObject3.put(MasterWatermarkJsonReader.BitmapChild.DIRECTION, 0);
                    jSONObject3.put("iconarrownor", "direction_wheel");
                    jSONObject3.put("iconarrowfoc", "direction_wheel");
                    jSONObject3.put("iconarrownorid", 54);
                    jSONObject3.put("iconarrowfocid", 54);
                    jSONArray.put(jSONObject3);
                }
                jSONObject.put("data", jSONArray);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
            if (bVar != null) {
                bVar.a(jSONObject.toString(), (Bundle) null);
            }
            int i2 = g.f621a[myLocationConfiguration.locationMode.ordinal()];
            if (i2 == 1) {
                animateMapStatus(MapStatusUpdateFactory.newMapStatus(new MapStatus.Builder().rotate(myLocationData.direction).overlook(-45.0f).target(new LatLng(myLocationData.latitude, myLocationData.longitude)).targetScreen(getMapStatus().targetScreen).zoom(getMapStatus().zoom).build()));
            } else if (i2 == 2) {
                animateMapStatus(MapStatusUpdateFactory.newMapStatus(new MapStatus.Builder().target(new LatLng(myLocationData.latitude, myLocationData.longitude)).zoom(getMapStatus().zoom).rotate(getMapStatus().rotate).overlook(getMapStatus().overlook).targetScreen(getMapStatus().targetScreen).build()));
            }
        }
    }

    public void a(HeatMap heatMap) {
        this.Z.lock();
        try {
            HeatMap heatMap2 = this.X;
            if (!(heatMap2 == null || this.i == null || heatMap != heatMap2)) {
                heatMap2.a();
                this.X.c();
                this.X.C = null;
                this.i.e();
                this.X = null;
                this.i.n(false);
            }
        } finally {
            this.Z.unlock();
        }
    }

    private Point a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int i2 = 0;
        int i3 = 0;
        for (String str2 : str.replaceAll("^\\{", "").replaceAll("\\}$", "").split(",")) {
            String[] split = str2.replaceAll("\"", "").split(EventType.EventAssociationExtra.JOINT);
            if ("x".equals(split[0])) {
                i2 = Integer.valueOf(split[1]).intValue();
            }
            if ("y".equals(split[0])) {
                i3 = Integer.valueOf(split[1]).intValue();
            }
        }
        return new Point(i2, i3);
    }

    private BitmapDescriptor a(InfoWindow infoWindow) {
        View view = infoWindow.c;
        if (view == null || !infoWindow.n) {
            return infoWindow.b;
        }
        if (!infoWindow.k) {
            return BitmapDescriptorFactory.fromView(view);
        }
        if (infoWindow.l <= 0) {
            infoWindow.l = SysOSUtil.getDensityDpi();
        }
        return BitmapDescriptorFactory.fromViewWithDpi(infoWindow.c, infoWindow.l);
    }

    public boolean a() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
        if (bVar == null) {
            return false;
        }
        return bVar.c();
    }

    public void a(TileOverlay tileOverlay) {
        this.b0.lock();
        if (tileOverlay != null) {
            try {
                if (this.W == tileOverlay) {
                    tileOverlay.c();
                    tileOverlay.c = null;
                    com.baidu.mapsdkplatform.comapi.map.b bVar = this.i;
                    if (bVar != null) {
                        bVar.V();
                    }
                }
            } finally {
                this.W = null;
                this.b0.unlock();
            }
        }
    }
}
