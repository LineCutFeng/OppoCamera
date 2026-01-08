package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerManagementAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StickerRecentManagementDialog.kt */
/* loaded from: classes10.dex */
public final class qal extends ial {
    public static final /* synthetic */ int z = 0;
    public final Context w;
    public final CoroutineScope x;
    public final cna y;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qal(Context context, LifecycleCoroutineScope lifecycleCoroutineScope, cna cna) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "stickerContext");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(cna, "stickerCallback");
        this.w = context;
        this.x = lifecycleCoroutineScope;
        this.y = cna;
    }

    @Override // com.oplus.aiunit.vision.ial
    public final void a() {
        MenuItem menuItem = this.n;
        if (menuItem != null) {
            menuItem.setVisible(true);
        }
        MenuItem menuItem2 = this.l;
        if (menuItem2 != null) {
            menuItem2.setVisible(false);
        }
        MenuItem menuItem3 = this.m;
        if (menuItem3 != null) {
            menuItem3.setVisible(false);
        }
        COUIToolbar cOUIToolbar = this.k;
        if (cOUIToolbar != null) {
            cOUIToolbar.setNavigationIcon(R$drawable.picture3d_editor_ic_cancel_normal);
            cOUIToolbar.setSubtitle("");
        }
        TextView textView = this.q;
        if (textView != null) {
            textView.setVisibility(0);
        }
        View view = this.p;
        if (view != null) {
            view.setVisibility(0);
        }
        COUIToolbar cOUIToolbar2 = this.k;
        if (cOUIToolbar2 != null) {
            cOUIToolbar2.setTitle(this.w.getString(R$string.picture3d_title_select_sticker));
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.y.v();
        super.onBackPressed();
    }

    @Override // com.oplus.aiunit.vision.ial, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a();
        COUIToolbar cOUIToolbar = this.k;
        if (cOUIToolbar != null) {
            cOUIToolbar.setNavigationOnClickListener(new lal(this, 0));
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StickerManagementAdapter stickerManagementAdapter = new StickerManagementAdapter(context, this.h.c - b(), this.x, new nal(this));
        this.s = stickerManagementAdapter;
        COUIRecyclerView cOUIRecyclerView = this.r;
        if (cOUIRecyclerView != null) {
            stickerManagementAdapter.f = true;
            cOUIRecyclerView.setAdapter(stickerManagementAdapter);
        }
        this.y.q();
    }
}
