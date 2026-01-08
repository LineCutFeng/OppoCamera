package com.oplus.gallery.framework.abilities.ocloudsync.http.data;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudKitResponse.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/CloudKitResponse;", "", "code", "", "errmsg", "", "schr", "(ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()I", "getErrmsg", "()Ljava/lang/String;", "getSchr", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CloudKitResponse {
    @SerializedName("code")
    private final int code;
    @SerializedName("errmsg")
    private final String errmsg;
    @SerializedName("schr")
    private final String schr;

    public CloudKitResponse(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "errmsg");
        Intrinsics.checkNotNullParameter(str2, "schr");
        this.code = i;
        this.errmsg = str;
        this.schr = str2;
    }

    public static /* synthetic */ CloudKitResponse copy$default(CloudKitResponse cloudKitResponse, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cloudKitResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = cloudKitResponse.errmsg;
        }
        if ((i2 & 4) != 0) {
            str2 = cloudKitResponse.schr;
        }
        return cloudKitResponse.copy(i, str, str2);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.errmsg;
    }

    public final String component3() {
        return this.schr;
    }

    public final CloudKitResponse copy(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "errmsg");
        Intrinsics.checkNotNullParameter(str2, "schr");
        return new CloudKitResponse(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloudKitResponse)) {
            return false;
        }
        CloudKitResponse cloudKitResponse = (CloudKitResponse) obj;
        if (this.code == cloudKitResponse.code && Intrinsics.areEqual(this.errmsg, cloudKitResponse.errmsg) && Intrinsics.areEqual(this.schr, cloudKitResponse.schr)) {
            return true;
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getErrmsg() {
        return this.errmsg;
    }

    public final String getSchr() {
        return this.schr;
    }

    public int hashCode() {
        return this.schr.hashCode() + nl.b(this.errmsg, Integer.hashCode(this.code) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudKitResponse(code=");
        sb.append(this.code);
        sb.append(", errmsg=");
        sb.append(this.errmsg);
        sb.append(", schr=");
        return q15.a(sb, this.schr, ')');
    }
}
