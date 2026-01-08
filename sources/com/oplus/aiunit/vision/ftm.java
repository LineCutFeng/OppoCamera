package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.transform.MirrorOrientation;
import com.oplus.gallery.photoeditor.editingvvm.transform.Ratio;
import com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation;
import com.oplus.gallery.photoeditor.editingvvm.transform.TransformBeanId;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformUiBean.kt */
@SourceDebugExtension({"SMAP\nTransformUiBean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformUiBean.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformUIBean\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n22#2:147\n350#3,7:148\n1#4:155\n*S KotlinDebug\n*F\n+ 1 TransformUiBean.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformUIBean\n*L\n36#1:147\n77#1:148,7\n*E\n"})
/* loaded from: classes10.dex */
public final class ftm {

    /* renamed from: a  reason: collision with root package name */
    public TransformBeanId f4278a;
    public int b;
    public ArrayMap<Integer, gqm> c;
    public List<? extends sl6> d;
    public MirrorOrientation e;
    public RotateOrientation f;
    public final int g;
    public final boolean h;
    public Ratio i;
    public final int j;
    public final boolean k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public boolean o;

    public ftm() {
        this(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
    }

    public final gqm a() {
        gqm gqm = this.c.get(Integer.valueOf(this.b));
        if (gqm == null) {
            return new gqm(0, 0, 0, 0, 63);
        }
        return gqm;
    }

    public final int b(int i) {
        boolean z;
        int i2 = 0;
        for (sl6 sl6 : this.d) {
            if (sl6.getViewId() == i) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public final int c(int i, boolean z) {
        gqm gqm;
        int i2;
        int i3 = R$id.picture3d_editor_id_calibration;
        if (i == i3) {
            gqm gqm2 = this.c.get(Integer.valueOf(i3));
            if (gqm2 == null) {
                return 0;
            }
            if (!z || gqm2.f) {
                i2 = gqm2.e;
            } else {
                i2 = -gqm2.e;
            }
        } else {
            int i4 = R$id.picture3d_editor_id_calibration_horizontal;
            gqm gqm3 = null;
            boolean z2 = true;
            if (i == i4) {
                gqm gqm4 = this.c.get(Integer.valueOf(i4));
                if (gqm4 == null) {
                    return 0;
                }
                if (z && !gqm4.f) {
                    z2 = false;
                }
                if (z2) {
                    gqm3 = gqm4;
                }
                if (gqm3 == null) {
                    return 0;
                }
                int i5 = gqm3.e;
                if (!this.e.isHorizontalMirror()) {
                    return i5;
                }
                i2 = -i5;
            } else {
                int i6 = R$id.picture3d_editor_id_calibration_vertical;
                if (i != i6 || (gqm = this.c.get(Integer.valueOf(i6))) == null) {
                    return 0;
                }
                if (z && !gqm.f) {
                    z2 = false;
                }
                if (z2) {
                    gqm3 = gqm;
                }
                if (gqm3 != null) {
                    return gqm3.e;
                }
                return 0;
            }
        }
        return i2;
    }

    public final void d(TransformBeanId transformBeanId) {
        Intrinsics.checkNotNullParameter(transformBeanId, "<set-?>");
        this.f4278a = transformBeanId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ftm)) {
            return false;
        }
        ftm ftm = (ftm) obj;
        if (ftm.e.isHorizontalMirror() == this.e.isHorizontalMirror() && ftm.f.getAngle() == this.f.getAngle()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.b, this.f4278a.hashCode() * 31, 31);
        int a3 = ra3.a(this.d, (this.c.hashCode() + a2) * 31, 31);
        int hashCode = this.f.hashCode();
        int a4 = rd5.a(this.h, l65.a(this.g, (hashCode + ((this.e.hashCode() + a3) * 31)) * 31, 31), 31);
        return Boolean.hashCode(this.o) + rd5.a(this.n, rd5.a(this.m, l65.a(this.l, rd5.a(this.k, l65.a(this.j, (((this.i.hashCode() + a4) * 31) + 0) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformUIBean(id=");
        sb.append(this.f4278a);
        sb.append(", viewId=");
        sb.append(this.b);
        sb.append(", configMap=");
        sb.append(this.c);
        sb.append(", menuData=");
        sb.append(this.d);
        sb.append(", mirrorOrientation=");
        sb.append(this.e);
        sb.append(", rotateOrientation=");
        sb.append(this.f);
        sb.append(", ruleRotateAngle=");
        sb.append(this.g);
        sb.append(", ruleRotateAngleSwitch=");
        sb.append(this.h);
        sb.append(", ratio=");
        sb.append(this.i);
        sb.append(", extraProcessResult=null, horizontalTilt=");
        sb.append(this.j);
        sb.append(", horizontalTiltSwitch=");
        sb.append(this.k);
        sb.append(", verticalTilt=");
        sb.append(this.l);
        sb.append(", verticalTiltSwitch=");
        sb.append(this.m);
        sb.append(", autoTiltSwitch=");
        sb.append(this.n);
        sb.append(", isFromUser=");
        return lg2.c(sb, this.o, ')');
    }

    public ftm(TransformBeanId transformBeanId, int i, ArrayMap arrayMap, List list, MirrorOrientation mirrorOrientation, RotateOrientation rotateOrientation, int i2, boolean z, Ratio ratio, int i3, boolean z2, int i4, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(transformBeanId, "id");
        Intrinsics.checkNotNullParameter(arrayMap, "configMap");
        Intrinsics.checkNotNullParameter(list, "menuData");
        Intrinsics.checkNotNullParameter(mirrorOrientation, "mirrorOrientation");
        Intrinsics.checkNotNullParameter(rotateOrientation, "rotateOrientation");
        Intrinsics.checkNotNullParameter(ratio, MapBundleKey.OfflineMapKey.OFFLINE_RATION);
        this.f4278a = transformBeanId;
        this.b = i;
        this.c = arrayMap;
        this.d = list;
        this.e = mirrorOrientation;
        this.f = rotateOrientation;
        this.g = i2;
        this.h = z;
        this.i = ratio;
        this.j = i3;
        this.k = z2;
        this.l = i4;
        this.m = z3;
        this.n = z4;
        this.o = z5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ftm(com.oplus.gallery.photoeditor.editingvvm.transform.TransformBeanId r19, com.oplus.gallery.photoeditor.editingvvm.transform.MirrorOrientation r20, com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation r21, int r22, boolean r23, com.oplus.gallery.photoeditor.editingvvm.transform.Ratio r24, int r25, boolean r26, int r27, boolean r28, boolean r29, boolean r30, int r31) {
        /*
        // Method dump skipped, instructions count: 172
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ftm.<init>(com.oplus.gallery.photoeditor.editingvvm.transform.TransformBeanId, com.oplus.gallery.photoeditor.editingvvm.transform.MirrorOrientation, com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation, int, boolean, com.oplus.gallery.photoeditor.editingvvm.transform.Ratio, int, boolean, int, boolean, boolean, boolean, int):void");
    }
}
