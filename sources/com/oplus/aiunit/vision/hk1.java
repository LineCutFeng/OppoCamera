package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: BalanceEventDaoProviderImpl.kt */
/* loaded from: classes11.dex */
public final class hk1 implements dk1 {

    /* renamed from: a  reason: collision with root package name */
    public final long f5117a;
    public final Context b;

    public hk1(long j, Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f5117a = j;
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.dk1
    public final void a(int i, long j, long j2) {
        Object obj;
        long j3 = this.f5117a;
        try {
            Result.Companion companion = Result.Companion;
            ContentResolver contentResolver = this.b.getContentResolver();
            Uri uri = ck1.f2825a;
            Bundle bundle = new Bundle();
            bundle.putLong("appId", j3);
            bundle.putLong("eventTime", j);
            bundle.putLong("num", j2);
            bundle.putInt("uploadType", i);
            obj = Result.m99constructorimpl(contentResolver.call(uri, "insertBalanceUploadCount", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            i0c i0c = tmm.f10424a;
            i0c.d(i0c, "Track.BalanceEventDaoProviderImpl", "appId=[" + j3 + "] insertBalanceUploadCount: error=" + r7, null, 12);
        }
    }

    @Override // com.oplus.aiunit.vision.dk1
    public final void b(int i, long j, long j2) {
        Object obj;
        long j3 = this.f5117a;
        try {
            Result.Companion companion = Result.Companion;
            ContentResolver contentResolver = this.b.getContentResolver();
            Uri uri = ck1.f2825a;
            Bundle bundle = new Bundle();
            bundle.putLong("appId", j3);
            bundle.putLong("eventTime", j);
            bundle.putLong("num", j2);
            bundle.putInt("uploadType", i);
            obj = Result.m99constructorimpl(contentResolver.call(uri, "insertBalanceCreateCount", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            i0c i0c = tmm.f10424a;
            i0c.b(i0c, "Track.BalanceEventDaoProviderImpl", "appId=[" + j3 + "] insertBalanceCreateCount: error=" + r7, null, 12);
        }
    }

    @Override // com.oplus.aiunit.vision.dk1
    public final void c() {
        Object obj;
        long j = this.f5117a;
        try {
            Result.Companion companion = Result.Companion;
            ContentResolver contentResolver = this.b.getContentResolver();
            Uri uri = ck1.f2825a;
            Bundle bundle = new Bundle();
            bundle.putLong("appId", j);
            obj = Result.m99constructorimpl(contentResolver.call(uri, "cleanOverdueBalance", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            i0c i0c = tmm.f10424a;
            i0c.d(i0c, "Track.BalanceEventDaoProviderImpl", "appId=[" + j + "] cleanOverdueBalance: error=" + r7, null, 12);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0038 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0039 A[Catch: all -> 0x005a, TryCatch #0 {all -> 0x005a, blocks: (B:3:0x0003, B:5:0x001f, B:7:0x002c, B:14:0x0039, B:15:0x0042, B:17:0x0048, B:19:0x0054), top: B:27:0x0003 }] */
    @Override // com.oplus.aiunit.vision.dk1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness> d() {
        /*
            r7 = this;
            long r0 = r7.f5117a
            r2 = 0
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x005a
            android.content.Context r7 = r7.b     // Catch: all -> 0x005a
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch: all -> 0x005a
            android.net.Uri r3 = com.oplus.aiunit.vision.ck1.f2825a     // Catch: all -> 0x005a
            java.lang.String r4 = "queryBalanceRCompleteness"
            android.os.Bundle r5 = new android.os.Bundle     // Catch: all -> 0x005a
            r5.<init>()     // Catch: all -> 0x005a
            java.lang.String r6 = "appId"
            r5.putLong(r6, r0)     // Catch: all -> 0x005a
            android.os.Bundle r7 = r7.call(r3, r4, r2, r5)     // Catch: all -> 0x005a
            if (r7 == 0) goto L_0x0059
            java.lang.String r3 = "context.contentResolver.…        }) ?: return null"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r3)     // Catch: all -> 0x005a
            java.lang.String r3 = "queryBalanceRCompletenessData"
            java.util.ArrayList r7 = com.oplus.aiunit.vision.lh2.d(r7, r3)     // Catch: all -> 0x005a
            if (r7 == 0) goto L_0x0035
            boolean r3 = r7.isEmpty()     // Catch: all -> 0x005a
            if (r3 == 0) goto L_0x0033
            goto L_0x0035
        L_0x0033:
            r3 = 0
            goto L_0x0036
        L_0x0035:
            r3 = 1
        L_0x0036:
            if (r3 == 0) goto L_0x0039
            return r2
        L_0x0039:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: all -> 0x005a
            r3.<init>()     // Catch: all -> 0x005a
            java.util.Iterator r7 = r7.iterator()     // Catch: all -> 0x005a
        L_0x0042:
            boolean r4 = r7.hasNext()     // Catch: all -> 0x005a
            if (r4 == 0) goto L_0x0058
            java.lang.Object r4 = r7.next()     // Catch: all -> 0x005a
            java.lang.String r4 = (java.lang.String) r4     // Catch: all -> 0x005a
            com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness r4 = com.oplus.aiunit.vision.kg2.c(r4)     // Catch: all -> 0x005a
            if (r4 == 0) goto L_0x0042
            r3.add(r4)     // Catch: all -> 0x005a
            goto L_0x0042
        L_0x0058:
            return r3
        L_0x0059:
            return r2
        L_0x005a:
            r7 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Throwable r7 = com.oplus.aiunit.vision.vp1.c(r7)
            if (r7 == 0) goto L_0x0082
            com.oplus.aiunit.vision.i0c r3 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "appId=["
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = "] queryBalanceRCompleteness: error="
            r4.append(r0)
            r4.append(r7)
            java.lang.String r7 = r4.toString()
            r0 = 12
            java.lang.String r1 = "Track.BalanceEventDaoProviderImpl"
            com.oplus.aiunit.vision.i0c.d(r3, r1, r7, r2, r0)
        L_0x0082:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hk1.d():java.util.List");
    }

    @Override // com.oplus.aiunit.vision.dk1
    public final void e(List<? extends h4a> list) {
        boolean z;
        Object obj;
        long j = this.f5117a;
        List<? extends h4a> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            try {
                Result.Companion companion = Result.Companion;
                ArrayList<String> arrayList = new ArrayList<>();
                for (h4a h4a : list) {
                    Intrinsics.checkParameterIsNotNull(h4a, "data");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("_id", h4a.get_id());
                    jSONObject.put("eventTime", h4a.getEventTime());
                    jSONObject.put("createNum", h4a.getCreateNum());
                    jSONObject.put("uploadNum", h4a.getUploadNum());
                    jSONObject.put("sequenceId", h4a.getSequenceId());
                    arrayList.add(jSONObject.toString());
                }
                ContentResolver contentResolver = this.b.getContentResolver();
                Uri uri = ck1.f2825a;
                Bundle bundle = new Bundle();
                bundle.putLong("appId", j);
                bundle.putStringArrayList("balanceList", arrayList);
                obj = Result.m99constructorimpl(contentResolver.call(uri, "removeBalance", (String) null, bundle));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r9 = Result.m102exceptionOrNullimpl(obj);
            if (r9 != null) {
                i0c i0c = tmm.f10424a;
                i0c.d(i0c, "Track.BalanceEventDaoProviderImpl", "appId=[" + j + "] removeBalance: error=" + r9, null, 12);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0038 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0039 A[Catch: all -> 0x005a, TryCatch #0 {all -> 0x005a, blocks: (B:3:0x0003, B:5:0x001f, B:7:0x002c, B:14:0x0039, B:15:0x0042, B:17:0x0048, B:19:0x0054), top: B:27:0x0003 }] */
    @Override // com.oplus.aiunit.vision.dk1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness> f() {
        /*
            r7 = this;
            long r0 = r7.f5117a
            r2 = 0
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x005a
            android.content.Context r7 = r7.b     // Catch: all -> 0x005a
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch: all -> 0x005a
            android.net.Uri r3 = com.oplus.aiunit.vision.ck1.f2825a     // Catch: all -> 0x005a
            java.lang.String r4 = "queryBalanceHashCompleteness"
            android.os.Bundle r5 = new android.os.Bundle     // Catch: all -> 0x005a
            r5.<init>()     // Catch: all -> 0x005a
            java.lang.String r6 = "appId"
            r5.putLong(r6, r0)     // Catch: all -> 0x005a
            android.os.Bundle r7 = r7.call(r3, r4, r2, r5)     // Catch: all -> 0x005a
            if (r7 == 0) goto L_0x0059
            java.lang.String r3 = "context.contentResolver.…        }) ?: return null"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r3)     // Catch: all -> 0x005a
            java.lang.String r3 = "queryBalanceHashCompletenessData"
            java.util.ArrayList r7 = com.oplus.aiunit.vision.lh2.d(r7, r3)     // Catch: all -> 0x005a
            if (r7 == 0) goto L_0x0035
            boolean r3 = r7.isEmpty()     // Catch: all -> 0x005a
            if (r3 == 0) goto L_0x0033
            goto L_0x0035
        L_0x0033:
            r3 = 0
            goto L_0x0036
        L_0x0035:
            r3 = 1
        L_0x0036:
            if (r3 == 0) goto L_0x0039
            return r2
        L_0x0039:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: all -> 0x005a
            r3.<init>()     // Catch: all -> 0x005a
            java.util.Iterator r7 = r7.iterator()     // Catch: all -> 0x005a
        L_0x0042:
            boolean r4 = r7.hasNext()     // Catch: all -> 0x005a
            if (r4 == 0) goto L_0x0058
            java.lang.Object r4 = r7.next()     // Catch: all -> 0x005a
            java.lang.String r4 = (java.lang.String) r4     // Catch: all -> 0x005a
            com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness r4 = com.oplus.aiunit.vision.kg2.a(r4)     // Catch: all -> 0x005a
            if (r4 == 0) goto L_0x0042
            r3.add(r4)     // Catch: all -> 0x005a
            goto L_0x0042
        L_0x0058:
            return r3
        L_0x0059:
            return r2
        L_0x005a:
            r7 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Throwable r7 = com.oplus.aiunit.vision.vp1.c(r7)
            if (r7 == 0) goto L_0x0082
            com.oplus.aiunit.vision.i0c r3 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "appId=["
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = "] queryBalanceHashCompleteness: error="
            r4.append(r0)
            r4.append(r7)
            java.lang.String r7 = r4.toString()
            r0 = 12
            java.lang.String r1 = "Track.BalanceEventDaoProviderImpl"
            com.oplus.aiunit.vision.i0c.d(r3, r1, r7, r2, r0)
        L_0x0082:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hk1.f():java.util.List");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0038 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0039 A[Catch: all -> 0x005a, TryCatch #0 {all -> 0x005a, blocks: (B:3:0x0003, B:5:0x001f, B:7:0x002c, B:14:0x0039, B:15:0x0042, B:17:0x0048, B:19:0x0054), top: B:27:0x0003 }] */
    @Override // com.oplus.aiunit.vision.dk1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness> g() {
        /*
            r7 = this;
            long r0 = r7.f5117a
            r2 = 0
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x005a
            android.content.Context r7 = r7.b     // Catch: all -> 0x005a
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch: all -> 0x005a
            android.net.Uri r3 = com.oplus.aiunit.vision.ck1.f2825a     // Catch: all -> 0x005a
            java.lang.String r4 = "queryBalanceCompleteness"
            android.os.Bundle r5 = new android.os.Bundle     // Catch: all -> 0x005a
            r5.<init>()     // Catch: all -> 0x005a
            java.lang.String r6 = "appId"
            r5.putLong(r6, r0)     // Catch: all -> 0x005a
            android.os.Bundle r7 = r7.call(r3, r4, r2, r5)     // Catch: all -> 0x005a
            if (r7 == 0) goto L_0x0059
            java.lang.String r3 = "context.contentResolver.…        }) ?: return null"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r3)     // Catch: all -> 0x005a
            java.lang.String r3 = "queryBalanceCompletenessData"
            java.util.ArrayList r7 = com.oplus.aiunit.vision.lh2.d(r7, r3)     // Catch: all -> 0x005a
            if (r7 == 0) goto L_0x0035
            boolean r3 = r7.isEmpty()     // Catch: all -> 0x005a
            if (r3 == 0) goto L_0x0033
            goto L_0x0035
        L_0x0033:
            r3 = 0
            goto L_0x0036
        L_0x0035:
            r3 = 1
        L_0x0036:
            if (r3 == 0) goto L_0x0039
            return r2
        L_0x0039:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: all -> 0x005a
            r3.<init>()     // Catch: all -> 0x005a
            java.util.Iterator r7 = r7.iterator()     // Catch: all -> 0x005a
        L_0x0042:
            boolean r4 = r7.hasNext()     // Catch: all -> 0x005a
            if (r4 == 0) goto L_0x0058
            java.lang.Object r4 = r7.next()     // Catch: all -> 0x005a
            java.lang.String r4 = (java.lang.String) r4     // Catch: all -> 0x005a
            com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness r4 = com.oplus.aiunit.vision.kg2.b(r4)     // Catch: all -> 0x005a
            if (r4 == 0) goto L_0x0042
            r3.add(r4)     // Catch: all -> 0x005a
            goto L_0x0042
        L_0x0058:
            return r3
        L_0x0059:
            return r2
        L_0x005a:
            r7 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Throwable r7 = com.oplus.aiunit.vision.vp1.c(r7)
            if (r7 == 0) goto L_0x0082
            com.oplus.aiunit.vision.i0c r3 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "appId=["
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = "] queryBalanceCompleteness: error="
            r4.append(r0)
            r4.append(r7)
            java.lang.String r7 = r4.toString()
            r0 = 12
            java.lang.String r1 = "Track.BalanceEventDaoProviderImpl"
            com.oplus.aiunit.vision.i0c.d(r3, r1, r7, r2, r0)
        L_0x0082:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hk1.g():java.util.List");
    }
}
