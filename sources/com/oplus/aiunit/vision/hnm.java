package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.glm;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.utils.NetworkUtil;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Field;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: TrackParseUtil.kt */
/* loaded from: classes11.dex */
public final class hnm {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<String, Object> f5150a;

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Can't wrap try/catch for region: R(16:2|(1:7)(1:6)|(2:9|(13:11|13|(1:(2:16|(1:18)(1:19))(1:20))(1:21)|22|101|23|(1:27)|31|32|33|(6:103|61|(2:65|(1:67))|70|(1:72)(1:94)|98)|99|100))|12|13|(0)(0)|22|101|23|(2:25|27)|31|32|33|(0)|99|100) */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00e8, code lost:
        if (r11 == null) goto L_0x00f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00eb, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00ec, code lost:
        com.oplus.aiunit.vision.i0c.d(com.oplus.aiunit.vision.tmm.f10424a, "PhoneMsgUtil", com.oplus.aiunit.vision.tmm.b(r11), null, 12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x011b, code lost:
        if (r11.equals("chinanet") != false) goto L_0x0179;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0124, code lost:
        if (r11.equals("china unicom") != false) goto L_0x014a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x012d, code lost:
        if (r11.equals("中国联通") != false) goto L_0x014a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0136, code lost:
        if (r11.equals("中国移动") != false) goto L_0x0166;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x013f, code lost:
        if (r11.equals("中国电信") != false) goto L_0x0179;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0148, code lost:
        if (r11.equals("chinaunicom") != false) goto L_0x014a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x014a, code lost:
        r11 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0152, code lost:
        if (r11.equals("china mobile") != false) goto L_0x0166;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x015b, code lost:
        if (r11.equals("chinamobile") != false) goto L_0x0166;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0164, code lost:
        if (r11.equals("cmcc") != false) goto L_0x0166;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0166, code lost:
        r11 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x016e, code lost:
        if (r11.equals("china net") != false) goto L_0x0179;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0177, code lost:
        if (r11.equals("chn-ct") != false) goto L_0x0179;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0179, code lost:
        r11 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01bd, code lost:
        if (r4.equals("46009") != false) goto L_0x0207;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01c6, code lost:
        if (r4.equals("46008") != false) goto L_0x021d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01cf, code lost:
        if (r4.equals("46007") != false) goto L_0x021d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01d8, code lost:
        if (r4.equals("46006") != false) goto L_0x0207;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01e1, code lost:
        if (r4.equals("46005") != false) goto L_0x021a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01ea, code lost:
        if (r4.equals("46004") != false) goto L_0x021d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01f3, code lost:
        if (r4.equals("46003") != false) goto L_0x021a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01fc, code lost:
        if (r4.equals("46002") != false) goto L_0x021d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0205, code lost:
        if (r4.equals("46001") != false) goto L_0x0207;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0207, code lost:
        r5 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x020f, code lost:
        if (r4.equals("46000") != false) goto L_0x021d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0218, code lost:
        if (r4.equals("46011") != false) goto L_0x021a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x021a, code lost:
        r5 = 2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x017e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0168  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x017b  */
    static {
        /*
        // Method dump skipped, instructions count: 712
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hnm.<clinit>():void");
    }

    public static JSONObject a(long j, TrackBean trackBean) {
        JSONObject jSONObject;
        Pair<String, Integer> pair;
        String str;
        Intrinsics.checkParameterIsNotNull(trackBean, "eventData");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        au4 au4 = au4.b;
        au4.b(j, new fnm(objectRef));
        JSONObject jSONObject2 = new JSONObject();
        long head_switch = trackBean.getHead_switch();
        try {
            JSONObject jSONObject3 = new JSONObject(f5150a);
            if (trackBean.getTrack_type() != 1 || d(0, head_switch)) {
                jSONObject3.put("$client_id", "");
            }
            if (d(1, head_switch)) {
                jSONObject3.put("$client_type", "");
            }
            if (d(2, head_switch)) {
                jSONObject3.put("$custom_client_id", "");
            } else {
                glm.v.getClass();
                jSONObject3.put("$custom_client_id", glm.b.a(j).c());
            }
            if (d(3, head_switch)) {
                jSONObject3.put("$ouid", "");
            }
            if (d(4, head_switch)) {
                jSONObject3.put("$duid", "");
            }
            if (d(5, head_switch)) {
                jSONObject3.put("$brand", "");
            }
            if (d(6, head_switch)) {
                jSONObject3.put("$model", "");
            }
            if (d(7, head_switch)) {
                jSONObject3.put("$platform", "");
            }
            if (d(8, head_switch)) {
                jSONObject3.put("$os_version", "");
            }
            if (d(9, head_switch)) {
                jSONObject3.put("$rom_version", "");
            }
            if (d(10, head_switch)) {
                jSONObject3.put("$android_version", "");
            }
            if (d(11, head_switch)) {
                jSONObject3.put("$sdk_package_name", "");
            }
            if (d(12, head_switch)) {
                jSONObject3.put("$sdk_version", "");
            }
            if (d(13, head_switch)) {
                jSONObject3.put("$channel", "");
            } else {
                AppConfig appConfig = (AppConfig) objectRef.element;
                if (appConfig != null) {
                    str = appConfig.getChannel();
                } else {
                    str = null;
                }
                jSONObject3.put("$channel", str);
            }
            if (d(14, head_switch)) {
                jSONObject3.put("$carrier", "");
            }
            if (d(16, head_switch)) {
                jSONObject3.put("$region", "");
            }
            if (d(17, head_switch)) {
                jSONObject3.put("$region_mark", "");
            }
            if (d(18, head_switch)) {
                jSONObject3.put("$multi_user_id", "");
            }
            if (d(19, head_switch)) {
                jSONObject3.put("$app_id", "");
            } else {
                jSONObject3.put("$app_id", String.valueOf(j));
            }
            if (d(21, head_switch)) {
                jSONObject3.put("$app_uuid", "");
            }
            if (d(23, head_switch)) {
                jSONObject3.put("$app_package", "");
            }
            if (d(24, head_switch)) {
                jSONObject3.put("$app_version", "");
            }
            if (d(25, head_switch)) {
                jSONObject3.put("$user_id", "");
            } else {
                glm.v.getClass();
                jSONObject3.put("$user_id", glm.b.a(j).j());
            }
            if (d(26, head_switch)) {
                jSONObject3.put("$cloud_config_product_version", "");
            } else {
                d21 d21 = au4.a(j).j.c;
                if (d21 != null) {
                    pair = d21.e();
                } else {
                    pair = null;
                }
                jSONObject3.put("$cloud_config_product_version", pair);
            }
            if (d(27, head_switch)) {
                jSONObject3.put("$custom_head", new JSONObject());
            } else {
                try {
                    AppConfig appConfig2 = (AppConfig) objectRef.element;
                    if (appConfig2 != null) {
                        jSONObject = new JSONObject(appConfig2.getCustomHead());
                    } else {
                        jSONObject = new JSONObject();
                    }
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                }
                jSONObject3.put("$custom_head", jSONObject);
            }
            if (d(28, head_switch)) {
                jSONObject3.put("$region_code", "");
            }
            if (d(29, head_switch)) {
                jSONObject3.put("$app_version_code", "");
            }
            if (d(30, head_switch)) {
                jSONObject3.put("$track_type", 1);
            } else {
                jSONObject3.put("$track_type", trackBean.getTrack_type());
            }
            if (d(31, head_switch)) {
                jSONObject3.put("$event_access", "");
            } else {
                jSONObject3.put("$event_access", trackBean.getEvent_access());
            }
            TrackBean.Companion.getClass();
            JSONObject b = TrackBean.a.b(trackBean);
            jSONObject2.put("head", jSONObject3);
            jSONObject2.put(TtmlNode.TAG_BODY, b);
        } catch (Exception e) {
            i0c.d(tmm.f10424a, "TrackParseUtil", tmm.b(e), null, 12);
        }
        return jSONObject2;
    }

    public static void b(long j, JSONObject jSONObject, long j2, long j3) {
        a6f.o.getClass();
        if (StringsKt.isBlank(a6f.b()) && StringsKt.isBlank(a6f.c())) {
            glm.v.getClass();
            jSONObject.put("$client_id", e(j3, 0, glm.b.a(j).b(), ""));
            jSONObject.put("$client_type", e(j3, 1, 2, ""));
        }
        glm.b bVar = glm.v;
        bVar.getClass();
        jSONObject.put("$custom_client_id", e(j3, 2, glm.b.a(j).c(), ""));
        jSONObject.put("$ouid", e(j3, 3, a6f.c(), ""));
        jSONObject.put("$duid", e(j3, 4, a6f.b(), ""));
        jSONObject.put("$access", e(j3, 15, NetworkUtil.a(h79.b()), ""));
        jSONObject.put("$region", e(j3, 16, h79.c(), ""));
        jSONObject.put("$post_time", ((Number) e(j3, 20, Long.valueOf(j2), 0L)).longValue());
        bVar.getClass();
        jSONObject.put("$user_id", e(j3, 25, glm.b.a(j).j(), ""));
    }

    public static void c(Object obj, JSONObject jSONObject) {
        boolean z;
        String str;
        Intrinsics.checkParameterIsNotNull(jSONObject, TtmlNode.RUBY_CONTAINER);
        if (obj != null) {
            Class<?> cls = obj.getClass();
            do {
                Field[] declaredFields = cls.getDeclaredFields();
                Intrinsics.checkExpressionValueIsNotNull(declaredFields, "currentClazz.declaredFields");
                for (Field field : declaredFields) {
                    umm umm = (umm) field.getAnnotation(umm.class);
                    if (umm != null) {
                        if (umm.value().length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            str = field.getName();
                        } else {
                            str = umm.value();
                        }
                        Intrinsics.checkExpressionValueIsNotNull(field, "field");
                        field.setAccessible(true);
                        jSONObject.put(str, field.get(obj));
                    }
                }
                cls = cls.getSuperclass();
                if (cls == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<*>");
                }
            } while (!Intrinsics.areEqual(cls, Object.class));
        }
    }

    public static boolean d(int i, long j) {
        if (((j >> i) & 1) != 0) {
            return true;
        }
        return false;
    }

    public static Object e(long j, int i, Object obj, Object obj2) {
        if (((j >> i) & 1) == 0) {
            return obj;
        }
        return obj2;
    }
}
