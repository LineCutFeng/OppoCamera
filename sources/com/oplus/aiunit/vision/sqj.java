package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SegmentResult.kt */
@SourceDebugExtension({"SMAP\nSegmentResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentResult.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/SegmentResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n1549#2:87\n1620#2,3:88\n*S KotlinDebug\n*F\n+ 1 SegmentResult.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/SegmentResult\n*L\n35#1:87\n35#1:88,3\n*E\n"})
/* loaded from: classes10.dex */
public final class sqj {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f10041a;
    public final byte[] b;
    public final zqj c;

    public sqj(Bitmap bitmap, byte[] bArr, zqj zqj) {
        Intrinsics.checkNotNullParameter(bitmap, "mask");
        Intrinsics.checkNotNullParameter(bArr, "maskArray");
        Intrinsics.checkNotNullParameter(zqj, "maskMetaData");
        this.f10041a = bitmap;
        this.b = bArr;
        this.c = zqj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sqj)) {
            return false;
        }
        sqj sqj = (sqj) obj;
        if (Intrinsics.areEqual(this.f10041a, sqj.f10041a) && Intrinsics.areEqual(this.b, sqj.b) && Intrinsics.areEqual(this.c, sqj.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.b);
        return this.c.hashCode() + ((hashCode + (this.f10041a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SegmentResult(mask=");
        sb.append(this.f10041a);
        sb.append(", maskArray=");
        tb.b(this.b, sb, ", maskMetaData=");
        sb.append(this.c);
        sb.append(')');
        return sb.toString();
    }
}
