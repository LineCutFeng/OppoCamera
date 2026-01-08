package com.baidu.mapapi.map.offline;

import com.baidu.mapsdkplatform.comapi.map.e;
import com.baidu.mapsdkplatform.comapi.map.j;
import com.baidu.mapsdkplatform.comapi.map.k;
import com.baidu.mapsdkplatform.comapi.map.l;
import com.baidu.mapsdkplatform.comapi.map.m;
import com.baidu.mapsdkplatform.comapi.map.n;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class MKOfflineMap {
    public static final int TYPE_DOWNLOAD_UPDATE = 0;
    public static final int TYPE_NETWORK_ERROR = 2;
    public static final int TYPE_NEW_OFFLINE = 6;
    public static final int TYPE_VER_UPDATE = 4;

    /* renamed from: a  reason: collision with root package name */
    private k f757a;
    private MKOfflineMapListener b;

    /* loaded from: classes.dex */
    public class a implements n {
        public a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.n
        public void a(int i, int i2) {
            if (i == 4) {
                ArrayList<MKOLUpdateElement> allUpdateInfo = MKOfflineMap.this.getAllUpdateInfo();
                if (allUpdateInfo != null) {
                    for (MKOLUpdateElement mKOLUpdateElement : allUpdateInfo) {
                        if (mKOLUpdateElement.update) {
                            MKOfflineMap.this.b.onGetOfflineMapState(4, mKOLUpdateElement.cityID);
                        }
                    }
                }
            } else if (i == 6) {
                MKOfflineMap.this.b.onGetOfflineMapState(6, i2);
            } else if (i == 8) {
                MKOfflineMap.this.b.onGetOfflineMapState(0, i2 >> 8);
            } else if (i == 10) {
                MKOfflineMap.this.b.onGetOfflineMapState(2, i2);
            } else if (i == 12) {
                MKOfflineMap.this.f757a.a(true, false);
            }
        }
    }

    public void destroy() {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "1", null);
        this.f757a.f(0);
        this.f757a.b((n) null);
        this.f757a.b();
        e.a();
    }

    public ArrayList<MKOLUpdateElement> getAllUpdateInfo() {
        ArrayList<m> d = this.f757a.d();
        if (d == null) {
            return null;
        }
        ArrayList<MKOLUpdateElement> arrayList = new ArrayList<>();
        Iterator<m> it = d.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getUpdatElementFromLocalMapElement(it.next().a()));
        }
        return arrayList;
    }

    public ArrayList<MKOLSearchRecord> getHotCityList() {
        ArrayList<j> e = this.f757a.e();
        if (e == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<j> it = e.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public ArrayList<MKOLSearchRecord> getOfflineCityList() {
        ArrayList<j> c = this.f757a.c();
        if (c == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<j> it = c.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public MKOLUpdateElement getUpdateInfo(int i) {
        m b = this.f757a.b(i);
        if (b == null) {
            return null;
        }
        return OfflineMapUtil.getUpdatElementFromLocalMapElement(b.a());
    }

    @Deprecated
    public int importOfflineData() {
        return importOfflineData(false);
    }

    public boolean init(MKOfflineMapListener mKOfflineMapListener) {
        e.c();
        k f = k.f();
        this.f757a = f;
        if (f == null) {
            return false;
        }
        f.a(new a());
        this.b = mKOfflineMapListener;
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "0", null);
        return true;
    }

    public boolean pause(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("I", Integer.valueOf(i));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "4", hashMap);
        return this.f757a.e(i);
    }

    public boolean remove(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("I", Integer.valueOf(i));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", TrackHelper.VALUE_SOURCE_QQ_0, hashMap);
        return this.f757a.c(i);
    }

    public ArrayList<MKOLSearchRecord> searchCity(String str) {
        ArrayList<j> a2 = this.f757a.a(str);
        if (a2 == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<j> it = a2.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public boolean start(int i) {
        int i2;
        HashMap hashMap = new HashMap();
        if (this.f757a == null) {
            hashMap.put("I", "null");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "2", hashMap);
            return false;
        }
        hashMap.put("I", Integer.valueOf(i));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "2", hashMap);
        if (this.f757a.d() != null) {
            Iterator<m> it = this.f757a.d().iterator();
            while (it.hasNext()) {
                l lVar = it.next().f926a;
                if (lVar.f925a == i) {
                    if (lVar.j || (i2 = lVar.l) == 2 || i2 == 3 || i2 == 6) {
                        return this.f757a.d(i);
                    }
                    return false;
                }
            }
        }
        return this.f757a.a(i);
    }

    public boolean update(int i) {
        HashMap hashMap = new HashMap();
        if (this.f757a == null) {
            hashMap.put("I", "null");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "3", hashMap);
            return false;
        }
        hashMap.put("I", Integer.valueOf(i));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "3", hashMap);
        if (this.f757a.d() != null) {
            Iterator<m> it = this.f757a.d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                l lVar = it.next().f926a;
                if (lVar.f925a == i) {
                    if (lVar.j) {
                        return this.f757a.g(i);
                    }
                }
            }
        }
        return false;
    }

    @Deprecated
    public int importOfflineData(boolean z) {
        ArrayList<m> d = this.f757a.d();
        int size = d != null ? d.size() : 0;
        this.f757a.a(z, true);
        ArrayList<m> d2 = this.f757a.d();
        if (d2 != null) {
            size = d2.size();
        }
        return size - size;
    }
}
