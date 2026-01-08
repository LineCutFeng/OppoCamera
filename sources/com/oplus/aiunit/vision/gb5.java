package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.media3.session.DefaultMediaNotificationProvider;
import androidx.media3.session.MediaSession;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class gb5 implements DefaultMediaNotificationProvider.NotificationIdProvider {
    public static void a(StringBuilder sb, int i, String str, String str2) {
        sb.append(i);
        sb.append(str);
        Log.e(str2, sb.toString());
    }

    @Override // androidx.media3.session.DefaultMediaNotificationProvider.NotificationIdProvider
    public int getNotificationId(MediaSession mediaSession) {
        return DefaultMediaNotificationProvider.a(mediaSession);
    }
}
