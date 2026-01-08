package com.oplus.aiunit.slowmotion.request;

import androidx.annotation.Keep;
import com.oplus.aiunit.aikit.base.request.BaseRequest;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Keep
/* loaded from: classes7.dex */
public final class SlowMotionRequest extends BaseRequest {
    private String backUriHight;
    private String backUriLow;
    private Integer clipIndex;
    private Float encodeBitrate;
    private Float expansion;
    private Boolean flag;
    private Boolean isNeedLowVideo;
    private String resolutionHight;
    private String resolutionLow;
    private String uri;

    public SlowMotionRequest() {
        this(null, null, null, null, null, null, null, null, null, null, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES, null);
    }

    public final String getBackUriHight() {
        return this.backUriHight;
    }

    public final String getBackUriLow() {
        return this.backUriLow;
    }

    public final Integer getClipIndex() {
        return this.clipIndex;
    }

    public final Float getEncodeBitrate() {
        return this.encodeBitrate;
    }

    public final Float getExpansion() {
        return this.expansion;
    }

    public final Boolean getFlag() {
        return this.flag;
    }

    public final String getResolutionHight() {
        return this.resolutionHight;
    }

    public final String getResolutionLow() {
        return this.resolutionLow;
    }

    public final String getUri() {
        return this.uri;
    }

    public final Boolean isNeedLowVideo() {
        return this.isNeedLowVideo;
    }

    public final void setBackUriHight(String str) {
        this.backUriHight = str;
    }

    public final void setBackUriLow(String str) {
        this.backUriLow = str;
    }

    public final void setClipIndex(Integer num) {
        this.clipIndex = num;
    }

    public final void setEncodeBitrate(Float f) {
        this.encodeBitrate = f;
    }

    public final void setExpansion(Float f) {
        this.expansion = f;
    }

    public final void setFlag(Boolean bool) {
        this.flag = bool;
    }

    public final void setNeedLowVideo(Boolean bool) {
        this.isNeedLowVideo = bool;
    }

    public final void setResolutionHight(String str) {
        this.resolutionHight = str;
    }

    public final void setResolutionLow(String str) {
        this.resolutionLow = str;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public SlowMotionRequest(Integer num, Float f, Boolean bool, String str, Float f2, String str2, String str3, Boolean bool2, String str4, String str5) {
        this.clipIndex = num;
        this.expansion = f;
        this.flag = bool;
        this.uri = str;
        this.encodeBitrate = f2;
        this.backUriLow = str2;
        this.backUriHight = str3;
        this.isNeedLowVideo = bool2;
        this.resolutionLow = str4;
        this.resolutionHight = str5;
    }

    public /* synthetic */ SlowMotionRequest(Integer num, Float f, Boolean bool, String str, Float f2, String str2, String str3, Boolean bool2, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : f, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : f2, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : bool2, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : str5);
    }
}
