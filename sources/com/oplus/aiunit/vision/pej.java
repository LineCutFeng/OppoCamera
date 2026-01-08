package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ScanPluginSupportCheckStrategy.kt */
@SourceDebugExtension({"SMAP\nScanPluginSupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanPluginSupportCheckStrategy.kt\ncom/oplus/gallery/framework/abilities/scan/modeldownload/ScanPluginSupportCheckStrategy\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,126:1\n29#2:127\n81#3:128\n*S KotlinDebug\n*F\n+ 1 ScanPluginSupportCheckStrategy.kt\ncom/oplus/gallery/framework/abilities/scan/modeldownload/ScanPluginSupportCheckStrategy\n*L\n62#1:127\n62#1:128\n*E\n"})
/* loaded from: classes9.dex */
public abstract class pej {

    /* renamed from: a  reason: collision with root package name */
    public final t1a f8474a;
    public zfi b;

    /* compiled from: ScanPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $value;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$value = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setAbilityDownloading, value: " + this.$value;
        }
    }

    public pej(t1a t1a) {
        this.f8474a = t1a;
    }

    public final void a() {
        kg8.l(d(), 3, "destroy ", null);
        zfi zfi = this.b;
        if (zfi != null) {
            zfi.d();
        }
        this.b = null;
    }

    public abstract List<hca<Bundle, Unit>> b(Context context);

    public abstract x1a c();

    public abstract String d();

    public final void e(boolean z) {
        kg8.c(d(), 3, new a(z));
        t1a t1a = this.f8474a;
        if (t1a != null) {
            t1a.g(z);
        }
    }

    public abstract void f(Context context, yla yla);
}
