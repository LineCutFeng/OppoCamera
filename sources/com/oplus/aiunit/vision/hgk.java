package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTimelineFragment.kt */
/* loaded from: classes10.dex */
public final class hgk extends Lambda implements Function1<SharedAlbumResponse, Unit> {
    final /* synthetic */ SharedAlbumTimelineFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hgk(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
        super(1);
        this.this$0 = sharedAlbumTimelineFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SharedAlbumResponse sharedAlbumResponse) {
        invoke(sharedAlbumResponse);
        return Unit.INSTANCE;
    }

    public final void invoke(SharedAlbumResponse sharedAlbumResponse) {
        SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.this$0;
        int i = SharedAlbumTimelineFragment.y1;
        TemplateFragment.a aVar = sharedAlbumTimelineFragment.T;
        if (aVar != null) {
            aVar.setTitle(sharedAlbumTimelineFragment.Q4().K());
        }
        FragmentActivity activity = this.this$0.getActivity();
        if (activity != null) {
            activity.invalidateOptionsMenu();
        }
        if (!sharedAlbumResponse.isFamilyAtlas()) {
            this.this$0.O4().i = sharedAlbumResponse;
            this.this$0.O4().I();
        }
        SharedAlbumTimelineFragment sharedAlbumTimelineFragment2 = this.this$0;
        Bundle arguments = sharedAlbumTimelineFragment2.getArguments();
        if (arguments != null) {
            int i2 = 0;
            if (arguments.containsKey("media-uri-list")) {
                ArrayList parcelableArrayList = arguments.getParcelableArrayList("media-uri-list");
                StringBuilder sb = new StringBuilder("onCreate uriList ");
                if (parcelableArrayList != null) {
                    i2 = parcelableArrayList.size();
                }
                sb.append(i2);
                kg8.e("SharedAlbumTimelineFragment", sb.toString(), null);
                SharedAlbumTimelineViewModel Q4 = sharedAlbumTimelineFragment2.Q4();
                List emptyList = CollectionsKt.emptyList();
                List list = parcelableArrayList;
                if (parcelableArrayList == null) {
                    list = CollectionsKt.emptyList();
                }
                Q4.F(emptyList, list, "send_to");
            } else if (arguments.containsKey("bundle_shared_album_selected_path")) {
                ArrayList<String> stringArrayList = arguments.getStringArrayList("bundle_shared_album_selected_path");
                StringBuilder sb2 = new StringBuilder("onCreate pathList ");
                if (stringArrayList != null) {
                    i2 = stringArrayList.size();
                }
                sb2.append(i2);
                kg8.e("SharedAlbumTimelineFragment", sb2.toString(), null);
                SharedAlbumTimelineViewModel Q42 = sharedAlbumTimelineFragment2.Q4();
                Collection collection = stringArrayList;
                if (stringArrayList == null) {
                    collection = CollectionsKt.emptyList();
                }
                Q42.F(collection, CollectionsKt.emptyList(), "new_created");
            } else {
                sharedAlbumTimelineFragment2.Q4().H();
            }
        }
    }
}
