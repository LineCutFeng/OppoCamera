package com.oplus.tbluniformeditor.plugins.aieditpicture.bean;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharpenImageResultData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aieditpicture/bean/SharpenImageResultData;", "", "code", "", "specificCode", NotificationCompat.CATEGORY_MESSAGE, "", "(IILjava/lang/String;)V", "getCode", "()I", "getMsg", "()Ljava/lang/String;", "getSpecificCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libaieditpictureplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class SharpenImageResultData {
    private final int code;
    private final String msg;
    private final int specificCode;

    public SharpenImageResultData(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        this.code = i;
        this.specificCode = i2;
        this.msg = str;
    }

    public static /* synthetic */ SharpenImageResultData copy$default(SharpenImageResultData sharpenImageResultData, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = sharpenImageResultData.code;
        }
        if ((i3 & 2) != 0) {
            i2 = sharpenImageResultData.specificCode;
        }
        if ((i3 & 4) != 0) {
            str = sharpenImageResultData.msg;
        }
        return sharpenImageResultData.copy(i, i2, str);
    }

    public final int component1() {
        return this.code;
    }

    public final int component2() {
        return this.specificCode;
    }

    public final String component3() {
        return this.msg;
    }

    public final SharpenImageResultData copy(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        return new SharpenImageResultData(i, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharpenImageResultData)) {
            return false;
        }
        SharpenImageResultData sharpenImageResultData = (SharpenImageResultData) obj;
        if (this.code == sharpenImageResultData.code && this.specificCode == sharpenImageResultData.specificCode && Intrinsics.areEqual(this.msg, sharpenImageResultData.msg)) {
            return true;
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getSpecificCode() {
        return this.specificCode;
    }

    public int hashCode() {
        return this.msg.hashCode() + l65.a(this.specificCode, Integer.hashCode(this.code) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SharpenImageResultData(code=");
        sb.append(this.code);
        sb.append(", specificCode=");
        sb.append(this.specificCode);
        sb.append(", msg=");
        return q15.a(sb, this.msg, ')');
    }
}
