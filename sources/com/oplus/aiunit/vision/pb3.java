package com.oplus.aiunit.vision;

import android.util.Base64;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: CipherUtil.java */
/* loaded from: classes.dex */
public final class pb3 {
    public static final boolean a(io0 io0) {
        Intrinsics.checkNotNullParameter(io0, "<this>");
        y3a y3a = io0.c;
        if (!y3a.e() || ((!y3a.b().contains(IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR) && !y3a.b().contains(IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR)) || !y3a.f().contains(IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_INDEPENDENT))) {
            return false;
        }
        return true;
    }

    public static mb3 b(String str) {
        JSONObject jSONObject = new JSONObject(str);
        return new mb3(Base64.decode(jSONObject.getString("cipher"), 2), Base64.decode(jSONObject.getString("iv"), 2));
    }

    public static String c(mb3 mb3) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cipher", Base64.encodeToString((byte[]) mb3.f7102a, 2));
        jSONObject.put("iv", Base64.encodeToString((byte[]) mb3.b, 2));
        return jSONObject.toString();
    }
}
