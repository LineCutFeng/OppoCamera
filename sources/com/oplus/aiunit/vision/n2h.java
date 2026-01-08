package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoTrackViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoTrackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTrackViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/track/PhotoTrackViewModel$trackEnterEventFromPickedPage$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,407:1\n215#2,2:408\n*S KotlinDebug\n*F\n+ 1 PhotoTrackViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/track/PhotoTrackViewModel$trackEnterEventFromPickedPage$2\n*L\n215#1:408,2\n*E\n"})
/* loaded from: classes8.dex */
public final class n2h extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $fromPage;
    final /* synthetic */ h2h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n2h(h2h h2h, String str) {
        super(1);
        this.this$0 = h2h;
        this.$fromPage = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006d, code lost:
        if (r3.k() == true) goto L_0x0071;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.gallery.foundation.tracing.track.SingleTrack r11) {
        /*
            r10 = this;
            java.lang.String r0 = "track"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.oplus.aiunit.vision.h2h r0 = r10.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r0.c
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = com.oplus.aiunit.vision.e7j.f(r0)
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x001a
            java.lang.String r0 = r0.f
            if (r0 != 0) goto L_0x001b
        L_0x001a:
            r0 = r1
        L_0x001b:
            com.oplus.aiunit.vision.h2h r2 = r10.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r2 = r2.c
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r2 = r2.J()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$DataSource> r2 = r2.f
            java.lang.Object r2 = r2.getValue()
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$DataSource r2 = (com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.DataSource) r2
            if (r2 == 0) goto L_0x0039
            android.os.Bundle r2 = r2.j
            if (r2 == 0) goto L_0x0039
            java.lang.String r3 = "key_view_type"
            java.lang.String r2 = r2.getString(r3)
            if (r2 != 0) goto L_0x003a
        L_0x0039:
            r2 = r1
        L_0x003a:
            com.oplus.aiunit.vision.h2h r3 = r10.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r3 = r3.c
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r3 = r3.J()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$DataSource> r3 = r3.f
            java.lang.Object r3 = r3.getValue()
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$DataSource r3 = (com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.DataSource) r3
            if (r3 == 0) goto L_0x005a
            android.os.Bundle r3 = r3.j
            if (r3 == 0) goto L_0x005a
            java.lang.String r4 = "key_crop"
            java.lang.String r3 = r3.getString(r4)
            if (r3 != 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r1 = r3
        L_0x005a:
            com.oplus.aiunit.vision.h2h r3 = r10.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r3 = r3.c
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r3 = r3.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r3 = com.oplus.aiunit.vision.e7j.f(r3)
            if (r3 == 0) goto L_0x0070
            boolean r3 = r3.k()
            r4 = 1
            if (r3 != r4) goto L_0x0070
            goto L_0x0071
        L_0x0070:
            r4 = 0
        L_0x0071:
            if (r4 == 0) goto L_0x0076
            java.lang.String r3 = "2"
            goto L_0x0078
        L_0x0076:
            java.lang.String r3 = "1"
        L_0x0078:
            com.oplus.aiunit.vision.que r4 = com.oplus.aiunit.vision.que.b
            java.lang.String r4 = r4.a(r0)
            java.lang.String r5 = "photo_path"
            r11.putProperty(r5, r4)
            java.lang.String r4 = "file_type"
            r11.putProperty(r4, r3)
            com.oplus.aiunit.vision.h2h r3 = r10.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r3 = r3.c
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r3 = r3.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r3 = com.oplus.aiunit.vision.e7j.f(r3)
            if (r3 == 0) goto L_0x00a8
            com.oplus.gallery.foundation.util.collections.ExtraMap r4 = r3.k
            java.lang.String r5 = "dateTakenInMs"
            r6 = 0
            r8 = 2
            r9 = 0
            long r3 = com.oplus.gallery.foundation.util.collections.ExtraMap.getLong$default(r4, r5, r6, r8, r9)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            goto L_0x00a9
        L_0x00a8:
            r3 = 0
        L_0x00a9:
            java.lang.String r4 = "photo_time"
            r11.putProperty(r4, r3)
            com.oplus.aiunit.vision.h2h r3 = r10.this$0
            java.lang.String r10 = r10.$fromPage
            com.oplus.gallery.foundation.util.collections.ExtraMap r10 = r3.h(r10, r0, r2, r1)
            java.util.Set r10 = r10.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L_0x00bf:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L_0x00d9
            java.lang.Object r0 = r10.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            r11.putProperty(r1, r0)
            goto L_0x00bf
        L_0x00d9:
            r11.save()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n2h.invoke(com.oplus.gallery.foundation.tracing.track.SingleTrack):void");
    }
}
