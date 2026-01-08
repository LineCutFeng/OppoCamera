package com.oplus.aiunit.travelalbum.request;

import com.oplus.aiunit.travelalbum.data.AlbumFaceInfo;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes7.dex */
public final class TravelAlbumRequest {

    /* renamed from: a  reason: collision with root package name */
    public String f1733a;
    public String b;
    public String c;
    public long d;

    public TravelAlbumRequest(String str, List<AlbumFaceInfo> list, String str2, String str3, long j) {
        this.f1733a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final String getPkg() {
        return this.f1733a;
    }

    public final String getRequestId() {
        return this.b;
    }

    public final long getTimeout() {
        return this.d;
    }

    public final String getUid() {
        return this.c;
    }

    public final void setPkg(String str) {
        this.f1733a = str;
    }

    public final void setRequestId(String str) {
        this.b = str;
    }

    public final void setTimeout(long j) {
        this.d = j;
    }

    public final void setUid(String str) {
        this.c = str;
    }

    public /* synthetic */ TravelAlbumRequest(String str, List list, String str2, String str3, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2, str3, (i & 16) != 0 ? SDKConfig.CWR_TIME : j);
    }
}
