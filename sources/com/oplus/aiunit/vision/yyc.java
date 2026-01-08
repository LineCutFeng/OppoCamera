package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.graphics.Rect;
import android.util.Size;
import com.oplus.aiunit.vision.rf1;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class yyc implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12769a;

    public /* synthetic */ yyc(int i) {
        this.f12769a = i;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        List list;
        switch (this.f12769a) {
            case 0:
                Void r10 = (Void) obj;
                return qt3.g();
            default:
                Cursor cursor = (Cursor) obj;
                rf1 rf1 = rf1.f9438a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (cursor.moveToNext()) {
                    String string = cursor.getString(1);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (cursor.getInt(0) == 1) {
                        linkedHashMap.put(string, null);
                    } else {
                        int i = cursor.getInt(2);
                        int i2 = cursor.getInt(3);
                        int i3 = cursor.getInt(4);
                        int i4 = cursor.getInt(5);
                        int i5 = cursor.getInt(6);
                        int i6 = cursor.getInt(7);
                        if (i >= 0 && i2 >= 0 && i3 > i && i4 > i2 && (list = (List) linkedHashMap.computeIfAbsent(string, new Function(rf1.b.INSTANCE) { // from class: com.oplus.aiunit.vision.qf1

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ Function1 f8962a;

                            {
                                this.f8962a = r1;
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                Function1 function1 = this.f8962a;
                                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                                return (List) function1.invoke(obj2);
                            }
                        })) != null) {
                            list.add(new rf1.a(new Size(i5, i6), new Rect(i, i2, i3, i4)));
                        }
                    }
                }
                return linkedHashMap;
        }
    }
}
