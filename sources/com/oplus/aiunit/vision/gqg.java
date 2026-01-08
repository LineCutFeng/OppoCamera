package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPlaybackSection.kt */
@SourceDebugExtension({"SMAP\nPhotoPlaybackSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackSection.kt\ncom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection$fadeInView$1$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1308:1\n1#2:1309\n*E\n"})
/* loaded from: classes9.dex */
public final class gqg extends Lambda implements Function2<COUISpringAnimation, Float, Unit> {
    final /* synthetic */ PhotoPlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gqg(PhotoPlaybackSection photoPlaybackSection) {
        super(2);
        this.this$0 = photoPlaybackSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(COUISpringAnimation cOUISpringAnimation, Float f) {
        invoke(cOUISpringAnimation, f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(COUISpringAnimation cOUISpringAnimation, float f) {
        ViewGroup viewGroup = this.this$0.h;
        if (viewGroup != null) {
            this.this$0.o0(viewGroup.getAlpha());
        }
    }
}
