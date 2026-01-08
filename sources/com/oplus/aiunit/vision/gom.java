package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.glm;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.EventNetType;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* compiled from: TrackUploadTask.kt */
/* loaded from: classes11.dex */
public final class gom {
    public static final /* synthetic */ KProperty[] l = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(gom.class), "trackUploadRequest", "getTrackUploadRequest()Lcom/oplus/nearx/track/internal/upload/request/TrackUploadRequest;"))};

    /* renamed from: a  reason: collision with root package name */
    public long f4685a;
    public final tlm c;
    public int d;
    public final Class<? extends qoa> e;
    public final long g;
    public final int h;
    public final int i;
    public final lmm j;
    public final rja k;
    public String b = "";
    public final Lazy f = LazyKt.lazy(new a(this));

    /* compiled from: TrackUploadTask.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<eom> {
        final /* synthetic */ gom this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gom gom) {
            super(0);
            this.this$0 = gom;
        }

        @Override // kotlin.jvm.functions.Function0
        public final eom invoke() {
            return new eom(this.this$0.g);
        }
    }

    public gom(long j, int i, int i2, EventNetType eventNetType, lmm lmm, rja rja) {
        Intrinsics.checkParameterIsNotNull(eventNetType, "eventNetType");
        Intrinsics.checkParameterIsNotNull(lmm, "trackEventDao");
        Intrinsics.checkParameterIsNotNull(rja, "remoteConfigManager");
        this.g = j;
        this.h = i;
        this.i = i2;
        this.j = lmm;
        this.k = rja;
        glm.v.getClass();
        this.c = glm.b.a(j).f();
        this.e = omm.b(eventNetType.value(), i);
    }

    @VisibleForTesting(otherwise = 2)
    public final JSONObject a(long j, String str) {
        Object obj;
        boolean z;
        Intrinsics.checkParameterIsNotNull(str, "trackData");
        JSONObject jSONObject = null;
        try {
            Result.Companion companion = Result.Companion;
            JSONObject jSONObject2 = new JSONObject(str);
            JSONObject optJSONObject = jSONObject2.optJSONObject("head");
            JSONObject optJSONObject2 = jSONObject2.optJSONObject(TtmlNode.TAG_BODY);
            if (!(optJSONObject == null || optJSONObject2 == null)) {
                String optString = optJSONObject2.optString("$event_access");
                Intrinsics.checkExpressionValueIsNotNull(optString, "it.optString(Constants.HeadFields.EVENT_ACCESS)");
                boolean z2 = true;
                if (optString.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    optJSONObject2.remove("$event_access");
                }
                if (!optJSONObject.has("$event_access")) {
                    if (optString.length() <= 0) {
                        z2 = false;
                    }
                    if (z2) {
                        optJSONObject.put("$event_access", optString);
                    }
                }
                if (optJSONObject2.has("head_switch")) {
                    long optLong = optJSONObject2.optLong("head_switch");
                    HashMap<String, Object> hashMap = hnm.f5150a;
                    hnm.b(this.g, optJSONObject, j, optLong);
                    optJSONObject2.remove("head_switch");
                }
            }
            i0c i0c = tmm.f10424a;
            StringBuilder sb = new StringBuilder("appId=[");
            sb.append(this.g);
            sb.append("] dataType[");
            sb.append(this.i);
            sb.append("], classType=[");
            sb.append(this.e.getSimpleName());
            sb.append("] dataJson=");
            Intrinsics.checkParameterIsNotNull(jSONObject2, "dataJson");
            JSONObject jSONObject3 = new JSONObject(jSONObject2.toString());
            JSONObject optJSONObject3 = jSONObject3.optJSONObject("head");
            if (optJSONObject3 != null) {
                optJSONObject3.remove("$client_id");
            }
            sb.append(jSONObject3);
            i0c.b(i0c, "TrackUpload", sb.toString(), null, 12);
            obj = Result.m99constructorimpl(jSONObject2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            i0c.d(tmm.f10424a, "UploadTask", tmm.b(r1), null, 12);
        }
        if (!Result.m105isFailureimpl(obj)) {
            jSONObject = obj;
        }
        return jSONObject;
    }

    public final String b() {
        if (this.i == DataType.BIZ.value()) {
            String str = ppi.f8603a;
            return ppi.f8603a;
        }
        String str2 = ppi.f8603a;
        return ppi.b;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(13:32|(2:33|(6:35|(1:40)(1:39)|(1:42)|(1:47)(1:46)|(2:49|142)(6:50|127|51|(1:53)|54|143)|57)(1:140))|58|(3:60|(1:62)(1:63)|64)(11:65|(4:67|(1:69)(1:70)|71|(1:73))(1:75)|76|77|131|78|(9:80|81|133|82|129|83|(2:89|(4:91|93|94|(4:96|103|(6:105|(1:107)|108|(4:114|(2:117|115)|144|118)|119|(3:135|121|146)(2:122|139))(2:123|138)|124))(3:92|94|(0)))|88|(0)(0))(1:98)|102|103|(0)(0)|124)|74|77|131|78|(0)(0)|102|103|(0)(0)|124) */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0357, code lost:
        r5 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0356, code lost:
        r0 = e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x03bc  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0479  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x031e A[Catch: Exception -> 0x0356, TRY_LEAVE, TryCatch #2 {Exception -> 0x0356, blocks: (B:78:0x0318, B:80:0x031e), top: B:131:0x0318 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0344  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0345 A[Catch: JSONException -> 0x034a, Exception -> 0x0351, TRY_LEAVE, TryCatch #1 {JSONException -> 0x034a, blocks: (B:83:0x032f, B:86:0x0339, B:92:0x0345), top: B:129:0x032f }] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x034f  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0353  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
        // Method dump skipped, instructions count: 1195
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gom.c():void");
    }
}
