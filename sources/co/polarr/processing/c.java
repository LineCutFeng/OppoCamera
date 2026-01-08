package co.polarr.processing;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class c {
    public static final boolean COMPUTE_AUTO_CENTER_ZOOM = true;
    public static final int SAMPLE_STEP_CROPPING = 8;
    private static final float baseline_move_face = 0.5f;
    private static final float bonus_move_weight = 0.3f;
    private static final float cropping_detail_weight = 0.2f;
    private static final float cropping_edge_radius = 0.4f;
    private static final float cropping_edge_weight = -20.0f;
    private static final float cropping_face_weight = 2.0f;
    private static final float cropping_ratio = 0.9f;
    private static final float cropping_saliency_weight = 0.1f;
    private static final float cropping_saturation_weight = 0.3f;
    private static final float cropping_weight_outside = -0.5f;
    private static final float saturation_brightness_max = 0.9f;
    private static final float saturation_brightness_min = 0.05f;
    private static final float saturation_cropping_bias = 0.2f;
    private static final float saturation_cropping_threshold = 0.4f;
    private static final float saturation_cropping_weight = 0.3f;
    private static final float skin_brightness_max = 1.0f;
    private static final float skin_brightness_min = 0.2f;
    private static final float skin_color_norm = 1.0615555f;
    private static final float skin_cropping_bias = 0.01f;
    private static final float skin_cropping_threshold = 0.8f;
    private static final float skin_cropping_weight = 1.8f;
    private static final float step_cropping = 0.1f;

    /* renamed from: a  reason: collision with root package name */
    private static final float[] f390a = {0.78f, 0.57f, 0.44f};
    private static final float[] b = {0.2f};
    private static final float cropping_skin_weight = 2.8f;
    private static final float[] c = {cropping_skin_weight};
    private static final float[] d = {2.0f};
    private static final float[] e = {0.3f};
    private static final float[] f = {0.1f};
    private static final Map<String, Object> g = new HashMap();

    public static float a(float f2, float f3, float f4) {
        float f5;
        float sqrt = (float) Math.sqrt((double) ((f4 * f4) + (f3 * f3) + (f2 * f2)));
        if (((double) sqrt) <= 1.0E-6d) {
            f5 = skin_color_norm;
        } else {
            float[] fArr = f390a;
            float f6 = (f2 / sqrt) - fArr[0];
            float f7 = (f3 / sqrt) - fArr[1];
            float f8 = (f4 / sqrt) - fArr[2];
            float f9 = f8 * f8;
            f5 = (float) Math.sqrt((double) (f9 + (f7 * f7) + (f6 * f6)));
        }
        return 1.0f - f5;
    }

    public static float b(float f2, float f3, float f4) {
        float a2 = a(f2, f3, f4);
        float b2 = b.b(f2, f3, f4);
        if (a2 <= 0.8f || b2 < 0.2f || b2 > 1.0f) {
            return 0.0f;
        }
        return (a2 - 0.8f) / 0.19999999f;
    }
}
