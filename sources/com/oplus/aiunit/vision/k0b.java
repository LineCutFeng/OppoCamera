package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.goc;

/* compiled from: IncrementTask.java */
/* loaded from: classes9.dex */
public final class k0b extends tnl {
    public static boolean l = true;
    public boolean j = true;
    public Boolean k = null;

    /* compiled from: IncrementTask.java */
    /* loaded from: classes9.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f6111a;
        public int b;
        public int c = Integer.MAX_VALUE;

        public a(int i) {
            this.f6111a = i;
        }

        public final Cursor a() {
            Exception e;
            Cursor cursor;
            int i = this.f6111a;
            Cursor cursor2 = null;
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 3;
                aVar.b = 0;
                aVar.f = zjc.u;
                aVar.g = oml.b(i, this.c);
                aVar.k = "_id DESC";
                aVar.l = String.valueOf(2700);
                aVar.m = new e93();
                cursor = (Cursor) new ebi(aVar).a();
            } catch (Exception e2) {
                e = e2;
            }
            try {
                if (cursor == null) {
                    kg8.K("IncrementTask", "query cursor is null !", null);
                    return null;
                }
                int count = cursor.getCount();
                this.b = count;
                if (count <= 0) {
                    if (bi8.f2380a) {
                        kg8.e("IncrementTask", "query media no data where minId:" + i + " maxId:" + this.c, null);
                    }
                    yfa.a(cursor);
                    return null;
                } else if (!cursor.moveToLast()) {
                    kg8.e("IncrementTask", "query moveToLast fail!", null);
                    yfa.a(cursor);
                    return null;
                } else {
                    this.c = cursor.getInt(0) - 1;
                    cursor.moveToPosition(-1);
                    return cursor;
                }
            } catch (Exception e3) {
                e = e3;
                cursor2 = cursor;
                kg8.o("IncrementTask", "query error:", e);
                return cursor2;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tw1
    public final int a() {
        return 3;
    }

    @Override // com.oplus.aiunit.vision.tw1
    public final int b() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.tw1
    public final void d() {
        super.d();
        l = false;
        kg8.d("IncrementTask", "onEnd");
    }

    @Override // com.oplus.aiunit.vision.tw1
    public final void e() {
        kg8.e("IncrementTask", "execute", null);
        int l2 = l();
        if (l2 == -1) {
            kg8.e("IncrementTask", "onExecute incrementCheck error !", null);
        } else if (this.e.f5707a <= 0) {
            kg8.e("IncrementTask", "onExecute local is empty", null);
            v(1);
        } else {
            StringBuilder sb = new StringBuilder("sIsFirstExecute ");
            sb.append(l);
            sb.append(" count:");
            d3c.a(sb, this.e.d, "IncrementTask", null);
            if (l) {
                if (this.e.d < 500) {
                    if (this.k == null) {
                        this.k = Boolean.valueOf(bq4.b("is_product_light"));
                    }
                    if (!this.k.booleanValue()) {
                        u(false);
                        return;
                    }
                }
                v(this.e.f5707a + 1);
                u(true);
            } else if (l2 == 1) {
                v(this.e.f5707a + 1);
            } else {
                u(false);
            }
        }
    }

    public final void u(boolean z) {
        if (z) {
            try {
                kg8.e("IncrementTask", "executeForceFullTask sleep...", null);
                Thread.sleep(1200);
            } catch (Exception e) {
                kg8.K("IncrementTask", "executeForceFullTask sleep error:", e);
                return;
            }
        }
        tnl b = nj5.b(3, null);
        goc.b bVar = this.b;
        b.b();
        bVar.getClass();
        b.g(this.f10554a, this.c);
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v(int r15) {
        /*
        // Method dump skipped, instructions count: 242
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k0b.v(int):void");
    }
}
