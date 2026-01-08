package com.oplus.aiunit.vision;

import com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IGroupPhotoAbility.kt */
@SourceDebugExtension({"SMAP\nIGroupPhotoAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IGroupPhotoAbility.kt\ncom/oplus/gallery/framework/abilities/groupphoto/GenBestFaceResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,896:1\n1855#2,2:897\n*S KotlinDebug\n*F\n+ 1 IGroupPhotoAbility.kt\ncom/oplus/gallery/framework/abilities/groupphoto/GenBestFaceResult\n*L\n877#1:897,2\n*E\n"})
/* loaded from: classes9.dex */
public final class uu8 implements zh8 {

    /* renamed from: a  reason: collision with root package name */
    public final List<GroupPhotoBestFace> f10985a;
    public final long b;
    public final long c;
    public final int d;

    public uu8(int i, List list, long j, long j2) {
        Intrinsics.checkNotNullParameter(list, "resultList");
        this.f10985a = list;
        this.b = j;
        this.c = j2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uu8)) {
            return false;
        }
        uu8 uu8 = (uu8) obj;
        if (Intrinsics.areEqual(this.f10985a, uu8.f10985a) && this.b == uu8.b && this.c == uu8.c && this.d == uu8.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + u8b.a(this.c, u8b.a(this.b, this.f10985a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GenBestFaceResult(resultList=");
        sb.append(this.f10985a);
        sb.append(", fixedTime=");
        sb.append(this.b);
        sb.append(", eyeDetectionTime=");
        sb.append(this.c);
        sb.append(", validClosedFaceNumber=");
        return kj1.a(sb, this.d, ')');
    }

    public /* synthetic */ uu8(List list) {
        this(0, list, 0, 0);
    }
}
