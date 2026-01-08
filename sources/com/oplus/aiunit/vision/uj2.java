package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.statement.COUICheckBoxItemView;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment;
import com.oplus.gallery.sharepage.SendMediaFragment;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class uj2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10831a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uj2(Object obj, int i) {
        this.f10831a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Function0<Unit> function0;
        int i = this.f10831a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUICheckBoxItemView.a((COUICheckBoxItemView) obj, view);
                return;
            case 1:
                PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = (PersonPetAlbumSetHeaderView) obj;
                int i2 = PersonPetAlbumSetHeaderView.s;
                Intrinsics.checkNotNullParameter(personPetAlbumSetHeaderView, "this$0");
                if (!personPetAlbumSetHeaderView.b && (function0 = personPetAlbumSetHeaderView.q) != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 2:
                AIGraffitiSection aIGraffitiSection = (AIGraffitiSection) obj;
                doj doj = AIGraffitiSection.e0;
                Intrinsics.checkNotNullParameter(aIGraffitiSection, "this$0");
                if (!e8k.g()) {
                    aIGraffitiSection.K0();
                    return;
                }
                return;
            case 3:
                COUICheckBox cOUICheckBox = (COUICheckBox) obj;
                cOUICheckBox.setChecked(!cOUICheckBox.isChecked());
                return;
            case 4:
                BaseSharedAlbumTabListFragment baseSharedAlbumTabListFragment = (BaseSharedAlbumTabListFragment) obj;
                int i3 = BaseSharedAlbumTabListFragment.T;
                Intrinsics.checkNotNullParameter(baseSharedAlbumTabListFragment, "this$0");
                if (bc3.a()) {
                    baseSharedAlbumTabListFragment.S2(102);
                    return;
                }
                return;
            case 5:
                fwj.a((SendMediaFragment) obj, view);
                return;
            default:
                rae rae = ((TrackLayout) obj).m;
                if (rae != null) {
                    rae.q();
                    VideoEditorTrackerHelper.b("112", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                    return;
                }
                return;
        }
    }
}
