package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.FaceFrameState;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIBestTakeState.kt */
/* loaded from: classes10.dex */
public final class wn7 {

    /* renamed from: a  reason: collision with root package name */
    public final long f11778a;
    public final int b;
    public final Rect c;
    public final Size d;
    public FaceFrameState e;
    public String f;
    public boolean g;
    public final List<gn7> h;

    public wn7() {
        throw null;
    }

    public wn7(long j, int i, Rect rect, Size size, FaceFrameState faceFrameState, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(rect, "faceRect");
        Intrinsics.checkNotNullParameter(size, "previewSize");
        Intrinsics.checkNotNullParameter(faceFrameState, "frameState");
        Intrinsics.checkNotNullParameter(arrayList, "faceContentList");
        this.f11778a = j;
        this.b = i;
        this.c = rect;
        this.d = size;
        this.e = faceFrameState;
        this.f = null;
        this.g = false;
        this.h = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wn7)) {
            return false;
        }
        wn7 wn7 = (wn7) obj;
        if (this.f11778a == wn7.f11778a && this.b == wn7.b && Intrinsics.areEqual(this.c, wn7.c) && Intrinsics.areEqual(this.d, wn7.d) && this.e == wn7.e && Intrinsics.areEqual(this.f, wn7.f) && this.g == wn7.g && Intrinsics.areEqual(this.h, wn7.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = vm2.a(this.c, l65.a(this.b, Long.hashCode(this.f11778a) * 31, 31), 31);
        int hashCode = (this.e.hashCode() + ((this.d.hashCode() + a2) * 31)) * 31;
        String str = this.f;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return this.h.hashCode() + rd5.a(this.g, (hashCode + i) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FaceFrame(faceID=");
        sb.append(this.f11778a);
        sb.append(", groupId=");
        sb.append(this.b);
        sb.append(", faceRect=");
        sb.append(this.c);
        sb.append(", previewSize=");
        sb.append(this.d);
        sb.append(", frameState=");
        sb.append(this.e);
        sb.append(", replaceFaceKey=");
        sb.append(this.f);
        sb.append(", isSelected=");
        sb.append(this.g);
        sb.append(", faceContentList=");
        return irl.a(sb, this.h, ')');
    }
}
