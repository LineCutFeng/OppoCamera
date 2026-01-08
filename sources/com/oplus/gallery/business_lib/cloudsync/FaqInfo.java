package com.oplus.gallery.business_lib.cloudsync;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaqInfo.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB)\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J1\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\t\u0010\r\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000e\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/oplus/gallery/business_lib/cloudsync/FaqInfo;", "Ljava/io/Serializable;", "", "component1", "", "component2", "", "Lcom/oplus/gallery/business_lib/cloudsync/FaqItem;", "component3", "type", "title", "list", "copy", "toString", "hashCode", "", "other", "", "equals", "I", "getType", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Ljava/util/List;", "getList", "()Ljava/util/List;", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FaqInfo implements Serializable {
    public static final a Companion = new a();
    public static final int FAQ_MODULE_ALBUM_SYNC = 1;
    public static final int FAQ_MODULE_NONE = 0;
    public static final int FAQ_MODULE_SHARED_ALBUM = 2;
    public static final int FAQ_SCENCE_NONE = 0;
    public static final int FAQ_SCENCE_SETTINGS = 1;
    private static final long serialVersionUID = 1;
    @SerializedName("list")
    private final List<FaqItem> list;
    @SerializedName("title")
    private final String title;
    @SerializedName("type")
    private final int type;

    /* compiled from: FaqInfo.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    public FaqInfo(int i, String str, List<FaqItem> list) {
        this.type = i;
        this.title = str;
        this.list = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.business_lib.cloudsync.FaqInfo */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FaqInfo copy$default(FaqInfo faqInfo, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = faqInfo.type;
        }
        if ((i2 & 2) != 0) {
            str = faqInfo.title;
        }
        if ((i2 & 4) != 0) {
            list = faqInfo.list;
        }
        return faqInfo.copy(i, str, list);
    }

    public final int component1() {
        return this.type;
    }

    public final String component2() {
        return this.title;
    }

    public final List<FaqItem> component3() {
        return this.list;
    }

    public final FaqInfo copy(int i, String str, List<FaqItem> list) {
        return new FaqInfo(i, str, list);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaqInfo)) {
            return false;
        }
        FaqInfo faqInfo = (FaqInfo) obj;
        if (this.type == faqInfo.type && Intrinsics.areEqual(this.title, faqInfo.title) && Intrinsics.areEqual(this.list, faqInfo.list)) {
            return true;
        }
        return false;
    }

    public final List<FaqItem> getList() {
        return this.list;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.type) * 31;
        String str = this.title;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        List<FaqItem> list = this.list;
        if (list != null) {
            i2 = list.hashCode();
        }
        return i3 + i2;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("FaqInfo(type=");
        sb.append(this.type);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", list=");
        return irl.a(sb, this.list, ')');
    }
}
