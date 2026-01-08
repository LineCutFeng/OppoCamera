package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import java.io.File;

/* compiled from: ClientIdUtils.java */
/* loaded from: classes6.dex */
public final class fc3 {
    public static final fc3 b = new fc3();

    /* renamed from: a  reason: collision with root package name */
    public volatile x7a f4073a;

    public fc3() {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory().getPath());
        String str = File.separator;
        fq.a(vdo.a(sb, str, ".mcs"), str, "mcs_msg.ini");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(18:2|(3:4|(1:6)(1:7)|(4:9|(4:12|(3:14|(1:16)(1:17)|(2:19|(7:22|(6:24|(1:26)(5:135|27|(8:29|127|30|32|(1:34)|35|(1:37)(1:38)|40)|39|40)|41|(2:43|(1:45)(5:125|46|(8:48|133|49|51|(1:53)|54|(1:56)(1:57)|59)|58|59))|60|(2:62|(1:64)(4:129|65|(2:67|(1:69)(1:70))|71)))|72|(1:74)|75|(1:77)|78)))|20|(0))|79|(12:84|131|85|(3:88|(1:90)(8:137|91|(1:93)(6:94|(1:96)|139|97|(1:99)|100)|(4:105|(4:108|(2:110|141)(1:142)|111|106)|140|112)|113|(1:118)(1:117)|119|120)|86)|138|101|(5:103|105|(1:106)|140|112)|113|(1:115)|118|119|120)(2:83|143)))|10|(0)|79|(1:81)|84|131|85|(1:86)|138|101|(0)|113|(0)|118|119|120) */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x01b9  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0200  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x016a A[Catch: Exception -> 0x01b5, TryCatch #3 {Exception -> 0x01b5, blocks: (B:85:0x0158, B:86:0x0164, B:88:0x016a, B:91:0x017b, B:94:0x0183, B:96:0x018c, B:97:0x01a2, B:99:0x01a8, B:100:0x01b0), top: B:131:0x0158 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.x7a b(android.content.Context r12) {
        /*
        // Method dump skipped, instructions count: 535
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fc3.b(android.content.Context):com.oplus.aiunit.vision.x7a");
    }

    public final String a(Context context) {
        String str;
        boolean z;
        if (this.f4073a == null) {
            synchronized (fc3.class) {
                if (this.f4073a == null) {
                    this.f4073a = b(context);
                }
            }
        } else if (!TextUtils.isEmpty(this.f4073a.f12002a)) {
            int i = this.f4073a.b;
            boolean z2 = true;
            if (i == 2 || i == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.f4073a.b = 2;
            } else {
                if ((this.f4073a.b & MotionEventCompat.ACTION_POINTER_INDEX_MASK) == 0) {
                    z2 = false;
                }
                if (z2) {
                    this.f4073a.b = (this.f4073a.b & -65281) | 256;
                }
            }
        }
        x7a x7a = this.f4073a;
        if (x7a == null) {
            str = "";
        } else {
            str = x7a.f12002a;
        }
        if (str != null) {
            return str;
        }
        return "";
    }
}
