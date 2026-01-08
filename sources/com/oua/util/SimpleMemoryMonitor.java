package com.oua.util;

import android.content.Context;
import android.os.Debug;
import android.os.Handler;
import android.text.format.Formatter;
import com.oplus.aiunit.vision.y5i;
import java.util.PriorityQueue;
import java.util.Queue;

/* loaded from: classes4.dex */
public class SimpleMemoryMonitor {
    private static final String TAG;
    private Handler handler;
    private long initialMemory = 0;
    private final Queue<Long> maxMemoryUsage = new PriorityQueue();
    private long memoryUsage;
    private int numOfPeak;

    public SimpleMemoryMonitor(int i) {
        this.numOfPeak = i;
    }

    private void checkMemoryUsage() {
        this.maxMemoryUsage.add(Long.valueOf((Debug.getNativeHeapAllocatedSize() + Runtime.getRuntime().totalMemory()) - Runtime.getRuntime().freeMemory()));
        if (this.maxMemoryUsage.size() > this.numOfPeak) {
            this.maxMemoryUsage.poll();
        }
    }

    public void onCheckMemoryUsage() {
        checkMemoryUsage();
        Handler handler = this.handler;
        if (handler != null) {
            handler.postDelayed(new y5i(this, 7), 30);
        }
    }

    public String getMemoryUsage(Context context) {
        return Formatter.formatShortFileSize(context, this.memoryUsage);
    }

    public void start() {
        this.initialMemory = (Debug.getNativeHeapAllocatedSize() + Runtime.getRuntime().totalMemory()) - Runtime.getRuntime().freeMemory();
        this.handler = new Handler();
        onCheckMemoryUsage();
    }

    public void stop() {
        this.handler = null;
        long j = 0;
        if (this.maxMemoryUsage.isEmpty()) {
            this.memoryUsage = 0;
            return;
        }
        long j2 = 0;
        for (Long l : this.maxMemoryUsage) {
            j2 += l.longValue();
        }
        long size = (j2 / ((long) this.maxMemoryUsage.size())) - this.initialMemory;
        if (size >= 0) {
            j = size;
        }
        this.memoryUsage = j;
        this.maxMemoryUsage.clear();
    }
}
