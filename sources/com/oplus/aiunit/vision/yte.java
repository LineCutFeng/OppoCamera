package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PasserbyInfo.kt */
@SourceDebugExtension({"SMAP\nPasserbyInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasserbyInfo.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/engine/ai/PasserbyInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,111:1\n766#2:112\n857#2,2:113\n1549#2:115\n1620#2,3:116\n1963#2,14:119\n257#3,6:133\n344#3,3:139\n*S KotlinDebug\n*F\n+ 1 PasserbyInfo.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/engine/ai/PasserbyInfo\n*L\n44#1:112\n44#1:113,2\n52#1:115\n52#1:116,3\n60#1:119,14\n104#1:133,6\n104#1:139,3\n*E\n"})
/* loaded from: classes10.dex */
public final class yte {

    /* renamed from: a  reason: collision with root package name */
    public final List<vkb> f12711a;
    public final Bitmap b;
    public final byte[] c;

    public yte(List<vkb> list, Bitmap bitmap, byte[] bArr) {
        Intrinsics.checkNotNullParameter(list, "layerInfoList");
        Intrinsics.checkNotNullParameter(bitmap, "mask");
        Intrinsics.checkNotNullParameter(bArr, "maskArray");
        this.f12711a = list;
        this.b = bitmap;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yte)) {
            return false;
        }
        yte yte = (yte) obj;
        if (Intrinsics.areEqual(this.f12711a, yte.f12711a) && Intrinsics.areEqual(this.b, yte.b) && Intrinsics.areEqual(this.c, yte.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + mi.a(this.b, this.f12711a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "PasserbyInfo(layerInfoList=" + this.f12711a + ", mask=" + this.b + ", maskArray=" + Arrays.toString(this.c) + ')';
    }
}
