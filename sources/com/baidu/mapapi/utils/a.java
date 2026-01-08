package com.baidu.mapapi.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.android.providers.downloads.Downloads;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.common.AppTools;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.navi.NaviParaOption;
import com.baidu.mapapi.navi.TruckNaviOption;
import com.baidu.mapapi.utils.poi.DispathcPoiData;
import com.baidu.mapapi.utils.poi.PoiParaOption;
import com.baidu.mapapi.utils.route.RouteParaOption;
import com.baidu.mapframework.open.aidl.IComOpenClient;
import com.baidu.mapframework.open.aidl.a;
import com.baidu.mapframework.open.aidl.b;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.location.CoordinateType;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.verify.SignUtils;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MapOpenUtil.java */
/* loaded from: classes.dex */
public class a {
    private static double A = 0.0d;
    private static double B = 0.0d;
    private static double C = 0.0d;
    private static int D = 0;
    private static boolean E = false;
    private static String F = null;
    private static int G = 0;
    private static int H = 0;
    private static int I = 0;
    private static int J = 0;
    private static int K = 0;

    /* renamed from: a  reason: collision with root package name */
    private static final String f774a = "com.baidu.mapapi.utils.a";
    private static com.baidu.mapframework.open.aidl.a b = null;
    private static IComOpenClient c = null;
    public static int d = -1;
    private static int e;
    private static String f;
    private static String g;
    private static String h;
    private static String o;
    private static RouteParaOption.EBusStrategyType p;
    private static Thread w;
    private static int x;
    private static double y;
    private static double z;
    private static List<DispathcPoiData> i = new ArrayList();
    private static LatLng j = null;
    private static LatLng k = null;
    private static String l = null;
    private static String m = null;
    private static String n = null;
    private static String q = null;
    private static String r = null;
    private static LatLng s = null;
    private static int t = 0;
    private static boolean u = false;
    private static boolean v = false;
    static ServiceConnection L = new b();

    /* compiled from: MapOpenUtil.java */
    /* renamed from: com.baidu.mapapi.utils.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class BinderC0016a extends b.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f775a;

        public BinderC0016a(int i) {
            this.f775a = i;
        }

        @Override // com.baidu.mapframework.open.aidl.b
        public void a(IBinder iBinder) {
            Log.d(a.f774a, "onClientReady");
            if (a.c != null) {
                IComOpenClient unused = a.c = null;
            }
            IComOpenClient unused2 = a.c = IComOpenClient.a.b(iBinder);
            a.a(this.f775a);
            boolean unused3 = a.u = true;
        }
    }

    /* compiled from: MapOpenUtil.java */
    /* loaded from: classes.dex */
    public static class b implements ServiceConnection {

        /* compiled from: MapOpenUtil.java */
        /* renamed from: com.baidu.mapapi.utils.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class BinderC0017a extends b.a {
            public BinderC0017a() {
            }

            @Override // com.baidu.mapframework.open.aidl.b
            public void a(IBinder iBinder) {
                Log.d(a.f774a, "onClientReady");
                if (a.c != null) {
                    IComOpenClient unused = a.c = null;
                }
                IComOpenClient unused2 = a.c = IComOpenClient.a.b(iBinder);
                if (!a.u) {
                    a.a(a.d);
                }
                boolean unused3 = a.u = true;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (a.w != null) {
                a.w.interrupt();
            }
            String str = a.f774a;
            Log.d(str, "onServiceConnected " + componentName);
            try {
                if (a.b != null) {
                    com.baidu.mapframework.open.aidl.a unused = a.b = null;
                }
                com.baidu.mapframework.open.aidl.a unused2 = a.b = a.AbstractBinderC0022a.b(iBinder);
                a.b.a(new BinderC0017a());
            } catch (RemoteException e) {
                Log.d(a.f774a, "getComOpenClient ", e);
                if (a.b != null) {
                    com.baidu.mapframework.open.aidl.a unused3 = a.b = null;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            String str = a.f774a;
            Log.d(str, "onServiceDisconnected " + componentName);
            if (a.b != null) {
                com.baidu.mapframework.open.aidl.a unused = a.b = null;
                boolean unused2 = a.v = false;
            }
        }
    }

    /* compiled from: MapOpenUtil.java */
    /* loaded from: classes.dex */
    public static class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f777a;
        final /* synthetic */ int b;

        public c(Context context, int i) {
            this.f777a = context;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentTimeMillis = System.currentTimeMillis();
            do {
                if (System.currentTimeMillis() - currentTimeMillis > 3000) {
                    a.j(this.f777a);
                    a.a(this.b, this.f777a);
                }
            } while (!a.w.isInterrupted());
        }
    }

    private static void f(Context context) {
        Thread thread = w;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder("baidumap://map/walknavi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            j = CoordTrans.gcjToBaidu(j);
            k = CoordTrans.gcjToBaidu(k);
        }
        LatLng latLng = j;
        if (latLng != null && k != null) {
            sb.append(latLng.latitude);
            sb.append(",");
            sb.append(j.longitude);
            sb.append("&destination=");
            sb.append(k.latitude);
            sb.append(",");
            sb.append(k.longitude);
            sb.append("&src=");
            sb.append("sdk_[" + f + "]");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
            intent.setFlags(268435456);
            context.startActivity(intent);
        }
    }

    private static void g(Context context) {
        Thread thread = w;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder("baidumap://map/walknavi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            j = CoordTrans.gcjToBaidu(j);
            k = CoordTrans.gcjToBaidu(k);
        }
        LatLng latLng = j;
        if (latLng != null && k != null) {
            sb.append(latLng.latitude);
            sb.append(",");
            sb.append(j.longitude);
            sb.append("&destination=");
            sb.append(k.latitude);
            sb.append(",");
            sb.append(k.longitude);
            sb.append("&mode=walking_ar&src=");
            sb.append("sdk_[" + f + "]");
            Log.e("test", sb.toString());
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
            intent.setFlags(268435456);
            context.startActivity(intent);
        }
    }

    private static void h(Context context) {
        Thread thread = w;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder("baidumap://map/place/detail?uid=");
        sb.append(q);
        sb.append("&show_type=detail_page&src=");
        sb.append("sdk_[" + f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    private static void i(Context context) {
        Thread thread = w;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder("baidumap://map/nearbysearch?center=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            s = CoordTrans.gcjToBaidu(s);
        }
        sb.append(s.latitude);
        sb.append(",");
        sb.append(s.longitude);
        sb.append("&query=");
        sb.append(r);
        sb.append("&radius=");
        sb.append(t);
        sb.append("&src=");
        sb.append("sdk_[" + f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    public static void j(Context context) {
        if (v) {
            context.unbindService(L);
            v = false;
        }
    }

    private static boolean k() {
        String str;
        String a2;
        try {
            str = f774a;
            Log.d(str, "callDispatchTakeOutRouteRidingNavi");
            a2 = c.a("map.android.baidu.mainmap");
        } catch (RemoteException e2) {
            Log.d(f774a, "callDispatchTakeOut exception", e2);
        }
        if (a2 != null) {
            Bundle bundle = new Bundle();
            bundle.putString(TypedValues.AttributesType.S_TARGET, "bikenavi_page");
            Bundle bundle2 = new Bundle();
            bundle2.putString("coord_type", CoordinateType.BD09LL);
            StringBuffer stringBuffer = new StringBuffer();
            if (l != null) {
                stringBuffer.append("name:" + l + "|");
            }
            CoordType coordType = SDKInitializer.getCoordType();
            CoordType coordType2 = CoordType.GCJ02;
            if (coordType == coordType2) {
                j = CoordTrans.gcjToBaidu(j);
            }
            stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(j.latitude), Double.valueOf(j.longitude)));
            StringBuffer stringBuffer2 = new StringBuffer();
            if (m != null) {
                stringBuffer2.append("name:" + m + "|");
            }
            if (SDKInitializer.getCoordType() == coordType2) {
                k = CoordTrans.gcjToBaidu(k);
            }
            stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(k.latitude), Double.valueOf(k.longitude)));
            bundle2.putString("origin", stringBuffer.toString());
            bundle2.putString(Downloads.Impl.COLUMN_DESTINATION, stringBuffer2.toString());
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f + "]");
            bundle.putBundle("ext_params", bundle3);
            return c.a("map.android.baidu.mainmap", a2, bundle);
        }
        Log.d(str, "callDispatchTakeOut com not found");
        return false;
    }

    private static boolean l() {
        String str;
        String a2;
        try {
            str = f774a;
            Log.d(str, "callDispatchTakeOutRouteNavi");
            a2 = c.a("map.android.baidu.mainmap");
        } catch (Exception e2) {
            Log.d(f774a, "callDispatchTakeOut exception", e2);
        }
        if (a2 != null) {
            Bundle bundle = new Bundle();
            bundle.putString(TypedValues.AttributesType.S_TARGET, "walknavi_page");
            Bundle bundle2 = new Bundle();
            bundle2.putString("coord_type", CoordinateType.BD09LL);
            StringBuffer stringBuffer = new StringBuffer();
            if (l != null) {
                stringBuffer.append("name:" + l + "|");
            }
            CoordType coordType = SDKInitializer.getCoordType();
            CoordType coordType2 = CoordType.GCJ02;
            if (coordType == coordType2) {
                j = CoordTrans.gcjToBaidu(j);
            }
            stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(j.latitude), Double.valueOf(j.longitude)));
            StringBuffer stringBuffer2 = new StringBuffer();
            if (m != null) {
                stringBuffer2.append("name:" + m + "|");
            }
            if (SDKInitializer.getCoordType() == coordType2) {
                k = CoordTrans.gcjToBaidu(k);
            }
            stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(k.latitude), Double.valueOf(k.longitude)));
            bundle2.putString("origin", stringBuffer.toString());
            bundle2.putString(Downloads.Impl.COLUMN_DESTINATION, stringBuffer2.toString());
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f + "]");
            bundle.putBundle("ext_params", bundle3);
            return c.a("map.android.baidu.mainmap", a2, bundle);
        }
        Log.d(str, "callDispatchTakeOut com not found");
        return false;
    }

    public static String m() {
        return AppTools.getBaiduMapToken();
    }

    private static void c(Context context, int i2) {
        Thread thread = w;
        if (thread != null) {
            thread.interrupt();
        }
        if (i2 == 101) {
            i2 = 3;
        }
        if (i2 == 102) {
            i2 = 4;
        }
        String[] strArr = {"driving", "transit", "walking", "neweng", "truck"};
        StringBuilder sb = new StringBuilder("baidumap://map/direction?origin=");
        if (j != null && SDKInitializer.getCoordType() == CoordType.GCJ02) {
            j = CoordTrans.gcjToBaidu(j);
        }
        if (!TextUtils.isEmpty(l) && j != null) {
            sb.append("name:");
            sb.append(l);
            sb.append("|latlng:");
            sb.append(j.latitude);
            sb.append(",");
            sb.append(j.longitude);
        } else if (!TextUtils.isEmpty(l)) {
            sb.append(l);
        } else {
            LatLng latLng = j;
            if (latLng != null) {
                sb.append(latLng.latitude);
                sb.append(",");
                sb.append(j.longitude);
            }
        }
        sb.append("&destination=");
        if (k != null && SDKInitializer.getCoordType() == CoordType.GCJ02) {
            k = CoordTrans.gcjToBaidu(k);
        }
        if (!TextUtils.isEmpty(m) && k != null) {
            sb.append("name:");
            sb.append(m);
            sb.append("|latlng:");
            sb.append(k.latitude);
            sb.append(",");
            sb.append(k.longitude);
        } else if (!TextUtils.isEmpty(m)) {
            sb.append(m);
        } else {
            LatLng latLng2 = k;
            if (latLng2 != null) {
                sb.append(latLng2.latitude);
                sb.append(",");
                sb.append(k.longitude);
            }
        }
        sb.append("&mode=");
        sb.append(strArr[i2]);
        sb.append("&target=1&src=");
        sb.append("sdk_[" + f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    private static void d(Context context) {
        Thread thread = w;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder("baidumap://map/bikenavi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            j = CoordTrans.gcjToBaidu(j);
            k = CoordTrans.gcjToBaidu(k);
        }
        LatLng latLng = j;
        if (latLng != null && k != null) {
            sb.append(latLng.latitude);
            sb.append(",");
            sb.append(j.longitude);
            sb.append("&destination=");
            sb.append(k.latitude);
            sb.append(",");
            sb.append(k.longitude);
            sb.append("&src=");
            sb.append("sdk_[" + f + "]");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
            intent.setFlags(268435456);
            context.startActivity(intent);
        }
    }

    private static void e(Context context) {
        Thread thread = w;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder("baidumap://map/navi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            j = CoordTrans.gcjToBaidu(j);
            k = CoordTrans.gcjToBaidu(k);
        }
        sb.append(j.latitude);
        sb.append(",");
        sb.append(j.longitude);
        sb.append("&location=");
        sb.append(k.latitude);
        sb.append(",");
        sb.append(k.longitude);
        sb.append("&src=");
        sb.append("sdk_[" + f + "]");
        if (!TextUtils.isEmpty(n)) {
            sb.append("&viaPoints=");
            sb.append(n);
        }
        sb.append("&type=");
        sb.append(o);
        sb.append("&mode=driving");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    public static boolean b(Context context, int i2) {
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (!SignUtils.verifySign(context)) {
            Log.d(f774a, "package sign verify failed");
            return false;
        }
        u = false;
        switch (i2) {
            case 0:
                d = 0;
                break;
            case 1:
                d = 1;
                break;
            case 2:
                d = 2;
                break;
            case 3:
                d = 3;
                break;
            case 4:
                d = 4;
                break;
            case 5:
                d = 5;
                break;
            case 6:
                d = 6;
                break;
            case 7:
                d = 7;
                break;
            case 8:
                d = 8;
                break;
            case 9:
                d = 9;
                break;
            default:
                switch (i2) {
                    case 101:
                        d = 101;
                        break;
                    case 102:
                        d = 102;
                        break;
                    case 103:
                        d = 103;
                        break;
                    case 104:
                        d = 104;
                        break;
                }
        }
        if (i2 == 9) {
            v = false;
        }
        com.baidu.mapframework.open.aidl.a aVar = b;
        if (aVar == null || !v) {
            a(context, i2);
        } else if (c != null) {
            u = true;
            return a(i2);
        } else {
            aVar.a(new BinderC0016a(i2));
        }
        return true;
    }

    private static boolean j() {
        String str;
        String a2;
        try {
            str = f774a;
            Log.d(str, "callDispatchTakeOutRouteNavi");
            a2 = c.a("map.android.baidu.mainmap");
        } catch (RemoteException e2) {
            Log.d(f774a, "callDispatchTakeOut exception", e2);
        }
        if (a2 != null) {
            Bundle bundle = new Bundle();
            bundle.putString(TypedValues.AttributesType.S_TARGET, "navigation_page");
            Bundle bundle2 = new Bundle();
            bundle2.putString("coord_type", CoordinateType.BD09LL);
            StringBuffer stringBuffer = new StringBuffer();
            if (l != null) {
                stringBuffer.append("name:" + l + "|");
            }
            CoordType coordType = SDKInitializer.getCoordType();
            CoordType coordType2 = CoordType.GCJ02;
            if (coordType == coordType2) {
                j = CoordTrans.gcjToBaidu(j);
            }
            stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(j.latitude), Double.valueOf(j.longitude)));
            StringBuffer stringBuffer2 = new StringBuffer();
            if (m != null) {
                stringBuffer2.append("name:" + m + "|");
            }
            if (SDKInitializer.getCoordType() == coordType2) {
                k = CoordTrans.gcjToBaidu(k);
            }
            stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(k.latitude), Double.valueOf(k.longitude)));
            bundle2.putString("origin", stringBuffer.toString());
            bundle2.putString(Downloads.Impl.COLUMN_DESTINATION, stringBuffer2.toString());
            if (!TextUtils.isEmpty(n)) {
                bundle2.putString("viaPoints", n);
            }
            if (!TextUtils.isEmpty(o)) {
                bundle2.putString("type", o);
            }
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f + "]");
            bundle.putBundle("ext_params", bundle3);
            return c.a("map.android.baidu.mainmap", a2, bundle);
        }
        Log.d(str, "callDispatchTakeOut com not found");
        return false;
    }

    public static boolean a(RouteParaOption routeParaOption, Context context, int i2) {
        b(routeParaOption, context, i2);
        return b(context, i2);
    }

    public static boolean a(PoiParaOption poiParaOption, Context context, int i2) {
        b(poiParaOption, context, i2);
        return b(context, i2);
    }

    public static boolean a(NaviParaOption naviParaOption, Context context, int i2) {
        b(naviParaOption, context, i2);
        return b(context, i2);
    }

    public static boolean a(List<DispathcPoiData> list, Context context, int i2) {
        a(list, context);
        return b(context, i2);
    }

    private static boolean h() {
        try {
            String str = f774a;
            Log.d(str, "callDispatchTakeOutPoiNearbySearch");
            String a2 = c.a("map.android.baidu.mainmap");
            if (a2 != null) {
                Bundle bundle = new Bundle();
                bundle.putString(TypedValues.AttributesType.S_TARGET, "poi_search_page");
                Bundle bundle2 = new Bundle();
                String str2 = r;
                if (str2 != null) {
                    bundle2.putString("search_key", str2);
                } else {
                    bundle2.putString("search_key", "");
                }
                LatLng latLng = s;
                if (latLng != null) {
                    bundle2.putInt("center_pt_x", (int) CoordUtil.ll2mc(latLng).getLongitudeE6());
                    bundle2.putInt("center_pt_y", (int) CoordUtil.ll2mc(s).getLatitudeE6());
                } else {
                    bundle2.putString("search_key", "");
                }
                int i2 = t;
                if (i2 != 0) {
                    bundle2.putInt("search_radius", i2);
                } else {
                    bundle2.putInt("search_radius", 1000);
                }
                bundle2.putBoolean("is_direct_search", true);
                bundle2.putBoolean("is_direct_area_search", true);
                bundle.putBundle("base_params", bundle2);
                Bundle bundle3 = new Bundle();
                bundle3.putString("launch_from", "sdk_[" + f + "]");
                bundle.putBundle("ext_params", bundle3);
                return c.a("map.android.baidu.mainmap", a2, bundle);
            }
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        } catch (RemoteException e2) {
            Log.d(f774a, "callDispatchTakeOut exception", e2);
            return false;
        }
    }

    public static boolean a(int i2) {
        if (!(i2 == 101 || i2 == 102)) {
            switch (i2) {
                case 0:
                case 1:
                case 2:
                    break;
                case 3:
                    return g();
                case 4:
                    return h();
                case 5:
                    return j();
                case 6:
                    return f();
                case 7:
                    return l();
                case 8:
                    return k();
                default:
                    return false;
            }
        }
        return i();
    }

    private static boolean i() {
        String str;
        String a2;
        try {
            str = f774a;
            Log.d(str, "callDispatchTakeOutRoute");
            a2 = c.a("map.android.baidu.mainmap");
        } catch (RemoteException e2) {
            Log.d(f774a, "callDispatchTakeOut exception", e2);
        }
        if (a2 != null) {
            Bundle bundle = new Bundle();
            bundle.putString(TypedValues.AttributesType.S_TARGET, "route_search_page");
            Bundle bundle2 = new Bundle();
            if (e == 102) {
                e = 7;
            }
            bundle2.putInt("route_type", e);
            bundle2.putInt("bus_strategy", p.ordinal());
            bundle2.putInt("cross_city_bus_strategy", 5);
            if (j != null) {
                bundle2.putInt("start_type", 1);
                bundle2.putInt("start_longitude", (int) CoordUtil.ll2mc(j).getLongitudeE6());
                bundle2.putInt("start_latitude", (int) CoordUtil.ll2mc(j).getLatitudeE6());
            } else {
                bundle2.putInt("start_type", 2);
                bundle2.putInt("start_longitude", 0);
                bundle2.putInt("start_latitude", 0);
            }
            String str2 = l;
            if (str2 != null) {
                bundle2.putString("start_keyword", str2);
            } else {
                bundle2.putString("start_keyword", "地图上的点");
            }
            bundle2.putString("start_uid", "");
            if (k != null) {
                bundle2.putInt("end_type", 1);
                bundle2.putInt("end_longitude", (int) CoordUtil.ll2mc(k).getLongitudeE6());
                bundle2.putInt("end_latitude", (int) CoordUtil.ll2mc(k).getLatitudeE6());
            } else {
                bundle2.putInt("end_type", 2);
                bundle2.putInt("end_longitude", 0);
                bundle2.putInt("end_latitude", 0);
            }
            String str3 = m;
            if (str3 != null) {
                bundle2.putString("end_keyword", str3);
            } else {
                bundle2.putString("end_keyword", "地图上的点");
            }
            bundle2.putString("end_uid", "");
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f + "]");
            bundle.putBundle("ext_params", bundle3);
            return c.a("map.android.baidu.mainmap", a2, bundle);
        }
        Log.d(str, "callDispatchTakeOut com not found");
        return false;
    }

    private static boolean f() {
        List<DispathcPoiData> list = i;
        if (list != null && list.size() > 0) {
            try {
                String str = f774a;
                Log.d(str, "callDispatchPoiToBaiduMap");
                String a2 = c.a("map.android.baidu.mainmap");
                if (a2 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString(TypedValues.AttributesType.S_TARGET, "favorite_page");
                    Bundle bundle2 = new Bundle();
                    JSONArray jSONArray = new JSONArray();
                    int i2 = 0;
                    for (int i3 = 0; i3 < i.size(); i3++) {
                        if (!(i.get(i3).name == null || i.get(i3).name.equals("") || i.get(i3).pt == null)) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("name", i.get(i3).name);
                                GeoPoint ll2mc = CoordUtil.ll2mc(i.get(i3).pt);
                                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, ll2mc.getLongitudeE6());
                                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, ll2mc.getLatitudeE6());
                                jSONObject.put("addr", i.get(i3).addr);
                                jSONObject.put("uid", i.get(i3).uid);
                                i2++;
                                jSONArray.put(jSONObject);
                            } catch (JSONException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    if (i2 == 0) {
                        return false;
                    }
                    bundle2.putString("data", jSONArray.toString());
                    bundle2.putString(TypedValues.TransitionType.S_FROM, g);
                    bundle2.putString("pkg", f);
                    bundle2.putString("cls", h);
                    bundle2.putInt(GalleryOpenProvider.COLUMN_COUNT, i2);
                    bundle.putBundle("base_params", bundle2);
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("launch_from", "sdk_[" + f + "]");
                    bundle.putBundle("ext_params", bundle3);
                    return c.a("map.android.baidu.mainmap", a2, bundle);
                }
                Log.d(str, "callDispatchPoiToBaiduMap com not found");
            } catch (RemoteException e3) {
                Log.d(f774a, "callDispatchPoiToBaiduMap exception", e3);
            }
        }
        return false;
    }

    private static boolean g() {
        try {
            String str = f774a;
            Log.d(str, "callDispatchTakeOutPoiDetials");
            String a2 = c.a("map.android.baidu.mainmap");
            if (a2 != null) {
                Bundle bundle = new Bundle();
                bundle.putString(TypedValues.AttributesType.S_TARGET, "request_poi_detail_page");
                Bundle bundle2 = new Bundle();
                String str2 = q;
                if (str2 != null) {
                    bundle2.putString("uid", str2);
                } else {
                    bundle2.putString("uid", "");
                }
                bundle.putBundle("base_params", bundle2);
                Bundle bundle3 = new Bundle();
                bundle3.putString("launch_from", "sdk_[" + f + "]");
                bundle.putBundle("ext_params", bundle3);
                return c.a("map.android.baidu.mainmap", a2, bundle);
            }
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        } catch (RemoteException e2) {
            Log.d(f774a, "callDispatchTakeOut exception", e2);
            return false;
        }
    }

    public static void a(int i2, Context context) {
        if (!(i2 == 0 || i2 == 1 || i2 == 2)) {
            if (i2 == 3) {
                h(context);
                return;
            } else if (i2 == 4) {
                i(context);
                return;
            } else if (i2 == 5) {
                e(context);
                return;
            } else if (i2 == 7) {
                f(context);
                return;
            } else if (i2 == 8) {
                d(context);
                return;
            } else if (i2 != 9) {
                switch (i2) {
                    case 101:
                    case 102:
                        break;
                    case 103:
                        b(context);
                        return;
                    case 104:
                        c(context);
                        return;
                    default:
                        return;
                }
            } else {
                g(context);
                return;
            }
        }
        c(context, i2);
    }

    private static void b(Context context) {
        Thread thread = w;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder("baidumap://map/navi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            j = CoordTrans.gcjToBaidu(j);
            k = CoordTrans.gcjToBaidu(k);
        }
        sb.append(j.latitude);
        sb.append(",");
        sb.append(j.longitude);
        sb.append("&location=");
        sb.append(k.latitude);
        sb.append(",");
        sb.append(k.longitude);
        sb.append("&src=");
        sb.append("sdk_[" + f + "]");
        if (!TextUtils.isEmpty(n)) {
            sb.append("&viaPoints=");
            sb.append(n);
        }
        sb.append("&type=");
        sb.append(o);
        sb.append("&mode=neweng");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    private static void a(Context context, int i2) {
        Intent intent = new Intent();
        String m2 = m();
        if (m2 != null) {
            intent.putExtra("api_token", m2);
            intent.setAction("com.baidu.map.action.OPEN_SERVICE");
            intent.setPackage("com.baidu.BaiduMap");
            if (i2 != 9) {
                v = context.bindService(intent, L, 1);
            }
            if (v) {
                Thread thread = new Thread(new c(context, i2));
                w = thread;
                thread.setDaemon(true);
                w.start();
                return;
            }
            Log.e("baidumapsdk", "bind service failed，call openapi");
            a(i2, context);
        }
    }

    private static void c(Context context) {
        Thread thread = w;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder("baidumap://map/truck/navigation?location=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            k = CoordTrans.gcjToBaidu(k);
        }
        sb.append(k.latitude);
        sb.append(",");
        sb.append(k.longitude);
        sb.append("&src=");
        sb.append("sdk_[" + f + "]");
        if (!TextUtils.isEmpty(n)) {
            sb.append("&viaPoints=");
            sb.append(n);
        }
        sb.append("&type=");
        sb.append(o);
        int i2 = x;
        if (i2 <= 0 || i2 > 4) {
            throw new IllegalArgumentException("BDMapSDKException: truckType Must be between 1 and 4");
        }
        sb.append("&truck_type=");
        sb.append(x);
        double d2 = y;
        if (d2 <= 0.0d || d2 > 10.0d) {
            throw new IllegalArgumentException("BDMapSDKException: height Must be between 1 and 10");
        }
        sb.append("&height=");
        sb.append(y);
        double d3 = z;
        if (d3 <= 0.0d || d3 > 5.0d) {
            throw new IllegalArgumentException("BDMapSDKException: width Must be between 1 and 5");
        }
        sb.append("&width=");
        sb.append(z);
        double d4 = A;
        if (d4 <= 0.0d || d4 > 100.0d) {
            throw new IllegalArgumentException("BDMapSDKException: weight Must be between 1 and 100");
        }
        sb.append("&weight=");
        sb.append(A);
        double d5 = B;
        if (d5 <= 0.0d || d5 > 25.0d) {
            throw new IllegalArgumentException("BDMapSDKException: length Must be between 1 and 25");
        }
        sb.append("&length=");
        sb.append(B);
        double d6 = C;
        if (d6 >= 0.0d && d6 <= 100.0d) {
            sb.append("&axle_weight=");
            sb.append(C);
        }
        int i3 = D;
        if (i3 <= 1 || i3 > 8) {
            throw new IllegalArgumentException("BDMapSDKException: axleCount Must be between 2 and 8");
        }
        sb.append("&axle_count=");
        sb.append(D);
        if (E) {
            sb.append("&is_trailer=1");
        } else {
            sb.append("&is_trailer=0");
        }
        if (TextUtils.isEmpty(F)) {
            throw new IllegalArgumentException("BDMapSDKException: plateNumber Can not be null");
        } else if (F.length() == 7 || F.length() == 8) {
            sb.append("&plate_number=");
            sb.append(F);
            int i4 = G;
            if (i4 >= 0 && i4 <= 4) {
                sb.append("&plate_color=");
                sb.append(G);
            }
            if (H > 0) {
                sb.append("&displacement=");
                sb.append(H);
            }
            int i5 = I;
            if (i5 <= 0 || i5 > 4) {
                throw new IllegalArgumentException("BDMapSDKException: powerType Must be between 1 and 4");
            }
            sb.append("&power_type=");
            sb.append(I);
            int i6 = J;
            if (i6 < 0 || i6 > 6) {
                throw new IllegalArgumentException("BDMapSDKException: emissionLimit Must be between 0 and 6");
            }
            sb.append("&emission_limit=");
            sb.append(J);
            int i7 = K;
            if (i7 <= 0 || i7 > 100) {
                throw new IllegalArgumentException("BDMapSDKException: loadWeight Must be between 1 and 100");
            }
            sb.append("&load_weight=");
            sb.append(K);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
            intent.setFlags(268435456);
            context.startActivity(intent);
        } else {
            throw new IllegalArgumentException("BDMapSDKException: plateNumber error Please fill in the correct license plate");
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:? */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.baidu.mapapi.navi.TruckNaviOption */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    private static void a(TruckNaviOption truckNaviOption) {
        x = 0;
        y = 0.0d;
        z = 0.0d;
        A = 0.0d;
        B = 0.0d;
        C = 0.0d;
        D = 0;
        E = false;
        F = null;
        G = 0;
        H = 0;
        I = 0;
        J = 0;
        K = 0;
        if (truckNaviOption.getNaviRoutePolicy() != null) {
            o = truckNaviOption.getNaviRoutePolicy();
        }
        JSONArray wayPoint = truckNaviOption.getWayPoint();
        TruckNaviOption truckNaviOption2 = truckNaviOption;
        if (wayPoint != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viaPoints", wayPoint);
                try {
                    n = URLEncoder.encode(jSONObject.toString(), UCHeaderHelperV2.UTF_8);
                    truckNaviOption2 = truckNaviOption;
                } catch (UnsupportedEncodingException e2) {
                    e2.printStackTrace();
                    truckNaviOption2 = truckNaviOption;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                truckNaviOption2 = truckNaviOption;
            }
        }
        x = truckNaviOption2.getTruckType();
        y = truckNaviOption2.getHeight();
        z = truckNaviOption2.getWidth();
        A = truckNaviOption2.getWeight();
        B = truckNaviOption2.getLength();
        C = truckNaviOption2.getAxleWeight();
        D = truckNaviOption2.getAxleCount();
        E = truckNaviOption2.getIsTrailer();
        F = truckNaviOption2.getPlateNumber();
        G = truckNaviOption2.getPlateColor();
        H = truckNaviOption2.getDisplacement();
        I = truckNaviOption2.getPowerType();
        J = truckNaviOption2.getEmissionLimit();
        truckNaviOption = truckNaviOption2.getLoadWeight();
        K = truckNaviOption;
    }

    private static void b(RouteParaOption routeParaOption, Context context, int i2) {
        l = null;
        j = null;
        m = null;
        k = null;
        f = context.getPackageName();
        if (routeParaOption.getStartPoint() != null) {
            j = routeParaOption.getStartPoint();
        }
        if (routeParaOption.getEndPoint() != null) {
            k = routeParaOption.getEndPoint();
        }
        if (routeParaOption.getStartName() != null) {
            l = routeParaOption.getStartName();
        }
        if (routeParaOption.getEndName() != null) {
            m = routeParaOption.getEndName();
        }
        if (routeParaOption.getBusStrategyType() != null) {
            p = routeParaOption.getBusStrategyType();
        }
        if (i2 == 0) {
            e = 0;
        } else if (i2 == 1) {
            e = 1;
        } else if (i2 == 2) {
            e = 2;
        } else if (i2 == 101) {
            e = 101;
        } else if (i2 == 102) {
            e = 102;
        }
    }

    private static void b(PoiParaOption poiParaOption, Context context, int i2) {
        q = null;
        r = null;
        s = null;
        t = 0;
        f = context.getPackageName();
        if (poiParaOption.getUid() != null) {
            q = poiParaOption.getUid();
        }
        if (poiParaOption.getKey() != null) {
            r = poiParaOption.getKey();
        }
        if (poiParaOption.getCenter() != null) {
            s = poiParaOption.getCenter();
        }
        if (poiParaOption.getRadius() != 0) {
            t = poiParaOption.getRadius();
        }
    }

    private static void a(List<DispathcPoiData> list, Context context) {
        f = context.getPackageName();
        g = a(context);
        h = "";
        List<DispathcPoiData> list2 = i;
        if (list2 != null) {
            list2.clear();
        }
        for (DispathcPoiData dispathcPoiData : list) {
            i.add(dispathcPoiData);
        }
    }

    private static void b(NaviParaOption naviParaOption, Context context, int i2) {
        f = context.getPackageName();
        l = null;
        j = null;
        m = null;
        k = null;
        n = null;
        if (naviParaOption.getStartPoint() != null) {
            j = naviParaOption.getStartPoint();
        }
        if (naviParaOption.getEndPoint() != null) {
            k = naviParaOption.getEndPoint();
        }
        if (naviParaOption.getStartName() != null) {
            l = naviParaOption.getStartName();
        }
        if (naviParaOption.getEndName() != null) {
            m = naviParaOption.getEndName();
        }
        if (naviParaOption.getNaviRoutePolicy() != null) {
            o = naviParaOption.getNaviRoutePolicy();
        }
        JSONArray wayPoint = naviParaOption.getWayPoint();
        if (wayPoint != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viaPoints", wayPoint);
                try {
                    n = URLEncoder.encode(jSONObject.toString(), UCHeaderHelperV2.UTF_8);
                } catch (UnsupportedEncodingException e2) {
                    e2.printStackTrace();
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        if (naviParaOption instanceof TruckNaviOption) {
            a((TruckNaviOption) naviParaOption);
        }
    }

    public static String a(Context context) {
        PackageManager packageManager;
        ApplicationInfo applicationInfo = null;
        try {
            packageManager = context.getPackageManager();
            try {
                applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            packageManager = null;
        }
        return (String) packageManager.getApplicationLabel(applicationInfo);
    }
}
