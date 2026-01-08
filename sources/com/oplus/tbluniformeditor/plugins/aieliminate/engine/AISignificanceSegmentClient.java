package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.oplus.aiunit.eraser.client.IntelligentRepeatMattingClient;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import java.util.List;

/* loaded from: classes12.dex */
public class AISignificanceSegmentClient {
    private static final String TAG = e93.d("AISignificanceSegmentClient");
    private IntelligentRepeatMattingClient mClient;

    public synchronized Bitmap detect(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, String str, List<Integer> list) {
        Bitmap bitmap4;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            IntelligentRepeatMattingClient intelligentRepeatMattingClient = this.mClient;
            if (intelligentRepeatMattingClient != null) {
                bitmap4 = intelligentRepeatMattingClient.process(bitmap, bitmap2, bitmap3, str, list);
            } else {
                bitmap4 = null;
            }
            cj0.c(TAG, "[detect] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        } catch (Exception e) {
            cj0.f(TAG, "[detect] error, " + e.getMessage(), null);
            return null;
        }
        return bitmap4;
    }

    public synchronized void init(Context context) {
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            IntelligentRepeatMattingClient intelligentRepeatMattingClient = new IntelligentRepeatMattingClient(context);
            this.mClient = intelligentRepeatMattingClient;
            intelligentRepeatMattingClient.initSync();
            String str = TAG;
            cj0.c(str, "[init] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        } catch (Exception e) {
            String str2 = TAG;
            cj0.f(str2, "[init] error, " + e.getMessage(), null);
        }
    }

    public synchronized void release() {
        IntelligentRepeatMattingClient intelligentRepeatMattingClient = this.mClient;
        if (intelligentRepeatMattingClient != null) {
            intelligentRepeatMattingClient.destroy();
            this.mClient = null;
        }
    }
}
