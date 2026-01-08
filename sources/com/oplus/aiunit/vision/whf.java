package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoContainerSection.kt */
@SourceDebugExtension({"SMAP\nPhotoContainerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$restorePagerItemAnimatorFallback$2\n+ 2 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,3052:1\n17#2:3053\n*S KotlinDebug\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$restorePagerItemAnimatorFallback$2\n*L\n558#1:3053\n*E\n"})
/* loaded from: classes9.dex */
public final class whf extends Lambda implements Function0<Runnable> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[restorePagerItemAnimatorFallback] enable ItemAnimator";
        }
    }

    /* compiled from: Runnable.kt */
    @SourceDebugExtension({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$restorePagerItemAnimatorFallback$2\n*L\n1#1,18:1\n559#2,3:19\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoContainerSection f11697a;

        public b(PhotoContainerSection photoContainerSection) {
            this.f11697a = photoContainerSection;
        }

        @Override // java.lang.Runnable
        public final void run() {
            kg8.c("PhotoContainerSection", 3, a.INSTANCE);
            PhotoContainerSection.b0(this.f11697a);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public whf(PhotoContainerSection photoContainerSection) {
        super(0);
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Runnable invoke() {
        return new b(this.this$0);
    }
}
