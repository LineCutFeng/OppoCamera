package com.oplus.gallery.questionnaire.data.entity;

import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatePosition.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/OperatePosition;", "", "appId", "", "num", "sort", "", "strategyNum", "(Ljava/lang/String;Ljava/lang/String;II)V", "getAppId", "()Ljava/lang/String;", "getNum", "getSort", "()I", "getStrategyNum", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OperatePosition {
    private final String appId;
    private final String num;
    private final int sort;
    private final int strategyNum;

    public OperatePosition(String str, String str2, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "num");
        this.appId = str;
        this.num = str2;
        this.sort = i;
        this.strategyNum = i2;
    }

    public static /* synthetic */ OperatePosition copy$default(OperatePosition operatePosition, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = operatePosition.appId;
        }
        if ((i3 & 2) != 0) {
            str2 = operatePosition.num;
        }
        if ((i3 & 4) != 0) {
            i = operatePosition.sort;
        }
        if ((i3 & 8) != 0) {
            i2 = operatePosition.strategyNum;
        }
        return operatePosition.copy(str, str2, i, i2);
    }

    public final String component1() {
        return this.appId;
    }

    public final String component2() {
        return this.num;
    }

    public final int component3() {
        return this.sort;
    }

    public final int component4() {
        return this.strategyNum;
    }

    public final OperatePosition copy(String str, String str2, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "num");
        return new OperatePosition(str, str2, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OperatePosition)) {
            return false;
        }
        OperatePosition operatePosition = (OperatePosition) obj;
        if (Intrinsics.areEqual(this.appId, operatePosition.appId) && Intrinsics.areEqual(this.num, operatePosition.num) && this.sort == operatePosition.sort && this.strategyNum == operatePosition.strategyNum) {
            return true;
        }
        return false;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getNum() {
        return this.num;
    }

    public final int getSort() {
        return this.sort;
    }

    public final int getStrategyNum() {
        return this.strategyNum;
    }

    public int hashCode() {
        return Integer.hashCode(this.strategyNum) + l65.a(this.sort, nl.b(this.num, this.appId.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OperatePosition(appId=");
        sb.append(this.appId);
        sb.append(", num=");
        sb.append(this.num);
        sb.append(", sort=");
        sb.append(this.sort);
        sb.append(", strategyNum=");
        return kj1.a(sb, this.strategyNum, ')');
    }
}
