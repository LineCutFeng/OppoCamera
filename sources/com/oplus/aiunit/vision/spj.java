package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SecurityViewModel.kt */
/* loaded from: classes10.dex */
public final class spj extends Lambda implements Function3<Integer, Map<fue, ? extends Uri>, Boolean, Unit> {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ rpj this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public spj(BaseActivity baseActivity, rpj rpj) {
        super(3);
        this.$activity = baseActivity;
        this.this$0 = rpj;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Map<fue, ? extends Uri> map, Boolean bool) {
        invoke(num.intValue(), map, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, Map<fue, ? extends Uri> map, boolean z) {
        if (!this.$activity.isFinishing() && !this.$activity.isDestroyed()) {
            ShareInnerViewModel shareInnerViewModel = this.this$0.f9568a;
            BaseActivity baseActivity = this.$activity;
            shareInnerViewModel.getClass();
            Intrinsics.checkNotNullParameter(baseActivity, "activity");
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(shareInnerViewModel), tfj.f(Dispatchers.INSTANCE), null, new r7k(z, map, shareInnerViewModel, baseActivity, null), 2, null);
        }
    }
}
