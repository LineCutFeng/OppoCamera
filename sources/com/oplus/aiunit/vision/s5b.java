package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntelliFuncSwitchHelper.kt */
@SourceDebugExtension({"SMAP\nIntelliFuncSwitchHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntelliFuncSwitchHelper.kt\ncom/oplus/gallery/settingpage/IntelliFuncSwitchHelper$updateDownloadState$1$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,273:1\n29#2:274\n81#3:275\n*S KotlinDebug\n*F\n+ 1 IntelliFuncSwitchHelper.kt\ncom/oplus/gallery/settingpage/IntelliFuncSwitchHelper$updateDownloadState$1$1\n*L\n155#1:274\n155#1:275\n*E\n"})
/* loaded from: classes10.dex */
public final class s5b extends Lambda implements Function2<Integer, Long, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $block;
    final /* synthetic */ Application $context;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s5b(Application application, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$context = application;
        this.$block = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l) {
        invoke(num.intValue(), l.longValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v11 */
    public final void invoke(int i, long j) {
        kg8.b("IntelliFuncSwitchHelper", 5, "state:" + i + ", fullSize:" + j);
        if (j > 0) {
            Application application = this.$context;
            Intrinsics.checkNotNullExpressionValue(application, "$context");
            Context applicationContext = application.getApplicationContext();
            Throwable th = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            yla yla = (yla) (galleryApplication != 0 ? galleryApplication.a(yla.class) : th);
            if (yla != null) {
                try {
                    yla.h2(j, "intelligent_plugin_size");
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        this.$block.invoke(Boolean.valueOf(i == 4));
    }
}
