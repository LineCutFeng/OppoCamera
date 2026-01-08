package com.oplus.aiunit.meowai.result;

import android.util.ArrayMap;
import com.baidu.mapauto.auth.net.a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0004J\u001e\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ2\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00022\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0004\"\u0004\b\u0017\u0010\u0018R0\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/meowai/result/ImageOnDeviceOps;", "", "", "toString", "()Ljava/lang/String;", "component1", "Landroid/util/ArrayMap;", "component2", "()Landroid/util/ArrayMap;", "opsName", "extraParam", "copy", "(Ljava/lang/String;Landroid/util/ArrayMap;)Lcom/oplus/aiunit/meowai/result/ImageOnDeviceOps;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", a.b, "Ljava/lang/String;", "getOpsName", "setOpsName", "(Ljava/lang/String;)V", "b", "Landroid/util/ArrayMap;", "getExtraParam", "setExtraParam", "(Landroid/util/ArrayMap;)V", "<init>", "(Ljava/lang/String;Landroid/util/ArrayMap;)V", "Detector_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nImageOnDeviceOps.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageOnDeviceOps.kt\ncom/oplus/aiunit/meowai/result/ImageOnDeviceOps\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,14:1\n215#2,2:15\n*S KotlinDebug\n*F\n+ 1 ImageOnDeviceOps.kt\ncom/oplus/aiunit/meowai/result/ImageOnDeviceOps\n*L\n9#1:15,2\n*E\n"})
/* loaded from: classes7.dex */
public final class ImageOnDeviceOps {

    /* renamed from: a  reason: collision with root package name */
    public String f1723a;
    public ArrayMap b;

    public ImageOnDeviceOps(String str, ArrayMap<String, String> arrayMap) {
        Intrinsics.checkNotNullParameter(str, "opsName");
        this.f1723a = str;
        this.b = arrayMap;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.meowai.result.ImageOnDeviceOps */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageOnDeviceOps copy$default(ImageOnDeviceOps imageOnDeviceOps, String str, ArrayMap arrayMap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imageOnDeviceOps.f1723a;
        }
        if ((i & 2) != 0) {
            arrayMap = imageOnDeviceOps.b;
        }
        return imageOnDeviceOps.copy(str, arrayMap);
    }

    public final String component1() {
        return this.f1723a;
    }

    public final ArrayMap<String, String> component2() {
        return this.b;
    }

    public final ImageOnDeviceOps copy(String str, ArrayMap<String, String> arrayMap) {
        Intrinsics.checkNotNullParameter(str, "opsName");
        return new ImageOnDeviceOps(str, arrayMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageOnDeviceOps)) {
            return false;
        }
        ImageOnDeviceOps imageOnDeviceOps = (ImageOnDeviceOps) obj;
        if (Intrinsics.areEqual(this.f1723a, imageOnDeviceOps.f1723a) && Intrinsics.areEqual(this.b, imageOnDeviceOps.b)) {
            return true;
        }
        return false;
    }

    public final ArrayMap<String, String> getExtraParam() {
        return this.b;
    }

    public final String getOpsName() {
        return this.f1723a;
    }

    public int hashCode() {
        int i;
        int hashCode = this.f1723a.hashCode() * 31;
        ArrayMap arrayMap = this.b;
        if (arrayMap == null) {
            i = 0;
        } else {
            i = arrayMap.hashCode();
        }
        return hashCode + i;
    }

    public final void setExtraParam(ArrayMap<String, String> arrayMap) {
        this.b = arrayMap;
    }

    public final void setOpsName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f1723a = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("opsName: " + this.f1723a + ", extra:");
        ArrayMap arrayMap = this.b;
        if (arrayMap != null) {
            for (Map.Entry entry : arrayMap.entrySet()) {
                stringBuffer.append(((String) entry.getKey()) + " = " + ((String) entry.getValue()) + ' ');
            }
        }
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer2, "ss.toString()");
        return stringBuffer2;
    }

    public /* synthetic */ ImageOnDeviceOps(String str, ArrayMap arrayMap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : arrayMap);
    }
}
