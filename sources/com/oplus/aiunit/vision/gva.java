package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.d4a;
import com.oplus.tbluniformeditor.plugins.imagequalityenhance.Constant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageQualityEnhanceRequestObserver.kt */
/* loaded from: classes10.dex */
public final class gva implements d4a.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hva f4765a;

    public gva(hva hva) {
        this.f4765a = hva;
    }

    @Override // com.oplus.aiunit.vision.d4a.a
    public final void a(Object obj, String str) {
        Map map;
        Integer num;
        Integer num2;
        String str2;
        Intrinsics.checkNotNullParameter(str, "key");
        iva iva = null;
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        if (map == null) {
            kg8.o("ImageQualityEnhanceRequestObserver", "[resultObserver] value is invalid:" + obj, null);
            return;
        }
        hva hva = this.f4765a;
        hva.getClass();
        Object obj2 = map.get(Constant.IMAGE_QUALITY_ENHANCE_KEY_RESPONSE_CODE);
        if (obj2 instanceof Integer) {
            num = (Integer) obj2;
        } else {
            num = null;
        }
        Object obj3 = map.get(Constant.IMAGE_QUALITY_ENHANCE_KEY_RESPONSE_SPECIFY_CODE);
        if (obj3 instanceof Integer) {
            num2 = (Integer) obj3;
        } else {
            num2 = null;
        }
        Object obj4 = map.get(Constant.IMAGE_QUALITY_ENHANCE_KEY_RESPONSE_MSG);
        if (obj4 instanceof String) {
            str2 = (String) obj4;
        } else {
            str2 = null;
        }
        kg8.c("ImageQualityEnhanceRequestObserver", 3, new fva(num, num2, str2));
        if (num == null || num2 == null) {
            kg8.o("ImageQualityEnhanceRequestObserver", "[assembleResult] error, code:" + num + ", specifyCode:" + num2, null);
        } else {
            iva = new iva(num.intValue(), num2.intValue(), str2, 16);
        }
        hva.f5239a.invoke(iva);
    }
}
