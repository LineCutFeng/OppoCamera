package com.oplus.gallery.pictureeditorpage.base.processor.beauty;

import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.sz1;
import com.oplus.aiunit.vision.yyl;
import java.util.Map;

/* compiled from: BeautyJob.java */
/* loaded from: classes10.dex */
public final class b implements re8.a<yyl> {

    /* renamed from: a  reason: collision with root package name */
    public final a f15321a;
    public final sz1 b;
    public final yyl c;
    public final BeautyEntry d;
    public final Map<BeautyEntry, Integer> e;

    public b(a aVar, sz1 sz1, yyl yyl, BeautyEntry beautyEntry, Map<BeautyEntry, Integer> map) {
        this.f15321a = aVar;
        this.b = sz1;
        this.c = yyl;
        this.d = beautyEntry;
        this.e = map;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        sz1 sz1;
        boolean z;
        a aVar = this.f15321a;
        if (aVar == null || !aVar.b || (sz1 = this.b) == null) {
            return false;
        }
        synchronized (sz1) {
            if (sz1.e == 1) {
                z = true;
            } else {
                z = false;
            }
        }
        if (!z || this.c == null || this.d == null) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(28:37|(1:39)(3:40|(4:43|(3:165|45|167)(3:163|46|168)|166|41)|164)|47|(2:149|49)|54|153|55|(3:147|57|(10:59|60|(1:62)|63|130|131|(1:133)|140|(0)|(0)(0)))|66|155|67|68|161|69|70|159|71|72|(1:74)|75|(1:99)(3:100|(1:102)(1:112)|113)|(1:115)(1:116)|117|131|(0)|140|(0)|(0)(0)) */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01de, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01df, code lost:
        r7 = r9;
        r8 = 36160;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01e6, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01e7, code lost:
        r7 = r9;
        r8 = 36160;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01ee, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01ef, code lost:
        r7 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01f5, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01f6, code lost:
        r7 = r9;
        r23 = r5;
        r26 = r10;
        r27 = "BeautyEngine";
        r4 = r0;
        r24 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0202, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0203, code lost:
        r7 = r9;
        r26 = r10;
        r27 = "BeautyEngine";
        r4 = r0;
        r5 = r5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0253  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0293  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0297  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x02cd  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0330  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0351  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0356  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0359  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0237  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0250  */
    @Override // com.oplus.aiunit.vision.re8.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(com.oplus.aiunit.vision.re8.c r29) {
        /*
        // Method dump skipped, instructions count: 880
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.base.processor.beauty.b.b(com.oplus.aiunit.vision.re8$c):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        return false;
    }
}
