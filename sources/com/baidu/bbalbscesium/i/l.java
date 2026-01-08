package com.baidu.bbalbscesium.i;

import com.baidu.bbalbscesium.i.i;
import java.lang.reflect.Method;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l extends k {
    public static final int i = 8;
    private b h = new b();

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private Class f502a;
        private Method b;
        private Method c;

        private b() {
            a();
        }

        /* access modifiers changed from: private */
        public Object b() {
            return this.f502a.newInstance();
        }

        /* access modifiers changed from: private */
        public long a(Object obj) {
            try {
                return ((Long) this.c.invoke(obj, new Object[0])).longValue();
            } catch (Exception unused) {
                throw new i.a("");
            }
        }

        private void a() {
            try {
                this.f502a = Class.forName(i.a(h.b()), true, Object.class.getClassLoader());
                String a2 = i.a(h.h());
                Class cls = this.f502a;
                Class cls2 = Integer.TYPE;
                this.b = i.a(cls, a2, new Class[]{byte[].class, cls2, cls2});
                this.c = i.a(this.f502a, i.a(h.c()), null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* access modifiers changed from: private */
        public void a(Object obj, byte[] bArr, int i, int i2) {
            try {
                this.b.invoke(obj, bArr, Integer.valueOf(i), Integer.valueOf(i2));
            } catch (Exception unused) {
                throw new i.a("");
            }
        }
    }

    public l(int i2, int i3) {
        this.f501a = j.d;
        this.b = 4;
        this.c = 32;
        this.d = i2;
        this.e = i3;
    }

    @Override // com.baidu.bbalbscesium.i.k
    public b a(byte[] bArr, int i2, int i3) {
        long j;
        try {
            Object b2 = this.h.b();
            this.h.a(b2, bArr, i2, i3);
            j = this.h.a(b2);
        } catch (Exception unused) {
            j = 4294967295L;
        }
        return b.a(new long[]{j});
    }
}
