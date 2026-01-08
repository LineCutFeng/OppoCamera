package com.oplus.aiunit.vision;

import android.graphics.Path;
import com.oplus.aiunit.vision.s9n;
import java.util.ArrayList;

/* compiled from: CompoundTrimPathContent.java */
/* loaded from: classes7.dex */
public final class po4 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f8588a = new ArrayList();

    public final void a(Path path) {
        ArrayList arrayList = this.f8588a;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                o1n o1n = (o1n) arrayList.get(size);
                s9n.a aVar = s9n.f9815a;
                if (o1n != null && !o1n.f7872a) {
                    s9n.a(path, o1n.d.l() / 100.0f, o1n.e.l() / 100.0f, o1n.f.l() / 360.0f);
                }
            } else {
                return;
            }
        }
    }
}
