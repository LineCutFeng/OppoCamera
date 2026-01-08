package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetType;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PickedBindingData.kt */
@SourceDebugExtension({"SMAP\nPickedBindingData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedBindingData.kt\ncom/oplus/gallery/albumsetpage/picked/PickedBindingData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1864#2,3:74\n*S KotlinDebug\n*F\n+ 1 PickedBindingData.kt\ncom/oplus/gallery/albumsetpage/picked/PickedBindingData\n*L\n55#1:74,3\n*E\n"})
/* loaded from: classes8.dex */
public final class j4h implements f2a {

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f5746a;
    public final PickedAlbumSetType b;
    public ax1 c;
    public final List<qw4> d;

    public j4h() {
        this(null, null, 15);
    }

    public final boolean a(List<qw4> list) {
        boolean z;
        Integer num;
        Integer num2;
        int i;
        qw4 qw4;
        boolean z2;
        List<qw4> list2 = this.d;
        List<qw4> list3 = list2;
        if (list3 == null || list3.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            List<qw4> list4 = list;
            if (list4 == null || list4.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return false;
            }
        }
        if (list2 != null) {
            num = Integer.valueOf(list2.size());
        } else {
            num = null;
        }
        if (list != null) {
            num2 = Integer.valueOf(list.size());
        } else {
            num2 = null;
        }
        if (!Intrinsics.areEqual(num, num2)) {
            return true;
        }
        if (list != null) {
            i = list.size();
        } else {
            i = 0;
        }
        if (list2 != null) {
            int i2 = 0;
            for (Object obj : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                qw4 qw42 = (qw4) obj;
                if (i > i2) {
                    if (list != null) {
                        qw4 = list.get(i2);
                    } else {
                        qw4 = null;
                    }
                    if (!Intrinsics.areEqual(qw4, qw42)) {
                        return true;
                    }
                }
                i2 = i3;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j4h)) {
            return false;
        }
        j4h j4h = (j4h) obj;
        if (!Intrinsics.areEqual(this.f5746a, j4h.f5746a) || this.b != j4h.b || a(j4h.d)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.f2a
    public final Bitmap getAdjustBitmap() {
        ax1 ax1 = this.c;
        if (ax1 != null) {
            return ax1.f;
        }
        return null;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        CharSequence charSequence = this.f5746a;
        if (charSequence != null) {
            i = charSequence.hashCode();
        } else {
            i = 0;
        }
        int i5 = i * 31;
        PickedAlbumSetType pickedAlbumSetType = this.b;
        if (pickedAlbumSetType != null) {
            i2 = pickedAlbumSetType.hashCode();
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        ax1 ax1 = this.c;
        if (ax1 != null) {
            i3 = ax1.hashCode();
        } else {
            i3 = 0;
        }
        int i7 = (i6 + i3) * 31;
        List<qw4> list = this.d;
        if (list != null) {
            i4 = list.hashCode();
        }
        return i7 + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PickedBindingData(title=");
        sb.append((Object) this.f5746a);
        sb.append(", pickedAlbumType=");
        sb.append(this.b);
        sb.append(", thumbnail=");
        sb.append(this.c);
        sb.append(", covers=");
        return irl.a(sb, this.d, ')');
    }

    public j4h(CharSequence charSequence, PickedAlbumSetType pickedAlbumSetType, ax1 ax1, List<qw4> list) {
        this.f5746a = charSequence;
        this.b = pickedAlbumSetType;
        this.c = ax1;
        this.d = list;
    }

    public /* synthetic */ j4h(String str, PickedAlbumSetType pickedAlbumSetType, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : pickedAlbumSetType, null, null);
    }
}
