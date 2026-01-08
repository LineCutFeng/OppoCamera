package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.rhe;
import com.oplus.gallery.framework.abilities.download.networkrequest.CacheType;
import com.oplus.gallery.framework.abilities.download.networkrequest.a;
import com.oplus.gallery.framework.abilities.download.networkrequest.c;
import com.oplus.gallery.framework.abilities.download.networkrequest.request.GetModelRequest$typeToken$1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetModelRequest.kt */
/* loaded from: classes9.dex */
public class r09 extends a<uhe<g3d>> {
    public final LinkedHashMap b;
    public final nm4 e;

    /* renamed from: a  reason: collision with root package name */
    public final String f9224a = "GetModelRequest";
    public final c<g3d> c = new c<>(new TypeToken<g3d>() { // from class: com.oplus.gallery.framework.abilities.download.networkrequest.request.GetModelRequest$responseConvert$1
    });
    public final the<g3d> d = new the<>();
    public final du2 f = new du2(true, "get_model", CacheType.JSON);
    public final GetModelRequest$typeToken$1 g = new GetModelRequest$typeToken$1();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r09(Context context, ghd ghd, boolean z) {
        super(context, ghd, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ghd, "allowRequestRule");
        LinkedHashMap a2 = f1a.a(z);
        a2.put("aimodeltype", "VideoLabelScanSourceV2,OA;FaceModelSource,SY");
        this.b = a2;
        this.e = new nm4(context, "last_time_request_models", 0, true, "last_version_request_models", 4);
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final du2 getCacheConfig() {
        return this.f;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2 getCallbackConvert() {
        return this.d;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final Map<String, String> getHeader() {
        return this.b;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getLogTag() {
        return this.f9224a;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd getResponseConvert() {
        return this.c;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public lom getTrafficStrategy() {
        return this.e;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final TypeToken<pyi<uhe<g3d>>> getTypeToken() {
        return this.g;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        boolean z = rhe.f9484a;
        rhe.a.f9485a.getClass();
        return rhe.a("/album/getModels/v2");
    }
}
