package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.glm;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: TrackUploadWithTrackBeanTask.kt */
/* loaded from: classes11.dex */
public final class iom {

    /* renamed from: a  reason: collision with root package name */
    public final tlm f5580a;
    public int b;
    public final eom c;
    public final long d;
    public final String e;
    public final String f;
    public final TrackBean g;
    public final rja h;

    public iom(long j, String str, String str2, TrackBean trackBean, rja rja) {
        Intrinsics.checkParameterIsNotNull(str, "uploadHost");
        Intrinsics.checkParameterIsNotNull(str2, "backupHost");
        Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
        Intrinsics.checkParameterIsNotNull(rja, "remoteConfigManager");
        this.d = j;
        this.e = str;
        this.f = str2;
        this.g = trackBean;
        this.h = rja;
        glm.v.getClass();
        this.f5580a = glm.b.a(j).f();
        this.c = new eom(j);
    }

    @VisibleForTesting(otherwise = 2)
    public final JSONObject a(long j, String str) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(str, "trackData");
        JSONObject jSONObject = null;
        try {
            Result.Companion companion = Result.Companion;
            JSONObject jSONObject2 = new JSONObject(str);
            JSONObject optJSONObject = jSONObject2.optJSONObject("head");
            JSONObject optJSONObject2 = jSONObject2.optJSONObject(TtmlNode.TAG_BODY);
            if (!(optJSONObject == null || optJSONObject2 == null)) {
                long optLong = optJSONObject2.optLong("head_switch");
                HashMap<String, Object> hashMap = hnm.f5150a;
                hnm.b(this.d, optJSONObject, j, optLong);
            }
            i0c i0c = tmm.f10424a;
            StringBuilder sb = new StringBuilder("appId=[");
            sb.append(this.d);
            sb.append("], dataType=[");
            sb.append(this.g.getData_type());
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
        Throwable r13 = Result.m102exceptionOrNullimpl(obj);
        if (r13 != null) {
            i0c.d(tmm.f10424a, "TrackUploadWithTrackBeanTask", tmm.b(r13), null, 12);
        }
        if (!Result.m105isFailureimpl(obj)) {
            jSONObject = obj;
        }
        return jSONObject;
    }
}
