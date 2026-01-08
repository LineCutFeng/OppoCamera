package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class qbk implements DialogInterface.OnKeyListener {
    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        int i2 = SharedAlbumAccountInviteFragment.q0;
        if (i != 4 || keyEvent.getAction() != 0) {
            return false;
        }
        dialogInterface.dismiss();
        return false;
    }
}
