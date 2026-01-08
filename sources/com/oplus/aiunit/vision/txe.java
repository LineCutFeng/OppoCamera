package com.oplus.aiunit.vision;

import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.prk;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment;
import com.oplus.gallery.explorepage.person.PersonDetailHeaderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonDetailAlbumFragment.kt */
/* loaded from: classes8.dex */
public final class txe extends Lambda implements Function1<AlbumViewData, Unit> {
    final /* synthetic */ PersonDetailHeaderView $this_apply;
    final /* synthetic */ PersonDetailAlbumFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public txe(PersonDetailAlbumFragment personDetailAlbumFragment, PersonDetailHeaderView personDetailHeaderView) {
        super(1);
        this.this$0 = personDetailAlbumFragment;
        this.$this_apply = personDetailHeaderView;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AlbumViewData albumViewData) {
        invoke(albumViewData);
        return Unit.INSTANCE;
    }

    public final void invoke(AlbumViewData albumViewData) {
        prk prk;
        String str;
        AlbumViewData albumViewData2;
        Intrinsics.checkNotNullParameter(albumViewData, "it");
        PersonDetailAlbumFragment personDetailAlbumFragment = this.this$0;
        personDetailAlbumFragment.r1 = true;
        FragmentActivity activity = personDetailAlbumFragment.getActivity();
        if (activity != null) {
            PersonDetailHeaderView personDetailHeaderView = this.$this_apply;
            PersonDetailAlbumFragment personDetailAlbumFragment2 = this.this$0;
            prk.a aVar = new prk.a();
            Intrinsics.checkNotNullParameter(activity, "context");
            aVar.b = activity;
            aVar.d(personDetailHeaderView.getResources().getString(R$string.base_face_cover_name));
            Resources resources = personDetailHeaderView.getResources();
            int i = R$string.main_face_edit_hint;
            aVar.c(resources.getString(i));
            aVar.f = Integer.valueOf(i);
            aVar.g = Integer.valueOf(R$string.main_create_face_invalid_string);
            aVar.f8660a = personDetailAlbumFragment2.v1;
            PersonDetailHeaderView personDetailHeaderView2 = personDetailAlbumFragment2.q1;
            if (personDetailHeaderView2 == null || (albumViewData2 = personDetailHeaderView2.getAlbumViewData()) == null || (str = albumViewData2.getTitle()) == null) {
                str = "";
            }
            aVar.b(str);
            prk = aVar.a();
        } else {
            prk = null;
        }
        personDetailAlbumFragment.s1 = prk;
        prk prk2 = this.this$0.s1;
        if (prk2 != null) {
            prk2.c();
        }
    }
}
