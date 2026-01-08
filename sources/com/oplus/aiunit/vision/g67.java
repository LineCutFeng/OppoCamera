package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowMetrics;
import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.embedding.SplitPlaceholderRule;
import androidx.window.extensions.core.util.function.Predicate;
import com.oplus.aiunit.vision.ld6;
import com.oplus.aiunit.vision.or9;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import java.nio.file.Path;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.filefilter.EmptyFileFilter;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g67 implements Predicate, v4a, ld6.b, bkl, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4439a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g67(int i, Object obj, Object obj2) {
        this.f4439a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.oplus.aiunit.vision.v4a
    public final void a(boolean z) {
        IBrightenSession iBrightenSession;
        or9 or9 = (or9) this.b;
        IBrightenSession iBrightenSession2 = (IBrightenSession) this.c;
        int i = or9.S;
        Intrinsics.checkNotNullParameter(or9, "this$0");
        Intrinsics.checkNotNullParameter(iBrightenSession2, "$this_apply");
        if (z) {
            synchronized (or9) {
                or9.l = iBrightenSession2;
                kg8.c("HdrImageRendererCompatLHDR", 3, new or9.d(or9));
                if (or9.z && (iBrightenSession = or9.l) != null) {
                    iBrightenSession.D3(IBrightenSession.SessionEvent.START_PRESENTED);
                }
                Unit unit = Unit.INSTANCE;
            }
            or9.X();
            return;
        }
        kg8.s("HdrImageRendererCompatLHDR", 3, null, new or9.e(or9), 4);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        int i = this.f4439a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 3:
                Uri uri = ua1.f10714a;
                return "AtomAgent add Task error -- bean or context is null--" + ((imm) obj2) + "," + ((Context) obj);
            default:
                return EmptyFileFilter.a((EmptyFileFilter) obj2, (Path) obj);
        }
    }

    @Override // com.oplus.aiunit.vision.ld6.b
    public final void onAnimationEnd() {
        View view = (View) this.c;
        ViewGroup viewGroup = ((pe6) this.b).f;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    @Override // androidx.window.extensions.core.util.function.Predicate
    public final boolean test(Object obj) {
        return EmbeddingAdapter.translateSplitPlaceholderRule$lambda$11((SplitPlaceholderRule) this.b, (Context) this.c, (WindowMetrics) obj);
    }
}
