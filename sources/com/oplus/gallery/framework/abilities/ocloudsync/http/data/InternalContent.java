package com.oplus.gallery.framework.abilities.ocloudsync.http.data;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudAtlasInviteData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/InternalContent;", "", "pushData", "", "(Ljava/lang/String;)V", "getPushData", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class InternalContent {
    @SerializedName("pushData")
    private final String pushData;

    public InternalContent(String str) {
        Intrinsics.checkNotNullParameter(str, "pushData");
        this.pushData = str;
    }

    public static /* synthetic */ InternalContent copy$default(InternalContent internalContent, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalContent.pushData;
        }
        return internalContent.copy(str);
    }

    public final String component1() {
        return this.pushData;
    }

    public final InternalContent copy(String str) {
        Intrinsics.checkNotNullParameter(str, "pushData");
        return new InternalContent(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof InternalContent) && Intrinsics.areEqual(this.pushData, ((InternalContent) obj).pushData)) {
            return true;
        }
        return false;
    }

    public final String getPushData() {
        return this.pushData;
    }

    public int hashCode() {
        return this.pushData.hashCode();
    }

    public String toString() {
        return q15.a(new StringBuilder("InternalContent(pushData="), this.pushData, ')');
    }
}
