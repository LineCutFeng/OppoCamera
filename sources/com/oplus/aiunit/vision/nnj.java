package com.oplus.aiunit.vision;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.Display;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SectionExt.kt */
@SourceDebugExtension({"SMAP\nSectionExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionExt.kt\ncom/oplus/gallery/concisephotopage/ui/section/SectionExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,105:1\n1#2:106\n*E\n"})
/* loaded from: classes8.dex */
public final class nnj {
    public static final void a(Display display, cla cla) {
        Intrinsics.checkNotNullParameter(cla, "<this>");
        Intrinsics.checkNotNullParameter(display, IndexProtocol.CONFIG_DISPLAY);
        FragmentActivity activity = ((PhotoFragment) cla.w1()).getActivity();
        if (activity == null) {
            kg8.P("SectionExt", null, lnj.INSTANCE, 2);
            return;
        }
        Intent intent = activity.getIntent();
        if (intent == null) {
            kg8.i("SectionExt", mnj.INSTANCE, 2);
            return;
        }
        kg8.i("SectionExt", new jnj(display, cla), 2);
        View decorView = activity.getWindow().getDecorView();
        decorView.setForeground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
        Intrinsics.checkNotNullExpressionValue(decorView, "apply(...)");
        decorView.postOnAnimation(new vn1(decorView, cla, intent, display, activity, 1));
    }
}
