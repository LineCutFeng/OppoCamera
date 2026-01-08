package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.videoeditorpage.R$string;
import com.videoeditor.requestconverter.utils.TextUtil;

/* compiled from: VideoEditorHelper.java */
/* loaded from: classes11.dex */
public final class qdn {
    public static String a(long j, Context context) {
        if (context == null) {
            return null;
        }
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        long j4 = (j2 % 3600) / 60;
        long j5 = j2 % 60;
        if (j == 0) {
            return String.format(context.getString(R$string.videoeditor_video_editor_details_ms), 0, 0);
        }
        if (j3 > 0) {
            return String.format(context.getString(R$string.videoeditor_video_editor_details_hms), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5));
        }
        return String.format(context.getString(R$string.videoeditor_video_editor_details_ms), Long.valueOf(j4), Long.valueOf(j5));
    }

    public static String b(Context context, long j, long j2) {
        if (context == null) {
            return null;
        }
        long j3 = j / 1000;
        long j4 = j3 / 3600;
        long j5 = (j3 % 3600) / 60;
        long j6 = j3 % 60;
        if (j2 < TextUtil.ONE_HOUR) {
            if (j == 0) {
                return String.format(context.getString(R$string.videoeditor_video_editor_details_ms), 0, 0);
            }
            if (j4 > 0) {
                return String.format(context.getString(R$string.videoeditor_video_editor_details_hms), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6));
            }
            return String.format(context.getString(R$string.videoeditor_video_editor_details_ms), Long.valueOf(j5), Long.valueOf(j6));
        } else if (j == 0) {
            return String.format(context.getString(R$string.videoeditor_video_editor_details_hms), 0, 0, 0);
        } else {
            if (j4 > 0) {
                return String.format(context.getString(R$string.videoeditor_video_editor_details_hms), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6));
            }
            return String.format(context.getString(R$string.videoeditor_video_editor_details_hms), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6));
        }
    }

    public static long c(long j) {
        return Math.max(j, 1000L);
    }
}
