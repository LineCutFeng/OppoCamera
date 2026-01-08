package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GalleryArtifactInfo.kt */
/* loaded from: classes9.dex */
public final class aj8 {
    @SerializedName(RequestData.TYPE_MODEL)

    /* renamed from: a  reason: collision with root package name */
    private final String f1952a;
    @SerializedName("svType")
    private final Integer b;
    @SerializedName("ver")
    private final Long c;

    public aj8(String str, Integer num, Long l) {
        this.f1952a = str;
        this.b = num;
        this.c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj8)) {
            return false;
        }
        aj8 aj8 = (aj8) obj;
        if (Intrinsics.areEqual(this.f1952a, aj8.f1952a) && Intrinsics.areEqual(this.b, aj8.b) && Intrinsics.areEqual(this.c, aj8.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        String str = this.f1952a;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        Integer num = this.b;
        if (num == null) {
            i2 = 0;
        } else {
            i2 = num.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        Long l = this.c;
        if (l != null) {
            i3 = l.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        return "GalleryArtifactInfo(phoneModel: " + this.f1952a + ", sourceVideoType: " + this.b + ",appVersionCode: " + this.c + ')';
    }
}
