package com.oplus.aiunit.vision;

import com.oplus.cardwidget.interfaceLayer.DataConvertHelperKt;
import com.oplus.cardwidget.util.Logger;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class yco extends nao {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f12503a = new LinkedHashMap();

    @Override // com.oplus.aiunit.vision.nao
    public final byte[] get(String str) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(str, "cardId");
        Logger.INSTANCE.i("DSLCardMemSource", Intrinsics.stringPlus("get card data id is:", str));
        synchronized (this.f12503a) {
            String str2 = (String) this.f12503a.get(str);
            if (str2 == null) {
                bArr = null;
            } else {
                bArr = DataConvertHelperKt.convertToByteArray(str2);
            }
        }
        return bArr;
    }

    @Override // com.oplus.aiunit.vision.nao
    public final void update(String str, byte[] bArr) {
        boolean z;
        Unit unit;
        Intrinsics.checkNotNullParameter(str, "cardId");
        Logger logger = Logger.INSTANCE;
        StringBuilder a2 = yxh.a("update cardId is:", str, " value is null:");
        if (bArr == null) {
            z = true;
        } else {
            z = false;
        }
        a2.append(z);
        logger.i("DSLCardMemSource", a2.toString());
        synchronized (this.f12503a) {
            if (bArr == null) {
                unit = null;
            } else {
                this.f12503a.put(str, DataConvertHelperKt.convertToString(bArr));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                String str2 = (String) this.f12503a.remove(str);
            }
        }
    }
}
