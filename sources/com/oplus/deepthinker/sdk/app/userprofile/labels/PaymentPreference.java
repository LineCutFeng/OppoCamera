package com.oplus.deepthinker.sdk.app.userprofile.labels;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentPreference.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0017\b\b\u0018\u0000 '2\u00020\u0001:\u0001(B?\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0004\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J!\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\u0006HÆ\u0003JI\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00022 \b\u0002\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00042\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R:\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001e\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"¨\u0006)"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/userprofile/labels/PaymentPreference;", "", "", "component1", "", "", "", "component2", "component3", "component4", "generateTime", "payStatInfo", "numOfPaymentDay", "totalDay", "copy", "toString", "hashCode", "other", "", "equals", "J", "getGenerateTime", "()J", "setGenerateTime", "(J)V", "Ljava/util/Map;", "getPayStatInfo", "()Ljava/util/Map;", "setPayStatInfo", "(Ljava/util/Map;)V", "I", "getNumOfPaymentDay", "()I", "setNumOfPaymentDay", "(I)V", "getTotalDay", "setTotalDay", "<init>", "(JLjava/util/Map;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class PaymentPreference {
    private long generateTime;
    private int numOfPaymentDay;
    private Map<String, ? extends Map<String, Integer>> payStatInfo;
    private int totalDay;
    public static final a Companion = new a();
    public static final String PAY_BY_SCAN = "payByScan";
    public static final String PAY_BY_CODE = "payByCode";
    private static final Map<Integer, String> EVENT_TYPE_MAPPING = MapsKt.mapOf(TuplesKt.to(21, PAY_BY_SCAN), TuplesKt.to(22, PAY_BY_CODE));

    /* compiled from: PaymentPreference.kt */
    /* loaded from: classes7.dex */
    public static final class a {
    }

    public PaymentPreference(long j, Map<String, ? extends Map<String, Integer>> map, int i, int i2) {
        Intrinsics.checkNotNullParameter(map, "payStatInfo");
        this.generateTime = j;
        this.payStatInfo = map;
        this.numOfPaymentDay = i;
        this.totalDay = i2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.oplus.deepthinker.sdk.app.userprofile.labels.PaymentPreference */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentPreference copy$default(PaymentPreference paymentPreference, long j, Map map, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = paymentPreference.generateTime;
        }
        if ((i3 & 2) != 0) {
            map = paymentPreference.payStatInfo;
        }
        if ((i3 & 4) != 0) {
            i = paymentPreference.numOfPaymentDay;
        }
        if ((i3 & 8) != 0) {
            i2 = paymentPreference.totalDay;
        }
        return paymentPreference.copy(j, map, i, i2);
    }

    public final long component1() {
        return this.generateTime;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, java.lang.Integer>>, java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Integer>> */
    public final Map<String, Map<String, Integer>> component2() {
        return this.payStatInfo;
    }

    public final int component3() {
        return this.numOfPaymentDay;
    }

    public final int component4() {
        return this.totalDay;
    }

    public final PaymentPreference copy(long j, Map<String, ? extends Map<String, Integer>> map, int i, int i2) {
        Intrinsics.checkNotNullParameter(map, "payStatInfo");
        return new PaymentPreference(j, map, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentPreference)) {
            return false;
        }
        PaymentPreference paymentPreference = (PaymentPreference) obj;
        if (this.generateTime == paymentPreference.generateTime && Intrinsics.areEqual(this.payStatInfo, paymentPreference.payStatInfo) && this.numOfPaymentDay == paymentPreference.numOfPaymentDay && this.totalDay == paymentPreference.totalDay) {
            return true;
        }
        return false;
    }

    public final long getGenerateTime() {
        return this.generateTime;
    }

    public final int getNumOfPaymentDay() {
        return this.numOfPaymentDay;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, java.lang.Integer>>, java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Integer>> */
    public final Map<String, Map<String, Integer>> getPayStatInfo() {
        return this.payStatInfo;
    }

    public final int getTotalDay() {
        return this.totalDay;
    }

    public int hashCode() {
        int hashCode = this.payStatInfo.hashCode();
        return Integer.hashCode(this.totalDay) + l65.a(this.numOfPaymentDay, (hashCode + (Long.hashCode(this.generateTime) * 31)) * 31, 31);
    }

    public final void setGenerateTime(long j) {
        this.generateTime = j;
    }

    public final void setNumOfPaymentDay(int i) {
        this.numOfPaymentDay = i;
    }

    public final void setPayStatInfo(Map<String, ? extends Map<String, Integer>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.payStatInfo = map;
    }

    public final void setTotalDay(int i) {
        this.totalDay = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PaymentPreference(generateTime=");
        sb.append(this.generateTime);
        sb.append(", payStatInfo=");
        sb.append(this.payStatInfo);
        sb.append(", numOfPaymentDay=");
        sb.append(this.numOfPaymentDay);
        sb.append(", totalDay=");
        return kj1.a(sb, this.totalDay, ')');
    }
}
