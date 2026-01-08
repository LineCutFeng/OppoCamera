package com.oplus.gallery.framework.abilities.ocloudsync.http.data;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudAtlasInviteData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/Atlas;", "", "atlasId", "", "atlasName", "(Ljava/lang/String;Ljava/lang/String;)V", "getAtlasId", "()Ljava/lang/String;", "getAtlasName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class Atlas {
    @SerializedName("atlasId")
    private final String atlasId;
    @SerializedName("atlasName")
    private final String atlasName;

    public Atlas(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "atlasId");
        Intrinsics.checkNotNullParameter(str2, "atlasName");
        this.atlasId = str;
        this.atlasName = str2;
    }

    public static /* synthetic */ Atlas copy$default(Atlas atlas, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = atlas.atlasId;
        }
        if ((i & 2) != 0) {
            str2 = atlas.atlasName;
        }
        return atlas.copy(str, str2);
    }

    public final String component1() {
        return this.atlasId;
    }

    public final String component2() {
        return this.atlasName;
    }

    public final Atlas copy(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "atlasId");
        Intrinsics.checkNotNullParameter(str2, "atlasName");
        return new Atlas(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Atlas)) {
            return false;
        }
        Atlas atlas = (Atlas) obj;
        if (Intrinsics.areEqual(this.atlasId, atlas.atlasId) && Intrinsics.areEqual(this.atlasName, atlas.atlasName)) {
            return true;
        }
        return false;
    }

    public final String getAtlasId() {
        return this.atlasId;
    }

    public final String getAtlasName() {
        return this.atlasName;
    }

    public int hashCode() {
        return this.atlasName.hashCode() + (this.atlasId.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Atlas(atlasId=");
        sb.append(this.atlasId);
        sb.append(", atlasName=");
        return q15.a(sb, this.atlasName, ')');
    }
}
