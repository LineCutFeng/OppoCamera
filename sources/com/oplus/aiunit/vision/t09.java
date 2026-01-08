package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.rhe;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.framework.abilities.download.networkrequest.a;
import com.oplus.gallery.framework.abilities.download.networkrequest.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResourceRequest.kt */
/* loaded from: classes11.dex */
public final class t09 extends a<uhe<hed>> {

    /* renamed from: a  reason: collision with root package name */
    public final String f10163a = "GetSongRequest";
    public final String b = rhe.a("/album/getSongs/v1");
    public final LinkedHashMap c;
    public final c<hed> d;
    public final the<hed> e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t09(Context context, ghd ghd) {
        super(context, ghd, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ghd, "allowRequestRule");
        boolean z = rhe.f9484a;
        rhe.a.f9485a.getClass();
        boolean z2 = false;
        if (!bq4.d("is_region_cn", false, true) && y11.i.a()) {
            z2 = true;
        }
        this.c = f1a.a(z2);
        this.d = new c<>(new TypeToken<hed>() { // from class: com.oplus.gallery.videoeditorpage.memories.resource.manager.GetSongRequest$responseConvert$1
        });
        this.e = new the<>();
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
        return this.f10163a;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd getResponseConvert() {
        return this.d;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        return this.b;
    }
}
