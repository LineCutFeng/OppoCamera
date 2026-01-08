package com.heytap.cloudkit.libcommon.bean.io;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public enum CloudIOType {
    UPLOAD(1),
    DOWNLOAD(2);
    
    private final int type;

    CloudIOType(int i) {
        this.type = i;
    }

    public int getType() {
        return this.type;
    }
}
