package com.oplus.aiunit.vision;

import android.view.View;
import androidx.lifecycle.ViewModelKt;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumSetView;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.oplus.sharealbum.bean.InviteMsg;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class whc implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11696a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ whc(int i, Object obj, Object obj2) {
        this.f11696a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        InviteMsg inviteMsg;
        int i2 = this.f11696a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                MediaAlbumSetView mediaAlbumSetView = (MediaAlbumSetView) obj2;
                thc thc = (thc) obj;
                int i3 = MediaAlbumSetView.i;
                Intrinsics.checkNotNullParameter(mediaAlbumSetView, "this$0");
                Intrinsics.checkNotNullParameter(thc, "$entry");
                Function1<? super thc, Unit> function1 = mediaAlbumSetView.h;
                if (function1 != null) {
                    function1.invoke(thc);
                    return;
                }
                return;
            case 1:
                rv1 rv1 = (rv1) obj2;
                kdk kdk = (kdk) obj;
                int i4 = kdk.m;
                Intrinsics.checkNotNullParameter(kdk, "this$0");
                if (rv1 != null && (inviteMsg = (InviteMsg) rv1.f9641a) != null) {
                    Function2<View, InviteMsg, Unit> function2 = kdk.g;
                    Intrinsics.checkNotNull(view);
                    function2.invoke(view, inviteMsg);
                    return;
                }
                return;
            default:
                COUICheckBox cOUICheckBox = (COUICheckBox) obj2;
                ShareViewBinding shareViewBinding = (ShareViewBinding) obj;
                Intrinsics.checkNotNullParameter(shareViewBinding, "this$0");
                boolean z2 = true;
                if (cOUICheckBox != null) {
                    if (cOUICheckBox.getState() == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 0;
                    } else {
                        i = 2;
                    }
                    cOUICheckBox.setState(i);
                }
                ShareInnerViewModel shareInnerViewModel = shareViewBinding.T;
                if (shareInnerViewModel != null) {
                    if (cOUICheckBox == null || cOUICheckBox.getState() != 2) {
                        z2 = false;
                    }
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(shareInnerViewModel), tfj.f(Dispatchers.INSTANCE), null, new x7k(z2, shareInnerViewModel, null), 2, null);
                    return;
                }
                return;
        }
    }
}
