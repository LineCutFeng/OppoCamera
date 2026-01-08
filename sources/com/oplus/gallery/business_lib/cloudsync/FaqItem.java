package com.oplus.gallery.business_lib.cloudsync;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.q15;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaqItem.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB#\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0003J+\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0004HÖ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/oplus/gallery/business_lib/cloudsync/FaqItem;", "Ljava/io/Serializable;", "", "component1", "", "component2", "component3", "order", "title", TypedValues.AttributesType.S_TARGET, "copy", "toString", "hashCode", "", "other", "", "equals", "I", "getOrder", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTarget", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FaqItem implements Serializable {
    public static final a Companion = new a();
    private static final long serialVersionUID = 1;
    @SerializedName("order")
    private final int order;
    @SerializedName(TypedValues.AttributesType.S_TARGET)
    private final String target;
    @SerializedName("title")
    private final String title;

    /* compiled from: FaqItem.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    public FaqItem(int i, String str, String str2) {
        this.order = i;
        this.title = str;
        this.target = str2;
    }

    public static /* synthetic */ FaqItem copy$default(FaqItem faqItem, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = faqItem.order;
        }
        if ((i2 & 2) != 0) {
            str = faqItem.title;
        }
        if ((i2 & 4) != 0) {
            str2 = faqItem.target;
        }
        return faqItem.copy(i, str, str2);
    }

    public final int component1() {
        return this.order;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.target;
    }

    public final FaqItem copy(int i, String str, String str2) {
        return new FaqItem(i, str, str2);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaqItem)) {
            return false;
        }
        FaqItem faqItem = (FaqItem) obj;
        if (this.order == faqItem.order && Intrinsics.areEqual(this.title, faqItem.title) && Intrinsics.areEqual(this.target, faqItem.target)) {
            return true;
        }
        return false;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getTarget() {
        return this.target;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.order) * 31;
        String str = this.title;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        String str2 = this.target;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("FaqItem(order=");
        sb.append(this.order);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", target=");
        return q15.a(sb, this.target, ')');
    }
}
