package com.oplus.gallery.standard_lib.scheduler;

/* loaded from: classes10.dex */
public enum JobServiceIdPool {
    GALLERY_SCAN_SERVICE(1),
    GEO_CACHE_SERVICE(2),
    BLOCK_JOB_SERVICE_FOR_CHARGING(3),
    BLOCK_JOB_SERVICE_FOR_IDLE(4),
    SYNC_CONDITION_SERVICE(5),
    BG_DOWNLOAD_SERVICE(6),
    VIDEO_EDITOR_KEEP_ALIVE_SERVICE(7);
    
    private int mJobId;

    JobServiceIdPool(int i) {
        this.mJobId = i;
    }

    public int getJobId() {
        return this.mJobId;
    }
}
