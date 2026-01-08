package com.oplus.aiunit.breakframe.request;

import androidx.annotation.Keep;
import com.oplus.aiunit.aikit.base.request.BaseRequest;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Keep
/* loaded from: classes6.dex */
public final class BreakFrameRequest extends BaseRequest {
    private final String imageBackUri;
    private final boolean imageRequestFromCloud;
    private final String imageRequestId;
    private final String imageUri;
    private final String srcType;
    private final String videoBackUri;
    private final String videoRequestId;
    private final String videoUri;

    public BreakFrameRequest() {
        this(null, null, null, null, false, null, null, null, 255, null);
    }

    public final String getImageBackUri() {
        return this.imageBackUri;
    }

    public final boolean getImageRequestFromCloud() {
        return this.imageRequestFromCloud;
    }

    public final String getImageRequestId() {
        return this.imageRequestId;
    }

    public final String getImageUri() {
        return this.imageUri;
    }

    public final String getSrcType() {
        return this.srcType;
    }

    public final String getVideoBackUri() {
        return this.videoBackUri;
    }

    public final String getVideoRequestId() {
        return this.videoRequestId;
    }

    public final String getVideoUri() {
        return this.videoUri;
    }

    public BreakFrameRequest(String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7) {
        this.srcType = str;
        this.videoUri = str2;
        this.videoBackUri = str3;
        this.videoRequestId = str4;
        this.imageRequestFromCloud = z;
        this.imageUri = str5;
        this.imageBackUri = str6;
        this.imageRequestId = str7;
    }

    public /* synthetic */ BreakFrameRequest(String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7);
    }
}
