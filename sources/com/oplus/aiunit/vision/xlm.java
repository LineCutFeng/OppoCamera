package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackCommonDaoProviderImpl.kt */
/* loaded from: classes11.dex */
public final class xlm implements vlm {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12178a;

    public xlm(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f12178a = context;
    }

    @Override // com.oplus.aiunit.vision.vlm
    public final void a(AppIds appIds) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(appIds, "appIds");
        try {
            Result.Companion companion = Result.Companion;
            ContentResolver contentResolver = this.f12178a.getContentResolver();
            Uri uri = ulm.f10875a;
            Bundle bundle = new Bundle();
            AppIds.Companion.getClass();
            bundle.putString("appIds", AppIds.a.a(appIds).toString());
            obj = Result.m99constructorimpl(contentResolver.call(uri, "saveAppIds", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            i0c.b(tmm.f10424a, "TrackCommonDaoRemoteProxy", hbd.a("saveAppIds: error=", r6), null, 12);
        }
    }

    @Override // com.oplus.aiunit.vision.vlm
    public final Long[] b() {
        long[] b;
        try {
            Result.Companion companion = Result.Companion;
            Bundle call = this.f12178a.getContentResolver().call(ulm.f10875a, "queryAppIds", (String) null, (Bundle) null);
            if (call == null || (b = lh2.b(call, "appIdsArray")) == null) {
                return null;
            }
            return ArraysKt.toTypedArray(b);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                i0c.b(tmm.f10424a, "TrackCommonDaoRemoteProxy", hbd.a("queryAppIds: error=", c), null, 12);
            }
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.vlm
    public final void c(AppConfig appConfig) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        try {
            Result.Companion companion = Result.Companion;
            ContentResolver contentResolver = this.f12178a.getContentResolver();
            Uri uri = ulm.f10875a;
            Bundle bundle = new Bundle();
            AppConfig.Companion.getClass();
            bundle.putString("appConfig", AppConfig.a.b(appConfig).toString());
            obj = Result.m99constructorimpl(contentResolver.call(uri, "saveAppConfig", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            i0c.b(tmm.f10424a, "TrackCommonDaoRemoteProxy", hbd.a("saveAppConfig: error=", r6), null, 12);
        }
    }

    @Override // com.oplus.aiunit.vision.vlm
    public final void d(AppConfig appConfig) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        try {
            Result.Companion companion = Result.Companion;
            ContentResolver contentResolver = this.f12178a.getContentResolver();
            Uri uri = ulm.f10875a;
            Bundle bundle = new Bundle();
            AppConfig.Companion.getClass();
            bundle.putString("appConfig", AppConfig.a.b(appConfig).toString());
            obj = Result.m99constructorimpl(contentResolver.call(uri, "saveCustomHead", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            i0c.b(tmm.f10424a, "TrackCommonDaoRemoteProxy", hbd.a("saveCustomHead: error=", r6), null, 12);
        }
    }

    @Override // com.oplus.aiunit.vision.vlm
    public final AppConfig e(long j) {
        try {
            Result.Companion companion = Result.Companion;
            ContentResolver contentResolver = this.f12178a.getContentResolver();
            Uri uri = ulm.f10875a;
            Bundle bundle = new Bundle();
            bundle.putLong("appId", j);
            Bundle call = contentResolver.call(uri, "queryAppConfig", (String) null, bundle);
            if (call != null) {
                Intrinsics.checkExpressionValueIsNotNull(call, "context.contentResolver.…        }) ?: return null");
                String e = lh2.e(call, "appConfig");
                if (e != null) {
                    AppConfig.Companion.getClass();
                    return AppConfig.a.a(e);
                }
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                i0c.b(tmm.f10424a, "TrackCommonDaoRemoteProxy", hbd.a("queryAppConfig: error=", c), null, 12);
            }
            return null;
        }
    }
}
