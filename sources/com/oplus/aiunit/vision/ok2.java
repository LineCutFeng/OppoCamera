package com.oplus.aiunit.vision;

import android.view.KeyEvent;
import android.view.View;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.snackbar.COUINotificationSnackBar;
import com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ok2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8092a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ ok2(KeyEvent.Callback callback, int i) {
        this.f8092a = i;
        this.b = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f8092a;
        KeyEvent.Callback callback = this.b;
        switch (i) {
            case 0:
                COUILockScreenPwdInputLayout.a((COUILockScreenPwdInputLayout) callback, view);
                return;
            case 1:
                ((COUINotificationSnackBar) callback).lambda$setOnClick$0(view);
                return;
            default:
                SetAsWallpaperActivity.p.a((SetAsWallpaperActivity) callback, view);
                return;
        }
    }
}
