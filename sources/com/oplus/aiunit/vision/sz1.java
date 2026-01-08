package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.arcsoft.livebroadcast.ArcSpotlightBeautyProccess;
import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import com.oplus.dmp.sdk.index.IndexProtocol;

/* compiled from: BeautyFacePreProcessEngine.java */
/* loaded from: classes10.dex */
public final class sz1 implements caa {
    public ArcSpotlightOffscreen b;
    public boolean c = false;
    public boolean d = false;
    public int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final ArcSpotlightBeautyProccess f10150a = new ArcSpotlightBeautyProccess();

    public static byte[] d(Bitmap bitmap) {
        long currentTimeMillis = System.currentTimeMillis();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        byte[] bArr = new byte[i * 4];
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < height; i2++) {
            for (int i3 = 0; i3 < width; i3++) {
                int i4 = (i2 * width) + i3;
                int i5 = i4 * 4;
                int i6 = iArr[i4];
                bArr[i5 + 0] = (byte) Color.red(i6);
                bArr[i5 + 1] = (byte) Color.green(i6);
                bArr[i5 + 2] = (byte) Color.blue(i6);
                bArr[i5 + 3] = (byte) Color.alpha(i6);
            }
        }
        StringBuilder sb = new StringBuilder("getBytes, time: ");
        kg8 kg8 = kg8.f6299a;
        xn.c(currentTimeMillis, sb, "BeautyFacePreProcessEngine", null);
        return bArr;
    }

    public static String e(int i) {
        if (i == 32768) {
            return "Spotlight engine verify package name failed";
        }
        if (i == 32770) {
            return "No face";
        }
        switch (i) {
            case 0:
                return "No error";
            case 1:
                return IndexProtocol.ERROR_MSG_UNKNOWN;
            case 2:
                return "Input invalid parameters";
            case 3:
                return "Unsupported processing";
            case 4:
                return "No enough memory";
            case 5:
                return "Bad state";
            case 6:
                return "Not found necessary file";
            case 7:
                return "Spotlight engine is time expired";
            default:
                return onb.a("Excepted error (code: ", i, ")");
        }
    }

    @Override // com.oplus.aiunit.vision.caa
    public final synchronized boolean a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.caa
    public final int b(Bitmap bitmap) {
        int i;
        synchronized (this) {
            try {
                int i2 = this.e;
                if (i2 == 4) {
                    kg8.e("BeautyFacePreProcessEngine", "detectFace, had release!", null);
                    return 2;
                } else if (i2 != 1) {
                    kg8.e("BeautyFacePreProcessEngine", "detectFace, had initialize error!", null);
                    return 1;
                } else {
                    this.d = true;
                    if (bitmap.isRecycled()) {
                        kg8.e("BeautyFacePreProcessEngine", "detectFace, param is error!", null);
                        return 1;
                    } else if (bitmap.getWidth() < 50 || bitmap.getHeight() < 50) {
                        kg8.l("BeautyFacePreProcessEngine", 3, "detectFace, bitmap is not meet", null);
                        return 1;
                    } else {
                        long currentTimeMillis = System.currentTimeMillis();
                        try {
                            ArcSpotlightOffscreen arcSpotlightOffscreen = new ArcSpotlightOffscreen(bitmap.getWidth(), bitmap.getHeight(), ArcSpotlightOffscreen.ASVL_PAF_RGB32_R8G8B8A8, d(bitmap));
                            this.b = arcSpotlightOffscreen;
                            i = this.f10150a.process(arcSpotlightOffscreen, true, false);
                        } catch (Exception e) {
                            kg8.M("BeautyFacePreProcessEngine", e);
                            i = 0;
                        }
                        synchronized (this) {
                            try {
                                this.d = false;
                                if (this.e == 3) {
                                    g();
                                }
                                StringBuilder sb = new StringBuilder("detectFace, state: ");
                                sb.append(i);
                                sb.append(", time: ");
                                kg8 kg8 = kg8.f6299a;
                                sb.append(System.currentTimeMillis() - currentTimeMillis);
                                kg8.e("BeautyFacePreProcessEngine", sb.toString(), null);
                                if (i == 0) {
                                    synchronized (this) {
                                        this.c = true;
                                    }
                                    return 0;
                                }
                                kg8.K("BeautyFacePreProcessEngine", "detectFace, state: " + e(i), null);
                                synchronized (this) {
                                    this.c = false;
                                }
                                return 1;
                            } finally {
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.caa
    public final synchronized boolean c() {
        int i = this.e;
        boolean z = false;
        if (i != 0) {
            if (i == 1) {
                z = true;
            }
            return z;
        }
        this.e = 2;
        try {
            if (this.f10150a.initialize() == 0) {
                this.e = 1;
            }
        } catch (Exception e) {
            kg8.M("BeautyFacePreProcessEngine", e);
        }
        kg8.e("BeautyFacePreProcessEngine", "initEngine: " + this.e, null);
        if (this.e == 1) {
            z = true;
        }
        return z;
    }

    public final void f() {
        int i;
        synchronized (this) {
            try {
                if (this.c) {
                    int i2 = this.e;
                    if (i2 == 4) {
                        kg8.e("BeautyFacePreProcessEngine", "recoverFace, had release!", null);
                    } else if (i2 != 1) {
                        kg8.e("BeautyFacePreProcessEngine", "recoverFace, had initialize error!", null);
                    } else {
                        this.d = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        try {
                            i = this.f10150a.process(this.b, false, false);
                        } catch (Exception e) {
                            kg8.M("BeautyFacePreProcessEngine", e);
                            i = 0;
                        }
                        synchronized (this) {
                            this.d = false;
                            if (this.e == 3) {
                                g();
                            }
                        }
                        if (i != 0) {
                            StringBuilder sb = new StringBuilder("recoverFace, state: ");
                            sb.append(e(i));
                            sb.append(", time: ");
                            kg8 kg8 = kg8.f6299a;
                            sb.append(System.currentTimeMillis() - currentTimeMillis);
                            kg8.K("BeautyFacePreProcessEngine", sb.toString(), null);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void g() {
        kg8.d("BeautyFacePreProcessEngine", "releaseInternal");
        try {
            this.f10150a.uninitialize();
            this.e = 4;
        } catch (Exception e) {
            kg8.M("BeautyFacePreProcessEngine", e);
        }
    }

    @Override // com.oplus.aiunit.vision.caa
    public final synchronized void release() {
        int i = this.e;
        if (!(i == 0 || i == 4)) {
            kg8.e("BeautyFacePreProcessEngine", "release", null);
            if (this.d) {
                this.e = 3;
            } else {
                g();
            }
        }
    }
}
