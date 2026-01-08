package com.oplus.aiunit.vision;

import android.net.Uri;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.widgetpage.ui.cardwidget.set.WidgetSetViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class sfd implements o9e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9903a;
    public final /* synthetic */ BaseViewModel b;

    public /* synthetic */ sfd(BaseViewModel baseViewModel, int i) {
        this.f9903a = i;
        this.b = baseViewModel;
    }

    @Override // com.oplus.aiunit.vision.o9e
    public final void onContentChanged(a aVar, Uri uri) {
        int i = this.f9903a;
        BaseViewModel baseViewModel = this.b;
        switch (i) {
            case 0:
                MyAlbumSetViewModel.D((MyAlbumSetViewModel) baseViewModel, aVar, uri);
                return;
            default:
                WidgetSetViewModel widgetSetViewModel = (WidgetSetViewModel) baseViewModel;
                Intrinsics.checkNotNullParameter(widgetSetViewModel, "this$0");
                Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
                kg8.e("WidgetSetViewModel", "onContentChanged: ", null);
                Job unused = BuildersKt__Builders_commonKt.launch$default(widgetSetViewModel, widgetSetViewModel.getReloadTask(Dispatchers.INSTANCE), null, new WidgetSetViewModel.b(aVar, widgetSetViewModel, null), 2, null);
                return;
        }
    }
}
