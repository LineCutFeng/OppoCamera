package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RestrictWatermarkResourcesLoadingTemplate.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkResourcesLoadingTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkResourcesLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/RestrictWatermarkResourcesLoadingTemplate$getDownloadProcessorsByResourceList$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,608:1\n1855#2,2:609\n*S KotlinDebug\n*F\n+ 1 RestrictWatermarkResourcesLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/RestrictWatermarkResourcesLoadingTemplate$getDownloadProcessorsByResourceList$1$2\n*L\n213#1:609,2\n*E\n"})
/* loaded from: classes9.dex */
public final class j3j implements p5n {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k3j f5738a;
    public final /* synthetic */ tt7 b;
    public final /* synthetic */ f3j c;

    public j3j(k3j k3j, tt7 tt7, f3j f3j) {
        this.f5738a = k3j;
        this.b = tt7;
        this.c = f3j;
    }

    @Override // com.oplus.aiunit.vision.b4j
    public final void a(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "result");
        boolean z = c5i.b;
        k3j k3j = this.f5738a;
        if (z) {
            ArrayList<tt7> arrayList = k3j.j;
            if (arrayList != null) {
                f3j f3j = this.c;
                for (tt7 tt7 : arrayList) {
                    String j = tt7.j();
                    Intrinsics.checkNotNullExpressionValue(j, "getName(...)");
                    String f = tt7.f();
                    Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
                    k3j.k(f3j.a(f3j, null, j, null, f, 477));
                }
            }
        } else {
            pv7.m(this.b);
        }
        k3j.j = null;
    }

    @Override // com.oplus.aiunit.vision.p5n
    public final void b(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "fileList");
        this.f5738a.j = new ArrayList<>(arrayList);
    }
}
