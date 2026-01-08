package com.oplus.aiunit.vision;

import com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager;

/* compiled from: FaceProcessParameter.java */
/* loaded from: classes11.dex */
public final class lo7 extends kt1 {
    public int[] c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;

    /* compiled from: FaceProcessParameter.java */
    /* loaded from: classes11.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6853a;

        static {
            int[] iArr = new int[FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType.values().length];
            f6853a = iArr;
            try {
                iArr[FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType.NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6853a[FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType.CLASSICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public final int a() {
        return this.d;
    }

    public final int[] b() {
        return this.c;
    }

    public final int c() {
        return this.j;
    }

    public final int d() {
        return this.k;
    }

    public final int e() {
        return this.e;
    }

    public final int f() {
        return this.f;
    }

    public final int g() {
        return this.i;
    }

    public final int h() {
        return this.g;
    }

    public final int i() {
        return this.h;
    }
}
