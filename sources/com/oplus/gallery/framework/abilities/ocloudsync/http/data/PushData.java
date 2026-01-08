package com.oplus.gallery.framework.abilities.ocloudsync.http.data;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudAtlasInviteData.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/PushData;", "", "atlas", "Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/Atlas;", "operator", "Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/Operator;", "(Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/Atlas;Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/Operator;)V", "getAtlas", "()Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/Atlas;", "getOperator", "()Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/Operator;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PushData {
    @SerializedName("atlas")
    private final Atlas atlas;
    @SerializedName("operator")
    private final Operator operator;

    public PushData(Atlas atlas, Operator operator) {
        Intrinsics.checkNotNullParameter(atlas, "atlas");
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.atlas = atlas;
        this.operator = operator;
    }

    public static /* synthetic */ PushData copy$default(PushData pushData, Atlas atlas, Operator operator, int i, Object obj) {
        if ((i & 1) != 0) {
            atlas = pushData.atlas;
        }
        if ((i & 2) != 0) {
            operator = pushData.operator;
        }
        return pushData.copy(atlas, operator);
    }

    public final Atlas component1() {
        return this.atlas;
    }

    public final Operator component2() {
        return this.operator;
    }

    public final PushData copy(Atlas atlas, Operator operator) {
        Intrinsics.checkNotNullParameter(atlas, "atlas");
        Intrinsics.checkNotNullParameter(operator, "operator");
        return new PushData(atlas, operator);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PushData)) {
            return false;
        }
        PushData pushData = (PushData) obj;
        if (Intrinsics.areEqual(this.atlas, pushData.atlas) && Intrinsics.areEqual(this.operator, pushData.operator)) {
            return true;
        }
        return false;
    }

    public final Atlas getAtlas() {
        return this.atlas;
    }

    public final Operator getOperator() {
        return this.operator;
    }

    public int hashCode() {
        return this.operator.hashCode() + (this.atlas.hashCode() * 31);
    }

    public String toString() {
        return "PushData(atlas=" + this.atlas + ", operator=" + this.operator + ')';
    }
}
