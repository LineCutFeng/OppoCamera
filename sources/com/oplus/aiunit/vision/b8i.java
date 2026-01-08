package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;

/* compiled from: ProxyRecorder.java */
/* loaded from: classes11.dex */
public final class b8i implements mja {

    /* renamed from: a  reason: collision with root package name */
    public mja f2258a;

    /* compiled from: ProxyRecorder.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final b8i f2259a = new b8i();
    }

    @Override // com.oplus.aiunit.vision.mja
    public final void a(@NonNull Context context, @NonNull imm imm) {
        if (this.f2258a == null) {
            int i = hbn.f5010a;
            ContentValues contentValues = new ContentValues();
            contentValues.put("", "");
            boolean c = mt4.c(context, "content://com.oplus.statistics.provider/support", contentValues);
            if (!c) {
                Log.w("OplusTrack-ContentProviderRecorder", "not support content provider");
            }
            if (c) {
                this.f2258a = new mt4();
            } else {
                this.f2258a = new jzj();
            }
        }
        this.f2258a.a(context, imm);
    }
}
