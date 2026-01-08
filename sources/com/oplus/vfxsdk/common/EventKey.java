package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.oca;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.ydo;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zl2;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b2\u00103J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003Jx\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001c\u001a\u00020\fHÖ\u0001J\u0013\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003R\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b%\u0010&R\"\u0010\u0012\u001a\u00020\u00028\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010)R\"\u0010\u0013\u001a\u00020\u00028\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010!\u001a\u0004\b*\u0010#\"\u0004\b+\u0010)R\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b,\u0010&R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010$\u001a\u0004\b-\u0010&R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010$\u001a\u0004\b.\u0010&R\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010/\u001a\u0004\b0\u0010\u000eR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010$\u001a\u0004\b1\u0010&¨\u00064"}, d2 = {"Lcom/oplus/vfxsdk/common/EventKey;", "Lcom/oplus/aiunit/vision/oca;", "", "component1", "", "component2", "component3", "component4", "component5", "component6", "component7", "", "", "component8", "()[Ljava/lang/Integer;", "component9", "time", "type", "value", "cacheValue", "eventType", TrackHelper.KEY_ACTION_NAME, "name", "linkIds", "custom", "copy", "(FLjava/lang/String;FFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Integer;Ljava/lang/String;)Lcom/oplus/vfxsdk/common/EventKey;", "toString", "hashCode", "", "other", "", "equals", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getTime", "()F", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getValue", "setValue", "(F)V", "getCacheValue", "setCacheValue", "getEventType", "getAction", "getName", "[Ljava/lang/Integer;", "getLinkIds", "getCustom", "<init>", "(FLjava/lang/String;FFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Integer;Ljava/lang/String;)V", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class EventKey implements oca {
    private final String action;
    private float cacheValue;
    private final String custom;
    private final String eventType;
    private final Integer[] linkIds;
    private final String name;
    private final float time;
    private final String type;
    private float value;

    public EventKey(float f, String str, float f2, float f3, String str2, String str3, String str4, Integer[] numArr, String str5) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "eventType");
        this.time = f;
        this.type = str;
        this.value = f2;
        this.cacheValue = f3;
        this.eventType = str2;
        this.action = str3;
        this.name = str4;
        this.linkIds = numArr;
        this.custom = str5;
    }

    public final float component1() {
        return this.time;
    }

    public final String component2() {
        return this.type;
    }

    public final float component3() {
        return this.value;
    }

    public final float component4() {
        return this.cacheValue;
    }

    public final String component5() {
        return this.eventType;
    }

    public final String component6() {
        return this.action;
    }

    public final String component7() {
        return this.name;
    }

    public final Integer[] component8() {
        return this.linkIds;
    }

    public final String component9() {
        return this.custom;
    }

    public final EventKey copy(float f, String str, float f2, float f3, String str2, String str3, String str4, Integer[] numArr, String str5) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "eventType");
        return new EventKey(f, str, f2, f3, str2, str3, str4, numArr, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventKey)) {
            return false;
        }
        EventKey eventKey = (EventKey) obj;
        if (Float.compare(this.time, eventKey.time) == 0 && Intrinsics.areEqual(this.type, eventKey.type) && Float.compare(this.value, eventKey.value) == 0 && Float.compare(this.cacheValue, eventKey.cacheValue) == 0 && Intrinsics.areEqual(this.eventType, eventKey.eventType) && Intrinsics.areEqual(this.action, eventKey.action) && Intrinsics.areEqual(this.name, eventKey.name) && Intrinsics.areEqual(this.linkIds, eventKey.linkIds) && Intrinsics.areEqual(this.custom, eventKey.custom)) {
            return true;
        }
        return false;
    }

    public final String getAction() {
        return this.action;
    }

    @Override // com.oplus.aiunit.vision.oca
    public float getCacheValue() {
        return this.cacheValue;
    }

    public final String getCustom() {
        return this.custom;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final Integer[] getLinkIds() {
        return this.linkIds;
    }

    public final String getName() {
        return this.name;
    }

    @Override // com.oplus.aiunit.vision.oca
    public float getTime() {
        return this.time;
    }

    public String getType() {
        return this.type;
    }

    @Override // com.oplus.aiunit.vision.oca
    public float getValue() {
        return this.value;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int b = nl.b(this.eventType, ym4.a(this.cacheValue, ym4.a(this.value, nl.b(this.type, Float.hashCode(this.time) * 31, 31), 31), 31), 31);
        String str = this.action;
        int i4 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i5 = (b + i) * 31;
        String str2 = this.name;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        Integer[] numArr = this.linkIds;
        if (numArr == null) {
            i3 = 0;
        } else {
            i3 = Arrays.hashCode(numArr);
        }
        int i7 = (i6 + i3) * 31;
        String str3 = this.custom;
        if (str3 != null) {
            i4 = str3.hashCode();
        }
        return i7 + i4;
    }

    @Override // com.oplus.aiunit.vision.oca
    public void setCacheValue(float f) {
        this.cacheValue = f;
    }

    @Override // com.oplus.aiunit.vision.oca
    public void setValue(float f) {
        this.value = f;
    }

    public String toString() {
        float f = this.time;
        String str = this.type;
        float f2 = this.value;
        float f3 = this.cacheValue;
        String str2 = this.eventType;
        String str3 = this.action;
        String str4 = this.name;
        String arrays = Arrays.toString(this.linkIds);
        String str5 = this.custom;
        StringBuilder sb = new StringBuilder("EventKey(time=");
        sb.append(f);
        sb.append(", type=");
        sb.append(str);
        sb.append(", value=");
        zl2.a(sb, f2, ", cacheValue=", f3, ", eventType=");
        ydo.a(sb, str2, ", action=", str3, ", name=");
        ydo.a(sb, str4, ", linkIds=", arrays, ", custom=");
        return vdo.a(sb, str5, ")");
    }

    public /* synthetic */ EventKey(float f, String str, float f2, float f3, String str2, String str3, String str4, Integer[] numArr, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, str, f2, f3, str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : numArr, (i & 256) != 0 ? null : str5);
    }
}
