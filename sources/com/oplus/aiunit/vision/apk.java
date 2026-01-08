package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelKt;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.oplus.gallery.photo_page.ui.section.brighten.a;
import com.oplus.gallery.videoeditorpage.video.business.caption.CaptionInputDialogFragment;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class apk implements ListenerSet.IterationFinishedEvent, v4a, TabLayoutMediator.TabConfigurationStrategy {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f2022a;

    public /* synthetic */ apk(Object obj) {
        this.f2022a = obj;
    }

    @Override // com.oplus.aiunit.vision.v4a
    public final void a(boolean z) {
        a aVar = (a) this.f2022a;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        if (!z) {
            kg8.s("PhotoBrightenPreviewRelay", 3, null, q7f.INSTANCE, 4);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(aVar.b), Dispatchers.getMain().getImmediate(), null, new r7f(aVar, null), 2, null);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public final void invoke(Object obj, FlagSet flagSet) {
        ((SimpleBasePlayer) this.f2022a).lambda$new$0((Player.Listener) obj, flagSet);
    }

    @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
    public final void onConfigureTab(TabLayout.Tab tab, int i) {
        CaptionInputDialogFragment captionInputDialogFragment = (CaptionInputDialogFragment) this.f2022a;
        int i2 = CaptionInputDialogFragment.B;
        Intrinsics.checkNotNullParameter(captionInputDialogFragment, "this$0");
        Intrinsics.checkNotNullParameter(tab, "tab");
        tab.setText(captionInputDialogFragment.getResources().getString(((PageType) CollectionsKt.mutableListOf(PageType.PAGE_TYPE_STYLE, PageType.PAGE_TYPE_FONT, PageType.PAGE_TYPE_TEXT, PageType.PAGE_TYPE_STROKE, PageType.PAGE_TYPE_SHADOW, PageType.PAGE_TYPE_BACKGROUND).get(i)).getResId()));
    }
}
