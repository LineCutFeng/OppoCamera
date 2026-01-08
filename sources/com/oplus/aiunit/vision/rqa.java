package com.oplus.aiunit.vision;

import android.content.Context;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.v8l;
import com.oplus.gallery.framework.abilities.download.networkrequest.d;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;

/* compiled from: AiIdPhotoReqeust.kt */
/* loaded from: classes10.dex */
public abstract class rqa extends d<String, xqa> {
    public static final Lazy<String> d = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<String> e = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final String f9576a;
    public final vqa b = new vqa();
    public final am4<xqa> c = new am4<>();

    /* compiled from: AiIdPhotoReqeust.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            return (String) voe.d(packageName, "com.oplus.photoeditor.aiidphoto.publickey");
        }
    }

    /* compiled from: AiIdPhotoReqeust.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            return (String) voe.d(packageName, "com.oplus.photoeditor.aiidphoto.signkey");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rqa(Context context, String str) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "aesKey");
        this.f9576a = str;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2 getCallbackConvert() {
        return this.c;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final Map<String, String> getHeader() {
        Object obj;
        String str = this.f9576a;
        try {
            Result.Companion companion = Result.Companion;
            y51.b();
            Base64.Encoder encoder = Base64.getEncoder();
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] decode = Base64.getDecoder().decode(e.getValue());
            Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
            obj = Result.m99constructorimpl(encoder.encodeToString(w51.f(bytes, decode)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        Context context = null;
        if (r1 != null) {
            jq.a("getIdCardHeader, failed! error=", r1, "IdCardRequest", null);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        String str2 = (String) obj;
        if (str2 == null) {
            return new LinkedHashMap();
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        Lazy<v8l> lazy = v8l.i;
        String str3 = v8l.b.a().d;
        StringBuilder b2 = zm7.b(str3, valueOf);
        b2.append(d.getValue());
        String d2 = mhc.d(b2.toString());
        String d3 = ps7.d();
        if (d3 == null) {
            d3 = "";
        }
        nxh nxh = nxh.f7828a;
        Intrinsics.checkNotNullParameter(str3, "aaid");
        nxh.d(RequestData.TYPE_MODEL);
        nxh.d("rom_version");
        nxh.d("os_version");
        nxh.d("app_version");
        nxh.d("language_and_regional_settings");
        nxh.d("operator_information");
        nxh.c("aaid", str3);
        Pair pair = TuplesKt.to(RequestData.TYPE_MODEL, ps7.c());
        Pair pair2 = TuplesKt.to("otaVersion", (String) ps7.d0.getValue());
        Pair pair3 = TuplesKt.to("romVersion", (String) ps7.e0.getValue());
        Pair pair4 = TuplesKt.to("osVersion", ps7.b());
        Pair pair5 = TuplesKt.to("androidVersion", ps7.a());
        Pair pair6 = TuplesKt.to("operator", (String) ps7.U.getValue());
        Pair pair7 = TuplesKt.to("trackRegion", (String) ps7.Q.getValue());
        Pair pair8 = TuplesKt.to("uRegion", d3);
        Pair pair9 = TuplesKt.to("uLang", Locale.getDefault().getLanguage());
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        Pair pair10 = TuplesKt.to(RequestParamConstant.PARAM_KEY_APP_VERSION, m51.d(context2));
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return MapsKt.mutableMapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, TuplesKt.to("appVersionCode", String.valueOf(m51.b(context))), TuplesKt.to(RequestData.TYPE_OPEN_ID, str3), TuplesKt.to("ts", valueOf), TuplesKt.to(BuildHeader.SIGN, d2), TuplesKt.to("aesKey", str2));
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd getResponseConvert() {
        return this.b;
    }
}
