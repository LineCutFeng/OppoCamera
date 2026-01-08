package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.h6n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkMasterResourceDataHelper.kt */
@SourceDebugExtension({"SMAP\nWatermarkMasterResourceDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterResourceDataHelper.kt\ncom/oplus/gallery/framework/abilities/watermark/util/WatermarkMasterResourceDataHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,435:1\n1#2:436\n13404#3,3:437\n37#4,2:440\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterResourceDataHelper.kt\ncom/oplus/gallery/framework/abilities/watermark/util/WatermarkMasterResourceDataHelper\n*L\n245#1:437,3\n254#1:440,2\n*E\n"})
/* loaded from: classes9.dex */
public final class etn {

    /* renamed from: a  reason: collision with root package name */
    public static final etn f3845a = new etn();

    public static void a(String str) {
        Intrinsics.checkNotNullParameter(str, "resName");
        h6n.a aVar = new h6n.a();
        aVar.g = "res_name = '" + str + '\'';
        aVar.f6623a = 0;
        aVar.b = 37;
        aVar.f = new s7a() { // from class: com.oplus.aiunit.vision.btn

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f2518a = 2;

            @Override // com.oplus.aiunit.vision.s7a
            public final Object convert(Object obj) {
                Void r2 = (Void) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("popup_already_show", Integer.valueOf(this.f2518a));
                return contentValues;
            }
        };
        new h6n(aVar).a();
    }
}
