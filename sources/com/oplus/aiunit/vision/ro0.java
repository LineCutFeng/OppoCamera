package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.gallery.basebiz.R$string;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* compiled from: AllAlbumDataHelper.java */
/* loaded from: classes8.dex */
public final class ro0 {
    public static ArrayList a(int i, boolean z, boolean z2) {
        long currentTimeMillis = System.currentTimeMillis();
        String string = zt4.f13129a.getString(R$string.common_set_label_local_albums);
        Bundle bundle = new Bundle();
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
            }
        }
        int i3 = i2 | 16;
        if (z) {
            i3 |= 8;
        }
        if (z2) {
            i3 |= 32;
        }
        bundle.putInt(RequestParamConstant.RSP_KEY_MODE, i3 | 32768);
        bundle.putString("model_name", string);
        xce xce = (xce) y45.d(bundle, "/Local/OpenAllAlbumSet");
        no0 no0 = new no0();
        xce.registerContentChangedListener(no0);
        xce.reload();
        while (xce.isLoading()) {
            if (System.currentTimeMillis() - currentTimeMillis > 3000) {
                return null;
            }
            try {
                Thread.sleep(10);
            } catch (InterruptedException unused) {
            }
        }
        xce.reload();
        xce.unregisterContentChangedListener(no0);
        ArrayList arrayList = new ArrayList(xce.getItems(0, xce.getCount()));
        kg8.c("AllAlbumDataHelper", 3, new Function0(currentTimeMillis, xce) { // from class: com.oplus.aiunit.vision.oo0

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ long f8134a;
            public final /* synthetic */ xce b;

            {
                this.f8134a = r1;
                this.b = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StringBuilder sb = new StringBuilder("getAllAlbums cost:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - this.f8134a);
                sb.append(", count=");
                sb.append(this.b.getCount());
                return sb.toString();
            }
        });
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0074 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList b() {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 3
            r2 = 1
            r3 = 0
            java.util.ArrayList r4 = a(r1, r2, r3)
            java.lang.String r5 = "AllAlbumDataHelper"
            if (r4 != 0) goto L_0x0019
            com.oplus.aiunit.vision.po0 r2 = new com.oplus.aiunit.vision.po0
            r2.<init>(r3)
            com.oplus.aiunit.vision.kg8.c(r5, r1, r2)
            return r0
        L_0x0019:
            int r6 = r4.size()
            if (r6 != 0) goto L_0x0028
            com.oplus.aiunit.vision.qo0 r2 = new com.oplus.aiunit.vision.qo0
            r2.<init>()
            com.oplus.aiunit.vision.kg8.c(r5, r1, r2)
            return r0
        L_0x0028:
            r1 = r3
        L_0x0029:
            if (r1 >= r6) goto L_0x0077
            java.lang.Object r5 = r4.get(r1)
            com.oplus.aiunit.vision.wmc r5 = (com.oplus.aiunit.vision.wmc) r5
            java.util.List r7 = r5.s()
            if (r7 == 0) goto L_0x0074
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L_0x003e
            goto L_0x0074
        L_0x003e:
            java.lang.Object r7 = r7.get(r3)
            com.oplus.aiunit.vision.qlc r7 = (com.oplus.aiunit.vision.qlc) r7
            if (r7 != 0) goto L_0x0047
            goto L_0x0074
        L_0x0047:
            java.lang.String r7 = r7.w()
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 == 0) goto L_0x0052
            goto L_0x006d
        L_0x0052:
            java.lang.String r8 = com.oplus.gallery.foundation.util.storage.OplusEnvironment.e()
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 != 0) goto L_0x0061
            boolean r8 = r7.startsWith(r8)
            goto L_0x0062
        L_0x0061:
            r8 = r3
        L_0x0062:
            if (r8 != 0) goto L_0x006d
            boolean r7 = com.oplus.gallery.standard_lib.file.utils.a.D(r7)
            if (r7 == 0) goto L_0x006b
            goto L_0x006d
        L_0x006b:
            r7 = r3
            goto L_0x006e
        L_0x006d:
            r7 = r2
        L_0x006e:
            if (r7 == 0) goto L_0x0071
            goto L_0x0074
        L_0x0071:
            r0.add(r5)
        L_0x0074:
            int r1 = r1 + 1
            goto L_0x0029
        L_0x0077:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ro0.b():java.util.ArrayList");
    }
}
