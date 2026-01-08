package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.heytap.cloudkit.libsync.metadata.ICompleteRecoveryCallback;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.jle;
import com.oplus.cloudkitlib.metadata.a;
import com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOIterator;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class co implements ICompleteRecoveryCallback, AsyncLayoutInflater.OnInflateFinishedListener, fel.a, haa, PhotoEditorView.h, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f2917a;

    public /* synthetic */ co(Object obj) {
        this.f2917a = obj;
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) this.f2917a;
        Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
        AlertDialog alertDialog = integratePermissionManager.f;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        integratePermissionManager.i();
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.u2.invoke$lambda$1((jle) this.f2917a);
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return ((IOIterator) this.f2917a).next();
    }

    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
        MediaAlbumItemView mediaAlbumItemView = (MediaAlbumItemView) this.f2917a;
        int i2 = MediaAlbumItemView.q;
        Intrinsics.checkNotNullParameter(mediaAlbumItemView, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        mediaAlbumItemView.addView(view, new LinearLayout.LayoutParams(-1, -2));
        mediaAlbumItemView.setClipToPadding(false);
        mediaAlbumItemView.setClipChildren(false);
        mediaAlbumItemView.setGravity(16);
        mediaAlbumItemView.f13309a = (TextView) mediaAlbumItemView.findViewById(R$id.media_file_count);
        mediaAlbumItemView.b = (TextView) mediaAlbumItemView.findViewById(R$id.media_type_text);
        mediaAlbumItemView.c = (ImageView) mediaAlbumItemView.findViewById(R$id.media_type_icon);
        mediaAlbumItemView.d = (COUIHintRedDot) mediaAlbumItemView.findViewById(R$id.red_dot);
        mediaAlbumItemView.e = mediaAlbumItemView.findViewById(R$id.media_type_container);
        mediaAlbumItemView.f = mediaAlbumItemView.findViewById(R$id.item_divider);
        mediaAlbumItemView.g = (ImageView) mediaAlbumItemView.findViewById(R$id.media_file_status_icon);
        mediaAlbumItemView.h = (ImageView) mediaAlbumItemView.findViewById(R$id.media_type_arrow);
        mediaAlbumItemView.i = (ImageView) mediaAlbumItemView.findViewById(R$id.media_type_action_status_icon);
        mediaAlbumItemView.l = Boolean.TRUE;
        thc thc = mediaAlbumItemView.k;
        if (thc != null) {
            mediaAlbumItemView.a(thc);
        }
        Boolean bool = mediaAlbumItemView.m;
        if (bool != null) {
            mediaAlbumItemView.setItemDividerVisibility(bool.booleanValue());
        }
        Boolean bool2 = mediaAlbumItemView.n;
        if (bool2 != null) {
            mediaAlbumItemView.setEnabled(bool2.booleanValue());
        }
        View.OnClickListener onClickListener = mediaAlbumItemView.o;
        if (onClickListener != null) {
            mediaAlbumItemView.setActionStatusIconClickListener(onClickListener);
        }
        View view2 = mediaAlbumItemView.e;
        if (view2 != null) {
            view2.setLayoutDirection(3);
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICompleteRecoveryCallback
    public final void onSuccess(boolean z, boolean z2) {
        a aVar = (a) this.f2917a;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        if (z) {
            tr3.d(aVar.f13282a, "need_clear_and_full_sync", true);
        }
        if (z2) {
            tr3.d(aVar.f13282a, "need_repair_error_data", true);
        }
    }
}
