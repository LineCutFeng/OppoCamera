package com.oplus.aiunit.filllight.request;

import android.graphics.Bitmap;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CloudFillLightRequest {

    /* renamed from: a  reason: collision with root package name */
    public String f1690a;
    public Bitmap b;
    public String c;
    public String d;
    public long e;
    public int f;
    public boolean g;

    public CloudFillLightRequest(String str, Bitmap bitmap, String str2, String str3, long j, int i, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "image");
        this.f1690a = str;
        this.b = bitmap;
        this.c = str2;
        this.d = str3;
        this.e = j;
        this.f = i;
        this.g = z;
    }

    public final Bitmap getImage() {
        return this.b;
    }

    public final int getNeedGainmap() {
        return this.f;
    }

    public final String getPkg() {
        return this.f1690a;
    }

    public final boolean getRelightAgain() {
        return this.g;
    }

    public final String getRequestId() {
        return this.c;
    }

    public final long getTimeout() {
        return this.e;
    }

    public final String getUid() {
        return this.d;
    }

    public final void setImage(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "image");
        this.b = bitmap;
    }

    public final void setNeedGainmap(int i) {
        this.f = i;
    }

    public final void setPkg(String str) {
        this.f1690a = str;
    }

    public final void setRelightAgain(boolean z) {
        this.g = z;
    }

    public final void setRequestId(String str) {
        this.c = str;
    }

    public final void setTimeout(long j) {
        this.e = j;
    }

    public final void setUid(String str) {
        this.d = str;
    }

    public /* synthetic */ CloudFillLightRequest(String str, Bitmap bitmap, String str2, String str3, long j, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bitmap, str2, str3, (i2 & 16) != 0 ? SDKConfig.CWR_TIME : j, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? false : z);
    }
}
