package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* compiled from: ServiceRecorder.java */
/* loaded from: classes11.dex */
public final class jzj implements mja {

    /* renamed from: a  reason: collision with root package name */
    public static final String f6102a = new String(Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbQ==", 0), StandardCharsets.UTF_8);
    public static final String b = new String(Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbS5zZXJ2aWNlLlJlY2VpdmVyU2VydmljZQ==", 0), StandardCharsets.UTF_8);

    public static Intent b(imm imm) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(f6102a, b));
        for (Map.Entry entry : new ArrayMap(imm.b).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                intent.putExtra(str, (String) value);
            } else if (value instanceof Integer) {
                intent.putExtra(str, (Integer) value);
            } else if (value instanceof Long) {
                intent.putExtra(str, (Long) value);
            } else if (value instanceof Boolean) {
                intent.putExtra(str, (Boolean) value);
            }
        }
        return intent;
    }

    @Override // com.oplus.aiunit.vision.mja
    public final void a(@NonNull Context context, @NonNull imm imm) {
        if (context != null) {
            try {
                context.startService(b(imm));
            } catch (Exception e) {
                Log.w("OplusTrack-ServiceRecorder", "startService exception=" + e);
            }
        } else if (zzb.f13200a) {
            Log.d("OplusTrack-ServiceRecorder", "add Task failed: bean or context is null. context=" + context);
        }
    }
}
