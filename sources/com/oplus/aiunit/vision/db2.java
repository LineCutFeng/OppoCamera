package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder;
import com.oplus.aiunit.vision.ljk;
import com.oplus.aiunit.vision.naj;
import com.oplus.aiunit.vision.y27;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOPredicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class db2 implements COUISecurityAlertDialogBuilder.OnSelectedListener, COUICheckBox.OnStateChangeListener, ljk.d, IOFunction, IOPredicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f3180a;
    public final /* synthetic */ Object b;

    public /* synthetic */ db2(Object obj, Object obj2) {
        this.f3180a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.vision.ljk.d
    public final void a(boolean z, Bitmap bitmap, yyl yyl) {
        y27.n.invokeSuspend$lambda$0((y27) this.f3180a, (zd6.b) this.b, z, bitmap, yyl);
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return FileUtils.lambda$listFilesAndDirs$11((IOFileFilter) this.f3180a, (IOFileFilter) this.b, (File) obj);
    }

    @Override // com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder.OnSelectedListener
    public final void onSelected(int i, boolean z) {
        BottomMenuHelper.d0.invoke$lambda$0((BottomMenuHelper) this.f3180a, (Function0) this.b, i, z);
    }

    @Override // com.coui.appcompat.checkbox.COUICheckBox.OnStateChangeListener
    public final void onStateChanged(COUICheckBox cOUICheckBox, int i) {
        NotificationAction.a.C0771a aVar = (NotificationAction.a.C0771a) this.f3180a;
        Intrinsics.checkNotNullParameter(aVar, "$viewData");
        ((naj.a) aVar).f7513a.putBoolean("key_is_remember_choice_checked", ((COUICheckBox) this.b).isChecked());
    }

    @Override // org.apache.commons.io.function.IOPredicate
    public final boolean test(Object obj) {
        return ((IOPredicate) this.f3180a).lambda$and$1((IOPredicate) this.b, obj);
    }
}
