package com.heytap.cloudkit.libsync.netrequest.metadata;

import com.oplus.aiunit.vision.mu7;

/* loaded from: classes6.dex */
public class CloudBackupTransparent {
    private long sysVersion;

    public long getSysVersion() {
        return this.sysVersion;
    }

    public void setSysVersion(long j) {
        this.sysVersion = j;
    }

    public String toString() {
        return mu7.a(new StringBuilder("CloudBackupTransparent{sysVersion="), this.sysVersion, '}');
    }
}
