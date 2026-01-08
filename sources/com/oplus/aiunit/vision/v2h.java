package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoViewDataSet.kt */
/* loaded from: classes7.dex */
public final class v2h {

    /* renamed from: a  reason: collision with root package name */
    public final z55<PhotoItemViewData> f11076a;

    public v2h(z55<PhotoItemViewData> z55) {
        Intrinsics.checkNotNullParameter(z55, "snapshot");
        this.f11076a = z55;
    }

    public final PhotoItemViewData a(int i) {
        return this.f11076a.a(i);
    }

    public final PhotoItemViewData b(String str) {
        Integer num;
        String str2;
        Intrinsics.checkNotNullParameter(str, "id");
        z55<PhotoItemViewData> z55 = this.f11076a;
        Iterator<Integer> it = z55.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                num = null;
                break;
            }
            num = it.next();
            PhotoItemViewData a2 = z55.a(num.intValue());
            if (a2 != null) {
                str2 = a2.c;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, str)) {
                break;
            }
        }
        Integer num2 = num;
        if (num2 != null) {
            return z55.a(num2.intValue());
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof v2h) && Intrinsics.areEqual(this.f11076a, ((v2h) obj).f11076a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f11076a.hashCode();
    }

    public final String toString() {
        return "PhotoViewDataSet(snapshot=" + this.f11076a + ')';
    }
}
