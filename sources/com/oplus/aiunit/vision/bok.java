package com.oplus.aiunit.vision;

import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.nd6;
import com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.b;
import com.oplus.gallery.photoeditor.widget.layout.TransformCapsuleStateView;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOTriFunction;
import org.apache.commons.io.input.UncheckedFilterInputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class bok implements ListenerSet.Event, COUICheckBox.OnStateChangeListener, n2l.a, nd6.a, z9e, IOTriFunction, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f2456a;

    public /* synthetic */ bok(Object obj) {
        this.f2456a = obj;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return UncheckedFilterInputStream.Q((UncheckedFilterInputStream) this.f2456a, ((Long) obj).longValue());
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        t8n t8n = (t8n) this.f2456a;
        Intrinsics.checkNotNullParameter(t8n, "this$0");
        t8n.d();
    }

    @Override // com.oplus.aiunit.vision.z9e
    public final void i(boolean z) {
        a40 a40 = (a40) this.f2456a;
        Intrinsics.checkNotNullParameter(a40, "this$0");
        kg8.e("AiFilterSheet", "detectFace: hasFace = " + z, null);
        if (z) {
            a40.r.add(85);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.z((SimpleBasePlayer.State) this.f2456a, (Player.Listener) obj);
    }

    @Override // com.oplus.aiunit.vision.nd6.a
    public final void onAnimationEnd() {
        TransformCapsuleStateView transformCapsuleStateView = (TransformCapsuleStateView) this.f2456a;
        int i = TransformCapsuleStateView.x;
        Intrinsics.checkNotNullParameter(transformCapsuleStateView, "this$0");
        transformCapsuleStateView.setVisibility(4);
        transformCapsuleStateView.w.postValue(TransformCapsuleStateView.CapsuleTransformState.INVISIBLE);
        transformCapsuleStateView.j();
    }

    @Override // com.coui.appcompat.checkbox.COUICheckBox.OnStateChangeListener
    public final void onStateChanged(COUICheckBox cOUICheckBox, int i) {
        kg0 kg0 = (kg0) this.f2456a;
        int i2 = b.o;
        bg0 bg0 = null;
        if (i == 2) {
            if (kg0 != null) {
                bg0 = kg0.f6292a;
            }
            if (bg0 != null) {
                bg0.d = 1;
                return;
            }
            return;
        }
        if (kg0 != null) {
            bg0 = kg0.f6292a;
        }
        if (bg0 != null) {
            bg0.d = 0;
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return Integer.valueOf(((InputStream) this.f2456a).read((byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue()));
    }
}
