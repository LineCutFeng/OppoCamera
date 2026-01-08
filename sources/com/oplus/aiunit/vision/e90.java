package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import com.oplus.gallery.framework.abilities.download.networkrequest.a;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIRepairRequest.kt */
/* loaded from: classes10.dex */
public final class e90 extends a<syi<tq4>> {

    /* renamed from: a  reason: collision with root package name */
    public final String f3587a = "AiRepairProtocolRequest";
    public final String b;
    public final LinkedHashMap c;
    public final tdb<syi<tq4>> d;
    public final am4<syi<tq4>> e;
    public final nm4 f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e90(Context context, ghd ghd, String str) {
        super(context, ghd, null, 4, null);
        String str2;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ghd, "allowRequestRule");
        Intrinsics.checkNotNullParameter(str, "stdId");
        String str3 = null;
        if (e01.b().a() != null) {
            str2 = "https://ai-repair.ocloud.heytapmobi.com";
        } else {
            str2 = null;
        }
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = !z ? eq.a(str2, "/repair-web/v1/get-config") : str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        e7c.e(linkedHashMap, "OCLOUD_APPID", gf.f4559a);
        e7c.e(linkedHashMap, "OCLOUD_MODEL", gf.b);
        e7c.e(linkedHashMap, "OCLOUD_OTA_VERSION", gf.c);
        e7c.e(linkedHashMap, "OCLOUD_ROM_VERSION", gf.d);
        e7c.e(linkedHashMap, "OCLOUD_OPLUSOS", gf.e);
        linkedHashMap.put("OCLOUD_REQUESTID", UUID.randomUUID().toString());
        nxh.d("rom_version");
        nxh.d("os_version");
        linkedHashMap.put("OCLOUD_OPENID", str);
        linkedHashMap.put("OCLOUD_TIMESTAMP", String.valueOf(System.currentTimeMillis()));
        this.c = linkedHashMap;
        this.d = new tdb<>(new TypeToken<syi<tq4>>() { // from class: com.oplus.gallery.photoeditor.editingvvm.repair.ocloud.AiRepairProtocolRequest$responseConvert$1
        });
        this.e = new am4<>();
        this.f = new nm4(context, "pref_ai_repair_protocol_request_time_key", 0, false, null, 28);
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2 getCallbackConvert() {
        return this.e;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final Map<String, String> getHeader() {
        return this.c;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getLogTag() {
        return this.f3587a;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd getResponseConvert() {
        return this.d;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final lom getTrafficStrategy() {
        return this.f;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        return this.b;
    }
}
