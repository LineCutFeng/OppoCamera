package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.result.ocr.OCRItem;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrItemWrap.kt */
/* loaded from: classes5.dex */
public final class lud {

    /* renamed from: a  reason: collision with root package name */
    public final OCRItem f6926a;
    public int b = -1;
    public int c = -1;
    public int d = -1;

    public lud(OCRItem oCRItem) {
        Intrinsics.checkNotNullParameter(oCRItem, MapController.ITEM_LAYER_TAG);
        this.f6926a = oCRItem;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("pId=");
        sb.append(this.b);
        sb.append(", rId=");
        sb.append(this.c);
        sb.append(", item=(");
        OCRItem oCRItem = this.f6926a;
        sb.append(oCRItem.itemId);
        sb.append(", ");
        return q15.a(sb, oCRItem.text, ')');
    }
}
