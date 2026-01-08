package com.oplus.gallery.business_lib.model.data.memories.userprofile.protocol;

import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.tbl.exoplayer2.PlaybackException;

/* loaded from: classes8.dex */
public enum AIResultEnum {
    OK(7000, IndexProtocol.INDEX_STATE_OK),
    BAD_REQ(PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED, "Parameter Error"),
    NOT_FOUND(7002, "Not Found,No Data"),
    SERVER_ERROR(7003, "Server Error"),
    DEPEND_SERVER_ERROR(7004, "Depend Server Error"),
    BIZ_SUCCESS(8000, "Teddy SUCCESS"),
    BIZ_NO_DATA(8001, "Teddy No Data"),
    BIZ_DATA_ERROR(8002, "Teddy Data Error"),
    BIZ_FAIL(8003, "Teddy Fail");
    
    private int mCode;
    private String mDesc;

    AIResultEnum(int i, String str) {
        this.mCode = i;
        this.mDesc = str;
    }

    public int code() {
        return this.mCode;
    }
}
