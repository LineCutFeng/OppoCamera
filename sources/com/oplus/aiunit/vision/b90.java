package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.framework.abilities.download.networkrequest.d;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIRepairRequest.kt */
/* loaded from: classes10.dex */
public final class b90 extends d<byte[], Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final bae f2265a;
    public final Map<String, String> b;
    public final String c = "AiRepairPhotoRequest";
    public final String d;
    public final LinkedHashMap e;
    public final ii2 f;
    public final j52 g;
    public final akd h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b90(Context context, byte[] bArr, x80 x80, HashMap hashMap) {
        super(context, null);
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bArr, "data");
        Intrinsics.checkNotNullParameter(x80, "fileRequestListener");
        Intrinsics.checkNotNullParameter(hashMap, Downloads.Impl.RequestHeaders.URI_SEGMENT);
        String str2 = null;
        this.f2265a = x80;
        this.b = hashMap;
        if (e01.b().a() != null) {
            str = "https://ai-repair.ocloud.heytapmobi.com";
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        this.d = !z ? eq.a(str, "/repair-web/v2/photo-repair") : str2;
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
        this.f = new ii2(bArr, new z80(this));
        this.g = new j52(new s6i() { // from class: com.oplus.aiunit.vision.a90
            @Override // com.oplus.aiunit.vision.s6i
            public final void a(long j, long j2, boolean z2) {
                b90 b90 = b90.this;
                Intrinsics.checkNotNullParameter(b90, "this$0");
                b90.f2265a.c(z2);
                if (z2) {
                    b90.f2265a.onSuccess();
                }
            }
        }, new pok(this));
        this.h = new akd();
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2 getCallbackConvert() {
        return this.h;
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
    public final tu1<byte[]> getRequestParam() {
        return this.f;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd getResponseConvert() {
        return this.g;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        return this.d;
    }
}
