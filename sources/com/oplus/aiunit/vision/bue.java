package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PasserbyStack.kt */
@SourceDebugExtension({"SMAP\nPasserbyStack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasserbyStack.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/cache/PasserbyStack\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1549#2:111\n1620#2,3:112\n*S KotlinDebug\n*F\n+ 1 PasserbyStack.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/cache/PasserbyStack\n*L\n53#1:111\n53#1:112,3\n*E\n"})
/* loaded from: classes10.dex */
public final class bue extends op<xte, xte, aue> {
    public final String d = "PasserbyStack";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bue(Context context) {
        super(context, "passerby");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.op
    public final String h() {
        return this.d;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.op
    public final xte i(xte xte, aue aue) {
        int i;
        xte xte2 = xte;
        aue aue2 = aue;
        Intrinsics.checkNotNullParameter(aue2, "saveEntry");
        if (xte2 != null) {
            return xte2;
        }
        String str = aue2.f2093a;
        if (str == null) {
            kg8.e("PasserbyStack", "[load] fail, because filePath is null", null);
            return null;
        }
        int i2 = aue2.c;
        if (i2 <= 0 || (i = aue2.d) <= 0) {
            kg8.e("PasserbyStack", "[load] saveEntry is invalid, saveEntry:" + aue2, null);
            return null;
        }
        char c = pv7.f8702a;
        byte[] t = pv7.t(new tt7(str));
        if (t == null) {
            kg8.o("PasserbyStack", "[load] load mask error", null);
            return null;
        }
        Bitmap f = w42.f(i2, i, Bitmap.Config.ALPHA_8);
        if (f == null) {
            f = Bitmap.createBitmap(i2, i, Bitmap.Config.ALPHA_8);
            Intrinsics.checkNotNullExpressionValue(f, "createBitmap(...)");
        }
        a42.e(f, t);
        return new xte(new sqj(f, t, aue2.b), aue2.e, aue2.f);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.op
    public final aue j(xte xte, aue aue) {
        String str;
        xte xte2 = xte;
        aue aue2 = aue;
        Lazy lazy = this.b;
        if (xte2 == null) {
            String d = ((ex7) lazy.getValue()).d();
            Intrinsics.checkNotNullExpressionValue(d, "getCurrentFilePath(...)");
            return new aue(d, new zqj(CollectionsKt.emptyList(), null), 0, 0, CollectionsKt.emptyList(), -1);
        }
        if (aue2 == null || (str = aue2.f2093a) == null) {
            str = ((ex7) lazy.getValue()).d();
            pv7.i(str);
            Intrinsics.checkNotNull(str);
        } else {
            pv7.i(str);
        }
        sqj sqj = xte2.f12262a;
        Bitmap bitmap = sqj.f10041a;
        pv7.a(str, a42.t(bitmap));
        zqj zqj = sqj.c;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        List<vkb> list = xte2.b;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (vkb vkb : list) {
            arrayList.add(vkb.a(vkb, false, 113));
        }
        aue aue3 = new aue(str, zqj, width, height, arrayList, xte2.c);
        kg8.e("PasserbyStack", "[save] layerInfoList:" + aue3.e, null);
        return aue3;
    }
}
