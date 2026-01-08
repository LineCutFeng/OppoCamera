package com.oplus.aiunit.vision;

import android.util.Log;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditShortcutLoadingType;
import com.oplus.gallery.explorepage.view.SingleLineLayout;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitEraserMenu;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.EraserType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class g36 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4402a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g36(Object obj, int i) {
        this.f4402a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f4402a;
        Object obj = this.b;
        switch (i) {
            case 0:
                EditShortcutAlbumSetFragment editShortcutAlbumSetFragment = (EditShortcutAlbumSetFragment) obj;
                int i2 = EditShortcutAlbumSetFragment.q0;
                Intrinsics.checkNotNullParameter(editShortcutAlbumSetFragment, "this$0");
                if (e8k.g()) {
                    kg8.c("EditShortcutAlbumSetFragment", 3, s36.INSTANCE);
                    return;
                } else if (editShortcutAlbumSetFragment.m0 != EditShortcutLoadingType.None) {
                    kg8.c("EditShortcutAlbumSetFragment", 3, new t36(editShortcutAlbumSetFragment));
                    return;
                } else {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(editShortcutAlbumSetFragment), Dispatchers.getIO(), null, new u36(editShortcutAlbumSetFragment, null), 2, null);
                    return;
                }
            case 1:
                yrd.invoke$lambda$0((zrd) obj, view);
                return;
            case 2:
                SingleLineLayout singleLineLayout = (SingleLineLayout) obj;
                int i3 = SingleLineLayout.f;
                Intrinsics.checkNotNullParameter(singleLineLayout, "this$0");
                Function1<? super Integer, Unit> function1 = singleLineLayout.d;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(singleLineLayout.indexOfChild(view)));
                    return;
                }
                return;
            case 3:
                ial ial = (ial) obj;
                int i4 = ial.v;
                Intrinsics.checkNotNullParameter(ial, "this$0");
                ial.c(ial.n);
                return;
            default:
                DeToolkitEraserMenu deToolkitEraserMenu = (DeToolkitEraserMenu) obj;
                int i5 = DeToolkitEraserMenu.l;
                Intrinsics.checkNotNullParameter(deToolkitEraserMenu, "this$0");
                deToolkitEraserMenu.a(view);
                deToolkitEraserMenu.c(EraserType.PointEraser);
                if (deToolkitEraserMenu.b == null) {
                    Log.d("PAINT:DeToolkitStrokeSeeker", "current stroke view is null");
                    deToolkitEraserMenu.b(deToolkitEraserMenu.f16279a.get(Paint.Stroke.TYPE3));
                    return;
                }
                return;
        }
    }
}
