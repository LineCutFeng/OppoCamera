package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.rhe;
import com.oplus.gallery.framework.abilities.download.networkrequest.a;
import com.oplus.gallery.framework.mapability.network.BaseResponseVO;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MapConfigRequest.kt */
/* loaded from: classes9.dex */
public final class a7c extends a<BaseResponseVO> {
    public final String b;
    public final LinkedHashMap c;

    /* renamed from: a  reason: collision with root package name */
    public final String f1815a = "MapConfigRequest";
    public final tdb d = new tdb(new TypeToken<BaseResponseVO>() { // from class: com.oplus.gallery.framework.mapability.network.MapConfigRequest$responseConvert$1
    });
    public final am4 e = new am4();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a7c(Context context, hma hma, boolean z) {
        super(context, hma, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = rhe.f9484a;
        rhe.a.f9485a.getClass();
        String a2 = rhe.a("/api/videomap/v1/map-config/get");
        Intrinsics.checkNotNullExpressionValue(a2, "buildUrl(...)");
        this.b = a2;
        this.c = f1a.a(z);
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2<BaseResponseVO> getCallbackConvert() {
        return this.e;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final Map<String, String> getHeader() {
        return this.c;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getLogTag() {
        return this.f1815a;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd<BaseResponseVO> getResponseConvert() {
        return this.d;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        return this.b;
    }
}
