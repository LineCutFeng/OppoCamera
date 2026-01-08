package com.oplus.camera.groupphoto.aigcface;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: AIGCFaceOutParams.java */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public int f13232a;
    public float b;
    public int c;
    public int d;
    public final C0616a[] e = new C0616a[30];
    public final b[] f = new b[30];
    public ByteBuffer g;

    /* compiled from: AIGCFaceOutParams.java */
    /* renamed from: com.oplus.camera.groupphoto.aigcface.a$a  reason: collision with other inner class name */
    /* loaded from: classes7.dex */
    public class C0616a {

        /* renamed from: a  reason: collision with root package name */
        public int f13233a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public float j;
        public int k;
    }

    /* compiled from: AIGCFaceOutParams.java */
    /* loaded from: classes7.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public byte[] f13234a = new byte[0];
        public byte[] b = new byte[0];
    }

    public a() {
        for (int i = 0; i < 30; i++) {
            this.e[i] = new C0616a();
            this.f[i] = new b();
        }
    }

    public final void a(byte[] bArr) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        this.g = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
        this.f13232a = this.g.getInt();
        this.b = this.g.getFloat();
        this.c = this.g.getInt();
        this.d = this.g.getInt();
        for (int i = 0; i < 30; i++) {
            C0616a[] aVarArr = this.e;
            aVarArr[i].f13233a = this.g.getInt();
            aVarArr[i].b = this.g.getInt();
            aVarArr[i].c = this.g.getInt();
            aVarArr[i].d = this.g.getInt();
            aVarArr[i].e = this.g.getInt();
            aVarArr[i].f = this.g.getInt();
            aVarArr[i].g = this.g.getInt();
            aVarArr[i].h = this.g.getInt();
            aVarArr[i].i = this.g.getInt();
            aVarArr[i].j = this.g.getFloat();
            aVarArr[i].k = this.g.getInt();
        }
    }

    public final void b(byte[] bArr) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        this.g = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
        this.g.putInt(this.f13232a);
        this.g.putFloat(this.b);
        this.g.putInt(this.c);
        this.g.putInt(this.d);
        for (int i = 0; i < 30; i++) {
            ByteBuffer byteBuffer = this.g;
            C0616a[] aVarArr = this.e;
            byteBuffer.putInt(aVarArr[i].f13233a);
            this.g.putInt(aVarArr[i].b);
            this.g.putInt(aVarArr[i].c);
            this.g.putInt(aVarArr[i].d);
            this.g.putInt(aVarArr[i].e);
            this.g.putInt(aVarArr[i].f);
            this.g.putInt(aVarArr[i].g);
            this.g.putInt(aVarArr[i].h);
            this.g.putInt(aVarArr[i].i);
            this.g.putFloat(aVarArr[i].j);
            this.g.putInt(aVarArr[i].k);
        }
    }
}
