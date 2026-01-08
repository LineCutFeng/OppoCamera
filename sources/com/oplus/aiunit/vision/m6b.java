package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.OplusBaseIntent;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* compiled from: IntentNative.java */
@SuppressLint({"NewApi"})
/* loaded from: classes7.dex */
public final class m6b {
    static {
        try {
            int i = kbn.f6254a;
        } catch (Throwable th) {
            Log.e("IntentNative", th.toString());
        }
    }

    @RequiresApi(api = 29)
    public static void a(int i, @NonNull Intent intent) {
        int i2 = kbn.f6254a;
        OplusBaseIntent oplusBaseIntent = (OplusBaseIntent) hel.j(OplusBaseIntent.class, intent);
        if (oplusBaseIntent != null) {
            oplusBaseIntent.setOplusFlags(i);
        }
    }
}
