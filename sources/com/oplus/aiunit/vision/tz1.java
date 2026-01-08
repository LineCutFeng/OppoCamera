package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.jci;
import com.oplus.aiunit.vision.na1;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BeautyFacePreProcessor.java */
/* loaded from: classes10.dex */
public final class tz1 extends ufi {
    public final caa b;
    public jci.a c;
    public z9e d;

    /* compiled from: BeautyFacePreProcessor.java */
    /* loaded from: classes10.dex */
    public class a implements na1.c<Integer> {
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.na1.c
        public final void a(Integer num) {
            Integer num2 = num;
            if (num2 != null) {
                int intValue = num2.intValue();
                if (intValue == 0 || intValue == 1) {
                    tz1 tz1 = tz1.this;
                    boolean a2 = tz1.b.a();
                    z9e z9e = tz1.d;
                    if (z9e != null) {
                        z9e.i(a2);
                    }
                }
            }
        }
    }

    /* compiled from: BeautyFacePreProcessor.java */
    /* loaded from: classes10.dex */
    public class b implements na1.c<Integer> {
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.na1.c
        public final void a(Integer num) {
            Integer num2 = num;
            if (num2 != null) {
                int intValue = num2.intValue();
                tz1 tz1 = tz1.this;
                if (intValue == 0) {
                    boolean a2 = tz1.b.a();
                    z9e z9e = tz1.d;
                    if (z9e != null) {
                        z9e.i(a2);
                        return;
                    }
                    return;
                }
                z9e z9e2 = tz1.d;
                if (z9e2 != null) {
                    z9e2.i(false);
                }
            }
        }
    }

    public tz1(rtl rtl) {
        super(rtl);
        boolean z;
        if (bq4.f("beauty_component_version", -1) != -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Intrinsics.checkNotNullParameter("BeautySource", "modelName");
            Context context = zt4.f13129a;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            new tt7(context.getFilesDir().getAbsolutePath());
            Context context3 = zt4.f13129a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            new tt7(context3.getFilesDir().getAbsolutePath(), "ComponentDownloadManager");
            Context context4 = zt4.f13129a;
            if (context4 != null) {
                context2 = context4;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            String f = new tt7(new tt7(context2.getFilesDir().getAbsolutePath(), "component"), "BeautySource").f();
            String[] strArr = uz1.k;
            for (int i = 0; i < 2; i++) {
                String str = strArr[i];
                StringBuilder a2 = wdo.a(f);
                a2.append(File.separator);
                a2.append(str);
                System.load(a2.toString());
            }
            this.b = new sz1();
            return;
        }
        this.b = new sn7();
    }

    public final sz1 b() {
        caa caa = this.b;
        if (caa instanceof sz1) {
            return (sz1) caa;
        }
        return null;
    }

    public final void c() {
        this.b.c();
    }

    public final void d() {
        this.b.release();
        jci.a aVar = this.c;
        if (aVar != null) {
            aVar.cancel();
        }
    }

    public final void e(Bitmap bitmap) {
        jci.a aVar = this.c;
        if (aVar != null) {
            aVar.cancel();
        }
        jci.a d = ((rtl) this.f10793a).d(new pn7(this.b, bitmap), new b());
        this.c = d;
        if (d == null) {
            kg8.K("BeautyFacePreProcessor", "startFaceDetect, summit FaceDetectTask failed!", null);
        }
    }

    public final void f(vn6 vn6) {
        jci.a aVar = this.c;
        if (aVar != null) {
            aVar.cancel();
        }
        jci.a d = ((rtl) this.f10793a).d(new pn7(this.b, vn6), new a());
        this.c = d;
        if (d == null) {
            kg8.K("BeautyFacePreProcessor", "startFaceDetect, summit FaceDetectTask failed!", null);
        }
    }
}
