package com.oplus.tblplayer.config;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.tmc;
import com.oplus.tbl.exoplayer2.util.PriorityTaskManager;

/* access modifiers changed from: package-private */
/* loaded from: classes9.dex */
public class PreCacheConfig {
    public static final int DEFAULT_MAX_CACHE_DIR_SIZE = 104857600;
    public static final int DEFAULT_MAX_CACHE_FILE_SIZE = 2097152;
    public static final String DEFAULT_PRECACHE_CONTENT_DIRECTORY = "download_cache";
    public final long maxCacheDirSize;
    public final long maxCacheFileSize;
    public final String preCacheDirPath;
    public final boolean preCacheEnable;
    public final PriorityTaskManager priorityTaskManager;

    /* loaded from: classes9.dex */
    public static final class Builder {
        public boolean preCacheEnable = false;
        public String preCacheDirPath = null;
        public long maxCacheDirSize = 104857600;
        public long maxCacheFileSize = 2097152;

        public PreCacheConfig build() {
            return new PreCacheConfig(this.preCacheEnable, this.preCacheDirPath, this.maxCacheDirSize, this.maxCacheFileSize);
        }

        public Builder setMaxCacheDirSize(long j) {
            this.maxCacheDirSize = j;
            return this;
        }

        public Builder setMaxCacheFileSize(long j) {
            this.maxCacheFileSize = j;
            return this;
        }

        public Builder setPreCacheDir(String str) {
            this.preCacheDirPath = str;
            return this;
        }

        public Builder setPreCacheEnable(boolean z) {
            this.preCacheEnable = z;
            return this;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PreCacheConfig{preCacheEnable=");
        sb.append(this.preCacheEnable);
        sb.append(", preCacheDirPath=");
        sb.append(this.preCacheDirPath);
        sb.append(", maxCacheDirSize=");
        sb.append(this.maxCacheDirSize);
        sb.append(", maxCacheFileSize=");
        return tmc.a(sb, this.maxCacheFileSize, "}");
    }

    private PreCacheConfig(boolean z, @Nullable String str, long j, long j2) {
        this.preCacheEnable = z;
        this.preCacheDirPath = str;
        this.maxCacheDirSize = j;
        this.maxCacheFileSize = j2;
        this.priorityTaskManager = new PriorityTaskManager();
    }
}
