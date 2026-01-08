package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.u8b;
import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryActivityResponse.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u001b\b\b\u0018\u0000 .2\u00020\u0001:\u0001/BE\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b,\u0010-J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003JM\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\tHÆ\u0001J\t\u0010\u0012\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0013\u001a\u00020\tHÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\"\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u00060"}, d2 = {"Lcom/oplus/sharealbum/bean/ActivityItem;", "", "", "component1", "component2", "component3", "component4", "", "component5", "", "component6", "albumIds", "activityType", "operator", NotificationCompat.CATEGORY_MESSAGE, IndexProtocol.INFO_CREATE_TIME, "readMark", "copy", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getAlbumIds", "()Ljava/lang/String;", "setAlbumIds", "(Ljava/lang/String;)V", "getActivityType", "setActivityType", "getOperator", "setOperator", "getMsg", "setMsg", "J", "getCreateTime", "()J", "setCreateTime", "(J)V", "I", "getReadMark", "()I", "setReadMark", "(I)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V", "Companion", com.baidu.mapauto.auth.net.a.b, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ActivityItem {
    public static final a Companion = new a();
    public static final String TYPE_ACCEPT_INVITE = "0013";
    public static final String TYPE_ACTIVE_EXIT = "0015";
    public static final String TYPE_ADD_CONTENT = "0032";
    public static final String TYPE_CHANGE_ATTR = "0023";
    public static final String TYPE_CREATE_ATLAS = "0021";
    public static final String TYPE_DELETE_CONTENT = "0033";
    public static final String TYPE_DISMISS_ATLAS = "0022";
    public static final String TYPE_INVITE_MEMBER = "0011";
    public static final String TYPE_REFUSE_INVITE = "0014";
    public static final String TYPE_TICK_MEMBER = "0012";
    public static final String TYPE_WX_SHARE = "0016";
    private String activityType;
    @SerializedName("atlasIds")
    private String albumIds;
    private long createTime;
    private String msg;
    private String operator;
    private int readMark;

    /* compiled from: QueryActivityResponse.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    public ActivityItem(String str, String str2, String str3, String str4, long j, int i) {
        this.albumIds = str;
        this.activityType = str2;
        this.operator = str3;
        this.msg = str4;
        this.createTime = j;
        this.readMark = i;
    }

    public static /* synthetic */ ActivityItem copy$default(ActivityItem activityItem, String str, String str2, String str3, String str4, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = activityItem.albumIds;
        }
        if ((i2 & 2) != 0) {
            str2 = activityItem.activityType;
        }
        if ((i2 & 4) != 0) {
            str3 = activityItem.operator;
        }
        if ((i2 & 8) != 0) {
            str4 = activityItem.msg;
        }
        if ((i2 & 16) != 0) {
            j = activityItem.createTime;
        }
        if ((i2 & 32) != 0) {
            i = activityItem.readMark;
        }
        return activityItem.copy(str, str2, str3, str4, j, i);
    }

    public final String component1() {
        return this.albumIds;
    }

    public final String component2() {
        return this.activityType;
    }

    public final String component3() {
        return this.operator;
    }

    public final String component4() {
        return this.msg;
    }

    public final long component5() {
        return this.createTime;
    }

    public final int component6() {
        return this.readMark;
    }

    public final ActivityItem copy(String str, String str2, String str3, String str4, long j, int i) {
        return new ActivityItem(str, str2, str3, str4, j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityItem)) {
            return false;
        }
        ActivityItem activityItem = (ActivityItem) obj;
        if (Intrinsics.areEqual(this.albumIds, activityItem.albumIds) && Intrinsics.areEqual(this.activityType, activityItem.activityType) && Intrinsics.areEqual(this.operator, activityItem.operator) && Intrinsics.areEqual(this.msg, activityItem.msg) && this.createTime == activityItem.createTime && this.readMark == activityItem.readMark) {
            return true;
        }
        return false;
    }

    public final String getActivityType() {
        return this.activityType;
    }

    public final String getAlbumIds() {
        return this.albumIds;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getOperator() {
        return this.operator;
    }

    public final int getReadMark() {
        return this.readMark;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.albumIds;
        int i4 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i5 = i * 31;
        String str2 = this.activityType;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.operator;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        String str4 = this.msg;
        if (str4 != null) {
            i4 = str4.hashCode();
        }
        return Integer.hashCode(this.readMark) + u8b.a(this.createTime, (i7 + i4) * 31, 31);
    }

    public final void setActivityType(String str) {
        this.activityType = str;
    }

    public final void setAlbumIds(String str) {
        this.albumIds = str;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setOperator(String str) {
        this.operator = str;
    }

    public final void setReadMark(int i) {
        this.readMark = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ActivityItem(albumIds=");
        sb.append(this.albumIds);
        sb.append(", activityType=");
        sb.append(this.activityType);
        sb.append(", operator=");
        sb.append(this.operator);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", createTime=");
        sb.append(this.createTime);
        sb.append(", readMark=");
        return kj1.a(sb, this.readMark, ')');
    }

    public /* synthetic */ ActivityItem(String str, String str2, String str3, String str4, long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? 0 : j, (i2 & 32) != 0 ? 0 : i);
    }
}
