package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.AiIDPhotoSizeMenuDataAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class pk2 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8537a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pk2(Object obj, int i) {
        this.f8537a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.f8537a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return COUILockScreenPwdInputLayout.b((COUILockScreenPwdInputLayout) obj, view, motionEvent);
            default:
                AiIDPhotoSizeMenuDataAdapter.PhotoSizeViewHolder photoSizeViewHolder = (AiIDPhotoSizeMenuDataAdapter.PhotoSizeViewHolder) obj;
                Intrinsics.checkNotNullParameter(photoSizeViewHolder, "$this_apply");
                int action = motionEvent.getAction();
                if (action == 0) {
                    photoSizeViewHolder.e();
                    return false;
                } else if (action == 1 || action == 3) {
                    photoSizeViewHolder.l();
                    return false;
                } else {
                    kg8.e("AiIDPhotoSizeMenuDataAdapter", "onTouch: action:" + motionEvent.getAction(), null);
                    return false;
                }
        }
    }
}
