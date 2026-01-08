package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.dsd;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DcsTrackAdapter.kt */
/* loaded from: classes9.dex */
public final class j75 extends dlm {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5788a;
    public final boolean b;

    public j75(Application application, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(application, "context");
        this.f5788a = application;
        this.b = z2;
        dsd dsd = new dsd(new dsd.a());
        cqe cqe = yhe.f12559a;
        yhe.a(application, dsd, m01.a(application));
        if (z) {
            synchronized (yhe.class) {
                try {
                    if (zzb.f13200a) {
                        Log.d("OplusTrack-OplusTrack", "onError...");
                    }
                    if (yhe.c == null) {
                        yhe.c = new h8l(application);
                        h8l h8l = yhe.c;
                        if (h8l != h8l.b) {
                            Thread.setDefaultUncaughtExceptionHandler(h8l);
                        }
                    }
                } catch (Exception e) {
                    Log.e("OplusTrack-OplusTrack", e.toString());
                }
            }
        }
        Context context = this.f5788a;
        boolean z3 = this.b;
        try {
            zzb.f13200a = z3;
            if (z3) {
                Log.d("OplusTrack-OplusTrack", "packageName:" + context.getPackageName() + ",isDebug:" + z3);
            }
            if (zzb.f13200a) {
                n5o.a(new xhe(context, z3));
            }
        } catch (Exception e2) {
            Log.e("OplusTrack-OplusTrack", e2.toString());
        }
    }

    @Override // com.oplus.aiunit.vision.dlm
    public final void c() {
        Context context = this.f5788a;
        cqe cqe = yhe.f12559a;
        try {
            if (zzb.f13200a) {
                Log.d("OplusTrack-OplusTrack", "onPause...");
            }
            yhe.f12559a.getClass();
            cqe.a(context);
        } catch (Exception e) {
            zzb.e("OplusTrack", new hok(e, 7));
        }
    }

    @Override // com.oplus.aiunit.vision.dlm
    public final void d() {
        Context context = this.f5788a;
        cqe cqe = yhe.f12559a;
        try {
            if (zzb.f13200a) {
                Log.d("OplusTrack-OplusTrack", "onResume...");
            }
            yhe.f12559a.getClass();
            cqe.b(context);
        } catch (Exception e) {
            Log.e("OplusTrack-OplusTrack", e.toString());
        }
    }

    @Override // com.oplus.aiunit.vision.dlm
    public final void e(String str, String str2, HashMap hashMap) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(hashMap, "values");
        if (this.b) {
            StringBuilder a2 = xdo.a("send: type:", str, ", event: ", str2, ", values: ");
            a2.append(hashMap);
            kg8.e("DcsTrackAdapter", a2.toString(), null);
        }
        cqe cqe = yhe.f12559a;
        zl4 zl4 = new zl4(this.f5788a);
        zl4.e = str;
        zl4.a("logTag", str);
        zl4.f = str2;
        zl4.a("eventID", str2);
        zl4.d(hashMap);
        yhe.c(zl4);
    }
}
