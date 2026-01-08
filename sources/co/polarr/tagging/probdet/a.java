package co.polarr.tagging.probdet;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.wdo;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.List;

/* loaded from: classes.dex */
public interface a {

    /* renamed from: co.polarr.tagging.probdet.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0002a {

        /* renamed from: a  reason: collision with root package name */
        private final String f402a;
        private final String b;
        private final Float c;
        private final RectF d;

        public C0002a(String str, String str2, Float f, RectF rectF) {
            this.f402a = str;
            this.b = str2;
            this.c = f;
            this.d = rectF;
        }

        public String a() {
            return this.b;
        }

        public Float b() {
            return this.c;
        }

        public String c() {
            String str = "";
            if (this.b != null) {
                str = vdo.a(new StringBuilder(str), this.b, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            }
            if (this.c != null) {
                StringBuilder a2 = wdo.a(str);
                a2.append(String.format("(%.1f%%) ", Float.valueOf(this.c.floatValue() * 100.0f)));
                str = a2.toString();
            }
            return str.trim();
        }

        public String toString() {
            String str;
            if (this.f402a != null) {
                str = vdo.a(new StringBuilder("["), this.f402a, "] ");
            } else {
                str = "";
            }
            if (this.b != null) {
                str = vdo.a(wdo.a(str), this.b, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            }
            if (this.c != null) {
                StringBuilder a2 = wdo.a(str);
                a2.append(String.format("(%.1f%%) ", Float.valueOf(this.c.floatValue() * 100.0f)));
                str = a2.toString();
            }
            if (this.d != null) {
                StringBuilder a3 = wdo.a(str);
                a3.append(this.d);
                a3.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                str = a3.toString();
            }
            return str.trim();
        }
    }

    List<C0002a> a(Bitmap bitmap);
}
