package com.oplus.nearx.track.internal.storage.db.app.track.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.e79;
import com.oplus.aiunit.vision.glm;
import com.oplus.aiunit.vision.i0c;
import com.oplus.aiunit.vision.lh2;
import com.oplus.aiunit.vision.lmm;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.omm;
import com.oplus.aiunit.vision.qoa;
import com.oplus.aiunit.vision.tmm;
import com.oplus.aiunit.vision.uic;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.ActivityRecognizeEvent;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.remoteconfig.a;
import com.oplus.nearx.track.internal.storage.BaseStorageProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: TrackEventProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016J1\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0004H\u0002JO\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u000b\u001a\u00020\f2\u0010\u0010\u001d\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\u001fJ\u001a\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u001a\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u001a\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0004H\u0002J;\u0010#\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010$J\u001a\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0004H\u0002¨\u0006&"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/app/track/dao/TrackEventProvider;", "Lcom/oplus/nearx/track/internal/storage/BaseStorageProvider;", "()V", NotificationCompat.CATEGORY_CALL, "Landroid/os/Bundle;", "method", "", BusinessConstants.PARAM_ARG, "extras", IndexProtocol.METHOD_DELETE, "", "uri", "Landroid/net/Uri;", "selection", "selectionArgs", "", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "flush", "appId", "", "flushCheck", "flushWithTrackBean", "getType", "insert", "values", "Landroid/content/ContentValues;", "insertEvent", AIAskManager.KEY_QUERY, "Landroid/database/Cursor;", "projection", "sortOrder", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "queryEvent", "queryEventCount", "removeEvent", IndexProtocol.METHOD_UPDATE, "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "updateEventCacheStatus", "core-statistics_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes11.dex */
public final class TrackEventProvider extends BaseStorageProvider {
    private final Bundle flush(long j) {
        glm.v.getClass();
        glm a2 = glm.b.a(j);
        if (a2.a()) {
            a aVar = a2.j;
            aVar.getClass();
            i0c i0c = tmm.f10424a;
            StringBuilder sb = new StringBuilder("appId=[");
            sb.append(aVar.f);
            sb.append("] getEnableFlush: ");
            e79 e79 = aVar.f15941a;
            sb.append(e79.f3570a.getEnableFlush());
            i0c.b(i0c, "RemoteConfigManager", sb.toString(), null, 12);
            boolean enableFlush = e79.f3570a.getEnableFlush();
            long j2 = a2.q;
            if (enableFlush) {
                i0c.b(tmm.f10424a, glm.s, lp6.a("appId=[", j2, "] 主动调用flush api 触发上报"), null, 12);
                a2.i().e();
            } else {
                i0c.b(tmm.f10424a, glm.s, lp6.a("appId=[", j2, "] flush switch is off"), null, 12);
            }
        }
        return null;
    }

    private final Bundle flushCheck(long j, Bundle bundle) {
        int a2 = lh2.a(0, "num", bundle);
        int a3 = lh2.a(UploadType.TIMING.value(), "uploadType", bundle);
        int a4 = lh2.a(DataType.BIZ.value(), "dataType", bundle);
        glm.v.getClass();
        glm.b.a(j).i().c(a2, a3, a4);
        return null;
    }

    private final Bundle flushWithTrackBean(long j, Bundle bundle) {
        Object obj;
        String e = lh2.e(bundle, "trackBean");
        if (e != null) {
            TrackBean.Companion.getClass();
            Intrinsics.checkParameterIsNotNull(e, "jsonString");
            try {
                Result.Companion companion = Result.Companion;
                JSONObject jSONObject = new JSONObject(e);
                String optString = jSONObject.optString(TrackBean.a.a("event_group"));
                Intrinsics.checkExpressionValueIsNotNull(optString, "jsonObj.optString(getJso…kBean::event_group.name))");
                String optString2 = jSONObject.optString(TrackBean.a.a("event_id"));
                Intrinsics.checkExpressionValueIsNotNull(optString2, "jsonObj.optString(getJso…rackBean::event_id.name))");
                long optLong = jSONObject.optLong(TrackBean.a.a(ActivityRecognizeEvent.BUNDLE_KEY_EVENT_TIME));
                String jSONObject2 = jSONObject.optJSONObject(TrackBean.a.a("event_info")).toString();
                Intrinsics.checkExpressionValueIsNotNull(jSONObject2, "jsonObj.optJSONObject(ge…nt_info.name)).toString()");
                int optInt = jSONObject.optInt(TrackBean.a.a("event_time_type"));
                String optString3 = jSONObject.optString(TrackBean.a.a("session_id"));
                Intrinsics.checkExpressionValueIsNotNull(optString3, "jsonObj.optString(getJso…ckBean::session_id.name))");
                String optString4 = jSONObject.optString(TrackBean.a.a("sequence_id"));
                Intrinsics.checkExpressionValueIsNotNull(optString4, "jsonObj.optString(getJso…kBean::sequence_id.name))");
                obj = Result.m99constructorimpl(new TrackBean(optString, optString2, optLong, jSONObject2, optInt, null, null, optString3, optString4, jSONObject.optLong("head_switch"), jSONObject.optInt("track_type"), false, jSONObject.optInt("upload_type"), jSONObject.optInt("data_type"), null, 0, 51296, null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            TrackBean trackBean = (TrackBean) obj;
            if (trackBean != null) {
                glm.v.getClass();
                glm.b.a(j).i().d(trackBean);
            }
        }
        return null;
    }

    private final Bundle insertEvent(long j, Bundle bundle) {
        ArrayList<String> d = lh2.d(bundle, "eventList");
        if (d == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : d) {
            qoa a2 = omm.a(str);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        glm.v.getClass();
        return uic.a(GalleryOpenProvider.COLUMN_COUNT, glm.b.a(j).g().b().e(arrayList));
    }

    private final Bundle queryEvent(long j, Bundle bundle) {
        List<qoa> list;
        glm.v.getClass();
        lmm b = glm.b.a(j).g().b();
        long c = lh2.c(bundle, GalleryOpenProvider.START_INDEX);
        int a2 = lh2.a(0, "limit", bundle);
        int a3 = lh2.a(0, "eventNetType", bundle);
        int a4 = lh2.a(0, "uploadType", bundle);
        int a5 = lh2.a(0, "dataType", bundle);
        int a6 = lh2.a(0, "eventCacheStatus", bundle);
        if (a5 == -1) {
            list = b.c(c, a2, a6, omm.b(a3, a4));
        } else {
            list = b.d(c, a2, a5, a6, omm.b(a3, a4));
        }
        if (list == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (qoa qoa : list) {
            arrayList.add(omm.e(qoa).toString());
        }
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("queryData", arrayList);
        return bundle2;
    }

    private final Bundle queryEventCount(long j, Bundle bundle) {
        int a2 = lh2.a(0, "eventNetType", bundle);
        int a3 = lh2.a(0, "uploadType", bundle);
        int a4 = lh2.a(0, "dataType", bundle);
        glm.v.getClass();
        return uic.a(GalleryOpenProvider.COLUMN_COUNT, glm.b.a(j).g().b().f(a4, omm.b(a2, a3)));
    }

    private final Bundle removeEvent(long j, Bundle bundle) {
        ArrayList<String> d = lh2.d(bundle, "eventList");
        if (d == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : d) {
            qoa a2 = omm.a(str);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        glm.v.getClass();
        return uic.a(GalleryOpenProvider.COLUMN_COUNT, glm.b.a(j).g().b().b(arrayList));
    }

    private final Bundle updateEventCacheStatus(long j, Bundle bundle) {
        List<Long> list;
        int i = 0;
        int a2 = lh2.a(0, "dataType", bundle);
        glm.v.getClass();
        lmm b = glm.b.a(j).g().b();
        int a3 = lh2.a(0, "eventCacheStatus", bundle);
        int a4 = lh2.a(0, "uploadType", bundle);
        int a5 = lh2.a(0, "eventNetType", bundle);
        long[] b2 = lh2.b(bundle, "idList");
        if (!(b2 == null || (list = ArraysKt.toList(b2)) == null)) {
            i = b.a(list, a3, a2, omm.b(a5, a4));
        }
        return uic.a(GalleryOpenProvider.COLUMN_COUNT, i);
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Object obj;
        Bundle bundle2;
        Intrinsics.checkParameterIsNotNull(str, "method");
        Bundle bundle3 = null;
        if (bundle == null) {
            return null;
        }
        long c = lh2.c(bundle, "appId");
        if (c == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            switch (str.hashCode()) {
                case -724501404:
                    if (str.equals("flushCheck")) {
                        bundle2 = flushCheck(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case -317506442:
                    if (str.equals("removeEvent")) {
                        bundle2 = removeEvent(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case -192108878:
                    if (str.equals("queryEvent")) {
                        bundle2 = queryEvent(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case -127104159:
                    if (str.equals("insertEvent")) {
                        bundle2 = insertEvent(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case 97532676:
                    if (str.equals("flush")) {
                        bundle2 = flush(c);
                        break;
                    }
                    bundle2 = null;
                    break;
                case 492273155:
                    if (str.equals("updateEventCacheStatus")) {
                        bundle2 = updateEventCacheStatus(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case 535020753:
                    if (str.equals("flushWithTrackBean")) {
                        bundle2 = flushWithTrackBean(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case 2064521597:
                    if (str.equals("queryEventCount")) {
                        bundle2 = queryEventCount(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                default:
                    bundle2 = null;
                    break;
            }
            obj = Result.m99constructorimpl(bundle2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m105isFailureimpl(obj)) {
            bundle3 = obj;
        }
        return bundle3;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return 0;
    }
}
