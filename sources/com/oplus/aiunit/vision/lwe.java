package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.photo_page.ui.NotifyJumpToRecyclerFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class lwe implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6946a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lwe(Object obj, int i) {
        this.f6946a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f6946a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                mwe.a aVar = (mwe.a) obj;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            case 1:
                i1h i1h = (i1h) obj;
                Intrinsics.checkNotNullParameter(i1h, "this$0");
                jve jve = i1h.o;
                if (jve != null) {
                    jve.c = true;
                }
                i1h.cancel();
                return;
            case 2:
                Activity activity = (Activity) obj;
                do3 do3 = do3.f3355a;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                do3.i(activity);
                return;
            default:
                NotifyJumpToRecyclerFragment notifyJumpToRecyclerFragment = (NotifyJumpToRecyclerFragment) obj;
                int i3 = NotifyJumpToRecyclerFragment.E;
                Intrinsics.checkNotNullParameter(notifyJumpToRecyclerFragment, "this$0");
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(notifyJumpToRecyclerFragment), tfj.b(Dispatchers.INSTANCE), null, new mmd(notifyJumpToRecyclerFragment, null), 2, null);
                return;
        }
    }
}
