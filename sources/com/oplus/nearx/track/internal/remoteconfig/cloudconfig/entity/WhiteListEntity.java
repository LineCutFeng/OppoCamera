package com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity;

import androidx.annotation.Keep;
import com.heytap.nearx.cloudconfig.anotation.FieldIndex;
import com.oplus.aiunit.vision.vdo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WhiteListEntity.kt */
@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/WhiteListEntity;", "", "viewId", "", "operationId", "eventType", "eventId", "extend", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEventId", "()Ljava/lang/String;", "getEventType", "getExtend", "getOperationId", "getViewId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "core-statistics_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes11.dex */
public final class WhiteListEntity {
    @FieldIndex(index = 4)
    private final String eventId;
    @FieldIndex(index = 3)
    private final String eventType;
    @FieldIndex(index = 5)
    private final String extend;
    @FieldIndex(index = 2)
    private final String operationId;
    @FieldIndex(index = 1)
    private final String viewId;

    public WhiteListEntity() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ WhiteListEntity copy$default(WhiteListEntity whiteListEntity, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = whiteListEntity.viewId;
        }
        if ((i & 2) != 0) {
            str2 = whiteListEntity.operationId;
        }
        if ((i & 4) != 0) {
            str3 = whiteListEntity.eventType;
        }
        if ((i & 8) != 0) {
            str4 = whiteListEntity.eventId;
        }
        if ((i & 16) != 0) {
            str5 = whiteListEntity.extend;
        }
        return whiteListEntity.copy(str, str2, str3, str4, str5);
    }

    public final String component1() {
        return this.viewId;
    }

    public final String component2() {
        return this.operationId;
    }

    public final String component3() {
        return this.eventType;
    }

    public final String component4() {
        return this.eventId;
    }

    public final String component5() {
        return this.extend;
    }

    public final WhiteListEntity copy(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkParameterIsNotNull(str, "viewId");
        Intrinsics.checkParameterIsNotNull(str2, "operationId");
        Intrinsics.checkParameterIsNotNull(str3, "eventType");
        Intrinsics.checkParameterIsNotNull(str4, "eventId");
        Intrinsics.checkParameterIsNotNull(str5, "extend");
        return new WhiteListEntity(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WhiteListEntity)) {
            return false;
        }
        WhiteListEntity whiteListEntity = (WhiteListEntity) obj;
        if (!Intrinsics.areEqual(this.viewId, whiteListEntity.viewId) || !Intrinsics.areEqual(this.operationId, whiteListEntity.operationId) || !Intrinsics.areEqual(this.eventType, whiteListEntity.eventType) || !Intrinsics.areEqual(this.eventId, whiteListEntity.eventId) || !Intrinsics.areEqual(this.extend, whiteListEntity.extend)) {
            return false;
        }
        return true;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getExtend() {
        return this.extend;
    }

    public final String getOperationId() {
        return this.operationId;
    }

    public final String getViewId() {
        return this.viewId;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        String str = this.viewId;
        int i5 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i6 = i * 31;
        String str2 = this.operationId;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.eventType;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i8 = (i7 + i3) * 31;
        String str4 = this.eventId;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        int i9 = (i8 + i4) * 31;
        String str5 = this.extend;
        if (str5 != null) {
            i5 = str5.hashCode();
        }
        return i9 + i5;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WhiteListEntity(viewId=");
        sb.append(this.viewId);
        sb.append(", operationId=");
        sb.append(this.operationId);
        sb.append(", eventType=");
        sb.append(this.eventType);
        sb.append(", eventId=");
        sb.append(this.eventId);
        sb.append(", extend=");
        return vdo.a(sb, this.extend, ")");
    }

    public WhiteListEntity(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkParameterIsNotNull(str, "viewId");
        Intrinsics.checkParameterIsNotNull(str2, "operationId");
        Intrinsics.checkParameterIsNotNull(str3, "eventType");
        Intrinsics.checkParameterIsNotNull(str4, "eventId");
        Intrinsics.checkParameterIsNotNull(str5, "extend");
        this.viewId = str;
        this.operationId = str2;
        this.eventType = str3;
        this.eventId = str4;
        this.extend = str5;
    }

    public /* synthetic */ WhiteListEntity(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5);
    }
}
