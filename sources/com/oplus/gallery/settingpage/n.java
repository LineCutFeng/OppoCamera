package com.oplus.gallery.settingpage;

import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.settingpage.PrivacyInfoCollectDetailActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PrivacyInfoCollectDetailActivity.kt */
/* loaded from: classes10.dex */
public final class n extends Lambda implements Function2<Integer, PopupListItem, Unit> {
    final /* synthetic */ COUIPreferenceCategory $keyCollectInformationIntroduce;
    final /* synthetic */ String $keyId;
    final /* synthetic */ Ref.ObjectRef<String> $textInRight;
    final /* synthetic */ PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n(Ref.ObjectRef<String> objectRef, COUIPreferenceCategory cOUIPreferenceCategory, PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment collectPersonInfoDetailFragment, String str) {
        super(2);
        this.$textInRight = objectRef;
        this.$keyCollectInformationIntroduce = cOUIPreferenceCategory;
        this.this$0 = collectPersonInfoDetailFragment;
        this.$keyId = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, PopupListItem popupListItem) {
        invoke(num.intValue(), popupListItem);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [T, java.lang.String] */
    public final void invoke(int i, PopupListItem popupListItem) {
        Intrinsics.checkNotNullParameter(popupListItem, MapController.ITEM_LAYER_TAG);
        this.$textInRight.element = popupListItem.getTitle();
        this.$keyCollectInformationIntroduce.setTextInRight(this.$textInRight.element);
        PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment collectPersonInfoDetailFragment = this.this$0;
        String str = this.$keyId;
        int i2 = PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment.j;
        collectPersonInfoDetailFragment.h = i;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new m(i, str, collectPersonInfoDetailFragment, null), 2, null);
        COUIPopupListWindow cOUIPopupListWindow = this.this$0.g;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.dismiss();
        }
    }
}
