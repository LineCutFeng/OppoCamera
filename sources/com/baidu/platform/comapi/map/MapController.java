package com.baidu.platform.comapi.map;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.core.text.util.LocalePreferences;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.map.OverlayUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.b0.d;
import com.baidu.platform.comapi.map.c0.c;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comapi.util.i;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.fq;
import com.oplus.aiunit.vision.yn;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import com.oplus.tblplayer.monitor.ErrorCode;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class MapController {
    public static final String ANDROID_SDK_LAYER_TAG = "android_sdk";
    public static final String CITY_AREA_TAG = "cityarea";
    public static final String COMPASS_LAYER_TAG = "compass";
    public static final String DEFAULT_LAYER_TAG = "default";
    public static final String DYNAMIC_MAP_LAYER_TAG = "dynamicmap";
    public static final String FOOTSURFACE_LAYER_TAG = "footsurface";
    public static final String HEATMAP_LAYER_TAG = "heatmap";
    public static final String ITEM_LAYER_TAG = "item";
    public static final String ITSROUTE_LAYER_TAG = "itsroute";
    public static final String LOCAL_LIMIT_MAP_LAYER_TAG = "dynamiclimit";
    public static final String LOCATION_LAYER_TAG = "location";
    public static final int MSG_LONGLINK_CONNECT = 1;
    public static final int MSG_LONGLINK_DISCONNECT = 2;
    public static final String POISON_LAYER_TAG = "poison";
    public static final String POPUP_LAYER_TAG = "popup";
    public static final String RTPOPUP_LAYER_TAG = "rtpopup";
    public static final String RT_POPUP_LAYER_TAG = "rtpopup";
    public static final String SHARELOCATION_BUBBLE = "smshare";
    public static final String STREETPOPUP_LAYER_TAG = "streetpopup";
    public static final String STREETROUTE_LAYER_TAG = "streetroute";

    /* renamed from: a  reason: collision with root package name */
    private static final String f1091a = "MapController";
    private static boolean b = true;
    private static float c = 0.0f;
    private static float d = 0.0f;
    private static boolean e = false;
    private static long f = 0;
    private static List<AppBaseMap> g = new ArrayList();
    public static boolean isCompass = false;
    public static boolean mLocIconOnScreen = true;
    public static boolean m_registered_SENSOR_ORIENTATION;
    private long N;
    SoftReference<MapViewInterface> d0;
    NaviMapViewListener e0;
    private long f0;
    private c h;
    public boolean mHasBmDrawItemDraging;
    public boolean mHasMapObjDraging;
    public boolean mIsMapLoadFinish;
    public boolean mIsMapLoadStart;
    public w mOverlayListener;
    private MapFirstFrameCallback o;
    private Point q;
    private LatLng r;
    private Handler x;
    private boolean i = true;
    private boolean j = true;
    int k = 0;
    private int l = 1;
    private int m = 1;
    private boolean n = false;
    private boolean p = false;
    private boolean s = false;
    private boolean t = false;
    private boolean u = false;
    private AppBaseMap v = null;
    private long w = 0;
    public int nearlyRadius = 20;
    private boolean A = false;
    private boolean B = false;
    private boolean C = false;
    private boolean D = false;
    private a E = new a();
    private boolean F = true;
    private boolean G = false;
    private boolean H = true;
    private boolean I = true;
    private boolean J = false;
    private float K = -1.0f;
    private float L = -1.0f;
    private float M = 0.0f;
    private boolean O = false;
    private boolean P = false;
    private boolean Q = false;
    private boolean R = true;
    private boolean S = true;
    private boolean T = true;
    private boolean U = true;
    public boolean mIsInertialAnimation = true;
    private boolean V = false;
    MapViewListener W = null;
    CaptureMapListener X = null;
    g Y = null;
    y Z = null;
    MapRenderModeChangeListener a0 = null;
    EngineMsgListener b0 = null;
    MapViewSurfaceListener c0 = null;
    public float mMaxZoomLevel = 22.0f;
    public float mMinZoomLevel = 4.0f;
    public boolean mIsMoving = false;
    public boolean mIsAnimating = false;
    private boolean g0 = false;
    private boolean h0 = false;
    private com.baidu.platform.comapi.map.c0.b i0 = new com.baidu.platform.comapi.map.c0.b(this);
    private MapControlMode j0 = MapControlMode.DEFAULT;
    public List<v> mListeners = new CopyOnWriteArrayList();
    private int y = SysOSUtil.getInstance().getScreenWidth();
    private int z = SysOSUtil.getInstance().getScreenHeight();

    /* loaded from: classes.dex */
    public enum HeatMapType {
        CITY(0),
        SCENERY(1),
        CEMETERY(2);
        
        private final int b;

        HeatMapType(int i) {
            this.b = i;
        }

        public int getId() {
            return this.b;
        }
    }

    /* loaded from: classes.dex */
    public enum MapControlMode {
        DEFAULT(1),
        INDOOR(2),
        STREET(3),
        STREET_WAITING(4);
        
        private final int b;

        MapControlMode(int i) {
            this.b = i;
        }
    }

    /* loaded from: classes.dex */
    public interface MapFirstFrameCallback {
        void onFirstFrameDrawing(MapController mapController);
    }

    /* loaded from: classes.dex */
    public enum MapLayerType {
        DEFAULT(1),
        SATELLITE(2),
        INDOOR(3),
        STREET(5);
        
        private final int b;

        MapLayerType(int i) {
            this.b = i;
        }
    }

    /* loaded from: classes.dex */
    public enum MapSceneMode {
        DEFAULT(0),
        POI(1),
        ROUTE(2),
        INTERNAL(3),
        INDOOR(7);
        
        private final int b;

        MapSceneMode(int i) {
            this.b = i;
        }

        public int getMode() {
            return this.b;
        }
    }

    /* loaded from: classes.dex */
    public enum MapStyleMode {
        DEFAULT(1),
        SEARCH_POI(2),
        SEARCH_ROUTE(3),
        NAV_DAY(4),
        NAV_NIGHT(5),
        WALK_DAY(6),
        INTERNAL(7),
        INTERNAL_SPECIAL(8),
        FOOT_PRINT(9);
        
        private final int b;

        MapStyleMode(int i) {
            this.b = i;
        }

        public int getMode() {
            return this.b;
        }
    }

    /* loaded from: classes.dex */
    public enum RecommendPoiScene {
        BASE(0),
        INTERNATIONAL(1);
        
        public int value;

        RecommendPoiScene(int i) {
            this.value = i;
        }
    }

    /* loaded from: classes.dex */
    public enum RecycleMemoryLevel {
        NORMAL(0),
        FULL(1);
        
        private final int b;

        RecycleMemoryLevel(int i) {
            this.b = i;
        }

        public int getLevel() {
            return this.b;
        }
    }

    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f1099a = false;
        float b = 0.0f;
        GeoPoint c;
        com.baidu.platform.comapi.basestruct.Point d;

        public a() {
        }

        public void a() {
            this.f1099a = false;
            this.b = 0.0f;
            this.c = null;
            this.d = null;
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public class b extends i {

        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ MapStatus f1101a;

            public a(MapStatus mapStatus) {
                this.f1101a = mapStatus;
            }

            @Override // java.lang.Runnable
            public void run() {
                GeoPoint geoPoint;
                if (MapController.this.getMapView() == null || MapController.this.getMapView().getProjection() == null) {
                    geoPoint = null;
                } else {
                    geoPoint = MapController.this.d0.get().getProjection().fromPixels((MapController.this.getScreenWidth() / 2) + this.f1101a.winRound.left, (MapController.this.getScreenHeight() / 2) + this.f1101a.winRound.top);
                }
                if (geoPoint != null) {
                    float latitudeE6 = (float) geoPoint.getLatitudeE6();
                    MapController.CleanAfterDBClick(MapController.this.w, (float) geoPoint.getLongitudeE6(), latitudeE6);
                }
                MapController.this.P = false;
            }
        }

        /* renamed from: com.baidu.platform.comapi.map.MapController$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0046b implements Runnable {
            public RunnableC0046b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                s mapStatusInner = MapController.this.getMapStatusInner();
                if (MapController.this.mListeners != null) {
                    for (int i = 0; i < MapController.this.mListeners.size(); i++) {
                        v vVar = MapController.this.mListeners.get(i);
                        if (vVar != null) {
                            vVar.d();
                            MapController.this.O = true;
                            vVar.a(mapStatusInner);
                        }
                    }
                }
            }
        }

        public b() {
            super(Looper.getMainLooper());
        }

        @Override // com.baidu.platform.comapi.util.i
        public void a(Message message) {
            boolean z;
            NaviMapViewListener naviMapViewListener;
            NaviMapViewListener naviMapViewListener2;
            w wVar;
            g gVar;
            CaptureMapListener captureMapListener;
            boolean z2;
            if (message.what == 4000 && (captureMapListener = MapController.this.X) != null) {
                if (message.arg2 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                captureMapListener.onGetCaptureMap(z2);
            }
            if (message.what == 519 && (gVar = MapController.this.Y) != null) {
                gVar.a();
            }
            if (message.what == 65304 && (wVar = MapController.this.mOverlayListener) != null) {
                wVar.a(message.arg2);
            }
            int i = message.what;
            if (i == 39) {
                if (((Long) message.obj).longValue() == MapController.this.w) {
                    int i2 = message.arg1;
                    if (i2 != 2) {
                        if (i2 == 100) {
                            if (MapController.this.P) {
                                SoftReference<MapViewInterface> softReference = MapController.this.d0;
                                if (softReference != null && softReference.get() != null) {
                                    MapTaskManager.getDefaultThreadPool().execute(new a(MapController.this.getMapStatus()));
                                } else {
                                    return;
                                }
                            }
                            if (MapController.this.Q) {
                                MapController.this.Q = false;
                            }
                            MapController.this.B = false;
                            MapController mapController = MapController.this;
                            mapController.mIsMoving = false;
                            mapController.mIsAnimating = false;
                            if (mapController.getMapViewListener() != null) {
                                MapController.this.getMapViewListener().onMapAnimationFinish();
                            }
                            if (MapController.this.isNaviMode() && (naviMapViewListener = MapController.this.e0) != null) {
                                naviMapViewListener.onMapAnimationFinish();
                            }
                            MapController mapController2 = MapController.this;
                            if (mapController2.mListeners != null && mapController2.O) {
                                s mapStatusInner = MapController.this.getMapStatusInner();
                                for (int i3 = 0; i3 < MapController.this.mListeners.size(); i3++) {
                                    v vVar = MapController.this.mListeners.get(i3);
                                    if (vVar != null) {
                                        vVar.a(mapStatusInner);
                                    }
                                }
                            }
                        } else if (i2 == 200) {
                            MapController.this.mIsMoving = false;
                        } else if (i2 != 300) {
                            if (i2 != 400) {
                                MapRenderModeChangeListener mapRenderModeChangeListener = MapController.this.a0;
                                if (mapRenderModeChangeListener != null) {
                                    mapRenderModeChangeListener.onMapRenderModeChange(i2);
                                }
                                if (MapController.this.isNaviMode() && (naviMapViewListener2 = MapController.this.e0) != null) {
                                    naviMapViewListener2.onMapRenderModeChange(message.arg1);
                                }
                            } else {
                                for (int i4 = 0; i4 < MapController.this.mListeners.size(); i4++) {
                                    v vVar2 = MapController.this.mListeners.get(i4);
                                    if (vVar2 != null) {
                                        vVar2.onFirstMapTileLoaded();
                                    }
                                }
                            }
                        } else if (MapController.this.o != null) {
                            MapController.this.o.onFirstFrameDrawing(MapController.this);
                        }
                    } else if (MapController.this.mListeners != null) {
                        for (int i5 = 0; i5 < MapController.this.mListeners.size(); i5++) {
                            v vVar3 = MapController.this.mListeners.get(i5);
                            if (vVar3 != null) {
                                vVar3.b();
                            }
                        }
                        MapController mapController3 = MapController.this;
                        mapController3.mIsMoving = false;
                        mapController3.mIsAnimating = false;
                    } else {
                        return;
                    }
                    MapController mapController4 = MapController.this;
                    if (!mapController4.mIsMapLoadFinish && mapController4.z > 0 && MapController.this.y > 0 && MapController.this.getMapView() != null && MapController.this.getMapView().getProjection() != null && MapController.this.getMapView().getProjection().fromPixels(0, 0) != null) {
                        MapController.this.mIsMapLoadFinish = true;
                        MapTaskManager.postToMainThread(new RunnableC0046b(), 0);
                    }
                    if (MapController.this.mListeners != null) {
                        for (int i6 = 0; i6 < MapController.this.mListeners.size(); i6++) {
                            v vVar4 = MapController.this.mListeners.get(i6);
                            if (vVar4 != null) {
                                vVar4.c();
                            }
                        }
                    }
                } else {
                    return;
                }
            } else if (i == 41) {
                if (((Long) message.obj).longValue() == MapController.this.w) {
                    MapController mapController5 = MapController.this;
                    if (mapController5.mListeners == null) {
                        return;
                    }
                    if (mapController5.mIsMoving || mapController5.mIsAnimating) {
                        s mapStatusInner2 = mapController5.getMapStatusInner();
                        for (int i7 = 0; i7 < MapController.this.mListeners.size(); i7++) {
                            v vVar5 = MapController.this.mListeners.get(i7);
                            if (vVar5 != null) {
                                vVar5.b(mapStatusInner2);
                            }
                        }
                    }
                } else {
                    return;
                }
            } else if (i == 2082) {
                int i8 = message.arg1;
                if (i8 == 1003) {
                    z = true;
                    i8 = 0;
                } else {
                    z = false;
                }
                if (OpenLogUtil.isMapLogEnable()) {
                    com.baidu.mapsdkplatform.comapi.commonutils.a.a().a("onMapRenderValidFrame isValid = " + z + "; errorCode = " + i8);
                }
                if (MapController.this.mListeners != null) {
                    for (int i9 = 0; i9 < MapController.this.mListeners.size(); i9++) {
                        v vVar6 = MapController.this.mListeners.get(i9);
                        if (vVar6 != null) {
                            vVar6.a(z, i8);
                        }
                    }
                }
            }
            if (message.what == 512) {
                int i10 = message.arg1;
                if (MapController.this.getMapViewListener() != null) {
                    MapController.this.getMapViewListener().onClickedPopup(i10);
                }
            }
            if (message.what == 50) {
                if (OpenLogUtil.isMapLogEnable()) {
                    com.baidu.mapsdkplatform.comapi.commonutils.a.a().a("EngineMeassage IndoorMap msg.what = " + message.what + "; msg.arg1 = " + message.arg1);
                }
                MapController mapController6 = MapController.this;
                EngineMsgListener engineMsgListener = mapController6.b0;
                if (engineMsgListener != null) {
                    int i11 = message.arg1;
                    if (i11 == 1) {
                        MapController.this.b0.onEnterIndoorMapMode(mapController6.getFocusedBaseIndoorMapInfo());
                    } else if (i11 == 0) {
                        engineMsgListener.onExitIndoorMapMode();
                    }
                }
                MapController mapController7 = MapController.this;
                if (mapController7.mListeners != null) {
                    IndoorMapInfo focusedBaseIndoorMapInfo = mapController7.getFocusedBaseIndoorMapInfo();
                    for (int i12 = 0; i12 < MapController.this.mListeners.size(); i12++) {
                        v vVar7 = MapController.this.mListeners.get(i12);
                        if (vVar7 != null) {
                            int i13 = message.arg1;
                            if (i13 == 0) {
                                vVar7.a(false);
                                MapController.this.mMaxZoomLevel = 22.0f;
                            } else if (i13 == 1) {
                                if (MapController.this.getMapStatus().level < 18.0f || focusedBaseIndoorMapInfo == null) {
                                    vVar7.a(false);
                                    MapController.this.mMaxZoomLevel = 22.0f;
                                } else {
                                    vVar7.a(true);
                                    MapController.this.mMaxZoomLevel = 22.0f;
                                }
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            if (message.what == 51) {
                MapController.this.setNetStatus(message.arg1);
            }
            if (message.what == 65301) {
                MapController mapController8 = MapController.this;
                if (mapController8.b0 != null) {
                    int i14 = message.arg1;
                    if (i14 == 1) {
                        mapController8.getMapBarData();
                    } else if (i14 == 0) {
                        com.baidu.platform.comapi.util.a.a().a(new a());
                    }
                }
            }
        }
    }

    public MapController() {
        this.x = null;
        this.x = new b();
        b();
    }

    public static native int CleanAfterDBClick(long j, float f2, float f3);

    public static int GetAdaptKeyCode(int i) {
        switch (i) {
            case 19:
                return 17;
            case 20:
                return 19;
            case 21:
                return 16;
            case 22:
                return 18;
            default:
                return 0;
        }
    }

    public static native int MapProc(long j, int i, int i2, int i3, int i4, int i5, double d2, double d3, double d4, double d5);

    public static int getScaleDis(int i) {
        switch (i) {
            case 1:
                return 10000000;
            case 2:
                return 5000000;
            case 3:
                return 2000000;
            case 4:
                return 1000000;
            case 5:
                return ErrorCode.REASON_RD_METADATA;
            case 6:
                return 200000;
            case 7:
                return 100000;
            case 8:
                return 50000;
            case 9:
                return 25000;
            case 10:
                return 20000;
            case 11:
                return 10000;
            case 12:
                return 5000;
            case 13:
                return 2000;
            case 14:
                return 1000;
            case 15:
                return 500;
            case 16:
                return 200;
            case 17:
                return 100;
            case 18:
                return 50;
            case 19:
                return 20;
            case 20:
                return 10;
            case 21:
                return 5;
            case 22:
                return 2;
            default:
                return 0;
        }
    }

    public float GetFZoomToBoundF(Bundle bundle, Bundle bundle2) {
        if (!a()) {
            return 0.0f;
        }
        return this.v.GetFZoomToBoundF(bundle, bundle2);
    }

    public int MapMsgProc(int i, int i2, int i3) {
        return MapMsgProc(i, i2, i3, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d);
    }

    public void SetStyleMode(int i) {
        setMapScene(i);
    }

    public void addOneOverlayItem(Bundle bundle) {
        this.v.addOneOverlayItem(bundle);
    }

    public void addStreetCustomMarker(Bundle bundle, Bitmap bitmap) {
        if (a()) {
            this.v.AddStreetCustomMarker(bundle, bitmap);
        }
    }

    public void animateTo(GeoPoint geoPoint, int i) {
        if (a()) {
            MapStatus mapStatus = getMapStatus();
            mapStatus.centerPtX = geoPoint.getLongitude();
            mapStatus.centerPtY = geoPoint.getLatitude();
            setMapStatusWithAnimation(mapStatus, i);
        }
    }

    public boolean cleanCache(MapLayerType mapLayerType) {
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap == null || !appBaseMap.cleanCache(mapLayerType.b, false)) {
            return false;
        }
        return true;
    }

    public void clearUniversalLayer() {
        if (a()) {
            this.v.clearUniversalLayer();
        }
    }

    public boolean createByDuplicateAppBaseMap(long j) {
        AppBaseMap appBaseMap = new AppBaseMap();
        this.v = appBaseMap;
        if (appBaseMap.CreateByDuplicate(j)) {
            this.h0 = true;
            this.w = this.v.GetId();
            List<AppBaseMap> list = g;
            if (list != null) {
                list.add(this.v);
            }
            return true;
        }
        this.v = null;
        this.w = 0;
        return false;
    }

    public void enablePOIAnimation(boolean z) {
        if (a()) {
            this.v.enablePOIAnimation(z);
        }
    }

    public void forceSetMapScene(int i) {
        this.l = i;
        if (a()) {
            this.v.setMapScene(this.l);
        }
    }

    public boolean forceSetMapThemeScene(int i, int i2, Bundle bundle) {
        this.m = i;
        this.l = i2;
        if (!a()) {
            return false;
        }
        return this.v.setMapThemeScene(i, i2, bundle);
    }

    public float getAdapterZoomUnitsEx() {
        if (!a()) {
            return 0.0f;
        }
        return this.v.GetAdapterZoomUnitsEx();
    }

    public AppBaseMap getBaseMap() {
        return this.v;
    }

    public int getCacheSize(MapLayerType mapLayerType) {
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap == null) {
            return 0;
        }
        return appBaseMap.GetCacheSize(mapLayerType.b);
    }

    public CaptureMapListener getCaptureMapListener() {
        return this.X;
    }

    public String getCityInfoByID(int i) {
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap != null) {
            return appBaseMap.GetCityInfoByID(i);
        }
        return null;
    }

    public MapStatus getCurrentMapStatus() {
        return a(false);
    }

    public float getCurrentZoomLevel() {
        Bundle GetMapStatus;
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap == null || (GetMapStatus = appBaseMap.GetMapStatus(false)) == null) {
            return 4.0f;
        }
        return (float) GetMapStatus.getDouble("level");
    }

    public IndoorMapInfo getFocusedBaseIndoorMapInfo() {
        String[] strArr;
        int[] iArr;
        if (!a()) {
            return null;
        }
        String GetFocusedBaseIndoorMapInfo = this.v.GetFocusedBaseIndoorMapInfo();
        if (!TextUtils.isEmpty(GetFocusedBaseIndoorMapInfo)) {
            try {
                JSONObject jSONObject = new JSONObject(GetFocusedBaseIndoorMapInfo);
                String optString = jSONObject.optString("focusindoorid");
                String optString2 = jSONObject.optString("curfloor");
                int optInt = jSONObject.optInt("idrtype");
                JSONArray optJSONArray = jSONObject.optJSONArray("floorlist");
                if (optJSONArray != null) {
                    strArr = new String[optJSONArray.length()];
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        arrayList.add(optJSONArray.getString(i));
                    }
                    arrayList.toArray(strArr);
                } else {
                    strArr = null;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("floorattribute");
                if (optJSONArray2 != null) {
                    iArr = new int[optJSONArray2.length()];
                    for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                        iArr[i2] = optJSONArray2.optInt(i2);
                    }
                } else {
                    iArr = null;
                }
                return new IndoorMapInfo(optString, optString2, strArr, iArr, optInt, jSONObject.optInt("idrguide"), jSONObject.optString("idrsearch"));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public c getGestureMonitor() {
        if (this.h == null) {
            this.h = new c(this);
        }
        return this.h;
    }

    public Bundle getGestureOptInfoForLog() {
        boolean z;
        Bundle bundle = null;
        if (!this.E.f1099a) {
            return null;
        }
        MapStatus mapStatus = getMapStatus();
        int intX = this.E.d.getIntX();
        int intY = this.E.d.getIntY();
        int i = (Math.sqrt((double) ((intY * intY) + (intX * intX))) > 100.0d ? 1 : (Math.sqrt((double) ((intY * intY) + (intX * intX))) == 100.0d ? 0 : -1));
        boolean z2 = true;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        float f2 = this.E.b;
        if (f2 <= 0.0f || ((double) Math.abs(mapStatus.level - f2)) < 0.5d) {
            z2 = false;
        }
        if (z || z2) {
            bundle = new Bundle();
            bundle.putDouble("pre_x", this.E.c.getLongitude());
            bundle.putDouble("pre_y", this.E.c.getLatitude());
            bundle.putFloat("pre_level", this.E.b);
        }
        this.E.a();
        return bundle;
    }

    public g getHideIndoorPopupListener() {
        return this.Y;
    }

    public EngineMsgListener getIndoorMapListener() {
        return this.b0;
    }

    public LatLng getLatLngGesturesCenter() {
        return this.r;
    }

    public List<v> getListeners() {
        return this.mListeners;
    }

    public boolean getMapBarData() {
        String str;
        String str2;
        if (!a()) {
            return false;
        }
        Bundle bundle = new Bundle();
        this.v.getMapBarData(bundle);
        byte[] bArr = new byte[0];
        String str3 = null;
        if (bundle.containsKey("uid")) {
            str = bundle.getString("uid");
        } else {
            str = null;
        }
        if (bundle.containsKey("searchbound")) {
            str2 = bundle.getString("searchbound");
        } else {
            str2 = null;
        }
        if (bundle.containsKey("curfloor")) {
            str3 = bundle.getString("curfloor");
        }
        if (bundle.containsKey("barinfo")) {
            bArr = bundle.getByteArray("barinfo");
        }
        com.baidu.platform.comapi.util.a.a().a(new b(str, str2, str3, bArr));
        return true;
    }

    public boolean getMapBarShowData() {
        if (!a()) {
            return false;
        }
        return this.v.getMapBarData(new Bundle());
    }

    public boolean getMapClickEnable() {
        return this.A;
    }

    public MapControlMode getMapControlMode() {
        return this.j0;
    }

    public long getMapId() {
        return this.w;
    }

    public MapRenderModeChangeListener getMapRenderModeChangeListener() {
        return this.a0;
    }

    public int getMapScene() {
        if (!a()) {
            return 0;
        }
        return this.v.getMapScene();
    }

    public MapStatus getMapStatus() {
        return a(true);
    }

    public s getMapStatusInner() {
        if (!a()) {
            return null;
        }
        Bundle GetMapStatus = this.v.GetMapStatus();
        s sVar = new s();
        sVar.a(GetMapStatus);
        return sVar;
    }

    public int getMapTheme() {
        if (!a()) {
            return 0;
        }
        return this.v.getMapTheme();
    }

    public MapViewInterface getMapView() {
        SoftReference<MapViewInterface> softReference = this.d0;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public MapViewListener getMapViewListener() {
        return this.W;
    }

    public MapViewSurfaceListener getMapViewSurfaceListener() {
        return this.c0;
    }

    public NaviMapViewListener getNaviMapViewListener() {
        return this.e0;
    }

    public Point getPointGesturesCenter() {
        return this.q;
    }

    public String getProjectionPt(String str) {
        if (!a()) {
            return null;
        }
        return this.v.getProjectionPt(str);
    }

    public int getScaleLevel(int i, int i2) {
        if (!a()) {
            return 0;
        }
        return this.v.getScaleLevel(i, i2);
    }

    public int getSceneLayerScene() {
        return this.l;
    }

    public int getSceneLayerTheme() {
        return this.m;
    }

    public int getScreenHeight() {
        MapStatus.WinRound winRound = getMapStatus().winRound;
        int i = winRound.bottom - winRound.top;
        this.z = i;
        return i;
    }

    public int getScreenWidth() {
        MapStatus.WinRound winRound = getMapStatus().winRound;
        int i = winRound.right - winRound.left;
        this.y = i;
        return i;
    }

    public y getStreetArrowClickListener() {
        return this.Z;
    }

    public int getVMPMapCityCode() {
        if (this.v == null) {
            return 0;
        }
        Bundle a2 = yn.a("querytype", "map");
        this.v.GetVMPMapCityInfo(a2);
        return a2.getInt("code");
    }

    public int getVMPMapCityItsInfo() {
        if (this.v == null) {
            return 0;
        }
        Bundle a2 = yn.a("querytype", "its");
        this.v.GetVMPMapCityInfo(a2);
        return a2.getInt("rst");
    }

    public int getVMPMapCityLevel() {
        if (this.v == null) {
            return 0;
        }
        Bundle a2 = yn.a("querytype", "map");
        this.v.GetVMPMapCityInfo(a2);
        return a2.getInt("level");
    }

    public int getVMPMapCitySatInfo() {
        if (this.v == null) {
            return 0;
        }
        Bundle a2 = yn.a("querytype", LocalePreferences.FirstDayOfWeek.SATURDAY);
        this.v.GetVMPMapCityInfo(a2);
        return a2.getInt("rst");
    }

    public float getZoomLevel() {
        Bundle GetMapStatus;
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap == null || (GetMapStatus = appBaseMap.GetMapStatus()) == null) {
            return 4.0f;
        }
        return (float) GetMapStatus.getDouble("level");
    }

    public float getZoomToBound(Bundle bundle, int i, int i2) {
        if (!a()) {
            return 0.0f;
        }
        return this.v.GetZoomToBound(bundle, i, i2);
    }

    public float getZoomToBoundF(Bundle bundle) {
        if (!a()) {
            return 0.0f;
        }
        return this.v.GetZoomToBoundF(bundle);
    }

    public double getZoomUnitsInMeter() {
        Bundle GetMapStatus;
        AppBaseMap baseMap = getBaseMap();
        if (!(baseMap == null || (GetMapStatus = baseMap.GetMapStatus()) == null)) {
            double d2 = (double) GetMapStatus.getFloat("adapterZoomUnits");
            if (d2 > 1.0E-4d) {
                return d2;
            }
        }
        return Math.pow(2.0d, (double) (18.0f - getZoomLevel()));
    }

    public void handleClick(MotionEvent motionEvent) {
        MapMsgProc(UIMsg.KEvent.V_WM_LBUTTONCLICK, 0, ((int) motionEvent.getX()) | (((int) motionEvent.getY()) << 16));
    }

    public void handleDoubleClickZoom(MotionEvent motionEvent) {
        if (this.H && System.currentTimeMillis() - this.N >= 100) {
            mapStatusChangeStart();
            this.mIsAnimating = true;
            float y = motionEvent.getY();
            float f2 = this.L - y;
            MapMsgProc(8193, 3, (int) ((f2 / (((float) getScreenHeight()) / 9.0f)) * 10000.0f));
            this.M = f2;
            this.L = y;
            com.baidu.platform.comapi.util.a.a().a(new d());
            if (isNaviMode() && getNaviMapViewListener() != null) {
                getNaviMapViewListener().onAction(521, null);
            }
        }
    }

    public void handleDoubleDownClick(MotionEvent motionEvent) {
        this.G = true;
        this.K = motionEvent.getX();
        this.L = motionEvent.getY();
        this.N = System.currentTimeMillis();
        com.baidu.platform.comapi.util.a.a().a(new d());
    }

    public void handleDoubleTouch(MotionEvent motionEvent) {
        SoftReference<MapViewInterface> softReference;
        GeoPoint geoPoint;
        float f2;
        NaviMapViewListener naviMapViewListener;
        if (System.currentTimeMillis() - this.N <= 150) {
            if (isNaviMode() && (naviMapViewListener = this.e0) != null) {
                naviMapViewListener.onAction(513, motionEvent);
            } else if (this.F && (softReference = this.d0) != null && softReference.get() != null && this.d0.get().getProjection() != null) {
                MapStatus mapStatus = getMapStatus();
                float x = motionEvent.getX() - ((float) ((getScreenWidth() / 2) + mapStatus.winRound.left));
                float y = (motionEvent.getY() - ((float) ((getScreenHeight() / 2) + mapStatus.winRound.top))) * -1.0f;
                float f3 = 0.0f;
                if (isCompass || this.J) {
                    geoPoint = this.d0.get().getProjection().fromPixels((getScreenWidth() / 2) + mapStatus.winRound.left, (getScreenHeight() / 2) + mapStatus.winRound.top);
                    x = 0.0f;
                    y = 0.0f;
                } else if (this.q == null || !this.s) {
                    LatLng latLng = this.r;
                    if (latLng == null || !this.s) {
                        geoPoint = this.d0.get().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                    } else {
                        geoPoint = CoordUtil.ll2mc(latLng);
                    }
                } else {
                    Projection projection = this.d0.get().getProjection();
                    Point point = this.q;
                    geoPoint = projection.fromPixels(point.x, point.y);
                }
                if (geoPoint != null) {
                    f3 = (float) geoPoint.getLongitudeE6();
                    f2 = (float) geoPoint.getLatitudeE6();
                } else {
                    f2 = 0.0f;
                }
                this.P = true;
                Point point2 = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                if (!(geoPoint == null || this.mListeners == null)) {
                    for (int i = 0; i < this.mListeners.size(); i++) {
                        v vVar = this.mListeners.get(i);
                        if (vVar != null) {
                            vVar.a(geoPoint);
                            if (vVar.a(point2, getMapStatusInner())) {
                                return;
                            }
                        }
                    }
                }
                getGestureMonitor().a(this.d0.get().getZoomLevel() + 1.0f);
                mapStatusChangeStart();
                MapMsgProc(8195, ((int) motionEvent.getX()) | (((int) motionEvent.getY()) << 16), (this.y / 2) | ((this.z / 2) << 16), 0, 0, (double) f3, (double) f2, (double) x, (double) y);
                f = System.currentTimeMillis();
                procGestureForLog(false, null);
            }
        }
    }

    @SuppressLint({"FloatMath"})
    public boolean handleFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        if (!(b && this.U && this.j)) {
            return false;
        }
        float sqrt = (float) (((double) (((float) Math.sqrt((double) ((f3 * f3) + (f2 * f2)))) / (((float) SysOSUtil.getInstance().getDensityDPI()) / 310.0f))) * 1.3d);
        if (getMapControlMode() == MapControlMode.STREET || sqrt >= 300.0f) {
            this.B = true;
            if (this.mListeners != null) {
                s mapStatusInner = getMapStatusInner();
                for (int i = 0; i < this.mListeners.size(); i++) {
                    v vVar = this.mListeners.get(i);
                    if (vVar != null && vVar.a(motionEvent2, f2, f3, mapStatusInner)) {
                        this.g0 = false;
                        return false;
                    }
                }
            }
            getGestureMonitor().a();
            mapStatusChangeStart();
            MapMsgProc(34, (int) sqrt, (((int) motionEvent2.getY()) << 16) | ((int) motionEvent2.getX()));
            if (getMapViewListener() != null) {
                com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.c());
            }
            this.g0 = false;
            if (this.mListeners != null) {
                for (int i2 = 0; i2 < this.mListeners.size(); i2++) {
                    v vVar2 = this.mListeners.get(i2);
                    if (vVar2 != null) {
                        vVar2.a(motionEvent2);
                    }
                }
            }
            return true;
        }
        this.B = false;
        return false;
    }

    public boolean handleKeyEvent(int i, KeyEvent keyEvent) {
        int GetAdaptKeyCode = GetAdaptKeyCode(i);
        if (GetAdaptKeyCode == 0) {
            return false;
        }
        MapMsgProc(1, GetAdaptKeyCode, 0);
        return true;
    }

    public void handleLongClick(MotionEvent motionEvent) {
        MapMsgProc(UIMsg.KEvent.V_WM_LBUTTONLONGCLICK, 0, ((int) motionEvent.getX()) | (((int) motionEvent.getY()) << 16));
    }

    public int handleMapModeGet() {
        return MapMsgProc(4113, 0, 0);
    }

    public boolean handlePopupClick(int i, int i2) {
        return false;
    }

    public void handleRightClick() {
        MapMsgProc(UIMsg.KEvent.V_WM_RBUTTONCLICK, 0, 0);
    }

    public void handleStreetscapeDoubleTouch(MotionEvent motionEvent) {
        float f2;
        float f3;
        SoftReference<MapViewInterface> softReference = this.d0;
        if (softReference != null && softReference.get() != null && this.d0.get().getProjection() != null) {
            MapStatus mapStatus = getMapStatus();
            Projection projection = this.d0.get().getProjection();
            MapStatus.WinRound winRound = mapStatus.winRound;
            GeoPoint fromPixels = projection.fromPixels((this.y / 2) + winRound.left, (this.z / 2) + winRound.top);
            if (fromPixels != null) {
                f2 = (float) fromPixels.getLongitudeE6();
                f3 = (float) fromPixels.getLatitudeE6();
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            MapMsgProc(8195, (((int) motionEvent.getY()) << 16) | ((int) motionEvent.getX()), ((this.z / 2) << 16) | (this.y / 2), 0, 0, (double) f2, (double) f3, 0.0d, 0.0d);
        }
    }

    public boolean handleTouchEvent(MotionEvent motionEvent) {
        if (!a()) {
            return false;
        }
        if (!this.B) {
            this.i0.a(motionEvent);
        }
        if (motionEvent.getPointerCount() == 2) {
            this.i = true;
            b = false;
            c();
            procGestureForLog(false, null);
        }
        if (motionEvent.getAction() != 2 && this.G) {
            this.i = true;
            c();
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.i = true;
            a(motionEvent);
        } else if (action == 1) {
            b = true;
            this.i = true;
            handleTouchUp(motionEvent);
        } else if (action != 2) {
            return false;
        } else {
            if (this.G) {
                handleDoubleClickZoom(motionEvent);
            } else if (this.U) {
                handleTouchMove(motionEvent);
            }
        }
        if (this.mListeners != null) {
            for (int i = 0; i < this.mListeners.size(); i++) {
                v vVar = this.mListeners.get(i);
                if (vVar != null) {
                    vVar.a(motionEvent);
                }
            }
        }
        return true;
    }

    public boolean handleTouchMove(MotionEvent motionEvent) {
        if (!b || System.currentTimeMillis() - f < 300) {
            return true;
        }
        int i = 0;
        if (this.mHasMapObjDraging) {
            if (!(getMapView() == null || getMapView().getProjection() == null)) {
                GeoPoint fromPixels = getMapView().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                if (this.mListeners != null) {
                    while (i < this.mListeners.size()) {
                        v vVar = this.mListeners.get(i);
                        if (!(vVar == null || fromPixels == null)) {
                            vVar.g(fromPixels);
                        }
                        i++;
                    }
                }
            }
            return true;
        } else if (this.mHasBmDrawItemDraging) {
            if (!(getMapView() == null || getMapView().getProjection() == null)) {
                GeoPoint fromPixels2 = getMapView().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                if (this.mListeners != null) {
                    while (i < this.mListeners.size()) {
                        v vVar2 = this.mListeners.get(i);
                        if (!(vVar2 == null || fromPixels2 == null)) {
                            vVar2.c(fromPixels2);
                        }
                        i++;
                    }
                }
            }
            return true;
        } else {
            float abs = Math.abs(motionEvent.getX() - c);
            float abs2 = Math.abs(motionEvent.getY() - d);
            double density = (double) SysOSUtil.getInstance().getDensity();
            if (density > 1.5d) {
                density *= 1.5d;
            }
            float f2 = (float) density;
            if (e && abs / f2 <= 3.0f && abs2 / f2 <= 3.0f) {
                return true;
            }
            e = false;
            if (isCompass) {
                com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.a());
            }
            procGestureForLog(true, new com.baidu.platform.comapi.basestruct.Point((double) abs, (double) abs2));
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            float x2 = c - motionEvent.getX();
            float y2 = d - motionEvent.getY();
            Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            Point point2 = new Point((int) (motionEvent.getRawX() + x2), (int) (motionEvent.getRawY() + y2));
            if (x < 0) {
                x = 0;
            }
            if (y < 0) {
                y = 0;
            }
            if (this.mListeners != null) {
                s mapStatusInner = getMapStatusInner();
                for (int i2 = 0; i2 < this.mListeners.size(); i2++) {
                    v vVar3 = this.mListeners.get(i2);
                    if (vVar3 != null && vVar3.c(point2, point, mapStatusInner)) {
                        this.B = false;
                        this.p = true;
                        this.g0 = true;
                        return false;
                    }
                }
            }
            if (this.i) {
                getGestureMonitor().d();
                this.i = false;
            }
            mapStatusChangeStart();
            MapMsgProc(3, 0, (y << 16) | x);
            com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.b(false, true));
            this.B = false;
            this.p = true;
            this.g0 = true;
            return false;
        }
    }

    public boolean handleTouchSingleClick(MotionEvent motionEvent) {
        NaviMapViewListener naviMapViewListener;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (b(x, y) || handlePopupClick(x, y)) {
            return true;
        }
        if (OverlayUtil.isOverlayUpgrade() && a(x, y, this.u)) {
            return true;
        }
        this.u = c(x, y);
        if (a(1, x, y)) {
            return true;
        }
        if (this.A && a(x, y)) {
            return true;
        }
        if (isNaviMode() && (naviMapViewListener = this.e0) != null) {
            naviMapViewListener.onAction(514, motionEvent);
        }
        if (getMapViewListener() == null) {
            return false;
        }
        getMapViewListener().onClickedBackground((int) motionEvent.getX(), (int) motionEvent.getY());
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:72:0x010f, code lost:
        if (r8 >= r7.mMinZoomLevel) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0113, code lost:
        if (r7.g0 != false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0117, code lost:
        if (r7.P != false) goto L_0x0140;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x011b, code lost:
        if (r7.Q != false) goto L_0x0140;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x011f, code lost:
        if (r7.mIsAnimating != false) goto L_0x0140;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0123, code lost:
        if (r7.mListeners == null) goto L_0x0140;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0125, code lost:
        r8 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x012c, code lost:
        if (r8 >= r7.mListeners.size()) goto L_0x013e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x012e, code lost:
        r1 = r7.mListeners.get(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0136, code lost:
        if (r1 == null) goto L_0x013b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0138, code lost:
        r1.a(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x013b, code lost:
        r8 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x013e, code lost:
        r7.mIsMoving = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean handleTouchUp(android.view.MotionEvent r8) {
        /*
        // Method dump skipped, instructions count: 349
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.map.MapController.handleTouchUp(android.view.MotionEvent):boolean");
    }

    public boolean handleTrackballEvent(MotionEvent motionEvent) {
        int i;
        if (!a()) {
            return false;
        }
        if (motionEvent.getAction() == 2) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            if (rawX > 0.0f) {
                i = 18;
            } else if (rawX < 0.0f) {
                i = 16;
            } else {
                i = 0;
            }
            if (rawY > 0.0f) {
                i = 19;
            } else if (rawY < 0.0f) {
                i = 17;
            }
            if (i == 0) {
                return false;
            }
            MapMsgProc(1, i, 0);
        }
        return true;
    }

    public boolean handleZoomTo(int i) {
        if (i == 0) {
            MapMsgProc(4097, -1, 0);
        } else if (i == 1) {
            MapMsgProc(4096, -1, 0);
        }
        return false;
    }

    public boolean importMapTheme(int i) {
        if (!a()) {
            return false;
        }
        return this.v.importMapTheme(i);
    }

    public void initAppBaseMap() {
        if (g.size() == 0) {
            initBaseMap();
        } else {
            createByDuplicateAppBaseMap(g.get(0).GetId());
        }
    }

    public void initBaseMap() {
        AppBaseMap appBaseMap = new AppBaseMap();
        this.v = appBaseMap;
        appBaseMap.Create();
        this.w = this.v.GetId();
        List<AppBaseMap> list = g;
        if (list != null) {
            list.add(this.v);
        }
    }

    public void initMapResources(Bundle bundle) {
        boolean z;
        String str;
        if (!this.C && bundle != null && this.v != null) {
            if (SysOSUtil.getInstance().getDensityDPI() >= 180) {
                z = true;
            } else {
                z = false;
            }
            this.nearlyRadius = (SysOSUtil.getInstance().getDensityDPI() * 25) / PsExtractor.VIDEO_STREAM_MASK;
            String string = bundle.getString("modulePath");
            String string2 = bundle.getString("appSdcardPath");
            String string3 = bundle.getString("appCachePath");
            String string4 = bundle.getString("appSecondCachePath");
            String string5 = bundle.getString("engineErrorPath");
            int i = bundle.getInt("mapTmpMax");
            int i2 = bundle.getInt("domTmpMax");
            int i3 = bundle.getInt("itsTmpMax");
            int i4 = bundle.getInt("ssgTmpMax");
            if (z) {
                str = "/h/";
            } else {
                str = "/l/";
            }
            String a2 = eq.a(string, "/cfg");
            String a3 = eq.a(a2, "/a/");
            String a4 = eq.a(a2, "/a/");
            String a5 = fq.a(string2, "/BaiduMapSDKNew/vmp", str);
            String a6 = fq.a(string2, "/vmp", str);
            String a7 = eq.a(string3, "/tmp/");
            String a8 = eq.a(string4, "/tmp/");
            Bundle bundle2 = new Bundle();
            bundle2.putString("cfgdataroot", a3);
            bundle2.putString("vmpdataroot", a5);
            bundle2.putString("tmpdataroot", a7);
            bundle2.putString("tmpdatapast", a8);
            bundle2.putString("importroot", a6);
            bundle2.putString("stylerespath", a4);
            if (string5 != null && string5.length() > 0) {
                bundle2.putString("engineerrorpath", string5);
            }
            if (this.y <= 0 || this.z <= 0) {
                this.y = SysOSUtil.getInstance().getScreenWidth();
                this.z = SysOSUtil.getInstance().getScreenWidth();
            }
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.a.a().a("MapControl init screenWidth: " + this.y + "; screenHeight: " + this.z);
            }
            bundle2.putInt("cx", this.y);
            bundle2.putInt("cy", this.z);
            bundle2.putInt("ndpi", SysOSUtil.getInstance().getDensityDPI());
            bundle2.putFloat("fdpi", (float) SysOSUtil.getInstance().getDensityDPI());
            bundle2.putInt("maptmpmax", i);
            bundle2.putInt("domtmpmax", i2);
            bundle2.putInt("itstmpmax", i3);
            bundle2.putInt("ssgtmpmax", i4);
            bundle2.putInt("pathchange", 0);
            if (bundle.containsKey("maptheme")) {
                bundle2.putInt("maptheme", bundle.getInt("maptheme"));
            }
            if (bundle.containsKey("mapscene")) {
                bundle2.putInt("mapscene", bundle.getInt("mapscene"));
            }
            if (bundle.containsKey("fontsizelevel")) {
                bundle2.putInt("fontsizelevel", bundle.getInt("fontsizelevel"));
            }
            if (!JNIInitializer.isUserTest()) {
                JNIInitializer.isDebug();
            }
            if (!this.v.initWithOptions(bundle2, false)) {
                Log.e(f1091a, "MapControl init fail!");
                if (OpenLogUtil.isMapLogEnable()) {
                    com.baidu.mapsdkplatform.comapi.commonutils.a.a().a("MapControl init fail");
                }
                HashMap hashMap = new HashMap();
                hashMap.put(ExifInterface.LONGITUDE_EAST, "0");
                SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "M", "0.2", hashMap);
                return;
            }
            this.v.SetMapStatus(bundle);
            this.C = true;
        }
    }

    public boolean is3DGestureEnable() {
        return this.R;
    }

    public boolean isBaseIndoorMapMode() {
        if (!a()) {
            return false;
        }
        return this.v.IsBaseIndoorMapMode();
    }

    public boolean isCanTouchMove() {
        return this.U;
    }

    public boolean isDoubleClickMoveZoom() {
        return this.H;
    }

    public boolean isDoubleClickZoom() {
        return this.F;
    }

    public boolean isDuplicate() {
        return this.h0;
    }

    public boolean isEnableDMoveZoom() {
        return this.G;
    }

    public boolean isEnableIndoor3D() {
        if (a()) {
            return this.v.isEnableIndoor3D();
        }
        return true;
    }

    public boolean isEnableZoom() {
        return this.T;
    }

    public boolean isEnlargeCenterWithDoubleClickEnabled() {
        return this.J;
    }

    public boolean isFlingEnabled() {
        return this.j;
    }

    public boolean isInFocusBarBorder(GeoPoint geoPoint, double d2) {
        if (a() && geoPoint != null && this.v.IsPointInFocusBarBorder(geoPoint.getLongitude(), geoPoint.getLatitude(), d2)) {
            return true;
        }
        return false;
    }

    public boolean isInFocusIndoorBuilding(GeoPoint geoPoint) {
        if (a() && geoPoint != null && this.v.IsPointInFocusIDRBorder(geoPoint.getLongitude(), geoPoint.getLatitude())) {
            return true;
        }
        return false;
    }

    public boolean isMapAnimationRunning() {
        if (!a()) {
            return false;
        }
        return this.v.isAnimationRunning();
    }

    public boolean isMovedMap() {
        return this.p;
    }

    public boolean isNaviMode() {
        if (a()) {
            return this.v.isNaviMode();
        }
        return false;
    }

    public boolean isOverlookGestureEnable() {
        return this.S;
    }

    public boolean isPressedOnPopup(int i, int i2) {
        return false;
    }

    public boolean isSetBackgroundDraw() {
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.isSupBackgroundDraw();
    }

    public boolean isStreetArrowShown() {
        if (!a()) {
            return false;
        }
        return this.v.IsStreetArrowShown();
    }

    public boolean isStreetCustomMarkerShown() {
        if (!a()) {
            return false;
        }
        return this.v.IsStreetCustomMarkerShown();
    }

    public boolean isStreetPOIMarkerShown() {
        if (!a()) {
            return false;
        }
        return this.v.IsStreetPOIMarkerShown();
    }

    public boolean isStreetRoadClickable() {
        if (!a()) {
            return false;
        }
        return this.v.IsStreetRoadClickable();
    }

    public boolean isTwoTouchClickZoomEnabled() {
        return this.I;
    }

    public void mapStatusChangeStart() {
        if (!this.mIsMoving) {
            this.mIsMoving = true;
            this.mIsAnimating = false;
            if (this.mListeners != null) {
                s mapStatusInner = getMapStatusInner();
                for (int i = 0; i < this.mListeners.size(); i++) {
                    v vVar = this.mListeners.get(i);
                    if (vVar != null) {
                        vVar.c(mapStatusInner);
                    }
                }
            }
        }
    }

    public void onPause() {
        if (a()) {
            this.v.OnPause();
        }
    }

    public void onResume() {
        if (a()) {
            this.v.OnResume();
        }
    }

    public void procGestureForLog(boolean z, com.baidu.platform.comapi.basestruct.Point point) {
        if (!this.E.f1099a) {
            MapStatus mapStatus = getMapStatus();
            a aVar = this.E;
            aVar.f1099a = true;
            aVar.b = mapStatus.level;
            aVar.c = new GeoPoint(mapStatus.centerPtX, mapStatus.centerPtY);
            this.E.d = new com.baidu.platform.comapi.basestruct.Point(0, 0);
        }
        if (z) {
            int abs = Math.abs(point.getIntX());
            int abs2 = Math.abs(point.getIntY());
            com.baidu.platform.comapi.basestruct.Point point2 = this.E.d;
            point2.setIntX(point2.getIntX() + abs);
            com.baidu.platform.comapi.basestruct.Point point3 = this.E.d;
            point3.setIntY(point3.getIntY() + abs2);
        }
    }

    public void recycleMemory(RecycleMemoryLevel recycleMemoryLevel) {
        if (a()) {
            this.v.recycleMemory(recycleMemoryLevel.getLevel());
        }
    }

    public void registMapViewListener(v vVar) {
        List<v> list;
        if (vVar != null && (list = this.mListeners) != null) {
            list.add(vVar);
        }
    }

    public void removeOneOverlayItem(Bundle bundle) {
        this.v.removeOneOverlayItem(bundle);
    }

    public void removeStreetAllCustomMarker() {
        if (a()) {
            this.v.RemoveStreetAllCustomMarker();
        }
    }

    public void removeStreetCustomMarker(String str) {
        if (a()) {
            this.v.RemoveStreetCustomMaker(str);
        }
    }

    public void saveScreenToLocal(String str, int i, int i2, int i3, int i4) {
        if (a() && !TextUtils.isEmpty(str)) {
            String str2 = null;
            if (!(i3 == 0 || i4 == 0)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("x", i);
                    jSONObject.put("y", i2);
                    jSONObject.put("width", i3);
                    jSONObject.put("height", i4);
                    str2 = jSONObject.toString();
                } catch (Exception unused) {
                }
            }
            this.v.SaveScreenToLocal(str, str2);
        }
    }

    public void scrollBy(int i, int i2) {
        if (i != 0 || i2 != 0) {
            MapStatus.WinRound winRound = getMapStatus().winRound;
            d((this.y / 2) + winRound.left + i, (this.z / 2) + winRound.top + i2);
        }
    }

    public void set3DGestureEnable(boolean z) {
        this.R = z;
    }

    public void setActingTwoClickZoom(boolean z) {
        this.Q = z;
    }

    public void setAllStreetCustomMarkerVisibility(boolean z) {
        if (a()) {
            this.v.SetAllStreetCustomMarkerVisibility(z);
        }
    }

    public void setCanTouchMove(boolean z) {
        this.U = z;
    }

    public void setCaptureMapListener(CaptureMapListener captureMapListener) {
        this.X = captureMapListener;
    }

    public void setDoubleClickGesturesCenter(boolean z) {
        this.s = z;
    }

    public void setDoubleClickMoveZoomEnable(boolean z) {
        this.H = z;
    }

    public void setDoubleClickZoom(boolean z) {
        this.F = z;
    }

    public void setEnableIndoor3D(boolean z) {
        if (a()) {
            this.v.setEnableIndoor3D(z);
        }
    }

    public void setEnableZoom(boolean z) {
        this.T = z;
    }

    public void setEngineMsgListener(EngineMsgListener engineMsgListener) {
        this.b0 = engineMsgListener;
    }

    public void setEnlargeCenterWithDoubleClickEnable(boolean z) {
        this.J = z;
    }

    public void setFlingEnable(boolean z) {
        this.j = z;
    }

    public void setHideIndoorPopupListener(g gVar) {
        this.Y = gVar;
    }

    public void setInertialAnimation(boolean z) {
        this.mIsInertialAnimation = z;
        this.P = z;
        this.Q = z;
    }

    public void setLatLngGesturesCenter(LatLng latLng) {
        this.r = latLng;
    }

    public boolean setLayerSceneMode(long j, MapSceneMode mapSceneMode) {
        if (!a()) {
            return false;
        }
        return this.v.SetLayerSceneMode(j, mapSceneMode.getMode());
    }

    public void setMapClickEnable(boolean z) {
        this.A = z;
    }

    public int setMapControlMode(MapControlMode mapControlMode) {
        if (!a()) {
            return -1;
        }
        this.j0 = mapControlMode;
        return this.v.SetMapControlMode(mapControlMode.b);
    }

    public void setMapFirstFrameCallback(MapFirstFrameCallback mapFirstFrameCallback) {
        this.o = mapFirstFrameCallback;
    }

    public void setMapRenderModeChangeListener(MapRenderModeChangeListener mapRenderModeChangeListener) {
        this.a0 = mapRenderModeChangeListener;
    }

    public void setMapScene(int i) {
        if (i != getMapScene()) {
            this.l = i;
            if (a()) {
                this.v.setMapScene(this.l);
            }
        }
    }

    public void setMapStatus(MapStatus mapStatus, boolean z) {
        if (a() && mapStatus != null) {
            Bundle bundle = new Bundle();
            bundle.putDouble("level", (double) mapStatus.level);
            bundle.putDouble("rotation", (double) mapStatus.rotation);
            bundle.putDouble("overlooking", mapStatus.overlooking);
            bundle.putDouble("centerptx", mapStatus.centerPtX);
            bundle.putDouble("centerpty", mapStatus.centerPtY);
            bundle.putDouble("centerptz", mapStatus.centerPtZ);
            bundle.putInt("left", mapStatus.winRound.left);
            bundle.putInt("right", mapStatus.winRound.right);
            bundle.putInt(GalleryOpenProvider.ALBUM_TAG_TOP, mapStatus.winRound.top);
            bundle.putInt(GalleryOpenProvider.ALBUM_TAG_BOTTOM, mapStatus.winRound.bottom);
            bundle.putLong("gleft", mapStatus.geoRound.left);
            bundle.putLong("gbottom", mapStatus.geoRound.bottom);
            bundle.putLong("gtop", mapStatus.geoRound.top);
            bundle.putLong("gright", mapStatus.geoRound.right);
            bundle.putFloat("yoffset", mapStatus.yOffset);
            bundle.putFloat("xoffset", mapStatus.xOffset);
            bundle.putInt("animation", 0);
            bundle.putInt("animatime", 0);
            bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
            bundle.putString("panoid", mapStatus.panoId);
            bundle.putInt("autolink", z ? 1 : 0);
            bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
            bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
            bundle.putInt("ssext", mapStatus.streetExt);
            bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
            this.v.SetMapStatus(bundle);
        }
    }

    public void setMapStatusWithAnimation(MapStatus mapStatus, int i, boolean z) {
        if (a() && this.v != null && mapStatus != null) {
            Bundle bundle = new Bundle();
            bundle.putDouble("level", (double) mapStatus.level);
            bundle.putDouble("rotation", (double) mapStatus.rotation);
            bundle.putDouble("overlooking", mapStatus.overlooking);
            bundle.putDouble("centerptx", mapStatus.centerPtX);
            bundle.putDouble("centerpty", mapStatus.centerPtY);
            bundle.putDouble("centerptz", mapStatus.centerPtZ);
            bundle.putInt("left", mapStatus.winRound.left);
            bundle.putInt("right", mapStatus.winRound.right);
            bundle.putInt(GalleryOpenProvider.ALBUM_TAG_TOP, mapStatus.winRound.top);
            bundle.putInt(GalleryOpenProvider.ALBUM_TAG_BOTTOM, mapStatus.winRound.bottom);
            bundle.putLong("gleft", mapStatus.geoRound.left);
            bundle.putLong("gright", mapStatus.geoRound.right);
            bundle.putLong("gbottom", mapStatus.geoRound.bottom);
            bundle.putLong("gtop", mapStatus.geoRound.top);
            bundle.putFloat("xoffset", mapStatus.xOffset);
            bundle.putFloat("yoffset", mapStatus.yOffset);
            bundle.putInt("animation", 1);
            bundle.putInt("animatime", i);
            bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
            bundle.putString("panoid", mapStatus.panoId);
            bundle.putInt("autolink", z ? 1 : 0);
            bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
            bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
            bundle.putInt("ssext", mapStatus.streetExt);
            bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
            bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
            bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
            this.v.SetMapStatus(bundle);
        }
    }

    public boolean setMapTheme(int i, Bundle bundle) {
        if (!a()) {
            return false;
        }
        if (this.v.getMapTheme() == i) {
            return true;
        }
        this.m = i;
        return this.v.setMapTheme(i, bundle);
    }

    public boolean setMapThemeScene(int i, int i2, Bundle bundle) {
        if (!a()) {
            return false;
        }
        if (this.v.getMapTheme() == i && this.v.getMapScene() == i2) {
            return true;
        }
        this.m = i;
        this.l = i2;
        return this.v.setMapThemeScene(i, i2, bundle);
    }

    public void setMapViewInterface(MapViewInterface mapViewInterface) {
        this.d0 = new SoftReference<>(mapViewInterface);
    }

    public void setMapViewListener(MapViewListener mapViewListener) {
        this.W = mapViewListener;
    }

    public void setMapViewSurfaceListener(MapViewSurfaceListener mapViewSurfaceListener) {
        this.c0 = mapViewSurfaceListener;
    }

    public void setMaxAndMinZoomLevel(float f2, float f3) {
        this.mMaxZoomLevel = f2;
        this.mMinZoomLevel = f3;
    }

    public void setNaviMapViewListener(NaviMapViewListener naviMapViewListener) {
        this.e0 = naviMapViewListener;
    }

    public void setNetStatus(int i) {
        EngineMsgListener engineMsgListener = this.b0;
        if (engineMsgListener != null) {
            if (i == 1) {
                engineMsgListener.onLongLinkConnect();
            } else if (i == 2 && this.k != i) {
                engineMsgListener.onLongLinkDisConnect();
            }
            this.k = i;
        }
    }

    public void setOverlayListener(w wVar) {
        this.mOverlayListener = wVar;
    }

    public void setOverlayMapCallBack(p pVar) {
        AppBaseMap appBaseMap;
        if (pVar != null && (appBaseMap = this.v) != null) {
            appBaseMap.SetCallback(pVar);
        }
    }

    public void setOverlookGestureEnable(boolean z) {
        this.S = z;
    }

    public void setPointGesturesCenter(Point point) {
        this.q = point;
    }

    public void setRecommendPOIScene(RecommendPoiScene recommendPoiScene) {
        if (a()) {
            this.v.setRecommendPOIScene(recommendPoiScene.value);
        }
    }

    public void setSDKLayerBelowBmLayer(boolean z) {
        this.V = z;
    }

    public void setScreenSize(int i, int i2) {
        this.y = i;
        this.z = i2;
    }

    public void setStreetArrowClickListener(y yVar) {
        this.Z = yVar;
    }

    public void setStreetArrowShow(boolean z) {
        if (a()) {
            this.v.SetStreetArrowShow(z);
        }
    }

    public void setStreetMarkerClickable(String str, boolean z) {
        if (a()) {
            this.v.SetStreetMarkerClickable(str, z);
        }
    }

    public void setStreetRoadClickable(boolean z) {
        if (a()) {
            this.v.SetStreetRoadClickable(z);
        }
    }

    public void setStyleMode(MapStyleMode mapStyleMode) {
        if (a()) {
            this.v.SetStyleMode(mapStyleMode.getMode());
        }
    }

    public void setSupBackgroundDraw(boolean z) {
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap != null) {
            appBaseMap.setSupBackgroundDraw(z);
        }
    }

    public void setTargetStreetCustomMarkerVisibility(boolean z, String str) {
        if (a()) {
            this.v.SetTargetStreetCustomMarkerVisibility(z, str);
        }
    }

    public void setTravelMode(boolean z) {
        this.n = z;
    }

    public void setTwoTouchClickZoomEnabled(boolean z) {
        this.I = z;
    }

    public void setUniversalFilter(String str) {
        if (a()) {
            this.v.setUniversalFilter(str);
        }
    }

    public void showBaseIndoorMap(boolean z) {
        if (a()) {
            this.v.ShowBaseIndoorMap(z);
        }
    }

    public void showStreetPOIMarker(boolean z) {
        if (a()) {
            this.v.ShowStreetPOIMarker(z);
        }
    }

    public void showUniversalLayer(Bundle bundle) {
        if (a()) {
            this.v.showUniversalLayer(bundle);
        }
    }

    public void startIndoorAnimation() {
        if (a()) {
            this.v.StartIndoorAnimation();
        }
    }

    public boolean switchBaseIndoorMapFloor(String str, String str2) {
        if (!a()) {
            return false;
        }
        return this.v.SwitchBaseIndoorMapFloor(str, str2);
    }

    public void unInit() {
        AppBaseMap appBaseMap;
        d();
        Handler handler = this.x;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.x = null;
        }
        List<AppBaseMap> list = g;
        if (list != null) {
            list.remove(this.v);
        }
        List<v> list2 = this.mListeners;
        if (list2 != null) {
            list2.clear();
        }
        if (this.C && (appBaseMap = this.v) != null) {
            appBaseMap.Release();
            this.v = null;
            this.C = false;
        }
        if (this.a0 != null) {
            this.a0 = null;
        }
    }

    public void unInitForMultiTextureView() {
        AppBaseMap appBaseMap;
        if (this.C && (appBaseMap = this.v) != null) {
            appBaseMap.Release();
            this.v = null;
            this.C = false;
        }
    }

    public void updateDrawFPS() {
        if (a()) {
            this.v.updateDrawFPS();
        }
    }

    public void updateOneOverlayItem(Bundle bundle) {
        this.v.updateOneOverlayItem(bundle);
    }

    public int MapMsgProc(int i, int i2, int i3, int i4, int i5, double d2, double d3, double d4, double d5) {
        if (!a()) {
            return -1;
        }
        return MapProc(this.w, i, i2, i3, i4, i5, d2, d3, d4, d5);
    }

    private boolean a() {
        return this.C && this.v != null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x0267 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0271 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x027b A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0284 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x028e A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0297 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02a2 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x02ae A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x02bb A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x02c5 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x02cf A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x02d8 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x02e3 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x02ed A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x02f7 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0300 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0184 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0190 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x019c A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01aa A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01b6 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01c4 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01d2 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01e0 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01ee A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0205 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x021c A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x022b A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0239  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0245 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0255 A[Catch: JSONException -> 0x032c, TryCatch #1 {JSONException -> 0x032c, blocks: (B:12:0x0069, B:14:0x0083, B:15:0x0089, B:19:0x0097, B:23:0x00b7, B:26:0x00d4, B:30:0x00e5, B:31:0x00ec, B:32:0x00f0, B:34:0x00ff, B:35:0x0106, B:37:0x010c, B:38:0x0113, B:39:0x0116, B:41:0x011c, B:44:0x0133, B:47:0x0147, B:48:0x0150, B:49:0x0154, B:51:0x0164, B:53:0x016a, B:55:0x017e, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:61:0x0196, B:63:0x019c, B:64:0x01a2, B:66:0x01aa, B:67:0x01b0, B:69:0x01b6, B:70:0x01bc, B:72:0x01c4, B:73:0x01ca, B:75:0x01d2, B:76:0x01d8, B:78:0x01e0, B:79:0x01e6, B:81:0x01ee, B:82:0x01fd, B:84:0x0205, B:85:0x0214, B:87:0x021c, B:88:0x0222, B:90:0x022b, B:92:0x023d, B:94:0x0245, B:95:0x024d, B:97:0x0255, B:98:0x025d, B:100:0x0267, B:101:0x0271, B:102:0x0273, B:104:0x027b, B:105:0x0284, B:106:0x0286, B:108:0x028e, B:109:0x0297, B:110:0x0299, B:112:0x02a2, B:113:0x02ae, B:114:0x02b2, B:116:0x02bb, B:117:0x02c5, B:118:0x02c7, B:120:0x02cf, B:121:0x02d8, B:122:0x02da, B:124:0x02e3, B:125:0x02ed, B:126:0x02ef, B:128:0x02f7, B:129:0x0300, B:130:0x0302, B:131:0x0307, B:132:0x0322, B:17:0x008f), top: B:138:0x0069, inners: #0 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean b(int r31, int r32) {
        /*
        // Method dump skipped, instructions count: 814
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.map.MapController.b(int, int):boolean");
    }

    private void c() {
        this.G = false;
        this.M = 0.0f;
        this.K = -1.0f;
        this.L = -1.0f;
    }

    public void d(int i, int i2) {
        if (a()) {
            this.v.MoveToScrPoint(i, i2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x0195 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0286 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0297 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x02a7 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x02b7 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x02c8 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x02d9 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x02ea A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x02fd A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x030d A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x031d A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x032b A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x033a A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x034b A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x035c A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x037a A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x0398 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x03aa A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x03bb A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x03cb A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x03dc A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x03e8 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:203:0x03f3 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x03fc A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x0407 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x0410 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x041c A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:212:0x0426 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x0431 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x043b A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x0445 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x044e A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:223:0x0459 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x0462 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:227:0x046d A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x047d A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x0486 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x0491 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x049b A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x04a6 A[Catch: JSONException -> 0x00fa, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x04b0  */
    /* JADX WARNING: Removed duplicated region for block: B:243:0x04bb A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x04c5 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x04d0 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x04d9 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:251:0x04e3 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x04ec A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:255:0x04f7 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:258:0x0504 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x0532  */
    /* JADX WARNING: Removed duplicated region for block: B:385:0x06be  */
    /* JADX WARNING: Removed duplicated region for block: B:451:0x0790 A[Catch: JSONException -> 0x00fa, TryCatch #0 {JSONException -> 0x00fa, blocks: (B:50:0x00ef, B:81:0x0130, B:84:0x0141, B:87:0x0154, B:90:0x015e, B:92:0x0171, B:94:0x017c, B:100:0x018f, B:102:0x0195, B:106:0x01b8, B:108:0x01c5, B:111:0x01d6, B:114:0x01de, B:115:0x01e5, B:116:0x01e7, B:118:0x01f6, B:119:0x01fd, B:121:0x0205, B:124:0x0211, B:126:0x0219, B:129:0x022e, B:132:0x023d, B:133:0x0243, B:134:0x0247, B:136:0x0253, B:138:0x025c, B:140:0x027e, B:142:0x0286, B:143:0x028f, B:145:0x0297, B:146:0x029f, B:148:0x02a7, B:149:0x02af, B:151:0x02b7, B:152:0x02bf, B:154:0x02c8, B:155:0x02d1, B:157:0x02d9, B:158:0x02e1, B:160:0x02ea, B:161:0x02f3, B:163:0x02fd, B:164:0x0305, B:166:0x030d, B:167:0x0315, B:169:0x031d, B:170:0x0325, B:172:0x032b, B:173:0x0331, B:175:0x033a, B:176:0x0343, B:178:0x034b, B:179:0x0353, B:181:0x035c, B:182:0x0371, B:184:0x037a, B:185:0x038f, B:187:0x0398, B:188:0x03a1, B:190:0x03aa, B:191:0x03b3, B:193:0x03bb, B:194:0x03c3, B:196:0x03cb, B:197:0x03d3, B:199:0x03dc, B:200:0x03e8, B:201:0x03eb, B:203:0x03f3, B:204:0x03fc, B:205:0x03ff, B:207:0x0407, B:208:0x0410, B:209:0x0413, B:211:0x041c, B:212:0x0426, B:213:0x0428, B:215:0x0431, B:216:0x043b, B:217:0x043d, B:219:0x0445, B:220:0x044e, B:221:0x0451, B:223:0x0459, B:224:0x0462, B:225:0x0465, B:227:0x046d, B:228:0x0475, B:230:0x047d, B:231:0x0486, B:232:0x0488, B:234:0x0491, B:235:0x049b, B:236:0x049d, B:238:0x04a6, B:241:0x04b3, B:243:0x04bb, B:244:0x04c5, B:245:0x04c8, B:247:0x04d0, B:248:0x04d9, B:249:0x04db, B:251:0x04e3, B:252:0x04ec, B:253:0x04ee, B:255:0x04f7, B:258:0x0504, B:260:0x0525, B:301:0x0583, B:307:0x0595, B:320:0x05b6, B:322:0x05bc, B:327:0x05cd, B:329:0x05d3, B:334:0x05e3, B:335:0x05e6, B:337:0x05ec, B:340:0x05fa, B:342:0x0600, B:347:0x0611, B:350:0x061c, B:352:0x0622, B:366:0x064f, B:367:0x0653, B:369:0x0659, B:370:0x0661, B:374:0x0679, B:378:0x068b, B:379:0x068e, B:419:0x06fe, B:421:0x0703, B:423:0x0709, B:424:0x0712, B:426:0x0718, B:427:0x0721, B:429:0x0727, B:430:0x0730, B:432:0x0736, B:433:0x073e, B:435:0x0744, B:436:0x074c, B:438:0x0752, B:439:0x075a, B:443:0x0764, B:444:0x076c, B:445:0x0774, B:447:0x077a, B:448:0x0782, B:450:0x0788, B:451:0x0790, B:453:0x0796), top: B:457:0x00ed }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean a(int r30, int r31) {
        /*
        // Method dump skipped, instructions count: 1974
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.map.MapController.a(int, int):boolean");
    }

    private void d() {
        MessageProxy.unRegisterMessageHandler(4000, this.x);
        MessageProxy.unRegisterMessageHandler(519, this.x);
        MessageProxy.unRegisterMessageHandler(39, this.x);
        MessageProxy.unRegisterMessageHandler(512, this.x);
        MessageProxy.unRegisterMessageHandler(65297, this.x);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_VSTREETCLICKBACKGROUND, this.x);
        MessageProxy.unRegisterMessageHandler(50, this.x);
        MessageProxy.unRegisterMessageHandler(51, this.x);
        MessageProxy.unRegisterMessageHandler(65301, this.x);
        MessageProxy.unRegisterMessageHandler(41, this.x);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.MSG_MAP_DATA_NET_RESPONSE, this.x);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_PRISM_FLOOR_ANIMATE_STOP, this.x);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean c(int r9, int r10) {
        /*
            r8 = this;
            boolean r0 = r8.a()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            java.lang.ref.SoftReference<com.baidu.platform.comapi.map.MapViewInterface> r0 = r8.d0
            if (r0 == 0) goto L_0x00c3
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L_0x0014
            goto L_0x00c3
        L_0x0014:
            com.baidu.platform.comjni.map.basemap.AppBaseMap r2 = r8.v
            int r7 = r8.nearlyRadius
            r3 = -1
            r5 = r9
            r6 = r10
            java.lang.String r0 = r2.GetNearlyObjID(r3, r5, r6, r7)
            if (r0 == 0) goto L_0x0084
            java.lang.String r2 = ""
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x0084
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: JSONException -> 0x003e
            r2.<init>(r0)     // Catch: JSONException -> 0x003e
            java.lang.String r0 = "px"
            r2.put(r0, r9)     // Catch: JSONException -> 0x003c
            java.lang.String r9 = "py"
            r2.put(r9, r10)     // Catch: JSONException -> 0x003c
            goto L_0x0043
        L_0x003c:
            r9 = move-exception
            goto L_0x0040
        L_0x003e:
            r9 = move-exception
            r2 = 0
        L_0x0040:
            r9.printStackTrace()
        L_0x0043:
            java.util.List<com.baidu.platform.comapi.map.v> r9 = r8.mListeners
            if (r9 == 0) goto L_0x00c3
            r9 = r1
            r10 = r9
        L_0x0049:
            java.util.List<com.baidu.platform.comapi.map.v> r0 = r8.mListeners
            int r0 = r0.size()
            if (r9 >= r0) goto L_0x0082
            java.util.List<com.baidu.platform.comapi.map.v> r0 = r8.mListeners
            java.lang.Object r0 = r0.get(r9)
            com.baidu.platform.comapi.map.v r0 = (com.baidu.platform.comapi.map.v) r0
            if (r2 == 0) goto L_0x007f
            if (r0 == 0) goto L_0x007f
            java.lang.String r3 = r2.toString()
            r0.b(r3)
            java.lang.String r0 = "dataset"
            org.json.JSONArray r0 = r2.optJSONArray(r0)
            if (r0 == 0) goto L_0x007f
            org.json.JSONObject r0 = r0.optJSONObject(r1)
            if (r0 == 0) goto L_0x007f
            java.lang.String r3 = "ty"
            int r0 = r0.optInt(r3)
            r3 = 90909(0x1631d, float:1.2739E-40)
            if (r0 < r3) goto L_0x007f
            r10 = 1
        L_0x007f:
            int r9 = r9 + 1
            goto L_0x0049
        L_0x0082:
            r1 = r10
            goto L_0x00c3
        L_0x0084:
            boolean r0 = r8.t
            if (r0 != 0) goto L_0x00c3
            java.util.List<com.baidu.platform.comapi.map.v> r0 = r8.mListeners
            if (r0 == 0) goto L_0x00c3
            com.baidu.platform.comapi.map.MapViewInterface r0 = r8.getMapView()
            if (r0 == 0) goto L_0x00c3
            com.baidu.platform.comapi.map.MapViewInterface r0 = r8.getMapView()
            com.baidu.platform.comapi.map.Projection r0 = r0.getProjection()
            if (r0 != 0) goto L_0x009d
            goto L_0x00c3
        L_0x009d:
            com.baidu.platform.comapi.map.MapViewInterface r0 = r8.getMapView()
            com.baidu.platform.comapi.map.Projection r0 = r0.getProjection()
            com.baidu.platform.comapi.basestruct.GeoPoint r9 = r0.fromPixels(r9, r10)
            r10 = r1
        L_0x00aa:
            java.util.List<com.baidu.platform.comapi.map.v> r0 = r8.mListeners
            int r0 = r0.size()
            if (r10 >= r0) goto L_0x00c3
            java.util.List<com.baidu.platform.comapi.map.v> r0 = r8.mListeners
            java.lang.Object r0 = r0.get(r10)
            com.baidu.platform.comapi.map.v r0 = (com.baidu.platform.comapi.map.v) r0
            if (r0 != 0) goto L_0x00bd
            goto L_0x00c0
        L_0x00bd:
            r0.b(r9)
        L_0x00c0:
            int r10 = r10 + 1
            goto L_0x00aa
        L_0x00c3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.map.MapController.c(int, int):boolean");
    }

    public void saveScreenToLocal(String str) {
        saveScreenToLocal(str, 0, 0, 0, 0);
    }

    public void setMapStatus(Bundle bundle) {
        if (a()) {
            this.v.SetMapStatus(bundle);
        }
    }

    public void setMapStatus(MapStatus mapStatus) {
        if (a() && mapStatus != null) {
            Bundle bundle = new Bundle();
            bundle.putDouble("level", (double) mapStatus.level);
            bundle.putDouble("rotation", (double) mapStatus.rotation);
            bundle.putDouble("overlooking", mapStatus.overlooking);
            bundle.putDouble("centerptx", mapStatus.centerPtX);
            bundle.putDouble("centerpty", mapStatus.centerPtY);
            bundle.putDouble("centerptz", mapStatus.centerPtZ);
            bundle.putInt("left", mapStatus.winRound.left);
            bundle.putInt("right", mapStatus.winRound.right);
            bundle.putInt(GalleryOpenProvider.ALBUM_TAG_TOP, mapStatus.winRound.top);
            bundle.putInt(GalleryOpenProvider.ALBUM_TAG_BOTTOM, mapStatus.winRound.bottom);
            bundle.putLong("gleft", mapStatus.geoRound.left);
            bundle.putLong("gbottom", mapStatus.geoRound.bottom);
            bundle.putLong("gtop", mapStatus.geoRound.top);
            bundle.putLong("gright", mapStatus.geoRound.right);
            bundle.putFloat("yoffset", mapStatus.yOffset);
            bundle.putFloat("xoffset", mapStatus.xOffset);
            bundle.putInt("animatime", mapStatus.animationTime);
            bundle.putInt("animation", mapStatus.hasAnimation);
            bundle.putInt("animationType", mapStatus.animationType);
            bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
            bundle.putString("panoid", mapStatus.panoId);
            bundle.putInt("autolink", 0);
            bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
            bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
            bundle.putInt("ssext", mapStatus.streetExt);
            bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
            bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
            bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
            mapStatusChangeStart();
            this.v.SetMapStatus(bundle);
        }
    }

    public void setMapStatusWithAnimation(MapStatus mapStatus, int i) {
        if (a() && this.v != null && mapStatus != null) {
            Bundle bundle = new Bundle();
            bundle.putDouble("level", (double) mapStatus.level);
            bundle.putDouble("rotation", (double) mapStatus.rotation);
            bundle.putDouble("overlooking", mapStatus.overlooking);
            if (isCompass || this.J) {
                bundle.putDouble("centerptx", mapStatus.centerPtX);
                bundle.putDouble("centerpty", mapStatus.centerPtY);
            } else if (this.q == null || !this.s) {
                LatLng latLng = this.r;
                if (latLng == null || !this.s) {
                    bundle.putDouble("centerptx", mapStatus.centerPtX);
                    bundle.putDouble("centerpty", mapStatus.centerPtY);
                } else {
                    GeoPoint ll2mc = CoordUtil.ll2mc(latLng);
                    bundle.putDouble("centerptx", ll2mc.getLongitudeE6());
                    bundle.putDouble("centerpty", ll2mc.getLatitudeE6());
                }
            } else {
                Projection projection = this.d0.get().getProjection();
                Point point = this.q;
                GeoPoint fromPixels = projection.fromPixels(point.x, point.y);
                bundle.putDouble("centerptx", fromPixels.getLongitudeE6());
                bundle.putDouble("centerpty", fromPixels.getLatitudeE6());
            }
            bundle.putDouble("centerptz", mapStatus.centerPtZ);
            bundle.putInt("left", mapStatus.winRound.left);
            bundle.putInt("right", mapStatus.winRound.right);
            bundle.putInt(GalleryOpenProvider.ALBUM_TAG_TOP, mapStatus.winRound.top);
            bundle.putInt(GalleryOpenProvider.ALBUM_TAG_BOTTOM, mapStatus.winRound.bottom);
            bundle.putLong("gleft", mapStatus.geoRound.left);
            bundle.putLong("gright", mapStatus.geoRound.right);
            bundle.putLong("gbottom", mapStatus.geoRound.bottom);
            bundle.putLong("gtop", mapStatus.geoRound.top);
            bundle.putFloat("xoffset", mapStatus.xOffset);
            bundle.putFloat("yoffset", mapStatus.yOffset);
            bundle.putInt("animation", 1);
            bundle.putInt("animatime", i);
            bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
            bundle.putString("panoid", mapStatus.panoId);
            bundle.putInt("autolink", 0);
            bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
            bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
            bundle.putInt("ssext", mapStatus.streetExt);
            bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
            bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
            bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
            mapStatusChangeStart();
            this.mIsAnimating = true;
            this.v.SetMapStatus(bundle);
        }
    }

    public void setMapStatusWithAnimation(MapStatus mapStatus, int i, int i2) {
        if (a() && this.v != null && mapStatus != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("animationType", i);
            bundle.putInt("animatime", i2);
            bundle.putInt("left", mapStatus.winRound.left);
            bundle.putInt("right", mapStatus.winRound.right);
            bundle.putInt(GalleryOpenProvider.ALBUM_TAG_TOP, mapStatus.winRound.top);
            bundle.putInt(GalleryOpenProvider.ALBUM_TAG_BOTTOM, mapStatus.winRound.bottom);
            if (i != 4) {
                bundle.putDouble("level", (double) mapStatus.level);
                bundle.putDouble("rotation", (double) mapStatus.rotation);
                bundle.putDouble("overlooking", mapStatus.overlooking);
                bundle.putDouble("centerptx", mapStatus.centerPtX);
                bundle.putDouble("centerpty", mapStatus.centerPtY);
                bundle.putDouble("centerptz", mapStatus.centerPtZ);
                bundle.putLong("gleft", mapStatus.geoRound.left);
                bundle.putLong("gright", mapStatus.geoRound.right);
                bundle.putLong("gbottom", mapStatus.geoRound.bottom);
                bundle.putLong("gtop", mapStatus.geoRound.top);
                bundle.putFloat("xoffset", mapStatus.xOffset);
                bundle.putFloat("yoffset", mapStatus.yOffset);
                bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
                bundle.putString("panoid", mapStatus.panoId);
                bundle.putInt("autolink", 0);
                bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
                bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
                bundle.putInt("ssext", mapStatus.streetExt);
                bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
                bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
                bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
            }
            this.v.SetNewMapStatus(bundle);
        }
    }

    private void b() {
        MessageProxy.registerMessageHandler(4000, this.x);
        MessageProxy.registerMessageHandler(519, this.x);
        MessageProxy.registerMessageHandler(39, this.x);
        MessageProxy.registerMessageHandler(512, this.x);
        MessageProxy.registerMessageHandler(65297, this.x);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_VSTREETCLICKBACKGROUND, this.x);
        MessageProxy.registerMessageHandler(50, this.x);
        MessageProxy.registerMessageHandler(51, this.x);
        MessageProxy.registerMessageHandler(65301, this.x);
        MessageProxy.registerMessageHandler(41, this.x);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.MSG_MAP_DATA_NET_RESPONSE, this.x);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_PRISM_FLOOR_ANIMATE_STOP, this.x);
    }

    private void a(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        c = (float) x;
        d = (float) y;
        MapMsgProc(4, 0, x | (y << 16));
        e = true;
        this.f0 = motionEvent.getDownTime();
    }

    private boolean a(int i, int i2, boolean z) {
        SoftReference<MapViewInterface> softReference = this.d0;
        if (!(softReference == null || softReference.get() == null)) {
            int zoomUnitsInMeter = (int) (getZoomUnitsInMeter() * ((double) this.nearlyRadius));
            MapViewInterface mapViewInterface = this.d0.get();
            for (int size = mapViewInterface.getBmlayers().size() - 1; size >= 0; size--) {
                if (mapViewInterface.getBmlayers().get(size).a(i, i2, zoomUnitsInMeter, z, this.V)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00bd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean a(int r18, int r19, int r20) {
        /*
            r17 = this;
            r0 = r17
            boolean r1 = r17.a()
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            java.lang.ref.SoftReference<com.baidu.platform.comapi.map.MapViewInterface> r1 = r0.d0
            if (r1 == 0) goto L_0x00c4
            java.lang.Object r1 = r1.get()
            if (r1 != 0) goto L_0x0016
            goto L_0x00c4
        L_0x0016:
            java.lang.ref.SoftReference<com.baidu.platform.comapi.map.MapViewInterface> r1 = r0.d0
            java.lang.Object r1 = r1.get()
            com.baidu.platform.comapi.map.MapViewInterface r1 = (com.baidu.platform.comapi.map.MapViewInterface) r1
            r3 = 1
            r4 = -1
            r5 = 0
            java.util.List r7 = r1.getOverlays()     // Catch: JSONException -> 0x0089
            int r7 = r7.size()     // Catch: JSONException -> 0x0089
            int r7 = r7 - r3
        L_0x002b:
            if (r7 < 0) goto L_0x0085
            java.util.List r8 = r1.getOverlays()     // Catch: JSONException -> 0x0089
            java.lang.Object r8 = r8.get(r7)     // Catch: JSONException -> 0x0089
            com.baidu.platform.comapi.map.Overlay r8 = (com.baidu.platform.comapi.map.Overlay) r8     // Catch: JSONException -> 0x0089
            int r9 = r8.mType     // Catch: JSONException -> 0x0089
            r10 = 27
            if (r9 == r10) goto L_0x003e
            goto L_0x0082
        L_0x003e:
            long r5 = r8.mLayerID     // Catch: JSONException -> 0x0089
            int r8 = r0.nearlyRadius     // Catch: JSONException -> 0x0089
            double r8 = (double) r8     // Catch: JSONException -> 0x0089
            double r10 = r17.getZoomUnitsInMeter()     // Catch: JSONException -> 0x0089
            double r8 = r8 * r10
            int r8 = (int) r8     // Catch: JSONException -> 0x0089
            com.baidu.platform.comjni.map.basemap.AppBaseMap r11 = r0.v     // Catch: JSONException -> 0x0089
            if (r11 == 0) goto L_0x0082
            r12 = r5
            r14 = r19
            r15 = r20
            r16 = r8
            java.lang.String r8 = r11.GetNearlyObjID(r12, r14, r15, r16)     // Catch: JSONException -> 0x0089
            if (r8 == 0) goto L_0x0082
            java.lang.String r9 = ""
            boolean r9 = r8.equals(r9)     // Catch: JSONException -> 0x0089
            if (r9 != 0) goto L_0x0082
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: JSONException -> 0x0089
            r7.<init>(r8)     // Catch: JSONException -> 0x0089
            java.lang.String r8 = "dataset"
            org.json.JSONArray r7 = r7.getJSONArray(r8)     // Catch: JSONException -> 0x0089
            java.lang.Object r7 = r7.get(r2)     // Catch: JSONException -> 0x0089
            org.json.JSONObject r7 = (org.json.JSONObject) r7     // Catch: JSONException -> 0x0089
            java.lang.String r8 = "itemindex"
            int r8 = r7.getInt(r8)     // Catch: JSONException -> 0x0089
            java.lang.String r9 = "clickindex"
            int r2 = r7.optInt(r9, r4)     // Catch: JSONException -> 0x008a
            r11 = r2
            r2 = r3
            goto L_0x008b
        L_0x0082:
            int r7 = r7 + -1
            goto L_0x002b
        L_0x0085:
            r10 = r4
            r11 = r10
            r13 = r5
            goto L_0x008d
        L_0x0089:
            r8 = r4
        L_0x008a:
            r11 = r4
        L_0x008b:
            r13 = r5
            r10 = r8
        L_0x008d:
            r5 = r18
            if (r5 != r3) goto L_0x00c4
            com.baidu.platform.comapi.map.MapViewListener r3 = r17.getMapViewListener()
            if (r3 == 0) goto L_0x00c4
            com.baidu.platform.comapi.map.MapViewInterface r3 = r17.getMapView()
            if (r3 == 0) goto L_0x00c4
            com.baidu.platform.comapi.map.MapViewInterface r3 = r17.getMapView()
            com.baidu.platform.comapi.map.Projection r3 = r3.getProjection()
            if (r3 == 0) goto L_0x00c4
            com.baidu.platform.comapi.map.Projection r1 = r1.getProjection()
            r3 = r19
            r5 = r20
            com.baidu.platform.comapi.basestruct.GeoPoint r12 = r1.fromPixels(r3, r5)
            if (r11 == r4) goto L_0x00bd
            com.baidu.platform.comapi.map.MapViewListener r9 = r17.getMapViewListener()
            r9.onClickedItem(r10, r11, r12, r13)
            goto L_0x00c4
        L_0x00bd:
            com.baidu.platform.comapi.map.MapViewListener r0 = r17.getMapViewListener()
            r0.onClickedItem(r10, r12, r13)
        L_0x00c4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.map.MapController.a(int, int, int):boolean");
    }

    private MapStatus a(boolean z) {
        if (!a()) {
            return new MapStatus();
        }
        Bundle GetMapStatus = this.v.GetMapStatus(z);
        if (GetMapStatus == null) {
            return new MapStatus();
        }
        MapStatus mapStatus = new MapStatus();
        mapStatus.level = (float) GetMapStatus.getDouble("level");
        mapStatus.rotation = (int) GetMapStatus.getDouble("rotation");
        mapStatus.overlooking = (double) ((int) GetMapStatus.getDouble("overlooking"));
        mapStatus.centerPtX = GetMapStatus.getDouble("centerptx");
        mapStatus.centerPtY = GetMapStatus.getDouble("centerpty");
        mapStatus.centerPtZ = GetMapStatus.getDouble("centerptz");
        mapStatus.winRound.left = GetMapStatus.getInt("left");
        mapStatus.winRound.right = GetMapStatus.getInt("right");
        mapStatus.winRound.top = GetMapStatus.getInt(GalleryOpenProvider.ALBUM_TAG_TOP);
        mapStatus.winRound.bottom = GetMapStatus.getInt(GalleryOpenProvider.ALBUM_TAG_BOTTOM);
        mapStatus.geoRound.left = GetMapStatus.getLong("gleft");
        mapStatus.geoRound.right = GetMapStatus.getLong("gright");
        mapStatus.geoRound.top = GetMapStatus.getLong("gtop");
        mapStatus.geoRound.bottom = GetMapStatus.getLong("gbottom");
        mapStatus.xOffset = GetMapStatus.getFloat("xoffset");
        mapStatus.yOffset = GetMapStatus.getFloat("yoffset");
        boolean z2 = false;
        mapStatus.bfpp = GetMapStatus.getInt("bfpp") == 1;
        mapStatus.panoId = GetMapStatus.getString("panoid");
        mapStatus.streetIndicateAngle = GetMapStatus.getFloat("siangle");
        mapStatus.isBirdEye = GetMapStatus.getInt("isbirdeye") == 1;
        mapStatus.streetExt = GetMapStatus.getInt("ssext");
        mapStatus.roadOffsetX = GetMapStatus.getFloat("roadOffsetX");
        mapStatus.roadOffsetY = GetMapStatus.getFloat("roadOffsetY");
        if (GetMapStatus.getInt("boverlookback") == 1) {
            z2 = true;
        }
        mapStatus.bOverlookSpringback = z2;
        mapStatus.minOverlooking = (int) GetMapStatus.getFloat("minoverlook");
        mapStatus.xScreenOffset = GetMapStatus.getFloat("xScreenOffset");
        mapStatus.yScreenOffset = GetMapStatus.getFloat("yScreenOffset");
        mapStatus.adapterZoomUnits = GetMapStatus.getFloat("adapterZoomUnits");
        MapStatus.GeoBound geoBound = mapStatus.geoRound;
        if (geoBound.left <= -20037508) {
            geoBound.left = -20037508;
        }
        if (geoBound.right >= 20037508) {
            geoBound.right = 20037508;
        }
        if (geoBound.top >= 20037508) {
            geoBound.top = 20037508;
        }
        if (geoBound.bottom <= -20037508) {
            geoBound.bottom = -20037508;
        }
        return mapStatus;
    }
}
