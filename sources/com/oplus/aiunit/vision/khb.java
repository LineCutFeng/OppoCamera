package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.cv.imageapi.CvImageClassify;
import com.cv.imageapi.CvImageLibrary;
import com.cv.imageapi.model.CvClassifyLabel;
import java.util.Arrays;

/* compiled from: LabelClassifyEngine.java */
/* loaded from: classes9.dex */
public final class khb {

    /* renamed from: a  reason: collision with root package name */
    public CvImageClassify f6317a;
    public final Context b;
    public long c;

    public khb(Context context) {
        this.b = context;
    }

    public final CvClassifyLabel[] a(Bitmap bitmap) {
        if (bitmap == null) {
            kg8.d("LabelClassifyEngine", "getImageClassifyInfo, bitmap is null!");
            return new CvClassifyLabel[0];
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            CvClassifyLabel[] cvClassify = this.f6317a.cvClassify(bitmap);
            if (cvClassify != null) {
                cvClassify = (CvClassifyLabel[]) Arrays.stream(cvClassify).filter(new uf3(2)).toArray(new jhb());
            }
            if (bi8.f2380a) {
                StringBuilder sb = new StringBuilder("getImageClassifyInfo labelScan costTime:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.d("LabelClassifyEngine", sb.toString());
            }
            if (cvClassify == null) {
                return new CvClassifyLabel[0];
            }
            return cvClassify;
        } catch (Exception e) {
            kg8.l("LabelClassifyEngine", 3, "getImageClassifyInfo, fail", e);
            return null;
        }
    }

    public final boolean b() {
        kg8.d("LabelClassifyEngine", "loadDefaultComponents");
        synchronized (khb.class) {
            String absolutePath = this.b.getFilesDir().getAbsolutePath();
            boolean b = k71.f().b(this.b, "label_name.zip", absolutePath) & k71.f().b(this.b, "label.model", absolutePath) & true & k71.f().b(this.b, "label_main.db", absolutePath);
            if (b && this.f6317a == null) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.b.getFilesDir());
                String str = tt7.c;
                sb.append(str);
                sb.append("label.model");
                String sb2 = sb.toString();
                String str2 = this.b.getFilesDir() + str + "label_main.db";
                String str3 = this.b.getFilesDir() + str + "label_name.zip";
                CvImageLibrary.setDebug(false);
                String str4 = this.b.getFilesDir() + str + "label_name.txt";
                if (!c(str4, str3)) {
                    kg8.n("LabelClassifyEngine", "loadDefaultComponents, loadLabelNameFile fail");
                } else {
                    try {
                        this.f6317a = new CvImageClassify(sb2, str2, str4);
                    } catch (Exception e) {
                        kg8.n("LabelClassifyEngine", "loadDefaultComponents, new CvImageClassify Exception:" + e);
                    }
                }
                return false;
            }
            return b;
        }
    }

    public final boolean c(String str, String str2) {
        if (!d61.c(str)) {
            try {
                pv7.A(str2, this.b.getFilesDir().getAbsolutePath());
            } catch (Exception e) {
                kg8.o("LabelClassifyEngine", "loadLabelNameFile error", e);
                return false;
            }
        }
        return true;
    }
}
