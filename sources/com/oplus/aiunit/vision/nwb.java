package com.oplus.aiunit.vision;

import android.content.Context;
import android.icu.util.Calendar;
import com.oplus.aiunit.vision.jwb;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.zbm;
import java.lang.ref.WeakReference;

/* compiled from: LocalMediaExpandParseLoader.java */
/* loaded from: classes9.dex */
public final class nwb implements zbm.a, vd8 {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<a> f7808a;
    public final Context b;
    public final qlc c;

    /* compiled from: LocalMediaExpandParseLoader.java */
    /* loaded from: classes9.dex */
    public interface a {
        void a(double d, double d2);
    }

    public nwb(Context context, qwb qwb, yic yic) {
        this.f7808a = new WeakReference<>(yic);
        this.c = qwb;
        this.b = context;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:49:0x0129 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01cc  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0245  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x025e A[RETURN] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.r0m.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.oplus.aiunit.vision.r0m.c r13) {
        /*
        // Method dump skipped, instructions count: 607
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nwb.a(com.oplus.aiunit.vision.r0m$c):java.lang.Object");
    }

    public final long b() {
        long q = this.c.q();
        uam.k kVar = uam.f10726a;
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(q);
        instance.set(11, 0);
        instance.set(12, 0);
        instance.set(13, 0);
        instance.set(14, 0);
        return instance.getTimeInMillis();
    }

    @Override // com.oplus.aiunit.vision.vd8
    public final void c(qd8 qd8) {
        a aVar = this.f7808a.get();
        Object obj = qd8.get();
        if (aVar != null && (obj instanceof jwb.a)) {
            jwb.a aVar2 = (jwb.a) obj;
            aVar.a(aVar2.i, aVar2.j);
        }
    }
}
