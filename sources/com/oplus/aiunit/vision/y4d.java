package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MosaicRecord.kt */
@SourceDebugExtension({"SMAP\nMosaicRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/effect/MosaicRecordKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,423:1\n1#2:424\n*E\n"})
/* loaded from: classes10.dex */
public final class y4d {

    /* compiled from: MosaicRecord.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12401a;

        static {
            int[] iArr = new int[MosaicStatus.BrushStyle.values().length];
            try {
                iArr[MosaicStatus.BrushStyle.Pixel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MosaicStatus.BrushStyle.Dot.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MosaicStatus.BrushStyle.Burnished.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MosaicStatus.BrushStyle.Blur.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12401a = iArr;
        }
    }

    public static z4d a(yde yde, Object obj, String str, Function2 function2, int i) {
        if ((i & 2) != 0) {
            str = "";
        }
        Unit unit = null;
        if ((i & 4) != 0) {
            function2 = null;
        }
        Intrinsics.checkNotNullParameter(yde, "<this>");
        Intrinsics.checkNotNullParameter(str, "argKey");
        if (function2 != null) {
            function2.invoke(yde.d(), obj);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            yde.d().put(str, obj);
        }
        return new z4d(yde, obj, str, function2);
    }
}
