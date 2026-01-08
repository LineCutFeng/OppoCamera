package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoContainerSection.kt */
@SourceDebugExtension({"SMAP\nPhotoContainerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$disappearTransitionViewRunnable$2\n+ 2 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,3052:1\n17#2:3053\n*S KotlinDebug\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$disappearTransitionViewRunnable$2\n*L\n443#1:3053\n*E\n"})
/* loaded from: classes9.dex */
public final class ggf extends Lambda implements Function0<Runnable> {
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
            return "[disappearTransitionViewRunnable] show TransitionView timeout, need to disappear";
        }
    }

    /* compiled from: Runnable.kt */
    @SourceDebugExtension({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$disappearTransitionViewRunnable$2\n*L\n1#1,18:1\n444#2,3:19\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoContainerSection f4573a;

        public b(PhotoContainerSection photoContainerSection) {
            this.f4573a = photoContainerSection;
        }

        @Override // java.lang.Runnable
        public final void run() {
            kg8.i("PhotoContainerSection", a.INSTANCE, 2);
            this.f4573a.p0();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ggf(PhotoContainerSection photoContainerSection) {
        super(0);
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Runnable invoke() {
        return new b(this.this$0);
    }
}
