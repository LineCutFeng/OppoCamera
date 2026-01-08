package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class mli implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7225a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mli(Object obj, int i) {
        this.f7225a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f7225a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return nli.invoke$lambda$9$lambda$8$lambda$7$lambda$4((ContentValues) obj2, (Void) obj);
            default:
                String str = (String) obj2;
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(str, "$widgetCode");
                ContentValues contentValues = new ContentValues();
                contentValues.put("widget_code", str);
                contentValues.put(RequestParamConstant.RSP_KEY_MODE, Integer.valueOf(a65.c(str)));
                return contentValues;
        }
    }
}
