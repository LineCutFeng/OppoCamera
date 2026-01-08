package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuShareActionRule;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuShareActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuShareActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuShareActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuShareActionRule$execute$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,377:1\n215#2,2:378\n*S KotlinDebug\n*F\n+ 1 PhotoMenuShareActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuShareActionRule$execute$1\n*L\n102#1:378,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ieg extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ PhotoMenuShareActionRule this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ieg(PhotoMenuShareActionRule photoMenuShareActionRule) {
        super(1);
        this.this$0 = photoMenuShareActionRule;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        String str;
        String str2;
        String str3;
        Bundle bundle;
        String string;
        Bundle bundle2;
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        InvokeFrom value = this.this$0.c.J().e.getValue();
        String str4 = "";
        if (value == null || (str = value.b) == null) {
            str = str4;
        }
        h2h a0 = this.this$0.c.a0();
        a0.getClass();
        Intrinsics.checkNotNullParameter(str, "fromPage");
        if (ArraysKt.contains((String[]) a0.f.getValue(), str)) {
            PhotoItemViewData f = e7j.f(this.this$0.c.H());
            if (f == null || (str2 = f.f) == null) {
                str2 = str4;
            }
            PhotoInputArgumentsViewModel.DataSource value2 = this.this$0.c.J().f.getValue();
            if (value2 == null || (bundle2 = value2.j) == null || (str3 = bundle2.getString("key_view_type")) == null) {
                str3 = str4;
            }
            PhotoInputArgumentsViewModel.DataSource value3 = this.this$0.c.J().f.getValue();
            if (!(value3 == null || (bundle = value3.j) == null || (string = bundle.getString("key_crop")) == null)) {
                str4 = string;
            }
            for (Map.Entry<String, Object> entry : this.this$0.c.a0().h(str, str2, str3, str4).entrySet()) {
                singleTrack.putProperty(entry.getKey(), entry.getValue());
            }
        }
        singleTrack.save();
    }
}
