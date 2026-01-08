package com.oplus.aiunit.vision;

import android.text.Editable;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.oplus.aiunit.vision.ld6;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.view.GroupPhotoStateView;
import com.oplus.gallery.sharepage.SendMediaFragment;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class qk2 implements COUIInputView.OnEditTextChangeListener, n2l.a, ld6.b, by2, bkl, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9029a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qk2(Object obj, int i) {
        this.f9029a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.by2
    public final void a() {
        xvj.a((SendMediaFragment) this.b);
    }

    @Override // com.coui.appcompat.edittext.COUIInputView.OnEditTextChangeListener
    public final void afterTextChange(Editable editable) {
        COUILockScreenPwdInputLayout.c((COUILockScreenPwdInputLayout) this.b, editable);
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        xf9 xf9 = (xf9) this.b;
        Intrinsics.checkNotNullParameter(xf9, "this$0");
        xf9.d();
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        int i = this.f9029a;
        Object obj = this.b;
        switch (i) {
            case 4:
                return sn4.a("intent getIntExtra exception:", (Exception) obj);
            default:
                return FileUtils.b((File) obj);
        }
    }

    @Override // com.oplus.aiunit.vision.ld6.b
    public final void onAnimationEnd() {
        GroupPhotoStateView groupPhotoStateView = (GroupPhotoStateView) this.b;
        int i = GroupPhotoStateView.g;
        Intrinsics.checkNotNullParameter(groupPhotoStateView, "this$0");
        groupPhotoStateView.setVisibility(0);
    }
}
