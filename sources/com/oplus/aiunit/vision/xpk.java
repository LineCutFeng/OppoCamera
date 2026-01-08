package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.button.SimpleButtonGroupCtrl;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.oplus.cloudkitlib.metadata.b;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListAdapter;
import com.oplus.tbl.exoplayer2.decoder.DecoderCounters;
import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class xpk implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12220a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xpk(int i, Object obj, Object obj2) {
        this.f12220a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12220a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                SimpleButtonGroupCtrl.a((SimpleButtonGroupCtrl) obj2, (COUIButton) obj);
                return;
            case 1:
                b bVar = (b) obj2;
                jnl jnl = (jnl) obj;
                Intrinsics.checkNotNullParameter(bVar, "$iMetaDataListener");
                Intrinsics.checkNotNullParameter(jnl, "$syncLock");
                kg8.e("CloudDebugUtil", "backupMetaData debug on error", null);
                CloudKitError cloudKitError = CloudKitError.ERROR_BACKUP_RESPONSE;
                Intrinsics.checkNotNull(cloudKitError);
                bVar.h(cloudKitError);
                jnl.a(new lnl(cloudKitError));
                return;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj2;
                zye zye = (zye) obj;
                Intrinsics.checkNotNullParameter(recyclerView, "$it");
                Intrinsics.checkNotNullParameter(zye, "this$0");
                recyclerView.scrollToPosition(zye.c.getItemCount() - 1);
                return;
            case 3:
                PhotoCastingDeviceListAdapter.b bVar2 = (PhotoCastingDeviceListAdapter.b) obj2;
                ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) obj;
                int i2 = PhotoCastingDeviceListAdapter.b.g;
                Intrinsics.checkNotNullParameter(bVar2, "this$0");
                Intrinsics.checkNotNullParameter(layoutParams, "$it");
                bVar2.c.setLayoutParams(layoutParams);
                return;
            default:
                ((VideoRendererEventListener.EventDispatcher) obj2).lambda$disabled$8((DecoderCounters) obj);
                return;
        }
    }
}
