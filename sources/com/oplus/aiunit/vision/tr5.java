package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleBeanId;
import com.oplusos.vfxsdk.doodleengine.Paint;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DoodleUiBean.kt */
/* loaded from: classes10.dex */
public final class tr5 {

    /* renamed from: a  reason: collision with root package name */
    public DoodleBeanId f10481a;
    public final ArrayList<Paint> b;
    public final boolean c;
    public Bitmap d;
    public int e;
    public int f;
    public boolean g;
    public dre h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public final boolean l;

    public tr5() {
        this(null, false, null, false, null, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
    }

    public final void a(DoodleBeanId doodleBeanId) {
        Intrinsics.checkNotNullParameter(doodleBeanId, "<set-?>");
        this.f10481a = doodleBeanId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tr5)) {
            return false;
        }
        tr5 tr5 = (tr5) obj;
        if (this.f10481a == tr5.f10481a && Intrinsics.areEqual(this.b, tr5.b) && this.c == tr5.c && Intrinsics.areEqual(this.d, tr5.d) && this.e == tr5.e && this.f == tr5.f && this.g == tr5.g && Intrinsics.areEqual(this.h, tr5.h) && this.i == tr5.i && this.j == tr5.j && Intrinsics.areEqual(this.k, tr5.k) && this.l == tr5.l) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int a2 = rd5.a(this.c, (this.b.hashCode() + (this.f10481a.hashCode() * 31)) * 31, 31);
        Bitmap bitmap = this.d;
        int i3 = 0;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int a3 = rd5.a(this.g, l65.a(this.f, l65.a(this.e, (a2 + i) * 31, 31), 31), 31);
        dre dre = this.h;
        if (dre == null) {
            i2 = 0;
        } else {
            i2 = dre.hashCode();
        }
        int a4 = rd5.a(this.j, rd5.a(this.i, (a3 + i2) * 31, 31), 31);
        Bitmap bitmap2 = this.k;
        if (bitmap2 != null) {
            i3 = bitmap2.hashCode();
        }
        return Boolean.hashCode(this.l) + ((a4 + i3) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DoodleUIBean(id=");
        sb.append(this.f10481a);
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
        return lg2.c(sb, this.l, ')');
    }

    public tr5(DoodleBeanId doodleBeanId, ArrayList<Paint> arrayList, boolean z, Bitmap bitmap, int i, int i2, boolean z2, dre dre, boolean z3, boolean z4, Bitmap bitmap2, boolean z5) {
        Intrinsics.checkNotNullParameter(doodleBeanId, "id");
        Intrinsics.checkNotNullParameter(arrayList, "paintList");
        this.f10481a = doodleBeanId;
        this.b = arrayList;
        this.c = z;
        this.d = bitmap;
        this.e = i;
        this.f = i2;
        this.g = z2;
        this.h = dre;
        this.i = z3;
        this.j = z4;
        this.k = bitmap2;
        this.l = z5;
    }

    public /* synthetic */ tr5(DoodleBeanId doodleBeanId, boolean z, dre dre, boolean z2, Bitmap bitmap, boolean z3, int i) {
        this((i & 1) != 0 ? DoodleBeanId.NONE : doodleBeanId, (i & 2) != 0 ? new ArrayList() : null, (i & 4) != 0 ? false : z, null, 0, 0, false, (i & 128) != 0 ? null : dre, (i & 256) != 0 ? false : z2, false, (i & 1024) != 0 ? null : bitmap, (i & 2048) != 0 ? false : z3);
    }
}
