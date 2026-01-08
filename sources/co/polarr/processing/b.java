package co.polarr.processing;

/* loaded from: classes.dex */
public class b {
    public static float a(float f, float f2) {
        int i = (f > f2 ? 1 : (f == f2 ? 0 : -1));
        float f3 = f2 - f;
        return i > 0 ? f3 / (f - 0.0f) : f3 / (1.0f - f);
    }

    public static float b(float f, float f2, float f3) {
        return (f * 0.0722f) + (f2 * 0.7152f) + (f3 * 0.5126f);
    }

    public static float a(float f, float f2, float f3) {
        float min = Math.min(f, Math.min(f2, f3));
        float max = Math.max(f, Math.max(f2, f3));
        float f4 = max - min;
        if (((double) max) < 0.01d) {
            return 0.0f;
        }
        return f4 / max;
    }
}
