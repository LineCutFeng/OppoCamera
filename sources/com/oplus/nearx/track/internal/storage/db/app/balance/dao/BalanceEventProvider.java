package com.oplus.nearx.track.internal.storage.db.app.balance.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.glm;
import com.oplus.aiunit.vision.kg2;
import com.oplus.aiunit.vision.lh2;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.nearx.track.internal.storage.BaseStorageProvider;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: BalanceEventProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0002J1\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0002JO\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\u001eJ\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u001a\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u001a\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u001a\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0002J;\u0010#\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010$¨\u0006%"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/app/balance/dao/BalanceEventProvider;", "Lcom/oplus/nearx/track/internal/storage/BaseStorageProvider;", "()V", NotificationCompat.CATEGORY_CALL, "Landroid/os/Bundle;", "method", "", BusinessConstants.PARAM_ARG, "extras", "cleanOverdueBalance", "appId", "", IndexProtocol.METHOD_DELETE, "", "uri", "Landroid/net/Uri;", "selection", "selectionArgs", "", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "getType", "insert", "values", "Landroid/content/ContentValues;", "insertBalanceCreateCount", "insertBalanceUploadCount", AIAskManager.KEY_QUERY, "Landroid/database/Cursor;", "projection", "sortOrder", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "queryBalanceCompleteness", "queryBalanceHashCompleteness", "queryBalanceRealtimeCompleteness", "removeBalance", IndexProtocol.METHOD_UPDATE, "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "core-statistics_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes11.dex */
public final class BalanceEventProvider extends BaseStorageProvider {
    private final Bundle cleanOverdueBalance(long j, Bundle bundle) {
        glm.v.getClass();
        glm.b.a(j).g().a().c();
        return null;
    }

    private final Bundle insertBalanceCreateCount(long j, Bundle bundle) {
        long c = lh2.c(bundle, "eventTime");
        long c2 = lh2.c(bundle, "num");
        int a2 = lh2.a(0, "uploadType", bundle);
        glm.v.getClass();
        glm.b.a(j).g().a().b(a2, c, c2);
        return null;
    }

    private final Bundle insertBalanceUploadCount(long j, Bundle bundle) {
        long c = lh2.c(bundle, "eventTime");
        long c2 = lh2.c(bundle, "num");
        int a2 = lh2.a(0, "uploadType", bundle);
        glm.v.getClass();
        glm.b.a(j).g().a().a(a2, c, c2);
        return null;
    }

    private final Bundle queryBalanceCompleteness(long j, Bundle bundle) {
        glm.v.getClass();
        List<BalanceCompleteness> g = glm.b.a(j).g().a().g();
        if (g == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (BalanceCompleteness balanceCompleteness : g) {
            Intrinsics.checkParameterIsNotNull(balanceCompleteness, "data");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("_id", balanceCompleteness.get_id());
            jSONObject.put("eventTime", balanceCompleteness.getEventTime());
            jSONObject.put("createNum", balanceCompleteness.getCreateNum());
            jSONObject.put("uploadNum", balanceCompleteness.getUploadNum());
            jSONObject.put("sequenceId", balanceCompleteness.getSequenceId());
            arrayList.add(jSONObject.toString());
        }
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("queryBalanceCompletenessData", arrayList);
        return bundle2;
    }

    private final Bundle queryBalanceHashCompleteness(long j, Bundle bundle) {
        glm.v.getClass();
        List<BalanceHashCompleteness> f = glm.b.a(j).g().a().f();
        if (f == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (BalanceHashCompleteness balanceHashCompleteness : f) {
            Intrinsics.checkParameterIsNotNull(balanceHashCompleteness, "data");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("_id", balanceHashCompleteness.get_id());
            jSONObject.put("eventTime", balanceHashCompleteness.getEventTime());
            jSONObject.put("createNum", balanceHashCompleteness.getCreateNum());
            jSONObject.put("uploadNum", balanceHashCompleteness.getUploadNum());
            jSONObject.put("sequenceId", balanceHashCompleteness.getSequenceId());
            arrayList.add(jSONObject.toString());
        }
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("queryBalanceHashCompletenessData", arrayList);
        return bundle2;
    }

    private final Bundle queryBalanceRealtimeCompleteness(long j, Bundle bundle) {
        glm.v.getClass();
        List<BalanceRealtimeCompleteness> d = glm.b.a(j).g().a().d();
        if (d == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (BalanceRealtimeCompleteness balanceRealtimeCompleteness : d) {
            Intrinsics.checkParameterIsNotNull(balanceRealtimeCompleteness, "data");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("_id", balanceRealtimeCompleteness.get_id());
            jSONObject.put("eventTime", balanceRealtimeCompleteness.getEventTime());
            jSONObject.put("createNum", balanceRealtimeCompleteness.getCreateNum());
            jSONObject.put("uploadNum", balanceRealtimeCompleteness.getUploadNum());
            jSONObject.put("sequenceId", balanceRealtimeCompleteness.getSequenceId());
            arrayList.add(jSONObject.toString());
        }
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("queryBalanceRCompletenessData", arrayList);
        return bundle2;
    }

    private final Bundle removeBalance(long j, Bundle bundle) {
        ArrayList<String> d = lh2.d(bundle, "balanceList");
        if (d == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : d) {
            BalanceCompleteness b = kg2.b(str);
            if (b != null) {
                arrayList.add(b);
            }
        }
        glm.v.getClass();
        glm.b.a(j).g().a().e(arrayList);
        return null;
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
                case -745326395:
                    if (str.equals("cleanOverdueBalance")) {
                        bundle2 = cleanOverdueBalance(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case -351629298:
                    if (str.equals("queryBalanceRCompleteness")) {
                        bundle2 = queryBalanceRealtimeCompleteness(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case 113981328:
                    if (str.equals("insertBalanceCreateCount")) {
                        bundle2 = insertBalanceCreateCount(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case 856306104:
                    if (str.equals("removeBalance")) {
                        bundle2 = removeBalance(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case 1359018532:
                    if (str.equals("queryBalanceCompleteness")) {
                        bundle2 = queryBalanceCompleteness(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case 1655586898:
                    if (str.equals("queryBalanceHashCompleteness")) {
                        bundle2 = queryBalanceHashCompleteness(c, bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case 1672553899:
                    if (str.equals("insertBalanceUploadCount")) {
                        bundle2 = insertBalanceUploadCount(c, bundle);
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
