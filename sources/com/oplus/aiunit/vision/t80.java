package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.framework.abilities.download.networkrequest.a;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIRepairRequest.kt */
/* loaded from: classes10.dex */
public final class t80 extends a<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, String> f10243a;
    public final bae b;
    public final String c = "AiRepairCacheRequest";
    public final String d;
    public final LinkedHashMap e;
    public final j52 f;
    public final akd g;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t80(Context context, ghd ghd, String str, HashMap hashMap, y80 y80) {
        super(context, ghd, null, 4, null);
        String str2;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ghd, "allowRequestRule");
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(hashMap, Downloads.Impl.RequestHeaders.URI_SEGMENT);
        Intrinsics.checkNotNullParameter(y80, "fileRequestListener");
        this.f10243a = hashMap;
        this.b = y80;
        String str3 = null;
        if (e01.b().a() != null) {
            str2 = "https://ai-repair.ocloud.heytapmobi.com";
        } else {
            str2 = null;
        }
        boolean z2 = false;
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (str.length() > 0 ? true : z2) {
                str3 = fq.a(str2, "/repair-web/v1/get-cache-photo/", str);
            }
        }
        this.d = str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        e7c.e(linkedHashMap, "OCLOUD_APPID", gf.f4559a);
        e7c.e(linkedHashMap, "OCLOUD_MODEL", gf.b);
        e7c.e(linkedHashMap, "OCLOUD_OTA_VERSION", gf.c);
        e7c.e(linkedHashMap, "OCLOUD_ROM_VERSION", gf.d);
        e7c.e(linkedHashMap, "OCLOUD_OPLUSOS", gf.e);
        linkedHashMap.put("OCLOUD_REQUESTID", UUID.randomUUID().toString());
        nxh.d("rom_version");
        nxh.d("os_version");
        linkedHashMap.putAll(hashMap);
        this.e = linkedHashMap;
        this.f = new j52(new s6i() { // from class: com.oplus.aiunit.vision.s80
            @Override // com.oplus.aiunit.vision.s6i
            public final void a(long j, long j2, boolean z3) {
                t80 t80 = t80.this;
                Intrinsics.checkNotNullParameter(t80, "this$0");
                t80.b.c(z3);
                if (z3) {
                    t80.b.onSuccess();
                }
            }
        }, new mok(this, 8));
        this.g = new akd();
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2 getCallbackConvert() {
        return this.g;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final Map<String, String> getHeader() {
        return this.e;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getLogTag() {
        return this.c;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd getResponseConvert() {
        return this.f;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        return this.d;
    }
}
