package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.nearx.track.internal.common.EventNetType;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import java.util.ArrayList;
import java.util.StringTokenizer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EventRuleService.kt */
/* loaded from: classes11.dex */
public final class oc7 {
    public static final void a(ygc ygc, ygc ygc2) {
        Intrinsics.checkNotNullParameter(ygc, "<this>");
        Intrinsics.checkNotNullParameter(ygc2, TypedValues.AttributesType.S_TARGET);
        ygc2.n0(ygc);
    }

    public static final void b(ygc ygc, hkh hkh) {
        Intrinsics.checkNotNullParameter(ygc, "<this>");
        Intrinsics.checkNotNullParameter(hkh, TypedValues.AttributesType.S_TARGET);
        ikh ikh = hkh.g;
        ikh.getClass();
        Intrinsics.checkNotNullParameter(ygc, "matrix");
        tan tan = ikh.f5534a;
        tan.a();
        tan.b(0.0f, 0.0f, 0.0f);
        tan tan2 = ikh.b;
        tan2.a();
        tan2.b(0.0f, 1.0f, 0.0f);
        tan tan3 = ikh.c;
        tan3.a();
        tan3.b(1.0f, 0.0f, 0.0f);
        tan tan4 = ikh.d;
        tan4.a();
        tan4.b(0.0f, 0.0f, 1.0f);
        ygc.c(tan);
        ygc.c(tan2);
        ygc.c(tan3);
        ygc.c(tan4);
        float[] fArr = tan.b;
        float f = fArr[0];
        hkh.c = f;
        float f2 = fArr[1];
        hkh.d = f2;
        float[] fArr2 = ygc.b;
        float f3 = fArr2[1];
        float f4 = fArr2[0];
        float[] fArr3 = tan2.b;
        float f5 = fArr3[0];
        float[] fArr4 = tan3.b;
        float f6 = fArr4[0];
        float f7 = fArr4[1];
        hkh.f5123a = ((float) Math.sqrt((double) ((f4 * f4) + (f3 * f3)))) * Math.signum(((f2 - f7) * (f5 - f6)) - ((f - f6) * (fArr3[1] - f7)));
        float f8 = fArr2[4];
        float f9 = fArr2[5];
        hkh.b = (float) Math.sqrt((double) ((f9 * f9) + (f8 * f8)));
        float f10 = fArr3[0];
        float f11 = fArr4[0];
        float f12 = fArr[1];
        float f13 = fArr4[1];
        float f14 = fArr[0];
        float a2 = f8d.a(f14, f11, fArr3[1] - f13, (f12 - f13) * (f10 - f11));
        hkh.e = (float) Math.toDegrees((double) ((float) Math.atan2((double) fArr2[1], (double) (Math.signum(a2) * fArr2[0]))));
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x01c4  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x02be  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x02df A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.nearx.track.internal.record.TrackBean c(long r17, com.oplus.nearx.track.internal.record.TrackBean r19) {
        /*
        // Method dump skipped, instructions count: 736
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oc7.c(long, com.oplus.nearx.track.internal.record.TrackBean):com.oplus.nearx.track.internal.record.TrackBean");
    }

    public static final ParcelFileDescriptor d(Context context, Uri uri, String str, String str2) {
        Object obj;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(str2, "logTag");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(context.getContentResolver().openFileDescriptor(uri, str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.l(str2, 3, "[getFileDescriptorSafely], open fd fail! err = " + r2.getMessage(), r2);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (ParcelFileDescriptor) obj;
    }

    public static ArrayList e(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2);
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken());
        }
        return arrayList;
    }

    public static final boolean f(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        return Intrinsics.areEqual("content", uri.getScheme());
    }

    public static final boolean g(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        return Intrinsics.areEqual(BusinessConstants.AI_RECALL_RESOURCE_FILE, uri.getScheme());
    }

    public static final boolean h(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (f(uri) && Intrinsics.areEqual("media", uri.getAuthority()) && -1 != i(uri)) {
            return true;
        }
        return false;
    }

    public static final long i(Uri uri) {
        Object obj;
        if (uri != null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Long.valueOf(ContentUris.parseId(uri)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            Long l = (Long) obj;
            if (l != null) {
                return l.longValue();
            }
        }
        return -1;
    }

    public static void j(TrackBean trackBean, EventRuleEntity eventRuleEntity) {
        EventNetType eventNetType;
        trackBean.setHead_switch(eventRuleEntity.getHeadSwitch());
        trackBean.setTrack_type(eventRuleEntity.getTrackType());
        trackBean.setUpload_type(eventRuleEntity.getUploadType());
        trackBean.setData_type(eventRuleEntity.getDataType());
        trackBean.setEvent_cache_status(1);
        trackBean.setEvent_sample_intervals(eventRuleEntity.getSamplingIntervals());
        if (eventRuleEntity.getUploadType() != UploadType.REALTIME.value()) {
            String acceptNetType = eventRuleEntity.getAcceptNetType();
            if (acceptNetType.hashCode() == 2664213 && acceptNetType.equals(EventRuleEntity.ACCEPT_NET_WIFI)) {
                eventNetType = EventNetType.NET_TYPE_WIFI;
            } else {
                eventNetType = EventNetType.NET_TYPE_ALL_NET;
            }
            trackBean.setEvent_net_type(eventNetType);
        }
    }
}
