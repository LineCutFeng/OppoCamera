package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SectionManager.kt */
@SourceDebugExtension({"SMAP\nSectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionManager.kt\ncom/oplus/gallery/videoeditorpage/video/section/SectionManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1855#2,2:81\n1855#2,2:83\n1855#2,2:85\n1855#2,2:87\n1855#2,2:89\n1855#2,2:91\n1855#2,2:93\n*S KotlinDebug\n*F\n+ 1 SectionManager.kt\ncom/oplus/gallery/videoeditorpage/video/section/SectionManager\n*L\n54#1:81,2\n58#1:83,2\n62#1:85,2\n66#1:87,2\n70#1:89,2\n74#1:91,2\n78#1:93,2\n*E\n"})
/* loaded from: classes11.dex */
public final class pnj extends lv1 {
    public final HashMap<Class<? extends lv1>, lv1> e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pnj(Context context, ViewGroup viewGroup, ch6 ch6, String str) {
        super(context, viewGroup, ch6, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        HashMap<Class<? extends lv1>, lv1> hashMap = new HashMap<>();
        hashMap.put(ojm.class, new ojm(context, viewGroup, ch6, str));
        hashMap.put(vuh.class, new vuh(context, viewGroup, ch6));
        hashMap.put(du4.class, new du4(context, viewGroup, ch6));
        this.e = hashMap;
    }

    @Override // com.oplus.aiunit.vision.lv1
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Collection<lv1> values = this.e.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (lv1 lv1 : values) {
            lv1.a(bVar);
        }
    }

    @Override // com.oplus.aiunit.vision.lv1
    public final void b() {
        Collection<lv1> values = this.e.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (lv1 lv1 : values) {
            lv1.b();
        }
    }

    @Override // com.oplus.aiunit.vision.lv1
    public final void c() {
        Collection<lv1> values = this.e.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (lv1 lv1 : values) {
            lv1.c();
        }
    }

    @Override // com.oplus.aiunit.vision.lv1
    public final void d() {
        Collection<lv1> values = this.e.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (lv1 lv1 : values) {
            lv1.d();
        }
    }

    @Override // com.oplus.aiunit.vision.lv1
    public final void e() {
        Collection<lv1> values = this.e.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (lv1 lv1 : values) {
            lv1.e();
        }
    }

    @Override // com.oplus.aiunit.vision.lv1
    public final void f() {
        Collection<lv1> values = this.e.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (lv1 lv1 : values) {
            lv1.f();
        }
    }

    @Override // com.oplus.aiunit.vision.lv1
    public final void g() {
        Collection<lv1> values = this.e.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (lv1 lv1 : values) {
            lv1.g();
        }
    }
}
