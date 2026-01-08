package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.mappage.MapViewFragment;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailSeekBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class fkk implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4179a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fkk(Object obj, int i) {
        this.f4179a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Boolean bool;
        int i = this.f4179a;
        Object obj = this.b;
        switch (i) {
            case 0:
                jkk jkk = (jkk) obj;
                Intrinsics.checkNotNullParameter(jkk, "this$0");
                if (!e8k.g()) {
                    jkk.c.h.invoke();
                    return;
                }
                return;
            case 1:
                MapViewFragment mapViewFragment = (MapViewFragment) obj;
                int i2 = MapViewFragment.I0;
                Intrinsics.checkNotNullParameter(mapViewFragment, "this$0");
                IMapAbility iMapAbility = mapViewFragment.g0;
                if (iMapAbility != null) {
                    bool = Boolean.valueOf(iMapAbility.J6(mapViewFragment.w0));
                } else {
                    bool = null;
                }
                if (bool != null) {
                    bool.booleanValue();
                    IMapAbility iMapAbility2 = mapViewFragment.g0;
                    if (iMapAbility2 != null) {
                        iMapAbility2.V0(mapViewFragment.w0, !bool.booleanValue());
                        return;
                    }
                    return;
                }
                return;
            default:
                OLiveThumbnailSeekBar oLiveThumbnailSeekBar = (OLiveThumbnailSeekBar) obj;
                int i3 = OLiveThumbnailSeekBar.h;
                Intrinsics.checkNotNullParameter(oLiveThumbnailSeekBar, "this$0");
                Function0<Unit> function0 = oLiveThumbnailSeekBar.g;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
        }
    }
}
