package com.oplus.aiunit.vision.result.picture;

import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ObjectInfo.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ObjectInfo;", "", "objectId", "", "box", "Lcom/oplus/aiunit/vision/result/picture/BoxInfo;", "type", "(ILcom/oplus/aiunit/vision/result/picture/BoxInfo;I)V", "getBox", "()Lcom/oplus/aiunit/vision/result/picture/BoxInfo;", "getObjectId", "()I", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ObjectInfo {

    /* renamed from: a  reason: collision with root package name */
    public final int f9429a;
    public final BoxInfo b;
    public final int c;

    public ObjectInfo(int i, BoxInfo boxInfo, int i2) {
        Intrinsics.checkNotNullParameter(boxInfo, "box");
        this.f9429a = i;
        this.b = boxInfo;
        this.c = i2;
    }

    public static /* synthetic */ ObjectInfo copy$default(ObjectInfo objectInfo, int i, BoxInfo boxInfo, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = objectInfo.f9429a;
        }
        if ((i3 & 2) != 0) {
            boxInfo = objectInfo.b;
        }
        if ((i3 & 4) != 0) {
            i2 = objectInfo.c;
        }
        return objectInfo.copy(i, boxInfo, i2);
    }

    public final int component1() {
        return this.f9429a;
    }

    public final BoxInfo component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final ObjectInfo copy(int i, BoxInfo boxInfo, int i2) {
        Intrinsics.checkNotNullParameter(boxInfo, "box");
        return new ObjectInfo(i, boxInfo, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObjectInfo)) {
            return false;
        }
        ObjectInfo objectInfo = (ObjectInfo) obj;
        if (this.f9429a == objectInfo.f9429a && Intrinsics.areEqual(this.b, objectInfo.b) && this.c == objectInfo.c) {
            return true;
        }
        return false;
    }

    public final BoxInfo getBox() {
        return this.b;
    }

    public final int getObjectId() {
        return this.f9429a;
    }

    public final int getType() {
        return this.c;
    }

    public int hashCode() {
        int hashCode = this.b.hashCode();
        return Integer.hashCode(this.c) + ((hashCode + (Integer.hashCode(this.f9429a) * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ObjectInfo(");
        sb.append(this.f9429a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        return kj1.a(sb, this.c, ')');
    }
}
