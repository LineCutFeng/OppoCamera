package com.oplus.aiunit.vision;

import android.content.Context;
import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.gallery.framework.abilities.download.networkrequest.d;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiCloudRequester.kt */
/* loaded from: classes8.dex */
public final class r80<R> extends d<String, R> {

    /* renamed from: a  reason: collision with root package name */
    public final String f9318a;
    public final Map<String, String> b;
    public final udb d;
    public final vvd<R> e;
    public final String c = "AIRequest";
    public final am4<R> f = new am4<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r80(Context context, ghd ghd, String str, LinkedHashMap linkedHashMap, String str2, tdb tdb) {
        super(context, ghd);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ghd, "allowRequestRule");
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        Intrinsics.checkNotNullParameter(linkedHashMap, Downloads.Impl.RequestHeaders.COLUMN_HEADER);
        Intrinsics.checkNotNullParameter(str2, TtmlNode.TAG_BODY);
        Intrinsics.checkNotNullParameter(tdb, "convert");
        this.f9318a = str;
        this.b = linkedHashMap;
        this.d = new udb(str2);
        this.e = tdb;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2 getCallbackConvert() {
        return this.f;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final Map<String, String> getHeader() {
        return this.b;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getLogTag() {
        return this.c;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final tu1<String> getRequestParam() {
        return this.d;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd<R> getResponseConvert() {
        return this.e;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        return this.f9318a;
    }
}
