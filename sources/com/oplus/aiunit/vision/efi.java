package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$string;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RatioOptionConfig.kt */
@SourceDebugExtension({"SMAP\nRatioOptionConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RatioOptionConfig.kt\ncom/oplus/gallery/videoeditorpage/video/config/RatioOptionConfigKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,157:1\n12524#2,2:158\n*S KotlinDebug\n*F\n+ 1 RatioOptionConfig.kt\ncom/oplus/gallery/videoeditorpage/video/config/RatioOptionConfigKt\n*L\n156#1:158,2\n*E\n"})
/* loaded from: classes11.dex */
public final class efi {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f3664a = LazyKt.lazy(a.INSTANCE);
    public static final List<dfi> b = CollectionsKt.listOf((Object[]) new dfi[]{new dfi(1.0f, 2, R$string.videoeditor_editor_text_rotate_ratio_1x1, R$drawable.videoeditor_transform_ic_aspect_ratio_1_1), new dfi(1.3333334f, 3, R$string.videoeditor_editor_text_rotate_ratio_4x3, R$drawable.videoeditor_transform_ic_aspect_ratio_4_3), new dfi(0.75f, 4, R$string.videoeditor_editor_text_rotate_ratio_3x4, R$drawable.videoeditor_transform_ic_aspect_ratio_3_4), new dfi(1.7777778f, 5, R$string.videoeditor_editor_text_rotate_ratio_16x9, R$drawable.videoeditor_transform_ic_aspect_ratio_16_9), new dfi(0.5625f, 6, R$string.videoeditor_editor_text_rotate_ratio_9x16, R$drawable.videoeditor_transform_ic_aspect_ratio_9_16), new dfi(1.5f, 7, R$string.videoeditor_text_aspect_ratio_adjust_3v2, R$drawable.videoeditor_transform_ic_aspect_ratio_3_2), new dfi(0.6666667f, 8, R$string.videoeditor_text_aspect_ratio_adjust_2v3, R$drawable.videoeditor_transform_ic_aspect_ratio_2_3), new dfi(2.4f, 9, R$string.videoeditor_transform_ic_aspect_ratio_film, R$drawable.videoeditor_transform_ic_aspect_ratio_film)});

    /* compiled from: RatioOptionConfig.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<float[]> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final float[] invoke() {
            return new float[]{1.0f, 1.3333334f, 0.75f, 1.7777778f, 0.5625f};
        }
    }

    public static final List<dfi> a(float f, boolean z) {
        List createListBuilder = CollectionsKt.createListBuilder();
        if (z) {
            createListBuilder.add(new dfi(0.0f, 1, R$string.videoeditor_text_aspect_ratio_adjust_free, R$drawable.videoeditor_transform_ic_aspect_ratio_free));
        }
        createListBuilder.add(new dfi(f, 0, R$string.videoeditor_editor_text_rotate_ratio_original, R$drawable.videoeditor_transform_ic_aspect_ratio_original));
        createListBuilder.addAll(b);
        return CollectionsKt.build(createListBuilder);
    }
}
