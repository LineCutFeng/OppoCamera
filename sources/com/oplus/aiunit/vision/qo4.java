package com.oplus.aiunit.vision;

import android.graphics.Path;
import com.oplus.aiunit.vision.q9n;
import java.util.ArrayList;

/* compiled from: CompoundTrimPathContent.java */
/* loaded from: classes.dex */
public final class qo4 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f9082a = new ArrayList();

    public final void a(Path path) {
        ArrayList arrayList = this.f9082a;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                p1n p1n = (p1n) arrayList.get(size);
                q9n.a aVar = q9n.f8881a;
                if (p1n != null && !p1n.f8316a) {
                    q9n.a(path, p1n.d.l() / 100.0f, p1n.e.l() / 100.0f, p1n.f.l() / 360.0f);
                }
            } else {
                return;
            }
        }
    }
}
