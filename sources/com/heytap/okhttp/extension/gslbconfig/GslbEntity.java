package com.heytap.okhttp.extension.gslbconfig;

import com.baidu.mapauto.auth.net.a;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.nearx.cloudconfig.anotation.FieldIndex;
import com.oplus.aiunit.vision.eeb;
import com.oplus.aiunit.vision.vdo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GslbEntity.kt */
@eeb
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/okhttp/extension/gslbconfig/GslbEntity;", "", "", MapBundleKey.MapObjKey.OBJ_URL, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "gslbValue", a.b, "c", "(Ljava/lang/String;)V", "okhttp4_extension_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class GslbEntity {
    @FieldIndex(index = 1)
    private final String url = "";
    @FieldIndex(index = 2)
    private String gslbValue = "";

    public GslbEntity() {
        Intrinsics.checkNotNullParameter("", MapBundleKey.MapObjKey.OBJ_URL);
        Intrinsics.checkNotNullParameter("", "gslbValue");
    }

    public final String a() {
        return this.gslbValue;
    }

    public final String b() {
        return this.url;
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gslbValue = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GslbEntity)) {
            return false;
        }
        GslbEntity gslbEntity = (GslbEntity) obj;
        if (!Intrinsics.areEqual(this.url, gslbEntity.url) || !Intrinsics.areEqual(this.gslbValue, gslbEntity.gslbValue)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        String str = this.url;
        int i2 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.gslbValue;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GslbEntity(url=");
        sb.append(this.url);
        sb.append(", gslbValue=");
        return vdo.a(sb, this.gslbValue, ")");
    }
}
