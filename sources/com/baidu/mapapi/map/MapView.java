package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.MapViewLayoutParams;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.BMapManagerInternal;
import com.baidu.mapsdkplatform.comapi.MapAuthListener;
import com.baidu.mapsdkplatform.comapi.commonutils.AssetsLoadUtil;
import com.baidu.mapsdkplatform.comapi.map.c;
import com.baidu.mapsdkplatform.comapi.map.q;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.mapsdkplatform.comapi.map.y;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.v;
import com.baidu.platform.comapi.store.MapLanguageRecord;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.util.h;
import com.oplus.aiunit.vision.j5i;
import com.oplus.aiunit.vision.kk;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyleKt;
import com.oplus.tblplayer.monitor.ErrorCode;
import java.util.HashMap;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public final class MapView extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    private static final String f672a = "MapView";
    private static String b;
    private static int c;
    private static int d;
    private static final SparseIntArray e;
    private int A;
    private int B;
    private int C;
    private int D;
    private MapSurfaceView f;
    private BaiduMap g;
    private ImageView h;
    private Bitmap i;
    private y j;
    private Point k;
    private Point l;
    private RelativeLayout m;
    private TextView n;
    private TextView o;
    private ImageView p;
    private Context q;
    private float x;
    private int y;
    private int z;
    private final Object r = new Object();
    private boolean s = false;
    private MapAuthListener t = new a();
    private int u = LogoPosition.logoPostionleftBottom.ordinal();
    private boolean v = true;
    private boolean w = true;
    private boolean E = false;

    /* loaded from: classes.dex */
    public class a implements MapAuthListener {
        public a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.MapAuthListener
        public void setAuthParam(String str) {
            synchronized (MapView.this.r) {
                if (!MapView.this.s) {
                    if (str != null) {
                        h.b().a(str, com.baidu.platform.comjni.base.sdkauth.a.ParkingSpace.a());
                    }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements c.AbstractC0031c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CustomMapStyleCallBack f674a;
        final /* synthetic */ MapCustomStyleOptions b;

        public b(CustomMapStyleCallBack customMapStyleCallBack, MapCustomStyleOptions mapCustomStyleOptions) {
            this.f674a = customMapStyleCallBack;
            this.b = mapCustomStyleOptions;
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.c.AbstractC0031c
        public void onCustomMapStyleLoadFailed(int i, String str, String str2) {
            HashMap hashMap = new HashMap();
            hashMap.put("O", "local");
            hashMap.put(ExifInterface.LONGITUDE_EAST, "0");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "CS", "0", hashMap);
            CustomMapStyleCallBack customMapStyleCallBack = this.f674a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadFailed(i, str, str2)) && !MapView.this.E) {
                MapView.this.a(str2, this.b);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.c.AbstractC0031c
        public void onCustomMapStyleLoadSuccess(boolean z, String str) {
            HashMap hashMap = new HashMap();
            hashMap.put("O", "online");
            hashMap.put(ExifInterface.LONGITUDE_EAST, "1");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "CS", "0", hashMap);
            CustomMapStyleCallBack customMapStyleCallBack = this.f674a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadSuccess(z, str)) && z && !TextUtils.isEmpty(str)) {
                MapView.this.a(str, "");
                MapView.this.setMapCustomStyleEnable(true);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.c.AbstractC0031c
        public void onPreLoadLastCustomMapStyle(String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f674a;
            if (customMapStyleCallBack == null || !customMapStyleCallBack.onPreLoadLastCustomMapStyle(str)) {
                MapView.this.a(str, this.b);
                MapView.this.E = true;
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements v {
        public c() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void c() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void d() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(MotionEvent motionEvent) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b(s sVar) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void c(s sVar) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void d(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void c(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean d(Point point, Point point2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(GL10 gl10, s sVar) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b(String str) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean c(Point point, Point point2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(boolean z) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean b(Point point, Point point2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(boolean z, int i) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(Point point, Point point2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(Point point, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(MotionEvent motionEvent, float f, float f2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(BmDrawItem bmDrawItem) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(String str) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(s sVar) {
            if (MapView.this.f != null && MapView.this.f.getController() != null) {
                float zoomLevel = MapView.this.f.getZoomLevel();
                if (zoomLevel < MapView.this.f.getController().mMinZoomLevel) {
                    zoomLevel = MapView.this.f.getController().mMinZoomLevel;
                } else if (zoomLevel > MapView.this.f.getController().mMaxZoomLevel) {
                    zoomLevel = MapView.this.f.getController().mMaxZoomLevel;
                }
                if (Math.abs(MapView.this.x - zoomLevel) > 0.0f) {
                    MapView.this.updateScaleUI(zoomLevel);
                }
                MapView.this.a();
                MapView.this.requestLayout();
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void onFirstMapTileLoaded() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void e(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void f(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void g(GeoPoint geoPoint) {
        }
    }

    /* loaded from: classes.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            float zoomLevel = MapView.this.f.getZoomLevel();
            float f = zoomLevel - 1.0f;
            double d = (double) zoomLevel;
            if (Math.floor(d) != d) {
                f = (float) Math.floor(d);
            }
            if (MapView.this.f.getController() != null) {
                float max = Math.max(f, MapView.this.f.getController().mMinZoomLevel);
                BaiduMap.mapStatusReason |= 16;
                MapView.this.f.setZoomLevel(max);
            }
        }
    }

    /* loaded from: classes.dex */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            float zoomLevel = MapView.this.f.getZoomLevel();
            float f = 1.0f + zoomLevel;
            double d = (double) zoomLevel;
            if (((int) Math.ceil(d)) != ((int) zoomLevel)) {
                f = (float) Math.ceil(d);
            }
            if (MapView.this.f.getController() != null) {
                float min = Math.min(f, MapView.this.f.getController().mMaxZoomLevel);
                BaiduMap.mapStatusReason |= 16;
                MapView.this.f.setZoomLevel(min);
            }
        }
    }

    /* loaded from: classes.dex */
    public class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f678a;

        public f(View view) {
            this.f678a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapView.this.removeView(this.f678a);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        sparseIntArray.append(3, 2000000);
        sparseIntArray.append(4, 1000000);
        sparseIntArray.append(5, ErrorCode.REASON_RD_METADATA);
        sparseIntArray.append(6, 200000);
        sparseIntArray.append(7, 100000);
        sparseIntArray.append(8, 50000);
        sparseIntArray.append(9, 25000);
        sparseIntArray.append(10, 20000);
        sparseIntArray.append(11, 10000);
        sparseIntArray.append(12, 5000);
        sparseIntArray.append(13, 2000);
        sparseIntArray.append(14, 1000);
        sparseIntArray.append(15, 500);
        sparseIntArray.append(16, 200);
        sparseIntArray.append(17, 100);
        sparseIntArray.append(18, 50);
        sparseIntArray.append(19, 20);
        sparseIntArray.append(20, 10);
        sparseIntArray.append(21, 5);
        sparseIntArray.append(22, 2);
        sparseIntArray.append(23, 2);
        sparseIntArray.append(24, 2);
        sparseIntArray.append(25, 2);
        sparseIntArray.append(26, 2);
    }

    public MapView(Context context) {
        super(context);
        a(context, (BaiduMapOptions) null);
    }

    @Deprecated
    public static void setCustomMapStylePath(String str) {
        if (str == null || str.length() == 0) {
            throw new RuntimeException("BDMapSDKException: customMapStylePath String is illegal");
        } else if (j5i.a(str)) {
            b = str;
        } else {
            throw new RuntimeException("BDMapSDKException: please check whether the customMapStylePath file exits");
        }
    }

    @Deprecated
    public static void setIconCustom(int i) {
        d = i;
    }

    @Deprecated
    public static void setLoadCustomMapStyleFileMode(int i) {
        c = i;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof MapViewLayoutParams) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            super.addView(view, layoutParams);
        }
    }

    public final LogoPosition getLogoPosition() {
        int i = this.u;
        if (i == 1) {
            return LogoPosition.logoPostionleftTop;
        }
        if (i == 2) {
            return LogoPosition.logoPostionCenterBottom;
        }
        if (i == 3) {
            return LogoPosition.logoPostionCenterTop;
        }
        if (i == 4) {
            return LogoPosition.logoPostionRightBottom;
        }
        if (i != 5) {
            return LogoPosition.logoPostionleftBottom;
        }
        return LogoPosition.logoPostionRightTop;
    }

    public final BaiduMap getMap() {
        BaiduMap baiduMap = this.g;
        baiduMap.i0 = this;
        return baiduMap;
    }

    public final int getMapLevel() {
        return e.get(Math.round(this.f.getZoomLevel()));
    }

    public Point getScaleControlPosition() {
        return this.k;
    }

    public int getScaleControlViewHeight() {
        return this.C;
    }

    public int getScaleControlViewWidth() {
        return this.D;
    }

    public Point getZoomControlsPosition() {
        return this.l;
    }

    public boolean handleMultiTouch(float f2, float f3, float f4, float f5) {
        return false;
    }

    public boolean handleTouchMove(float f2, float f3) {
        return false;
    }

    public boolean handleTouchUp(float f2, float f3) {
        return false;
    }

    public boolean inRangeOfView(float f2, float f3) {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView == null || !mapSurfaceView.inRangeOfView(f2, f3)) {
            return false;
        }
        return true;
    }

    public boolean isSetBackgroundDraw() {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView == null) {
            return false;
        }
        return mapSurfaceView.isSetBackgroundDraw();
    }

    public boolean isShowScaleControl() {
        return this.w;
    }

    public void onCreate(Context context, Bundle bundle) {
        if (bundle != null) {
            MapStatus mapStatus = (MapStatus) bundle.getParcelable("mapstatus");
            if (this.k != null) {
                this.k = (Point) bundle.getParcelable("scalePosition");
            }
            if (this.l != null) {
                this.l = (Point) bundle.getParcelable("zoomPosition");
            }
            this.v = bundle.getBoolean("mZoomControlEnabled");
            this.w = bundle.getBoolean("mScaleControlEnabled");
            this.u = bundle.getInt("logoPosition");
            setPadding(bundle.getInt("paddingLeft"), bundle.getInt("paddingTop"), bundle.getInt("paddingRight"), bundle.getInt("paddingBottom"));
        }
    }

    public final void onDestroy() {
        synchronized (this.r) {
            BaiduMap baiduMap = this.g;
            if (baiduMap != null) {
                baiduMap.d();
            }
            h.a();
            this.s = true;
            MapSurfaceView mapSurfaceView = this.f;
            if (mapSurfaceView != null) {
                mapSurfaceView.unInit();
            }
            Bitmap bitmap = this.i;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.i.recycle();
                this.i = null;
            }
            if (b != null) {
                b = null;
            }
            BMapManagerInternal.getInstance().removeMapAuthListener(this.t);
            this.j.d();
            BMapManager.destroy();
            com.baidu.mapsdkplatform.comapi.map.e.a();
            this.q = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f2;
        float f3;
        Point point;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int childCount = getChildCount();
        a(this.h);
        if (((getWidth() - this.y) - this.z) - this.h.getMeasuredWidth() <= 0 || ((getHeight() - this.A) - this.B) - this.h.getMeasuredHeight() <= 0) {
            this.y = 0;
            this.z = 0;
            this.B = 0;
            this.A = 0;
            f3 = 1.0f;
            f2 = 1.0f;
        } else {
            f3 = ((float) ((getWidth() - this.y) - this.z)) / ((float) getWidth());
            f2 = ((float) ((getHeight() - this.A) - this.B)) / ((float) getHeight());
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != null) {
                MapSurfaceView mapSurfaceView = this.f;
                if (childAt == mapSurfaceView) {
                    mapSurfaceView.layout(0, 0, getWidth(), getHeight());
                } else {
                    ImageView imageView = this.h;
                    if (childAt == imageView) {
                        float f4 = f3 * 5.0f;
                        int i11 = (int) (((float) this.y) + f4);
                        int i12 = (int) (((float) this.z) + f4);
                        float f5 = 5.0f * f2;
                        int i13 = (int) (((float) this.A) + f5);
                        int i14 = (int) (((float) this.B) + f5);
                        int i15 = this.u;
                        if (i15 == 1) {
                            i6 = imageView.getMeasuredHeight() + i13;
                            i5 = this.h.getMeasuredWidth() + i11;
                        } else if (i15 == 2) {
                            i6 = getHeight() - i14;
                            i13 = i6 - this.h.getMeasuredHeight();
                            i11 = (((getWidth() - this.h.getMeasuredWidth()) + this.y) - this.z) / 2;
                            i5 = (((this.h.getMeasuredWidth() + getWidth()) + this.y) - this.z) / 2;
                        } else if (i15 != 3) {
                            if (i15 == 4) {
                                i9 = getHeight() - i14;
                                i13 = i9 - this.h.getMeasuredHeight();
                                i8 = getWidth() - i12;
                                i7 = this.h.getMeasuredWidth();
                            } else if (i15 != 5) {
                                i6 = getHeight() - i14;
                                i5 = this.h.getMeasuredWidth() + i11;
                                i13 = i6 - this.h.getMeasuredHeight();
                            } else {
                                i9 = imageView.getMeasuredHeight() + i13;
                                i8 = getWidth() - i12;
                                i7 = this.h.getMeasuredWidth();
                            }
                            i6 = i9;
                            i5 = i8;
                            i11 = i5 - i7;
                        } else {
                            i6 = imageView.getMeasuredHeight() + i13;
                            i11 = (((getWidth() - this.h.getMeasuredWidth()) + this.y) - this.z) / 2;
                            i5 = (((this.h.getMeasuredWidth() + getWidth()) + this.y) - this.z) / 2;
                        }
                        this.h.layout(i11, i13, i5, i6);
                    } else {
                        y yVar = this.j;
                        if (childAt != yVar) {
                            RelativeLayout relativeLayout = this.m;
                            if (childAt == relativeLayout) {
                                a(relativeLayout);
                                Point point2 = this.k;
                                if (point2 == null) {
                                    this.D = this.m.getMeasuredWidth();
                                    this.C = this.m.getMeasuredHeight();
                                    int i16 = (int) ((5.0f * f3) + ((float) this.y));
                                    int height = (getHeight() - ((int) kk.a(f2, 5.0f, (float) this.B, 56.0f))) - this.h.getMeasuredHeight();
                                    this.m.layout(i16, height, this.D + i16, this.C + height);
                                } else {
                                    RelativeLayout relativeLayout2 = this.m;
                                    int i17 = point2.x;
                                    relativeLayout2.layout(i17, point2.y, relativeLayout2.getMeasuredWidth() + i17, this.m.getMeasuredHeight() + this.k.y);
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams instanceof MapViewLayoutParams) {
                                    MapViewLayoutParams mapViewLayoutParams = (MapViewLayoutParams) layoutParams;
                                    if (mapViewLayoutParams.c == MapViewLayoutParams.ELayoutMode.absoluteMode) {
                                        point = mapViewLayoutParams.b;
                                    } else {
                                        GeoPoint ll2mc = CoordUtil.ll2mc(mapViewLayoutParams.f679a);
                                        if (this.f.getBaseMap() != null) {
                                            point = this.f.getBaseMap().a(ll2mc);
                                        } else {
                                            point = new Point();
                                        }
                                    }
                                    a(childAt);
                                    int measuredWidth = childAt.getMeasuredWidth();
                                    int measuredHeight = childAt.getMeasuredHeight();
                                    float f6 = mapViewLayoutParams.d;
                                    float f7 = mapViewLayoutParams.e;
                                    int i18 = ((int) (((float) point.x) - (f6 * ((float) measuredWidth)))) + mapViewLayoutParams.g;
                                    int i19 = ((int) (((float) point.y) - (f7 * ((float) measuredHeight)))) + mapViewLayoutParams.f;
                                    childAt.layout(i18, i19, measuredWidth + i18, measuredHeight + i19);
                                }
                            }
                        } else if (yVar.c()) {
                            a(this.j);
                            Point point3 = this.l;
                            if (point3 == null) {
                                int height2 = (int) ((((float) (getHeight() - 15)) * f2) + ((float) this.A));
                                int width = (int) ((((float) (getWidth() - 15)) * f3) + ((float) this.y));
                                int measuredWidth2 = width - this.j.getMeasuredWidth();
                                int measuredHeight2 = height2 - this.j.getMeasuredHeight();
                                if (this.u == 4) {
                                    height2 -= this.h.getMeasuredHeight();
                                    measuredHeight2 -= this.h.getMeasuredHeight();
                                }
                                this.j.layout(measuredWidth2, measuredHeight2, width, height2);
                            } else {
                                y yVar2 = this.j;
                                int i20 = point3.x;
                                yVar2.layout(i20, point3.y, yVar2.getMeasuredWidth() + i20, this.j.getMeasuredHeight() + this.l.y);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void onPause() {
        this.f.onPause();
    }

    public final void onResume() {
        this.f.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        BaiduMap baiduMap;
        if (bundle != null && (baiduMap = this.g) != null) {
            bundle.putParcelable("mapstatus", baiduMap.getMapStatus());
            bundle.putBoolean("mZoomControlEnabled", this.v);
            bundle.putBoolean("mScaleControlEnabled", this.w);
            bundle.putInt("logoPosition", this.u);
            bundle.putInt("paddingLeft", this.y);
            bundle.putInt("paddingTop", this.A);
            bundle.putInt("paddingRight", this.z);
            bundle.putInt("paddingBottom", this.B);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view != this.h) {
            if (d()) {
                super.removeView(view);
            } else {
                MapTaskManager.postToMainThread(new f(view), 0);
            }
        }
    }

    public final void setLogoPosition(LogoPosition logoPosition) {
        if (logoPosition == null) {
            this.u = LogoPosition.logoPostionleftBottom.ordinal();
        } else {
            this.u = logoPosition.ordinal();
        }
        requestLayout();
    }

    public void setMapCustomStyle(MapCustomStyleOptions mapCustomStyleOptions, CustomMapStyleCallBack customMapStyleCallBack) {
        if (mapCustomStyleOptions != null) {
            String customMapStyleId = mapCustomStyleOptions.getCustomMapStyleId();
            if (customMapStyleId == null || customMapStyleId.isEmpty()) {
                String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
                if (localCustomStyleFilePath != null && !localCustomStyleFilePath.isEmpty()) {
                    a(localCustomStyleFilePath, "");
                    setMapCustomStyleEnable(true);
                    return;
                }
                return;
            }
            com.baidu.mapsdkplatform.comapi.map.c.a().a(this.q, customMapStyleId, new b(customMapStyleCallBack, mapCustomStyleOptions));
        }
    }

    public void setMapCustomStyleEnable(boolean z) {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView != null && mapSurfaceView.getBaseMap() != null) {
            this.f.getBaseMap().r(z);
        }
    }

    public void setMapCustomStylePath(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("O", "local");
        hashMap.put(ExifInterface.LONGITUDE_EAST, "1");
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "CS", "0", hashMap);
        a(str, "");
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.y = i;
        this.A = i2;
        this.z = i3;
        this.B = i4;
    }

    public void setScaleControlPosition(Point point) {
        int i;
        if (point != null && (i = point.x) >= 0 && point.y >= 0 && i <= getWidth() && point.y <= getHeight()) {
            this.k = point;
            requestLayout();
        }
    }

    public void setSupBackgroundDraw(boolean z) {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView != null) {
            mapSurfaceView.setSupBackgroundDraw(z);
        }
    }

    public void setUpViewEventToMapView(MotionEvent motionEvent) {
        this.f.onTouchEvent(motionEvent);
    }

    public final void setZOrderMediaOverlay(boolean z) {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView != null) {
            mapSurfaceView.setZOrderMediaOverlay(z);
        }
    }

    public void setZoomControlsPosition(Point point) {
        int i;
        if (point != null && (i = point.x) >= 0 && point.y >= 0 && i <= getWidth() && point.y <= getHeight()) {
            this.l = point;
            requestLayout();
        }
    }

    public void showScaleControl(boolean z) {
        int i;
        RelativeLayout relativeLayout = this.m;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        relativeLayout.setVisibility(i);
        this.w = z;
    }

    public void showZoomControls(boolean z) {
        int i;
        if (this.j.c()) {
            y yVar = this.j;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            yVar.setVisibility(i);
            this.v = z;
        }
    }

    public void updateScaleUI(float f2) {
        String str;
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView != null && mapSurfaceView.getController() != null) {
            int i = e.get(Math.round(f2));
            int zoomUnitsInMeter = (int) (((double) i) / this.f.getController().getZoomUnitsInMeter());
            ImageView imageView = this.p;
            if (imageView != null) {
                int i2 = zoomUnitsInMeter / 2;
                imageView.setPadding(i2, 0, i2, 0);
            }
            if (i >= 1000) {
                if (this.g.getMapLanguage() == MapLanguage.ENGLISH) {
                    str = String.format(" %dkm ", Integer.valueOf(i / 1000));
                } else {
                    str = String.format(" %d公里 ", Integer.valueOf(i / 1000));
                }
            } else if (this.g.getMapLanguage() == MapLanguage.ENGLISH) {
                str = String.format(" %dm ", Integer.valueOf(i));
            } else {
                str = String.format(" %d米 ", Integer.valueOf(i));
            }
            TextView textView = this.n;
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView2 = this.o;
            if (textView2 != null) {
                textView2.setText(str);
            }
            this.x = f2;
        }
    }

    private void b() {
        this.g.setMapLanguage(MapLanguageRecord.newInstance().getMapLanguage(), false);
    }

    private boolean c() {
        try {
            Class.forName("com.baidu.bmfmap.map.FlutterMapView");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean d() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    private void e() {
        HashMap hashMap = new HashMap();
        if (c()) {
            hashMap.put(ExifInterface.GPS_DIRECTION_TRUE, "1");
        } else {
            hashMap.put(ExifInterface.GPS_DIRECTION_TRUE, "0");
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "M", "0", hashMap);
    }

    private void c(Context context) {
        y yVar = new y(context, false);
        this.j = yVar;
        if (yVar.c()) {
            this.j.setOnZoomOutClickListener(new d());
            this.j.setOnZoomInClickListener(new e());
            addView(this.j);
        }
    }

    private void b(Context context) {
        this.m = new RelativeLayout(context);
        this.m.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.n = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.n.setTextColor(Color.parseColor("#FFFFFF"));
        this.n.setTextSize(2, 11.0f);
        TextView textView = this.n;
        textView.setTypeface(textView.getTypeface(), 1);
        this.n.setLayoutParams(layoutParams);
        this.n.setId(Integer.MAX_VALUE);
        this.m.addView(this.n);
        this.o = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(14);
        this.o.setTextColor(Color.parseColor(WatermarkMasterStyleKt.PURE_COLOR_BLACK));
        this.o.setTextSize(2, 11.0f);
        this.o.setLayoutParams(layoutParams2);
        this.m.addView(this.o);
        this.p = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.n.getId());
        ImageView imageView = this.p;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams3);
            Bitmap loadAssetsFile = AssetsLoadUtil.loadAssetsFile("icon_scale.9.png", context);
            if (loadAssetsFile != null) {
                byte[] ninePatchChunk = loadAssetsFile.getNinePatchChunk();
                if (NinePatch.isNinePatchChunk(ninePatchChunk)) {
                    this.p.setBackgroundDrawable(new NinePatchDrawable(loadAssetsFile, ninePatchChunk, new Rect(), null));
                }
            }
            this.m.addView(this.p);
        }
        addView(this.m);
    }

    /* access modifiers changed from: private */
    public void a(String str, MapCustomStyleOptions mapCustomStyleOptions) {
        if (!TextUtils.isEmpty(str)) {
            a(str, "");
            setMapCustomStyleEnable(true);
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (!TextUtils.isEmpty(localCustomStyleFilePath)) {
            a(localCustomStyleFilePath, "");
            setMapCustomStyleEnable(true);
        }
    }

    public MapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, (BaiduMapOptions) null);
    }

    private void a(Context context, BaiduMapOptions baiduMapOptions) {
        Point point;
        Point point2;
        LogoPosition logoPosition;
        this.q = context;
        com.baidu.mapsdkplatform.comapi.map.e.c();
        BMapManager.init();
        if (SysOSUtil.getAuthToken() != null) {
            synchronized (this.r) {
                h.b().a(SysOSUtil.getAuthToken(), com.baidu.platform.comjni.base.sdkauth.a.ParkingSpace.a() | com.baidu.platform.comjni.base.sdkauth.a.WaterMark.a());
                this.s = false;
            }
        } else {
            BMapManagerInternal.getInstance().setMapAuthListener(this.t);
            PermissionCheck.permissionCheck();
        }
        a(context, baiduMapOptions, b, c);
        a(context);
        c(context);
        if (baiduMapOptions != null && !baiduMapOptions.h) {
            this.j.setVisibility(4);
        }
        b(context);
        if (baiduMapOptions != null && !baiduMapOptions.i) {
            this.m.setVisibility(4);
        }
        if (!(baiduMapOptions == null || (logoPosition = baiduMapOptions.j) == null)) {
            this.u = logoPosition.ordinal();
        }
        if (!(baiduMapOptions == null || (point2 = baiduMapOptions.l) == null)) {
            this.l = point2;
        }
        if (!(baiduMapOptions == null || (point = baiduMapOptions.k) == null)) {
            this.k = point;
        }
        e();
        b();
    }

    public MapView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, (BaiduMapOptions) null);
    }

    public void cancelRenderMap() {
    }

    public void renderMap() {
    }

    @Deprecated
    public static void setMapCustomEnable(boolean z) {
    }

    public MapView(Context context, BaiduMapOptions baiduMapOptions) {
        super(context);
        a(context, baiduMapOptions);
    }

    private void a(Context context, BaiduMapOptions baiduMapOptions, String str, int i) {
        MapSurfaceView mapSurfaceView = new MapSurfaceView(context);
        this.f = mapSurfaceView;
        if (baiduMapOptions != null) {
            this.g = new BaiduMap(context, mapSurfaceView, baiduMapOptions.a());
        } else {
            this.g = new BaiduMap(context, mapSurfaceView, (q) null);
        }
        addView(this.f);
        c cVar = new c();
        if (this.f.getBaseMap() != null) {
            this.f.getBaseMap().a(cVar);
        }
    }

    public void handleTouchDown(float f2, float f3) {
    }

    public void setCustomStyleFilePathAndMode(String str, int i) {
    }

    private void a(Context context) {
        int densityDpi = SysOSUtil.getDensityDpi();
        Bitmap loadAssetsFile = AssetsLoadUtil.loadAssetsFile(densityDpi < 180 ? "logo_l.png" : "logo_h.png", context);
        if (loadAssetsFile != null) {
            if (densityDpi > 480) {
                Matrix matrix = new Matrix();
                matrix.postScale(2.0f, 2.0f);
                this.i = Bitmap.createBitmap(loadAssetsFile, 0, 0, loadAssetsFile.getWidth(), loadAssetsFile.getHeight(), matrix, true);
            } else if (densityDpi > 320) {
                Matrix matrix2 = new Matrix();
                matrix2.postScale(1.5f, 1.5f);
                this.i = Bitmap.createBitmap(loadAssetsFile, 0, 0, loadAssetsFile.getWidth(), loadAssetsFile.getHeight(), matrix2, true);
            } else {
                this.i = loadAssetsFile;
            }
            if (this.i != null) {
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageBitmap(this.i);
                addView(this.h);
            }
        }
    }

    /* access modifiers changed from: private */
    public void a() {
        y yVar = this.j;
        if (yVar != null && yVar.c() && this.f.getBaseMap() != null) {
            float f2 = this.f.getBaseMap().y().f931a;
            boolean z = true;
            this.j.setIsZoomOutEnabled(f2 > this.f.getBaseMap().e);
            y yVar2 = this.j;
            if (f2 >= this.f.getBaseMap().d) {
                z = false;
            }
            yVar2.setIsZoomInEnabled(z);
        }
    }

    private void a(View view) {
        int i;
        int i2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        int i3 = layoutParams.width;
        if (i3 > 0) {
            i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        } else {
            i = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        int i4 = layoutParams.height;
        if (i4 > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        } else {
            i2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(i, i2);
    }

    /* access modifiers changed from: private */
    public void a(String str, String str2) {
        MapSurfaceView mapSurfaceView = this.f;
        if (mapSurfaceView != null && mapSurfaceView.getBaseMap() != null) {
            if (TextUtils.isEmpty(str)) {
                Log.e(f672a, "customStyleFilePath is empty or null, please check!");
            } else if (!str.endsWith(".sty")) {
                Log.e(f672a, "customStyleFile format is incorrect , please check!");
            } else if (!j5i.a(str)) {
                Log.e(f672a, "customStyleFile does not exist , please check!");
            } else {
                this.f.getBaseMap().a(str, str2);
            }
        }
    }
}
