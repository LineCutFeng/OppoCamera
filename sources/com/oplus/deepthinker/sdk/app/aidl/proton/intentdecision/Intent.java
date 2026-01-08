package com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.k3f;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.u8b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Intent.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J]\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\tHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/Intent;", "", "intentId", "", "intentName", "intentType", "intentScore", "", "intentChannel", "", "traceId", "", "services", "", "Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/Service;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DIJLjava/util/List;)V", "getIntentChannel", "()I", "getIntentId", "()Ljava/lang/String;", "getIntentName", "getIntentScore", "()D", "getIntentType", "getServices", "()Ljava/util/List;", "getTraceId", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class Intent {
    @SerializedName("intent_channel")
    private final int intentChannel;
    @SerializedName("intent_id")
    private final String intentId;
    @SerializedName("intent_name")
    private final String intentName;
    @SerializedName("intent_score")
    private final double intentScore;
    @SerializedName("intent_type")
    private final String intentType;
    @SerializedName("services")
    private final List<Service> services;
    @SerializedName("trace_id")
    private final long traceId;

    public Intent() {
        this(null, null, null, 0.0d, 0, 0, null, 127, null);
    }

    public static /* synthetic */ Intent copy$default(Intent intent, String str, String str2, String str3, double d, int i, long j, List list, int i2, Object obj) {
        String str4;
        String str5;
        String str6;
        double d2;
        int i3;
        long j2;
        List list2;
        if ((i2 & 1) != 0) {
            str4 = intent.intentId;
        } else {
            str4 = str;
        }
        if ((i2 & 2) != 0) {
            str5 = intent.intentName;
        } else {
            str5 = str2;
        }
        if ((i2 & 4) != 0) {
            str6 = intent.intentType;
        } else {
            str6 = str3;
        }
        if ((i2 & 8) != 0) {
            d2 = intent.intentScore;
        } else {
            d2 = d;
        }
        if ((i2 & 16) != 0) {
            i3 = intent.intentChannel;
        } else {
            i3 = i;
        }
        if ((i2 & 32) != 0) {
            j2 = intent.traceId;
        } else {
            j2 = j;
        }
        if ((i2 & 64) != 0) {
            list2 = intent.services;
        } else {
            list2 = list;
        }
        return intent.copy(str4, str5, str6, d2, i3, j2, list2);
    }

    public final String component1() {
        return this.intentId;
    }

    public final String component2() {
        return this.intentName;
    }

    public final String component3() {
        return this.intentType;
    }

    public final double component4() {
        return this.intentScore;
    }

    public final int component5() {
        return this.intentChannel;
    }

    public final long component6() {
        return this.traceId;
    }

    public final List<Service> component7() {
        return this.services;
    }

    public final Intent copy(String str, String str2, String str3, double d, int i, long j, List<Service> list) {
        return new Intent(str, str2, str3, d, i, j, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Intent)) {
            return false;
        }
        Intent intent = (Intent) obj;
        if (Intrinsics.areEqual(this.intentId, intent.intentId) && Intrinsics.areEqual(this.intentName, intent.intentName) && Intrinsics.areEqual(this.intentType, intent.intentType) && Intrinsics.areEqual((Object) Double.valueOf(this.intentScore), (Object) Double.valueOf(intent.intentScore)) && this.intentChannel == intent.intentChannel && this.traceId == intent.traceId && Intrinsics.areEqual(this.services, intent.services)) {
            return true;
        }
        return false;
    }

    public final int getIntentChannel() {
        return this.intentChannel;
    }

    public final String getIntentId() {
        return this.intentId;
    }

    public final String getIntentName() {
        return this.intentName;
    }

    public final double getIntentScore() {
        return this.intentScore;
    }

    public final String getIntentType() {
        return this.intentType;
    }

    public final List<Service> getServices() {
        return this.services;
    }

    public final long getTraceId() {
        return this.traceId;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.intentId;
        int i4 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i5 = i * 31;
        String str2 = this.intentName;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.intentType;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int a2 = u8b.a(this.traceId, l65.a(this.intentChannel, k3f.a(this.intentScore, (i6 + i3) * 31, 31), 31), 31);
        List<Service> list = this.services;
        if (list != null) {
            i4 = list.hashCode();
        }
        return a2 + i4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Intent(intentId=");
        sb.append((Object) this.intentId);
        sb.append(", intentName=");
        sb.append((Object) this.intentName);
        sb.append(", intentType=");
        sb.append((Object) this.intentType);
        sb.append(", intentScore=");
        sb.append(this.intentScore);
        sb.append(", intentChannel=");
        sb.append(this.intentChannel);
        sb.append(", traceId=");
        sb.append(this.traceId);
        sb.append(", services=");
        return irl.a(sb, this.services, ')');
    }

    public Intent(String str, String str2, String str3, double d, int i, long j, List<Service> list) {
        this.intentId = str;
        this.intentName = str2;
        this.intentType = str3;
        this.intentScore = d;
        this.intentChannel = i;
        this.traceId = j;
        this.services = list;
    }

    public /* synthetic */ Intent(String str, String str2, String str3, double d, int i, long j, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? 0.0d : d, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? 0 : j, (i2 & 64) != 0 ? null : list);
    }
}
