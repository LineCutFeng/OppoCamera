package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.oplus.supertext.core.data.MapAppEntity;
import com.oplus.supertext.ostatic.R$string;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddressLinkFeature.kt */
/* loaded from: classes5.dex */
public final class xu implements fda {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f12270a;
    public final /* synthetic */ yu b;

    public xu(Context context, yu yuVar) {
        this.f12270a = context;
        this.b = yuVar;
    }

    @Override // com.oplus.aiunit.vision.fda
    public final void a(MapAppEntity mapAppEntity) {
        boolean z;
        String str;
        boolean z2;
        String str2;
        Intrinsics.checkNotNullParameter(mapAppEntity, "mapAppEntity");
        c0c.a("AddressLinkFeature", "onItemClick: " + mapAppEntity);
        int i = R$string.map_gd;
        Context context = this.f12270a;
        boolean areEqual = Intrinsics.areEqual(context.getString(i), mapAppEntity.getName());
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.b.c;
        if (cOUIBottomSheetDialog != null && cOUIBottomSheetDialog.isShowing()) {
            cOUIBottomSheetDialog.dismiss();
        }
        if (xhl.a()) {
            Context context2 = gjl.f4611a;
            Context context3 = xhl.f12126a;
            if (areEqual) {
                str2 = "2";
            } else {
                str2 = "3";
            }
            Intrinsics.checkNotNullParameter(str2, "value");
            HashMap hashMap = new HashMap();
            hashMap.put("type", str2);
            gjl.a(context3, "recognize_download_map_app", hashMap);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo[] allNetworkInfo = ((ConnectivityManager) systemService).getAllNetworkInfo();
        if (allNetworkInfo != null) {
            z = true;
            if (allNetworkInfo.length == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                for (NetworkInfo networkInfo : allNetworkInfo) {
                    if (networkInfo.isConnected()) {
                        break;
                    }
                }
            }
        }
        z = false;
        if (!z) {
            c0c.a("AddressLinkFeature", "getNetState is false");
            Toast.makeText(context, context.getString(R$string.no_net_connect), 0).show();
            return;
        }
        if (areEqual) {
            str = "com.autonavi.minimap";
        } else {
            str = "com.baidu.BaiduMap";
        }
        String concat = "market://details?id=".concat(str);
        Intrinsics.checkNotNullParameter(concat, MapBundleKey.MapObjKey.OBJ_URL);
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(concat)) {
            c0c.a("MapAppUtils", "openMarket: url isEmpty");
            return;
        }
        c0c.c("MapAppUtils", "openMarket: url= " + concat);
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(concat));
            intent.setFlags(268468224);
            if (jpl.a(context, "com.oppo.market")) {
                c0c.a("MapAppUtils", "openMarket: use PKG_NAME_MARKET_OPPO");
                intent.setPackage("com.oppo.market");
            } else if (jpl.a(context, "com.heytap.market")) {
                c0c.a("MapAppUtils", "openMarket: use PKG_NAME_MARKET_HEYTAP");
                intent.setPackage("com.heytap.market");
            }
            context.startActivity(intent);
        } catch (Exception e) {
            c0c.b("MapAppUtils", "openMarket error, " + e.getMessage());
        }
    }
}
