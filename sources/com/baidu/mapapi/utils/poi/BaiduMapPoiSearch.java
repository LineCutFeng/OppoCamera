package com.baidu.mapapi.utils.poi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.utils.OpenClientUtil;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.pano.PanoStateError;
import com.baidu.platform.comapi.pano.a;
import com.oplus.aiunit.vision.xdo;
import java.util.List;

/* loaded from: classes.dex */
public class BaiduMapPoiSearch {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f778a = true;

    /* loaded from: classes.dex */
    public static class a implements a.b<com.baidu.platform.comapi.pano.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f779a;

        public a(Context context) {
            this.f779a = context;
        }

        public void a(com.baidu.platform.comapi.pano.b bVar) {
            if (bVar == null) {
                Log.d("baidumapsdk", "pano info is null");
                return;
            }
            int i = b.f780a[bVar.a().ordinal()];
            if (i == 1) {
                Log.d("baidumapsdk", "pano uid is error, please check param poi uid");
            } else if (i == 2) {
                Log.d("baidumapsdk", "pano id not found for this poi point");
            } else if (i == 3) {
                Log.d("baidumapsdk", "please check ak for permission");
            } else if (i == 4) {
                if (bVar.b() == 1) {
                    try {
                        BaiduMapPoiSearch.b(bVar.c(), this.f779a);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    Log.d("baidumapsdk", "this point do not support for pano show");
                }
            }
        }

        @Override // com.baidu.platform.comapi.pano.a.b
        public void a(HttpClient.HttpStateError httpStateError) {
            int i = b.b[httpStateError.ordinal()];
            if (i == 1) {
                Log.d("baidumapsdk", "current network is not available");
            } else if (i == 2) {
                Log.d("baidumapsdk", "network inner error, please check network");
            }
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f780a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[HttpClient.HttpStateError.values().length];
            b = iArr;
            try {
                iArr[HttpClient.HttpStateError.NETWORK_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[HttpClient.HttpStateError.INNER_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[PanoStateError.values().length];
            f780a = iArr2;
            try {
                iArr2[PanoStateError.PANO_UID_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f780a[PanoStateError.PANO_NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f780a[PanoStateError.PANO_NO_TOKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f780a[PanoStateError.PANO_NO_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* access modifiers changed from: private */
    public static void b(String str, Context context) {
        if (str == null || str.length() == 0) {
            throw new RuntimeException("BDMapSDKException: pano id can not be null.");
        } else if (context != null) {
            StringBuilder a2 = xdo.a("baidumap://map/streetscape?panoid=", str, "&pid=", str, "&panotype=street&src=");
            a2.append("sdk_[" + context.getPackageName() + "]");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(a2.toString()));
            intent.setFlags(268435456);
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
                return;
            }
            throw new RuntimeException("BDMapSDKException: BaiduMap app is not installed.");
        } else {
            throw new RuntimeException("BDMapSDKException: context cannot be null.");
        }
    }

    public static boolean dispatchPoiToBaiduMap(List<DispathcPoiData> list, Context context) {
        if (list.isEmpty() || list.size() <= 0) {
            throw new NullPointerException("BDMapSDKException: dispatch poidata is null");
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            return false;
        } else if (baiduMapVersion >= 840) {
            return com.baidu.mapapi.utils.a.a(list, context, 6);
        } else {
            Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.4");
            return false;
        }
    }

    public static void finish(Context context) {
        if (context != null) {
            com.baidu.mapapi.utils.a.j(context);
        }
    }

    public static void openBaiduMapPanoShow(String str, Context context) {
        new com.baidu.platform.comapi.pano.a().a(str, new a(context));
    }

    public static boolean openBaiduMapPoiDetialsPage(PoiParaOption poiParaOption, Context context) {
        if (poiParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = poiParaOption.f781a;
        if (str == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi uid can not be null.");
        } else if (!str.equals("")) {
            int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
            if (baiduMapVersion == 0) {
                Log.e("baidumapsdk", "BaiduMap app is not installed.");
                if (f778a) {
                    a(poiParaOption, context);
                    return true;
                }
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            } else if (baiduMapVersion >= 810) {
                return com.baidu.mapapi.utils.a.a(poiParaOption, context, 3);
            } else {
                Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
                if (f778a) {
                    a(poiParaOption, context);
                    return true;
                }
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
            }
        } else {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi uid can not be empty string.");
        }
    }

    public static boolean openBaiduMapPoiNearbySearch(PoiParaOption poiParaOption, Context context) {
        if (poiParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = poiParaOption.b;
        if (str != null) {
            LatLng latLng = poiParaOption.c;
            if (latLng == null) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi search center can not be null.");
            } else if (latLng.longitude == 0.0d || latLng.latitude == 0.0d) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi search center longitude or latitude can not be 0.");
            } else if (poiParaOption.d == 0) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi search radius larger than 0.");
            } else if (!str.equals("")) {
                int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
                if (baiduMapVersion == 0) {
                    Log.e("baidumapsdk", "BaiduMap app is not installed.");
                    if (f778a) {
                        b(poiParaOption, context);
                        return true;
                    }
                    throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
                } else if (baiduMapVersion >= 810) {
                    return com.baidu.mapapi.utils.a.a(poiParaOption, context, 4);
                } else {
                    Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
                    if (f778a) {
                        b(poiParaOption, context);
                        return true;
                    }
                    throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
                }
            } else {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi key can not be empty string");
            }
        } else {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi search key can not be null.");
        }
    }

    public static void setSupportWebPoi(boolean z) {
        f778a = z;
    }

    private static void a(PoiParaOption poiParaOption, Context context) {
        Uri parse = Uri.parse("https://api.map.baidu.com/place/detail?uid=" + poiParaOption.f781a + "&output=html&src=" + context.getPackageName());
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(268435456);
        intent.setData(parse);
        context.startActivity(intent);
    }

    private static void b(PoiParaOption poiParaOption, Context context) {
        StringBuilder sb = new StringBuilder("https://api.map.baidu.com/place/search?query=");
        sb.append(poiParaOption.b);
        sb.append("&location=");
        LatLng latLng = poiParaOption.c;
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            latLng = CoordTrans.gcjToBaidu(latLng);
        }
        sb.append(latLng.latitude);
        sb.append(",");
        sb.append(latLng.longitude);
        sb.append("&radius=");
        sb.append(poiParaOption.d);
        sb.append("&output=html&src=");
        sb.append(context.getPackageName());
        Uri parse = Uri.parse(sb.toString());
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(268435456);
        intent.setData(parse);
        context.startActivity(intent);
    }
}
