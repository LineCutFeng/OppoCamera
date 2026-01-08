package com.oplus.aiunit.vision;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MemoriesDetailsFragment.kt */
/* loaded from: classes8.dex */
public final class rtc extends Lambda implements Function1<Intent, Unit> {
    final /* synthetic */ FragmentActivity $it;
    final /* synthetic */ AlbumViewData $viewDataIt;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rtc(FragmentActivity fragmentActivity, AlbumViewData albumViewData) {
        super(1);
        this.$it = fragmentActivity;
        this.$viewDataIt = albumViewData;
    }

    public final void invoke(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        FragmentActivity fragmentActivity = this.$it;
        AlbumViewData albumViewData = this.$viewDataIt;
        intent.setAction("oplus.intent.action.view.memories");
        intent.setPackage(fragmentActivity.getPackageName());
        intent.putExtra("key_should_finish_activity", true);
        String str = fue.b(albumViewData.getId()).b;
        Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
        intent.putExtra("key_memories_set_id", Integer.parseInt(str));
        intent.putExtra("key_memories_title", albumViewData.getTitle());
        intent.putExtra("key_memories_sub_title", albumViewData.getSubTitle());
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }
}
