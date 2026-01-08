package com.oplus.aiunit.vision;

import androidx.media3.session.DefaultMediaNotificationProvider;
import androidx.media3.session.MediaSession;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram;
import com.oplus.tbl.exoplayer2.effect.GlShaderProgram;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class jb5 implements DefaultMediaNotificationProvider.NotificationIdProvider, GlShaderProgram.ErrorListener {
    public static void a(String str, String str2, String str3, Throwable th) {
        cj0.f(str3, str + str2, th);
    }

    @Override // androidx.media3.session.DefaultMediaNotificationProvider.NotificationIdProvider
    public int getNotificationId(MediaSession mediaSession) {
        return DefaultMediaNotificationProvider.Builder.lambda$new$0(mediaSession);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram.ErrorListener
    public void onError(VideoFrameProcessingException videoFrameProcessingException) {
        BaseGlShaderProgram.b(videoFrameProcessingException);
    }
}
