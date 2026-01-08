package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiStatus;
import com.oplusos.vfxsdk.doodleengine.Paint;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIGraffitiUiBean.kt */
/* loaded from: classes10.dex */
public final class be {

    /* renamed from: a  reason: collision with root package name */
    public AIGraffitiBeanId f2326a;
    public final ArrayList<Paint> b;
    public final boolean c;
    public Bitmap d;
    public int e;
    public int f;
    public boolean g;
    public ere h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public final boolean l;
    public AIGraffitiStatus m;
    public final Bitmap n;
    public final int o;
    public final int p;

    public be() {
        this(null, false, null, null, false, null, false, null, 0, 65535);
    }

    public final void a(AIGraffitiBeanId aIGraffitiBeanId) {
        Intrinsics.checkNotNullParameter(aIGraffitiBeanId, "<set-?>");
        this.f2326a = aIGraffitiBeanId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be)) {
            return false;
        }
        be beVar = (be) obj;
        if (this.f2326a == beVar.f2326a && Intrinsics.areEqual(this.b, beVar.b) && this.c == beVar.c && Intrinsics.areEqual(this.d, beVar.d) && this.e == beVar.e && this.f == beVar.f && this.g == beVar.g && Intrinsics.areEqual(this.h, beVar.h) && this.i == beVar.i && this.j == beVar.j && Intrinsics.areEqual(this.k, beVar.k) && this.l == beVar.l && this.m == beVar.m && Intrinsics.areEqual(this.n, beVar.n) && this.o == beVar.o && this.p == beVar.p) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int a2 = rd5.a(this.c, (this.b.hashCode() + (this.f2326a.hashCode() * 31)) * 31, 31);
        Bitmap bitmap = this.d;
        int i4 = 0;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int a3 = rd5.a(this.g, l65.a(this.f, l65.a(this.e, (a2 + i) * 31, 31), 31), 31);
        ere ere = this.h;
        if (ere == null) {
            i2 = 0;
        } else {
            i2 = ere.hashCode();
        }
        int a4 = rd5.a(this.j, rd5.a(this.i, (a3 + i2) * 31, 31), 31);
        Bitmap bitmap2 = this.k;
        if (bitmap2 == null) {
            i3 = 0;
        } else {
            i3 = bitmap2.hashCode();
        }
        int hashCode = (this.m.hashCode() + rd5.a(this.l, (a4 + i3) * 31, 31)) * 31;
        Bitmap bitmap3 = this.n;
        if (bitmap3 != null) {
            i4 = bitmap3.hashCode();
        }
        return Integer.hashCode(this.p) + l65.a(this.o, (hashCode + i4) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AIGraffitiUiBean(id=");
        sb.append(this.f2326a);
        sb.append(", paintList=");
        sb.append(this.b);
        sb.append(", isAnimateUpdated=");
        sb.append(this.c);
        sb.append(", originBitmap=");
        sb.append(this.d);
        sb.append(", originBitmapWidth=");
        sb.append(this.e);
        sb.append(", originBitmapHeight=");
        sb.append(this.f);
        sb.append(", shouldRefreshPaintView=");
        sb.append(this.g);
        sb.append(", paintViewScale=");
        sb.append(this.h);
        sb.append(", isFirstConfigChanged=");
        sb.append(this.i);
        sb.append(", isConfigChanged=");
        sb.append(this.j);
        sb.append(", doodleCanvasBitmap=");
        sb.append(this.k);
        sb.append(", hasModified=");
        sb.append(this.l);
        sb.append(", status=");
        sb.append(this.m);
        sb.append(", optimizedBitmap=");
        sb.append(this.n);
        sb.append(", errorCode=");
        sb.append(this.o);
        sb.append(", refuseType=");
        return kj1.a(sb, this.p, ')');
    }

    public be(AIGraffitiBeanId aIGraffitiBeanId, boolean z, Bitmap bitmap, ere ere, boolean z2, Bitmap bitmap2, boolean z3, AIGraffitiStatus aIGraffitiStatus, int i, int i2) {
        aIGraffitiBeanId = (i2 & 1) != 0 ? AIGraffitiBeanId.NONE : aIGraffitiBeanId;
        ArrayList<Paint> arrayList = (i2 & 2) != 0 ? new ArrayList<>() : null;
        z = (i2 & 4) != 0 ? false : z;
        bitmap = (i2 & 8) != 0 ? null : bitmap;
        ere = (i2 & 128) != 0 ? null : ere;
        z2 = (i2 & 256) != 0 ? false : z2;
        bitmap2 = (i2 & 1024) != 0 ? null : bitmap2;
        z3 = (i2 & 2048) != 0 ? false : z3;
        aIGraffitiStatus = (i2 & 4096) != 0 ? AIGraffitiStatus.STATUS_IDLE : aIGraffitiStatus;
        i = (i2 & 16384) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(aIGraffitiBeanId, "id");
        Intrinsics.checkNotNullParameter(arrayList, "paintList");
        Intrinsics.checkNotNullParameter(aIGraffitiStatus, "status");
        this.f2326a = aIGraffitiBeanId;
        this.b = arrayList;
        this.c = z;
        this.d = bitmap;
        this.e = 0;
        this.f = 0;
        this.g = false;
        this.h = ere;
        this.i = z2;
        this.j = false;
        this.k = bitmap2;
        this.l = z3;
        this.m = aIGraffitiStatus;
        this.n = null;
        this.o = i;
        this.p = 0;
    }
}
