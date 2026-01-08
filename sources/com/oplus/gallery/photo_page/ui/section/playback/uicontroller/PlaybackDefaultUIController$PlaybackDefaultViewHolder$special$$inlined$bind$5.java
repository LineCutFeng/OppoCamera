package com.oplus.gallery.photo_page.ui.section.playback.uicontroller;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a;
import com.oplus.gallery.photo_page.widget.autostepsize.AutoStepSizeFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PlaybackBaseUIController.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0010\b\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/view/View;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/gallery/photo_page/ui/section/playback/uicontroller/a$b;", "VH", "kotlin.jvm.PlatformType", "invoke", "()Landroid/view/View;", "com/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackBaseUIController$PlaybackViewHolder$bind$1", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPlaybackBaseUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackBaseUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackBaseUIController$PlaybackViewHolder$bind$1\n*L\n1#1,495:1\n*E\n"})
/* loaded from: classes9.dex */
public final class PlaybackDefaultUIController$PlaybackDefaultViewHolder$special$$inlined$bind$5 extends Lambda implements Function0<AutoStepSizeFrameLayout> {
    final /* synthetic */ int $id;
    final /* synthetic */ a.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackDefaultUIController$PlaybackDefaultViewHolder$special$$inlined$bind$5(a.b bVar, int i) {
        super(0);
        this.this$0 = bVar;
        this.$id = i;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.gallery.photo_page.widget.autostepsize.AutoStepSizeFrameLayout, android.view.View] */
    @Override // kotlin.jvm.functions.Function0
    public final AutoStepSizeFrameLayout invoke() {
        return this.this$0.b.findViewById(this.$id);
    }
}
