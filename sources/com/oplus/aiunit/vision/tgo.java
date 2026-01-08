package com.oplus.aiunit.vision;

import android.app.OplusNotificationManager;
import android.util.Log;
import com.android.id.impl.IdProviderImpl;

/* compiled from: FrameworkUtil.java */
/* loaded from: classes3.dex */
public final class tgo {

    /* renamed from: a  reason: collision with root package name */
    public final IdProviderImpl f10349a;
    public OplusNotificationManager b = null;

    /* compiled from: FrameworkUtil.java */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final tgo f10350a = new tgo();
    }

    public tgo() {
        String str;
        this.f10349a = null;
        try {
            this.f10349a = new IdProviderImpl();
        } catch (Error | Exception e) {
            StringBuilder sb = new StringBuilder("1084: ");
            if (e.getMessage() != null) {
                str = e.getMessage();
            } else {
                str = e.getLocalizedMessage();
            }
            sb.append(str);
            d65.e(sb.toString());
            a();
        }
    }

    public final void a() {
        String str;
        try {
            this.b = new OplusNotificationManager();
        } catch (Error | Exception e) {
            StringBuilder sb = new StringBuilder("1085: ");
            if (e.getMessage() != null) {
                str = e.getMessage();
            } else {
                str = e.getLocalizedMessage();
            }
            sb.append(str);
            Log.e("IDHelper", sb.toString());
        }
    }
}
