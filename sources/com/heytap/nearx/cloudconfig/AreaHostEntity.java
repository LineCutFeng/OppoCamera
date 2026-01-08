package com.heytap.nearx.cloudconfig;

import com.heytap.nearx.cloudconfig.anotation.FieldIndex;
import com.oplus.aiunit.vision.cic;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AreaHostEntity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B1\b\u0016\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/AreaHostEntity;", "", AreaHostServiceKt.COUNTRY_CODE, "", "host", "area", "state", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", TriggerEvent.NOTIFICATION_TAG, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getArea", "()Ljava/lang/String;", "getCountryCode", "getHost", "getState", "()I", "setState", "(I)V", "getTag", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "cloudconfig-area_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class AreaHostEntity {
    @FieldIndex(index = 3)
    private final String area;
    @FieldIndex(index = 2)
    private final String countryCode;
    @FieldIndex(index = 1)
    private final String host;
    private int state;
    @FieldIndex(index = 4)
    private final String tag;

    public AreaHostEntity() {
        this(null, null, null, null, 0, 31, null);
    }

    public static /* synthetic */ AreaHostEntity copy$default(AreaHostEntity areaHostEntity, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = areaHostEntity.countryCode;
        }
        if ((i2 & 2) != 0) {
            str2 = areaHostEntity.host;
        }
        if ((i2 & 4) != 0) {
            str3 = areaHostEntity.area;
        }
        if ((i2 & 8) != 0) {
            str4 = areaHostEntity.tag;
        }
        if ((i2 & 16) != 0) {
            i = areaHostEntity.state;
        }
        return areaHostEntity.copy(str, str2, str3, str4, i);
    }

    public final String component1() {
        return this.countryCode;
    }

    public final String component2() {
        return this.host;
    }

    public final String component3() {
        return this.area;
    }

    public final String component4() {
        return this.tag;
    }

    public final int component5() {
        return this.state;
    }

    public final AreaHostEntity copy(String str, String str2, String str3, String str4, int i) {
        Intrinsics.checkParameterIsNotNull(str2, "host");
        Intrinsics.checkParameterIsNotNull(str3, "area");
        Intrinsics.checkParameterIsNotNull(str4, TriggerEvent.NOTIFICATION_TAG);
        return new AreaHostEntity(str, str2, str3, str4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AreaHostEntity)) {
            return false;
        }
        AreaHostEntity areaHostEntity = (AreaHostEntity) obj;
        if (!Intrinsics.areEqual(this.countryCode, areaHostEntity.countryCode) || !Intrinsics.areEqual(this.host, areaHostEntity.host) || !Intrinsics.areEqual(this.area, areaHostEntity.area) || !Intrinsics.areEqual(this.tag, areaHostEntity.tag) || this.state != areaHostEntity.state) {
            return false;
        }
        return true;
    }

    public final String getArea() {
        return this.area;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getState() {
        return this.state;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.countryCode;
        int i4 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i5 = i * 31;
        String str2 = this.host;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.area;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i7 = (i6 + i3) * 31;
        String str4 = this.tag;
        if (str4 != null) {
            i4 = str4.hashCode();
        }
        return ((i7 + i4) * 31) + this.state;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AreaHostEntity(countryCode=");
        sb.append(this.countryCode);
        sb.append(", host=");
        sb.append(this.host);
        sb.append(", area=");
        sb.append(this.area);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(", state=");
        return cic.a(sb, this.state, ")");
    }

    public AreaHostEntity(String str, String str2, String str3, String str4, int i) {
        Intrinsics.checkParameterIsNotNull(str2, "host");
        Intrinsics.checkParameterIsNotNull(str3, "area");
        Intrinsics.checkParameterIsNotNull(str4, TriggerEvent.NOTIFICATION_TAG);
        this.countryCode = str;
        this.host = str2;
        this.area = str3;
        this.tag = str4;
        this.state = i;
    }

    public /* synthetic */ AreaHostEntity(String str, String str2, String str3, String str4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? 0 : i);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AreaHostEntity(String str, String str2, String str3, int i) {
        this(str, str2, str3, "", i);
        Intrinsics.checkParameterIsNotNull(str2, "host");
        Intrinsics.checkParameterIsNotNull(str3, "area");
    }

    public /* synthetic */ AreaHostEntity(String str, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? 0 : i);
    }
}
