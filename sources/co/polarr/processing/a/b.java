package co.polarr.processing.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import co.polarr.processing.R;
import com.oplus.aiunit.vision.j5i;
import com.tzutalin.dlib.FaceDet;
import com.tzutalin.dlib.VisionDetRet;
import java.util.List;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static FaceDet f388a;

    /* loaded from: classes.dex */
    public interface a {
        void a(List<VisionDetRet> list);
    }

    public static float a(Point point, Point point2) {
        return (float) Math.sqrt(Math.pow((double) (point.y - point2.y), 2.0d) + Math.pow((double) (point.x - point2.x), 2.0d));
    }

    public static boolean b(List<Point> list) {
        if ((list.get(48).y + list.get(54).y) / 2 < (list.get(66).y + list.get(62).y) / 2) {
            return true;
        }
        return false;
    }

    public static Rect c(List<Point> list) {
        Rect rect = new Rect();
        rect.left = list.get(0).x;
        rect.bottom = list.get(8).y;
        rect.right = list.get(16).x;
        rect.top = a(list.get(19), list.get(24)).y;
        return rect;
    }

    public static float d(List<Point> list) {
        if (!b(list)) {
            return 0.0f;
        }
        float a2 = (a(list.get(66), list.get(57)) + a(list.get(51), list.get(62))) / 2.0f;
        float a3 = a(list.get(62), list.get(66));
        if (a2 == 0.0f) {
            a2 = 1.0E-5f;
        }
        float f = a3 / a2;
        if (f > 1.4f) {
            return 3.0f;
        }
        if (f > 0.8f) {
            return 2.75f;
        }
        return 2.5f;
    }

    public static boolean e(List<Point> list) {
        Point point = list.get(36);
        Point point2 = list.get(37);
        double degrees = Math.toDegrees(Math.atan((double) (point.y - point2.y)) / ((double) (point.x - point2.x)));
        Point point3 = list.get(38);
        Point point4 = list.get(39);
        if (degrees >= Math.toDegrees(Math.atan((double) (point3.y - point4.y)) / ((double) (point3.x - point4.x)))) {
            return true;
        }
        return false;
    }

    public static boolean f(List<Point> list) {
        Point point = list.get(42);
        Point point2 = list.get(43);
        double degrees = Math.toDegrees(Math.atan((double) (point.y - point2.y)) / ((double) (point.x - point2.x)));
        Point point3 = list.get(44);
        Point point4 = list.get(45);
        if (degrees >= Math.toDegrees(Math.atan((double) (point3.y - point4.y)) / ((double) (point3.x - point4.x)))) {
            return true;
        }
        return false;
    }

    public static float a(List<Point> list) {
        Point point = list.get(0);
        Point point2 = list.get(16);
        return (float) Math.toDegrees(Math.atan((double) (point.y - point2.y)) / ((double) (point.x - point2.x)));
    }

    public static float a(List<Point> list, float f) {
        Rect c = c(list);
        return ((float) (c.height() * c.width())) / f;
    }

    public static Point a(Point... pointArr) {
        Point point = new Point();
        if (pointArr != null) {
            int i = 0;
            int i2 = 0;
            for (Point point2 : pointArr) {
                i += point2.x;
                i2 += point2.y;
            }
            point.x = i / pointArr.length;
            point.y = i2 / pointArr.length;
        }
        return point;
    }

    private static void a(Context context) {
        String str = context.getFilesDir().getAbsolutePath() + "face.dat";
        if (!j5i.a(str)) {
            c.a(context, R.raw.face, str);
        }
        if (f388a == null) {
            f388a = new FaceDet(str);
        }
    }

    public static void a(Context context, Bitmap bitmap, a aVar) {
        if (bitmap != null) {
            try {
                a(context);
                aVar.a(f388a.detect(bitmap));
            } catch (Error | Exception unused) {
            }
        }
    }
}
