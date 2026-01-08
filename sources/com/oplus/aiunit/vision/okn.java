package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbl.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.videoeditor.requestconverter.utils.VideoUtils;

/* compiled from: VideoUtils.java */
/* loaded from: classes11.dex */
public final class okn {
    public static int a(Context context, float f) {
        if (context == null) {
            return 0;
        }
        return (int) Math.ceil((double) (f * context.getResources().getDisplayMetrics().density));
    }

    public static int b(int i, int i2, boolean z) {
        if (!z) {
            return c(i, i2);
        }
        float f = ((float) i) / ((float) i2);
        if (f >= 2.0555556f) {
            return 6;
        }
        if (f >= 1.5555556f) {
            return 4;
        }
        if (f >= 1.1666667f) {
            return 2;
        }
        if (f >= 0.875f) {
            return 1;
        }
        if (f >= 0.65625f) {
            return 3;
        }
        if (f >= 0.49553573f) {
            return 5;
        }
        return 7;
    }

    public static int c(int i, int i2) {
        float f = ((float) i) / ((float) i2);
        if (f == 1.7777778f) {
            return 4;
        }
        if (f == 1.3333334f) {
            return 2;
        }
        if (f == 1.0f) {
            return 1;
        }
        if (f == 0.75f) {
            return 3;
        }
        if (f == 0.5625f) {
            return 5;
        }
        if (i >= i2) {
            return 6;
        }
        return 7;
    }

    public static String d(long j) {
        if (j < VideoUtils.MINUTES_TO_MICROSECOND) {
            return String.format("%.1fs", Double.valueOf(((double) j) / 1000000.0d));
        }
        long j2 = ((j + SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) / 1000) / 1000;
        long j3 = (j2 % 3600) / 60;
        long[] jArr = {j2 / 3600, j3, j2 % 60};
        String a2 = eq.a(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Long.valueOf(j3)), EventType.EventAssociationExtra.JOINT);
        long j4 = jArr[2];
        StringBuilder a3 = wdo.a(a2);
        a3.append(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Long.valueOf(j4)));
        String sb = a3.toString();
        if (jArr[0] <= 0) {
            return sb;
        }
        return String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Long.valueOf(jArr[0])) + EventType.EventAssociationExtra.JOINT + sb;
    }
}
