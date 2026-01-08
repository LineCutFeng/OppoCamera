package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.EventNetType;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.remoteconfig.a;
import com.oplus.nearx.track.internal.utils.NetworkUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackUploadManager.kt */
/* loaded from: classes11.dex */
public final class dom implements roa {

    /* renamed from: a  reason: collision with root package name */
    public final r5o f3369a;
    public final ogi b;
    public final Context c = h79.b();
    public final long d;
    public final lmm e;
    public final rja f;

    public dom(long j, lmm lmm, a aVar) {
        Intrinsics.checkParameterIsNotNull(lmm, "trackEventDao");
        Intrinsics.checkParameterIsNotNull(aVar, "remoteConfigManager");
        this.d = j;
        this.e = lmm;
        this.f = aVar;
        this.f3369a = new r5o(j, this);
        this.b = new ogi(j, this);
    }

    @Override // com.oplus.aiunit.vision.roa
    public final void a() {
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        sb.append(this.d);
        sb.append("] flushAll isMainProcess=");
        h5i.d.getClass();
        sb.append(h5i.c());
        sb.append(", enableUploadProcess =");
        sb.append(h79.e);
        i0c.b(i0c, "TrackUploadManager", sb.toString(), null, 12);
        if (k() && h()) {
            i(DataType.BIZ.value());
            i(DataType.TECH.value());
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(14:33|(3:84|34|(1:36))|39|(1:41)(2:42|(9:48|49|82|50|(6:52|80|53|(2:59|(4:61|63|64|(3:66|71|(5:87|73|(1:75)|76|89)(1:77)))(3:62|64|(0)))|58|(0)(0))|67|70|71|(0)(0))(1:46))|47|49|82|50|(0)|67|70|71|(0)(0)|31) */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01d6, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01d7, code lost:
        r18 = r3;
        com.oplus.aiunit.vision.i0c.d(com.oplus.aiunit.vision.tmm.f10424a, "TrackUploadWithTrackBeanTask", com.oplus.aiunit.vision.tmm.b(r0), null, 12);
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x01a0 A[Catch: Exception -> 0x01d6, TRY_LEAVE, TryCatch #1 {Exception -> 0x01d6, blocks: (B:50:0x019a, B:52:0x01a0, B:53:0x01af, B:56:0x01b9, B:62:0x01c5), top: B:82:0x019a }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01c4  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01c5 A[Catch: JSONException -> 0x01ca, Exception -> 0x01d6, TRY_LEAVE, TryCatch #0 {JSONException -> 0x01ca, blocks: (B:53:0x01af, B:56:0x01b9, B:62:0x01c5), top: B:80:0x01af }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01cf  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0261 A[LOOP:0: B:31:0x0108->B:77:0x0261, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0222 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.roa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.oplus.nearx.track.internal.record.TrackBean r18) {
        /*
        // Method dump skipped, instructions count: 647
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dom.b(com.oplus.nearx.track.internal.record.TrackBean):void");
    }

    @Override // com.oplus.aiunit.vision.roa
    public final void c(int i, int i2, int i3) {
        Object obj;
        int i4;
        int i5;
        int i6;
        int i7;
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        long j = this.d;
        sb.append(j);
        sb.append("] flushChecked count=");
        sb.append(i);
        sb.append(", uploadType=");
        sb.append(i2);
        sb.append(", dataType=");
        sb.append(i3);
        sb.append(", enableUploadProcess=");
        sb.append(h79.e);
        i0c.b(i0c, "TrackUploadManager", sb.toString(), null, 12);
        if (!h79.e) {
            i0c i0c2 = tmm.f10424a;
            i0c.b(i0c2, "TrackUploadManager", "appId=[" + j + "] flushCheckRemote count=" + i + ", uploadType=" + i2 + ", dataType=" + i3 + " enableUploadProcess=" + h79.e, null, 12);
            try {
                Result.Companion companion = Result.Companion;
                ContentResolver contentResolver = this.c.getContentResolver();
                Uri uri = kmm.f6387a;
                Bundle bundle = new Bundle();
                bundle.putLong("appId", j);
                bundle.putInt("num", i);
                bundle.putInt("uploadType", i2);
                bundle.putInt("dataType", i3);
                obj = Result.m99constructorimpl(contentResolver.call(uri, "flushCheck", (String) null, bundle));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r11 = Result.m102exceptionOrNullimpl(obj);
            if (r11 != null) {
                i0c i0c3 = tmm.f10424a;
                i0c.b(i0c3, "TrackUploadManager", "appId=[" + j + "] dataType=[" + i3 + "] flushCheckRemote: error=" + r11, null, 12);
            }
        } else if (i2 == UploadType.REALTIME.value()) {
            this.b.b(i3);
        } else {
            int value = UploadType.HASH.value();
            r5o r5o = this.f3369a;
            rja rja = this.f;
            if (i2 == value) {
                if (i >= rja.j()) {
                    r5o.getClass();
                    Message obtain = Message.obtain();
                    if (i3 == DataType.BIZ.value()) {
                        i7 = 300;
                    } else {
                        i7 = 310;
                    }
                    obtain.what = i7;
                    obtain.arg1 = (int) r5o.c;
                    obtain.arg2 = i3;
                    Intrinsics.checkExpressionValueIsNotNull(obtain, "m");
                    r5o.a(obtain);
                    return;
                }
                long b = rja.b();
                r5o.getClass();
                Message obtain2 = Message.obtain();
                if (i3 == DataType.BIZ.value()) {
                    i6 = 301;
                } else {
                    i6 = 311;
                }
                obtain2.what = i6;
                obtain2.arg1 = (int) r5o.c;
                obtain2.arg2 = i3;
                Intrinsics.checkExpressionValueIsNotNull(obtain2, "m");
                r5o.b(obtain2, b);
            } else if (i >= rja.h()) {
                r5o.getClass();
                Message obtain3 = Message.obtain();
                if (i3 == DataType.BIZ.value()) {
                    i5 = 100;
                } else {
                    i5 = 110;
                }
                obtain3.what = i5;
                obtain3.arg1 = (int) r5o.c;
                obtain3.arg2 = i3;
                Intrinsics.checkExpressionValueIsNotNull(obtain3, "m");
                r5o.a(obtain3);
            } else {
                long d = rja.d();
                r5o.getClass();
                Message obtain4 = Message.obtain();
                if (i3 == DataType.BIZ.value()) {
                    i4 = 101;
                } else {
                    i4 = 111;
                }
                obtain4.what = i4;
                obtain4.arg1 = (int) r5o.c;
                obtain4.arg2 = i3;
                Intrinsics.checkExpressionValueIsNotNull(obtain4, "m");
                r5o.b(obtain4, d);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.roa
    public final void d(TrackBean trackBean) {
        Object obj;
        boolean z;
        Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
        if (h79.e) {
            if (trackBean.getUpload_type() == UploadType.REALTIME.value()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ogi ogi = this.b;
                ogi.getClass();
                Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
                Message obtain = Message.obtain();
                obtain.what = 20;
                obtain.obj = trackBean;
                obtain.arg1 = (int) ogi.c;
                Intrinsics.checkExpressionValueIsNotNull(obtain, "m");
                ogi.a(obtain);
                return;
            }
            r5o r5o = this.f3369a;
            r5o.getClass();
            Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
            Message obtain2 = Message.obtain();
            obtain2.what = 10;
            obtain2.obj = trackBean;
            obtain2.arg1 = (int) r5o.c;
            Intrinsics.checkExpressionValueIsNotNull(obtain2, "m");
            r5o.a(obtain2);
            return;
        }
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        long j = this.d;
        sb.append(j);
        sb.append("] flushWithTrackBeanRemote trackBean=");
        sb.append(trackBean);
        sb.append(" enableUploadProcess=");
        sb.append(h79.e);
        i0c.b(i0c, "TrackUploadManager", sb.toString(), null, 12);
        try {
            Result.Companion companion = Result.Companion;
            ContentResolver contentResolver = this.c.getContentResolver();
            Uri uri = kmm.f6387a;
            Bundle bundle = new Bundle();
            bundle.putLong("appId", j);
            TrackBean.Companion.getClass();
            bundle.putString("trackBean", TrackBean.a.c(trackBean).toString());
            obj = Result.m99constructorimpl(contentResolver.call(uri, "flushWithTrackBean", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r11 = Result.m102exceptionOrNullimpl(obj);
        if (r11 != null) {
            i0c i0c2 = tmm.f10424a;
            i0c.d(i0c2, "TrackUploadManager", "appId=[" + j + "] trackBean=[" + trackBean + "] flushWithTrackBeanRemote: error=" + r11, null, 12);
        }
    }

    @Override // com.oplus.aiunit.vision.roa
    public final void e() {
        r5o r5o = this.f3369a;
        r5o.getClass();
        Message obtain = Message.obtain();
        obtain.what = 400;
        obtain.arg1 = (int) r5o.c;
        Intrinsics.checkExpressionValueIsNotNull(obtain, "m");
        r5o.a(obtain);
    }

    @Override // com.oplus.aiunit.vision.roa
    public final void f() {
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        sb.append(this.d);
        sb.append("] flushCache isMainProcess=");
        h5i.d.getClass();
        sb.append(h5i.c());
        sb.append(", enableUploadProcess =");
        sb.append(h79.e);
        i0c.b(i0c, "TrackUploadManager", sb.toString(), null, 12);
        if (k() && h()) {
            j(DataType.BIZ.value());
            j(DataType.TECH.value());
        }
    }

    @Override // com.oplus.aiunit.vision.roa
    public final void g(int i, int i2) {
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        sb.append(this.d);
        sb.append("] dataType=[");
        sb.append(i2);
        sb.append("] flush isMainProcess=");
        h5i.d.getClass();
        sb.append(h5i.c());
        sb.append(", enableUploadProcess =");
        sb.append(h79.e);
        sb.append(", uploadType=");
        sb.append(i);
        i0c.b(i0c, "TrackUploadManager", sb.toString(), null, 12);
        if (!k() || !h()) {
            return;
        }
        if (i == UploadType.REALTIME.value()) {
            j(i2);
            return;
        }
        UploadType uploadType = UploadType.HASH;
        int value = uploadType.value();
        ogi ogi = this.b;
        if (i == value) {
            ogi.b(i2);
            new gom(this.d, uploadType.value(), i2, EventNetType.NET_TYPE_ALL_NET, this.e, this.f).c();
            if (NetworkUtil.b(h79.b())) {
                new gom(this.d, uploadType.value(), i2, EventNetType.NET_TYPE_WIFI, this.e, this.f).c();
                return;
            }
            return;
        }
        UploadType uploadType2 = UploadType.TIMING;
        if (i == uploadType2.value()) {
            ogi.b(i2);
            new gom(this.d, uploadType2.value(), i2, EventNetType.NET_TYPE_ALL_NET, this.e, this.f).c();
            if (NetworkUtil.b(h79.b())) {
                new gom(this.d, uploadType2.value(), i2, EventNetType.NET_TYPE_WIFI, this.e, this.f).c();
                return;
            }
            return;
        }
        i0c.m(tmm.f10424a, "TrackUploadManager", onb.a("uploadType=[", i, "] is error"), null, 12);
    }

    public final boolean h() {
        Object obj;
        if (h79.e) {
            return true;
        }
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        long j = this.d;
        i0c.b(i0c, "TrackUploadManager", tmc.a(sb, j, "] not allow upload in this process, it will be execute in main process"), null, 12);
        i0c.b(tmm.f10424a, "TrackUploadManager", lp6.a("appId=[", j, "] flushRemote"), null, 12);
        try {
            Result.Companion companion = Result.Companion;
            ContentResolver contentResolver = this.c.getContentResolver();
            Uri uri = kmm.f6387a;
            Bundle bundle = new Bundle();
            bundle.putLong("appId", j);
            obj = Result.m99constructorimpl(contentResolver.call(uri, "flush", (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 == null) {
            return false;
        }
        i0c i0c2 = tmm.f10424a;
        i0c.b(i0c2, "TrackUploadManager", "appId=[" + j + "] flushRemote: error=" + r10, null, 12);
        return false;
    }

    public final void i(int i) {
        this.b.b(i);
        long j = this.d;
        UploadType uploadType = UploadType.TIMING;
        int value = uploadType.value();
        EventNetType eventNetType = EventNetType.NET_TYPE_ALL_NET;
        new gom(j, value, i, eventNetType, this.e, this.f).c();
        long j2 = this.d;
        UploadType uploadType2 = UploadType.HASH;
        new gom(j2, uploadType2.value(), i, eventNetType, this.e, this.f).c();
        if (NetworkUtil.b(h79.b())) {
            long j3 = this.d;
            int value2 = uploadType.value();
            EventNetType eventNetType2 = EventNetType.NET_TYPE_WIFI;
            new gom(j3, value2, i, eventNetType2, this.e, this.f).c();
            new gom(this.d, uploadType2.value(), i, eventNetType2, this.e, this.f).c();
        }
    }

    public final void j(int i) {
        new gom(this.d, UploadType.REALTIME.value(), i, EventNetType.NET_TYPE_ALL_NET, this.e, this.f).c();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0031, code lost:
        if (r0.isConnected() != false) goto L_0x0033;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0041  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k() {
        /*
            r7 = this;
            boolean r0 = com.oplus.aiunit.vision.h79.f
            r1 = 12
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x0042
            android.content.Context r0 = com.oplus.aiunit.vision.h79.b()
            java.lang.String r4 = "context"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r0, r4)
            r4 = 1
            java.lang.String r5 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r5)     // Catch: Exception -> 0x0035
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: Exception -> 0x0035
            if (r0 == 0) goto L_0x003e
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch: Exception -> 0x0035
            if (r0 == 0) goto L_0x003e
            java.lang.String r5 = "it"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r5)     // Catch: Exception -> 0x0035
            boolean r5 = r0.isAvailable()     // Catch: Exception -> 0x0035
            if (r5 != 0) goto L_0x0033
            boolean r0 = r0.isConnected()     // Catch: Exception -> 0x0035
            if (r0 == 0) goto L_0x003e
        L_0x0033:
            r0 = r4
            goto L_0x003f
        L_0x0035:
            com.oplus.aiunit.vision.i0c r0 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.String r5 = "NetworkUtil"
            java.lang.String r6 = "isNetworkConnected exception"
            com.oplus.aiunit.vision.i0c.d(r0, r5, r6, r2, r1)
        L_0x003e:
            r0 = r3
        L_0x003f:
            if (r0 == 0) goto L_0x0042
            r3 = r4
        L_0x0042:
            if (r3 != 0) goto L_0x0063
            com.oplus.aiunit.vision.i0c r0 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "appId=["
            r4.<init>(r5)
            long r5 = r7.d
            r4.append(r5)
            java.lang.String r7 = "], flush isCanUpload:"
            r4.append(r7)
            r4.append(r3)
            java.lang.String r7 = r4.toString()
            java.lang.String r4 = "UploadTaskStart"
            com.oplus.aiunit.vision.i0c.b(r0, r4, r7, r2, r1)
        L_0x0063:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dom.k():boolean");
    }
}
