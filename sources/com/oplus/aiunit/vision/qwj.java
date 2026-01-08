package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import com.google.gson.reflect.TypeToken;
import com.oplus.gallery.framework.abilities.download.networkrequest.d;
import com.oplus.gallery.framework.abilities.ocloudsync.http.data.CloudKitResponse;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: SendRegisterIdRequest.kt */
/* loaded from: classes9.dex */
public final class qwj extends d<String, CloudKitResponse> {

    /* renamed from: a  reason: collision with root package name */
    public final String f9199a = "SendRegisterIdRequest";
    public final String b;
    public final Map<String, String> c;
    public final pxl d;
    public final tdb<CloudKitResponse> e;
    public final am4<CloudKitResponse> f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qwj(Context context, ghd ghd, String str, String str2, String str3) {
        super(context, ghd);
        String str4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ghd, "allowRequestRule");
        Intrinsics.checkNotNullParameter(str, "registerId");
        Intrinsics.checkNotNullParameter(str2, "token");
        Intrinsics.checkNotNullParameter(str3, "duid");
        Context context2 = null;
        if (e01.b().a() != null) {
            str4 = "https://cloudkit-api-cn.heytapmobi.com".concat("/basic/v1/push/init");
        } else {
            str4 = null;
        }
        this.b = str4;
        Pair[] pairArr = new Pair[15];
        pairArr[0] = TuplesKt.to("CLOUD-KIT-OS", ps7.b());
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        pairArr[1] = TuplesKt.to("CLOUD-KIT-VERSION", m51.d(context3));
        String str5 = (String) ps7.Y.getValue();
        pairArr[2] = TuplesKt.to("CLOUD-KIT-MODEL", URLEncoder.encode(str5 == null ? ps7.c() : str5, Charsets.UTF_8.toString()));
        pairArr[3] = TuplesKt.to("CLOUD-KIT-BUILD-MODEL", ps7.c());
        pairArr[4] = TuplesKt.to("CLOUD-KIT-REGION-MARK", (String) ps7.Q.getValue());
        pairArr[5] = TuplesKt.to("CLOUD-KIT-BRAND", Build.BRAND);
        pairArr[6] = TuplesKt.to("CLOUD-KIT-LOCATION", Locale.getDefault().toLanguageTag());
        Context context4 = zt4.f13129a;
        if (context4 != null) {
            context2 = context4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        pairArr[7] = TuplesKt.to("CLOUD-KIT-PACKAGE-NAME", context2.getPackageName());
        pairArr[8] = TuplesKt.to("CLOUD-KIT-IMEI", str3);
        pairArr[9] = TuplesKt.to("CLOUD-KIT-TOKEN", str2);
        pairArr[10] = TuplesKt.to("CLOUD-KIT-REGISTRATION-ID", str);
        pairArr[11] = TuplesKt.to("CLOUD-KIT-APP-ID", "b5faf839fd562a65");
        pairArr[12] = TuplesKt.to("CLOUD-KIT-CONTAINER", "atlas");
        pairArr[13] = TuplesKt.to("CLOUD-KIT-BSA", FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        pairArr[14] = TuplesKt.to("CLOUD-KIT-PUSH-VERSION", "1");
        this.c = MapsKt.mutableMapOf(pairArr);
        this.d = new pxl();
        this.e = new tdb<>(new TypeToken<CloudKitResponse>() { // from class: com.oplus.gallery.framework.abilities.cloudsync.http.SendRegisterIdRequest$responseConvert$1
        });
        this.f = new am4<>();
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2 getCallbackConvert() {
        return this.f;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final Map<String, String> getHeader() {
        return this.c;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getLogTag() {
        return this.f9199a;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final tu1<String> getRequestParam() {
        return this.d;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd getResponseConvert() {
        return this.e;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        return this.b;
    }
}
