package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: UpScaleInputParamsConverter.kt */
@SourceDebugExtension({"SMAP\nUpScaleInputParamsConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpScaleInputParamsConverter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/request/input/converters/UpScaleInputParamsConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
/* loaded from: classes10.dex */
public final class v5n implements gca {

    /* compiled from: UpScaleInputParamsConverter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convert] check your code, srcData convert fail. return null";
        }
    }

    @Override // com.oplus.aiunit.vision.gca
    public final IProcessor.a convert(Object obj) {
        tui tui;
        boolean z;
        Intrinsics.checkNotNullParameter(obj, "srcData");
        if (obj instanceof tui) {
            tui = (tui) obj;
        } else {
            tui = null;
        }
        if (tui == null) {
            kg8.s("UpScaleParamsConverter", 3, null, a.INSTANCE, 4);
            return null;
        }
        Bitmap bitmap = tui.d.f10528a;
        Bitmap bitmap2 = tui.e;
        Float valueOf = Float.valueOf(RangesKt.coerceAtMost(((float) bitmap.getWidth()) / ((float) bitmap2.getWidth()), ((float) bitmap.getHeight()) / ((float) bitmap2.getHeight())));
        if (valueOf.floatValue() > 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf == null) {
            return null;
        }
        return new d.a(tui.f10527a, bitmap2, valueOf.floatValue());
    }
}
