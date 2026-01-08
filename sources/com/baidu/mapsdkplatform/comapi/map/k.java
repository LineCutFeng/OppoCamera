package com.baidu.mapsdkplatform.comapi.map;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.EnvironmentUtilities;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.oplus.aiunit.vision.eq;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LocalMap.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private static k f923a;
    @SuppressLint({"HandlerLeak"})
    private static Handler b;
    private AppBaseMap c;
    private o d;

    /* compiled from: LocalMap.java */
    /* loaded from: classes.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        @SuppressLint({"HandlerLeak"})
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (k.f923a != null) {
                k.this.d.a(message);
            }
        }
    }

    private k() {
    }

    public static k f() {
        if (f923a == null) {
            k kVar = new k();
            f923a = kVar;
            kVar.g();
        }
        return f923a;
    }

    private void g() {
        h();
        this.d = new o();
        a aVar = new a();
        b = aVar;
        MessageCenter.registMessage(65289, aVar);
    }

    private void h() {
        String str;
        EnvironmentUtilities.initAppDirectory(BMapManager.getContext());
        AppBaseMap appBaseMap = new AppBaseMap();
        this.c = appBaseMap;
        appBaseMap.Create();
        String moduleFileName = SysOSUtil.getModuleFileName();
        String appSDCardPath = EnvironmentUtilities.getAppSDCardPath();
        String appCachePath = EnvironmentUtilities.getAppCachePath();
        String appSecondCachePath = EnvironmentUtilities.getAppSecondCachePath();
        int mapTmpStgMax = EnvironmentUtilities.getMapTmpStgMax();
        int domTmpStgMax = EnvironmentUtilities.getDomTmpStgMax();
        int itsTmpStgMax = EnvironmentUtilities.getItsTmpStgMax();
        int ssgTmpStgMax = EnvironmentUtilities.getSsgTmpStgMax();
        if (com.baidu.platform.comapi.util.SysOSUtil.getInstance().getDensityDPI() >= 180) {
            str = "/h/";
        } else {
            str = "/l/";
        }
        String a2 = eq.a(moduleFileName, "/cfg");
        String a3 = eq.a(appSDCardPath, "/vmp");
        String a4 = eq.a(a2, "/a/");
        String a5 = eq.a(a2, "/a/");
        String a6 = eq.a(a2, "/idrres/");
        String a7 = eq.a(a3, str);
        String a8 = eq.a(a3, str);
        this.c.Init(a4, a6, a7, eq.a(appCachePath, "/tmp/"), eq.a(appSecondCachePath, "/tmp/"), a8, a5, com.baidu.platform.comapi.util.SysOSUtil.getInstance().getScreenWidth(), com.baidu.platform.comapi.util.SysOSUtil.getInstance().getScreenHeight(), com.baidu.platform.comapi.util.SysOSUtil.getInstance().getDensityDPI(), mapTmpStgMax, domTmpStgMax, itsTmpStgMax, ssgTmpStgMax, false, false);
        this.c.OnResume();
    }

    public void b() {
        MessageCenter.unregistMessage(65289, b);
        this.c.releaseFromOfflineMap();
        f923a = null;
    }

    public boolean c(int i) {
        AppBaseMap appBaseMap = this.c;
        if (appBaseMap == null || i < 0) {
            return false;
        }
        return appBaseMap.OnRecordRemove(i, false);
    }

    public boolean d(int i) {
        AppBaseMap appBaseMap = this.c;
        if (appBaseMap == null || i < 0) {
            return false;
        }
        if (i <= 2000 || i == 2912 || i == 2911 || i == 9000) {
            return appBaseMap.OnRecordStart(i, false, 0);
        }
        return false;
    }

    public boolean e(int i) {
        AppBaseMap appBaseMap = this.c;
        if (appBaseMap == null || i < 0) {
            return false;
        }
        return appBaseMap.OnRecordSuspend(i, false, 0);
    }

    public void a(n nVar) {
        o oVar = this.d;
        if (oVar != null) {
            oVar.a(nVar);
        }
    }

    public ArrayList<j> c() {
        AppBaseMap appBaseMap = this.c;
        if (appBaseMap == null) {
            return null;
        }
        String OnSchcityGet = appBaseMap.OnSchcityGet("");
        ArrayList<j> arrayList = new ArrayList<>();
        try {
            JSONArray optJSONArray = new JSONObject(OnSchcityGet).optJSONArray("dataset");
            if (!(optJSONArray == null || optJSONArray.length() == 0)) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    j jVar = new j();
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    int optInt = optJSONObject.optInt("id");
                    if (optInt <= 2000 || optInt == 2912 || optInt == 2911 || optInt == 9000) {
                        jVar.f922a = optInt;
                        jVar.b = optJSONObject.optString("name");
                        jVar.c = optJSONObject.optInt("mapsize");
                        jVar.d = optJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                        if (optJSONObject.has("child")) {
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray("child");
                            if (!(optJSONArray2 == null || optJSONArray2.length() == 0)) {
                                ArrayList<j> arrayList2 = new ArrayList<>();
                                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                                    j jVar2 = new j();
                                    JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i2);
                                    jVar2.f922a = optJSONObject2.optInt("id");
                                    jVar2.b = optJSONObject2.optString("name");
                                    jVar2.c = optJSONObject2.optInt("mapsize");
                                    jVar2.d = optJSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                                    arrayList2.add(jVar2);
                                }
                                jVar.a(arrayList2);
                            }
                        }
                        arrayList.add(jVar);
                    }
                }
                return arrayList;
            }
        } catch (JSONException | Exception unused) {
        }
        return null;
    }

    public ArrayList<m> d() {
        String OnRecordGetAll;
        JSONArray optJSONArray;
        AppBaseMap appBaseMap = this.c;
        if (!(appBaseMap == null || (OnRecordGetAll = appBaseMap.OnRecordGetAll()) == null || OnRecordGetAll.equals(""))) {
            ArrayList<m> arrayList = new ArrayList<>();
            try {
                JSONObject jSONObject = new JSONObject(OnRecordGetAll);
                if (!(jSONObject.length() == 0 || (optJSONArray = jSONObject.optJSONArray("dataset")) == null || optJSONArray.length() == 0)) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        m mVar = new m();
                        l lVar = new l();
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                        lVar.f925a = optJSONObject.optInt("id");
                        lVar.b = optJSONObject.optString("name");
                        lVar.c = optJSONObject.optString("pinyin");
                        lVar.h = optJSONObject.optInt("mapoldsize");
                        lVar.i = optJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
                        lVar.l = optJSONObject.optInt("status");
                        lVar.g = new GeoPoint(optJSONObject.optInt("y"), optJSONObject.optInt("x"));
                        boolean z = true;
                        if (optJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE) != 1) {
                            z = false;
                        }
                        lVar.j = z;
                        lVar.e = optJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_LEVEL);
                        if (lVar.j) {
                            lVar.k = optJSONObject.optInt("mapsize");
                        } else {
                            lVar.k = 0;
                        }
                        mVar.a(lVar);
                        arrayList.add(mVar);
                    }
                    return arrayList;
                }
                return null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public ArrayList<j> e() {
        AppBaseMap appBaseMap = this.c;
        if (appBaseMap == null) {
            return null;
        }
        String OnHotcityGet = appBaseMap.OnHotcityGet();
        ArrayList<j> arrayList = new ArrayList<>();
        try {
            JSONArray optJSONArray = new JSONObject(OnHotcityGet).optJSONArray("dataset");
            if (!(optJSONArray == null || optJSONArray.length() == 0)) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    j jVar = new j();
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    jVar.f922a = optJSONObject.optInt("id");
                    jVar.b = optJSONObject.optString("name");
                    jVar.c = optJSONObject.optInt("mapsize");
                    jVar.d = optJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                    if (optJSONObject.has("child")) {
                        JSONArray optJSONArray2 = optJSONObject.optJSONArray("child");
                        if (!(optJSONArray2 == null || optJSONArray2.length() == 0)) {
                            ArrayList<j> arrayList2 = new ArrayList<>();
                            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                                j jVar2 = new j();
                                JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i2);
                                jVar2.f922a = optJSONObject2.optInt("id");
                                jVar2.b = optJSONObject2.optString("name");
                                jVar2.c = optJSONObject2.optInt("mapsize");
                                jVar2.d = optJSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                                arrayList2.add(jVar2);
                            }
                            jVar.a(arrayList2);
                        }
                    }
                    arrayList.add(jVar);
                }
                return arrayList;
            }
            return null;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void b(n nVar) {
        o oVar = this.d;
        if (oVar != null) {
            oVar.b(nVar);
        }
    }

    public boolean a(int i) {
        AppBaseMap appBaseMap = this.c;
        if (appBaseMap == null || i < 0) {
            return false;
        }
        if (i <= 2000 || i == 2912 || i == 2911 || i == 9000) {
            return appBaseMap.OnRecordAdd(i);
        }
        return false;
    }

    public boolean f(int i) {
        AppBaseMap appBaseMap = this.c;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.OnRecordSuspend(0, true, i);
    }

    public boolean g(int i) {
        AppBaseMap appBaseMap = this.c;
        if (appBaseMap == null || i < 0) {
            return false;
        }
        if (i <= 2000 || i == 2912 || i == 2911 || i == 9000) {
            return appBaseMap.OnRecordReload(i, false);
        }
        return false;
    }

    public m b(int i) {
        String OnRecordGetAt;
        AppBaseMap appBaseMap = this.c;
        if (appBaseMap != null && i >= 0 && (OnRecordGetAt = appBaseMap.OnRecordGetAt(i)) != null && !OnRecordGetAt.equals("")) {
            m mVar = new m();
            l lVar = new l();
            try {
                JSONObject jSONObject = new JSONObject(OnRecordGetAt);
                if (jSONObject.length() == 0) {
                    return null;
                }
                int optInt = jSONObject.optInt("id");
                if (optInt > 2000 && optInt != 2912 && optInt != 2911 && optInt != 9000) {
                    return null;
                }
                lVar.f925a = optInt;
                lVar.b = jSONObject.optString("name");
                lVar.c = jSONObject.optString("pinyin");
                lVar.d = jSONObject.optString("headchar");
                lVar.h = jSONObject.optInt("mapoldsize");
                lVar.i = jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
                lVar.l = jSONObject.optInt("status");
                lVar.g = new GeoPoint(jSONObject.optInt("y"), jSONObject.optInt("x"));
                boolean z = true;
                if (jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE) != 1) {
                    z = false;
                }
                lVar.j = z;
                lVar.e = jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_LEVEL);
                if (lVar.j) {
                    lVar.k = jSONObject.optInt("mapsize");
                } else {
                    lVar.k = 0;
                }
                lVar.f = jSONObject.optInt("ver");
                mVar.a(lVar);
                return mVar;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public boolean a(boolean z, boolean z2) {
        AppBaseMap appBaseMap = this.c;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.OnRecordImport(z, z2);
    }

    public ArrayList<j> a(String str) {
        AppBaseMap appBaseMap;
        String OnSchcityGet;
        JSONArray optJSONArray;
        if (!str.equals("") && (appBaseMap = this.c) != null && (OnSchcityGet = appBaseMap.OnSchcityGet(str)) != null && !OnSchcityGet.equals("")) {
            ArrayList<j> arrayList = new ArrayList<>();
            try {
                JSONObject jSONObject = new JSONObject(OnSchcityGet);
                if (!(jSONObject.length() == 0 || (optJSONArray = jSONObject.optJSONArray("dataset")) == null || optJSONArray.length() == 0)) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        j jVar = new j();
                        JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                        int optInt = jSONObject2.optInt("id");
                        if (optInt <= 2000 || optInt == 2912 || optInt == 2911 || optInt == 9000) {
                            jVar.f922a = optInt;
                            jVar.b = jSONObject2.optString("name");
                            jVar.c = jSONObject2.optInt("mapsize");
                            jVar.d = jSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                            if (jSONObject2.has("child")) {
                                JSONArray optJSONArray2 = jSONObject2.optJSONArray("child");
                                if (!(optJSONArray2 == null || optJSONArray2.length() == 0)) {
                                    ArrayList<j> arrayList2 = new ArrayList<>();
                                    for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                                        j jVar2 = new j();
                                        JSONObject optJSONObject = optJSONArray2.optJSONObject(i2);
                                        jVar2.f922a = optJSONObject.optInt("id");
                                        jVar2.b = optJSONObject.optString("name");
                                        jVar2.c = optJSONObject.optInt("mapsize");
                                        jVar2.d = optJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                                        arrayList2.add(jVar2);
                                    }
                                    jVar.a(arrayList2);
                                }
                            }
                            arrayList.add(jVar);
                        }
                    }
                    return arrayList;
                }
                return null;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
