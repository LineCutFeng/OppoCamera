package com.oplus.aiunit.eraser.client;

import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.xr4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LivePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject {

    /* renamed from: a  reason: collision with root package name */
    public String f1657a;
    public int b;
    public String c;
    public int d;

    public LivePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject(String str, int i, String str2, int i2) {
        this.f1657a = str;
        this.b = i;
        this.c = str2;
        this.d = i2;
    }

    public static /* synthetic */ LivePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject copy$default(LivePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject livePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject, String str, int i, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = livePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject.f1657a;
        }
        if ((i3 & 2) != 0) {
            i = livePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject.b;
        }
        if ((i3 & 4) != 0) {
            str2 = livePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject.c;
        }
        if ((i3 & 8) != 0) {
            i2 = livePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject.d;
        }
        return livePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject.copy(str, i, str2, i2);
    }

    public final String component1() {
        return this.f1657a;
    }

    public final int component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    public final LivePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject copy(String str, int i, String str2, int i2) {
        return new LivePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject(str, i, str2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LivePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject)) {
            return false;
        }
        LivePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject livePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject = (LivePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject) obj;
        if (Intrinsics.areEqual(this.f1657a, livePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject.f1657a) && this.b == livePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject.b && Intrinsics.areEqual(this.c, livePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject.c) && this.d == livePhotoEliminationClient$handlelivePhotoEliminationResult$1$DataObject.d) {
            return true;
        }
        return false;
    }

    public final String getContents() {
        return this.f1657a;
    }

    public final int getEstimatedTime() {
        return this.d;
    }

    public final int getImgType() {
        return this.b;
    }

    public final String getReqId() {
        return this.c;
    }

    public int hashCode() {
        int i;
        String str = this.f1657a;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a2 = l65.a(this.b, i * 31, 31);
        String str2 = this.c;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return Integer.hashCode(this.d) + ((a2 + i2) * 31);
    }

    public final void setContents(String str) {
        this.f1657a = str;
    }

    public final void setEstimatedTime(int i) {
        this.d = i;
    }

    public final void setImgType(int i) {
        this.b = i;
    }

    public final void setReqId(String str) {
        this.c = str;
    }

    public String toString() {
        String str = this.f1657a;
        int i = this.b;
        String str2 = this.c;
        int i2 = this.d;
        StringBuilder b = xr4.b("DataObject(contents=", str, ", imgType=", i, ", reqId=");
        b.append(str2);
        b.append(", estimatedTime=");
        b.append(i2);
        b.append(")");
        return b.toString();
    }
}
