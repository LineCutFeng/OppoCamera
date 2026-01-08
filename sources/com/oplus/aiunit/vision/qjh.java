package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PortraitBlurRecord.kt */
@SourceDebugExtension({"SMAP\nPortraitBlurRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PortraitBlurRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/portraitblur/PortraitBlurRecord\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n*L\n1#1,104:1\n22#2:105\n*S KotlinDebug\n*F\n+ 1 PortraitBlurRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/portraitblur/PortraitBlurRecord\n*L\n42#1:105\n*E\n"})
/* loaded from: classes10.dex */
public final class qjh extends uz5 {
    public final float i;
    public final float j;
    public final boolean k;
    public final boolean l;
    public final boolean m;

    public qjh() {
        this(false, 0.0f, 0.0f, 31);
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        return d();
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean b(ckl ckl) {
        Intrinsics.checkNotNullParameter(ckl, "info");
        String str = (String) CollectionsKt.firstOrNull((List<? extends Object>) ckl.b());
        if (str != null) {
            return ffg.a(str);
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean i() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean j() {
        return this.m;
    }

    public /* synthetic */ qjh(boolean z, float f, float f2, int i) {
        this((i & 4) != 0 ? 1.4f : f, (i & 8) != 0 ? 0.0f : f2, (i & 1) != 0 ? true : z, false, false);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public qjh(float r8, float r9, boolean r10, boolean r11, boolean r12) {
        /*
            r7 = this;
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$c0 r0 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.c0.f14097a
            r0.getClass()
            java.lang.String r2 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.c0.b
            androidx.collection.ArrayMap r3 = new androidx.collection.ArrayMap
            r3.<init>()
            java.lang.String r0 = "global_key_execute_command"
            java.lang.String r1 = "cmd_portrait_blur"
            r3.put(r0, r1)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            java.lang.String r0 = "should_cached_for_user"
            r3.put(r0, r11)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            java.lang.String r11 = "key_is_preview"
            r3.put(r11, r10)
            java.lang.Float r10 = java.lang.Float.valueOf(r8)
            java.lang.String r11 = "key_aperture"
            r3.put(r11, r10)
            java.lang.Float r10 = java.lang.Float.valueOf(r9)
            java.lang.String r11 = "key_blur_strength"
            r3.put(r11, r10)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r12)
            java.lang.String r11 = "key_effect_image_is_ultra_hdr"
            r3.put(r11, r10)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            r4 = 0
            r5 = 0
            r6 = 12
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r7.i = r8
            r7.j = r9
            r7.k = r12
            r8 = 1
            r7.l = r8
            java.lang.String r8 = "feature_is_support_project_save"
            r9 = 0
            r10 = 4
            boolean r8 = com.oplus.aiunit.vision.bq4.e(r8, r9, r10)
            r7.m = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qjh.<init>(float, float, boolean, boolean, boolean):void");
    }
}
