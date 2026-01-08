package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.wwb;
import com.oplus.gallery.framework.abilities.download.networkrequest.a;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResourceRequest.kt */
/* loaded from: classes11.dex */
public final class vs5 extends a<tt7> {

    /* renamed from: a  reason: collision with root package name */
    public final String f11394a;
    public final cw7 c;
    public final String b = "DownloadFileRequest";
    public final am4<tt7> d = new am4<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vs5(Context context, String str, String str2, wwb.a aVar, boolean z) {
        super(context, null, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "filePath");
        this.f11394a = str;
        this.c = new cw7(new tt7(str2), aVar, z);
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2 getCallbackConvert() {
        return this.d;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final Map<String, String> getHeader() {
        return null;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getLogTag() {
        return this.b;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd getResponseConvert() {
        return this.c;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        return this.f11394a;
    }
}
