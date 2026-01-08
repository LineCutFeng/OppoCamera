package com.oplus.nearx.track.internal.storage.db.common.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.aw;
import com.oplus.aiunit.vision.i0c;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.lh2;
import com.oplus.aiunit.vision.tmm;
import com.oplus.aiunit.vision.vlm;
import com.oplus.aiunit.vision.ylm;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.nearx.track.internal.storage.BaseStorageProvider;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* compiled from: TrackCommonProvider.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b&\u0010'J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\n\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002J&\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016JQ\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0010\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J3\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0010\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0010\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006*"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/common/dao/TrackCommonProvider;", "Lcom/oplus/nearx/track/internal/storage/BaseStorageProvider;", "Landroid/os/Bundle;", "extras", "saveAppConfig", "saveCustomHead", "queryAppConfig", "saveAppIds", "queryAppIds", "", "method", BusinessConstants.PARAM_ARG, NotificationCompat.CATEGORY_CALL, "Landroid/net/Uri;", "uri", "", "projection", "selection", "selectionArgs", "sortOrder", "Landroid/database/Cursor;", AIAskManager.KEY_QUERY, "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "getType", "Landroid/content/ContentValues;", "values", "insert", "", IndexProtocol.METHOD_DELETE, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", IndexProtocol.METHOD_UPDATE, "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "Lcom/oplus/aiunit/vision/vlm;", "commonDao$delegate", "Lkotlin/Lazy;", "getCommonDao", "()Lcom/oplus/aiunit/vision/vlm;", "commonDao", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class TrackCommonProvider extends BaseStorageProvider {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackCommonProvider.class), "commonDao", "getCommonDao()Lcom/oplus/nearx/track/internal/storage/db/common/dao/TrackCommonDao;"))};
    public static final a Companion = new a();
    private static final String TAG = "TrackCommonProvider";
    private final Lazy commonDao$delegate = LazyKt.lazy(b.INSTANCE);

    /* compiled from: TrackCommonProvider.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    /* compiled from: TrackCommonProvider.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<vlm> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final vlm invoke() {
            ylm.f.getClass();
            return ylm.a();
        }
    }

    private final vlm getCommonDao() {
        Lazy lazy = this.commonDao$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        return (vlm) lazy.getValue();
    }

    private final Bundle queryAppConfig(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        long c = lh2.c(bundle, "appId");
        i0c.b(tmm.f10424a, TAG, aw.a("queryAppConfig: appId=", c), null, 12);
        AppConfig e = getCommonDao().e(c);
        if (e == null) {
            return null;
        }
        AppConfig.Companion.getClass();
        String jSONObject = AppConfig.a.b(e).toString();
        Intrinsics.checkExpressionValueIsNotNull(jSONObject, "AppConfig.toJson(appConfig).toString()");
        i0c.b(tmm.f10424a, TAG, lda.b("queryAppConfig: result=", jSONObject), null, 12);
        Bundle bundle2 = new Bundle();
        bundle2.putString("appConfig", jSONObject);
        return bundle2;
    }

    private final Bundle queryAppIds() {
        Long[] b2 = getCommonDao().b();
        if (b2 == null) {
            return null;
        }
        i0c i0c = tmm.f10424a;
        i0c.b(i0c, TAG, "queryAppIds: result=" + b2, null, 12);
        Bundle bundle = new Bundle();
        bundle.putLongArray("appIdsArray", ArraysKt.toLongArray(b2));
        return bundle;
    }

    private final Bundle saveAppConfig(Bundle bundle) {
        String e;
        if (!(bundle == null || (e = lh2.e(bundle, "appConfig")) == null)) {
            i0c.b(tmm.f10424a, TAG, "saveAppConfig: appConfigJson=".concat(e), null, 12);
            AppConfig.Companion.getClass();
            AppConfig a2 = AppConfig.a.a(e);
            if (a2 != null) {
                getCommonDao().c(a2);
            }
        }
        return null;
    }

    private final Bundle saveAppIds(Bundle bundle) {
        String e;
        Object obj;
        if (!(bundle == null || (e = lh2.e(bundle, "appIds")) == null)) {
            i0c.b(tmm.f10424a, TAG, "saveAppIds: appIdsJson=".concat(e), null, 12);
            AppIds.Companion.getClass();
            Intrinsics.checkParameterIsNotNull(e, "jsonString");
            try {
                Result.Companion companion = Result.Companion;
                JSONObject jSONObject = new JSONObject(e);
                obj = Result.m99constructorimpl(new AppIds(jSONObject.optLong("_id"), jSONObject.optLong("appId"), jSONObject.optLong(IndexProtocol.INFO_CREATE_TIME), jSONObject.optLong("updateTime")));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            AppIds appIds = (AppIds) obj;
            if (appIds != null) {
                getCommonDao().a(appIds);
            }
        }
        return null;
    }

    private final Bundle saveCustomHead(Bundle bundle) {
        String e;
        if (!(bundle == null || (e = lh2.e(bundle, "appConfig")) == null)) {
            i0c.b(tmm.f10424a, TAG, "saveCustomHead: appConfigJson=".concat(e), null, 12);
            AppConfig.Companion.getClass();
            AppConfig a2 = AppConfig.a.a(e);
            if (a2 != null) {
                getCommonDao().d(a2);
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Object obj;
        Bundle bundle2;
        Intrinsics.checkParameterIsNotNull(str, "method");
        Bundle bundle3 = null;
        try {
            Result.Companion companion = Result.Companion;
            switch (str.hashCode()) {
                case -1780173889:
                    if (str.equals("queryAppIds")) {
                        bundle2 = queryAppIds();
                        break;
                    }
                    bundle2 = null;
                    break;
                case -959330362:
                    if (str.equals("saveAppConfig")) {
                        bundle2 = saveAppConfig(bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case 550846644:
                    if (str.equals("saveAppIds")) {
                        bundle2 = saveAppIds(bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case 934180059:
                    if (str.equals("queryAppConfig")) {
                        bundle2 = queryAppConfig(bundle);
                        break;
                    }
                    bundle2 = null;
                    break;
                case 954815054:
                    if (str.equals("saveCustomHead")) {
                        bundle2 = saveCustomHead(bundle);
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
