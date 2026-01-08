package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.d4a;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.bean.LightType;
import com.oplus.tbluniformeditor.plugins.ailighting.Constant;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiLightingRequestObserver.kt */
/* loaded from: classes10.dex */
public final class a70 {

    /* renamed from: a  reason: collision with root package name */
    public d4a f1808a;
    public a b;
    public final b c = new b(this);

    /* compiled from: AiLightingRequestObserver.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a(h70 h70);

        void b(int i);
    }

    /* compiled from: AiLightingRequestObserver.kt */
    /* loaded from: classes10.dex */
    public static final class b implements d4a.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a70 f1809a;

        public b(a70 a70) {
            this.f1809a = a70;
        }

        @Override // com.oplus.aiunit.vision.d4a.a
        public final void a(Object obj, String str) {
            Map map;
            Integer num;
            int i;
            Bitmap bitmap;
            Integer num2;
            int i2;
            String str2;
            h70 h70;
            Intrinsics.checkNotNullParameter(str, "key");
            kg8.c("AiLightingRequestObserver", 3, new d70(str));
            if (obj instanceof Map) {
                map = (Map) obj;
            } else {
                map = null;
            }
            if (map == null) {
                kg8.b("AiLightingRequestObserver", 3, "effectValueObserver.onValueChanged,  value is invalid:" + obj);
                return;
            }
            a70 a70 = this.f1809a;
            a70.getClass();
            Object obj2 = map.get(Constant.AI_LIGHTING_KEY_RESPONSE_CODE);
            if (obj2 instanceof Integer) {
                num = (Integer) obj2;
            } else {
                num = null;
            }
            if (num != null) {
                i = num.intValue();
            } else {
                i = ErrorCode.UNKNOWN.value();
            }
            Object obj3 = map.get(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT_IMAGE);
            if (obj3 instanceof Bitmap) {
                bitmap = (Bitmap) obj3;
            } else {
                bitmap = null;
            }
            Object obj4 = map.get(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT_MODE);
            if (obj4 instanceof Integer) {
                num2 = (Integer) obj4;
            } else {
                num2 = null;
            }
            if (num2 != null) {
                i2 = num2.intValue();
            } else {
                i2 = -1;
            }
            Object obj5 = map.get(Constant.AI_LIGHTING_KEY_RESPONSE_ERROR_MSG);
            if (obj5 instanceof String) {
                str2 = (String) obj5;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
            if (i == 3000607) {
                kg8.c("AiLightingRequestObserver", 3, new b70(i));
                h70 = new h70(i, str2, null, null, 18);
            } else if (i2 == -1 || bitmap != null) {
                h70 = new h70(i, str2, bitmap, (LightType) CollectionsKt.getOrNull(LightType.getEntries(), i2), 18);
            } else {
                kg8.c("AiLightingRequestObserver", 3, new c70(i2));
                a aVar = a70.b;
                if (aVar != null) {
                    aVar.b(i2);
                }
                h70 = null;
            }
            if (h70 != null) {
                a aVar2 = a70.b;
                if (aVar2 != null) {
                    aVar2.a(h70);
                }
                d4a d4a = a70.f1808a;
                if (d4a != null) {
                    d4a.h(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT, a70.c);
                }
                a70.f1808a = null;
            }
        }
    }
}
