package com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity;

import androidx.annotation.Keep;
import com.heytap.nearx.cloudconfig.anotation.FieldIndex;
import com.oplus.aiunit.vision.vdo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EventBlackEntity.kt */
@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventBlackEntity;", "", "eventType", "", "eventId", "operationBlackList", "blackKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBlackKey", "()Ljava/lang/String;", "getEventId", "getEventType", "getOperationBlackList", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "core-statistics_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes11.dex */
public final class EventBlackEntity {
    @FieldIndex(index = 4)
    private final String blackKey;
    @FieldIndex(index = 2)
    private final String eventId;
    @FieldIndex(index = 1)
    private final String eventType;
    @FieldIndex(index = 3)
    private final String operationBlackList;

    public EventBlackEntity() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ EventBlackEntity copy$default(EventBlackEntity eventBlackEntity, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eventBlackEntity.eventType;
        }
        if ((i & 2) != 0) {
            str2 = eventBlackEntity.eventId;
        }
        if ((i & 4) != 0) {
            str3 = eventBlackEntity.operationBlackList;
        }
        if ((i & 8) != 0) {
            str4 = eventBlackEntity.blackKey;
        }
        return eventBlackEntity.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.eventType;
    }

    public final String component2() {
        return this.eventId;
    }

    public final String component3() {
        return this.operationBlackList;
    }

    public final String component4() {
        return this.blackKey;
    }

    public final EventBlackEntity copy(String str, String str2, String str3, String str4) {
        Intrinsics.checkParameterIsNotNull(str, "eventType");
        Intrinsics.checkParameterIsNotNull(str2, "eventId");
        Intrinsics.checkParameterIsNotNull(str3, "operationBlackList");
        Intrinsics.checkParameterIsNotNull(str4, "blackKey");
        return new EventBlackEntity(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventBlackEntity)) {
            return false;
        }
        EventBlackEntity eventBlackEntity = (EventBlackEntity) obj;
        if (!Intrinsics.areEqual(this.eventType, eventBlackEntity.eventType) || !Intrinsics.areEqual(this.eventId, eventBlackEntity.eventId) || !Intrinsics.areEqual(this.operationBlackList, eventBlackEntity.operationBlackList) || !Intrinsics.areEqual(this.blackKey, eventBlackEntity.blackKey)) {
            return false;
        }
        return true;
    }

    public final String getBlackKey() {
        return this.blackKey;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getOperationBlackList() {
        return this.operationBlackList;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.eventType;
        int i4 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i5 = i * 31;
        String str2 = this.eventId;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.operationBlackList;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i7 = (i6 + i3) * 31;
        String str4 = this.blackKey;
        if (str4 != null) {
            i4 = str4.hashCode();
        }
        return i7 + i4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("EventBlackEntity(eventType=");
        sb.append(this.eventType);
        sb.append(", eventId=");
        sb.append(this.eventId);
        sb.append(", operationBlackList=");
        sb.append(this.operationBlackList);
        sb.append(", blackKey=");
        return vdo.a(sb, this.blackKey, ")");
    }

    public EventBlackEntity(String str, String str2, String str3, String str4) {
        Intrinsics.checkParameterIsNotNull(str, "eventType");
        Intrinsics.checkParameterIsNotNull(str2, "eventId");
        Intrinsics.checkParameterIsNotNull(str3, "operationBlackList");
        Intrinsics.checkParameterIsNotNull(str4, "blackKey");
        this.eventType = str;
        this.eventId = str2;
        this.operationBlackList = str3;
        this.blackKey = str4;
    }

    public /* synthetic */ EventBlackEntity(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }
}
