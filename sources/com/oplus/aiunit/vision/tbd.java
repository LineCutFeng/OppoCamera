package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.m2d;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: MultiModalDictVulgarismsLoadingTemplate.kt */
@SourceDebugExtension({"SMAP\nMultiModalDictVulgarismsLoadingTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiModalDictVulgarismsLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/scan/template/MultiModalDictVulgarismsLoadingTemplate\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,62:1\n13309#2,2:63\n*S KotlinDebug\n*F\n+ 1 MultiModalDictVulgarismsLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/scan/template/MultiModalDictVulgarismsLoadingTemplate\n*L\n42#1:63,2\n*E\n"})
/* loaded from: classes9.dex */
public final class tbd extends hm4 {
    public final String s = "MultiModalDictVulgarismsLoadingTemplate";
    public final String t = "Dict_Vulgarisms";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tbd(Context context, sbd sbd, m2d.a aVar) {
        super(context, sbd, aVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sbd, "modelConfig");
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String c() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.rn
    public final void f() {
        tt7 tt7 = this.n;
        if (tt7.e()) {
            tt7[] u = tt7.u();
            Intrinsics.checkNotNull(u);
            for (tt7 tt72 : u) {
                Context applicationContext = this.c.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
                uda uda = (uda) ((GalleryApplication) applicationContext).a(uda.class);
                if (uda != null) {
                    try {
                        String f = tt72.f();
                        th = null;
                        kg8.e(this.s, "onSuccess, multiModalDictVulgarisms absolutePath = " + f, th);
                        Intrinsics.checkNotNull(f);
                        if (StringsKt__StringsKt.contains$default(f, "Dict_Vulgarisms.txt", false, 2, (Object) null)) {
                            String f2 = tt72.f();
                            Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
                            uda.l0(f2);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(uda, th);
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final String m() {
        return this.t;
    }
}
