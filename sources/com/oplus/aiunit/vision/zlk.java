package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.statement.COUIIndividualStatementDialog;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.gallery.settingpage.InformationShareWithFunctionDetailActivity;
import com.oplus.gallery.sharepage.SendMediaFragment;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class zlk implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13050a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zlk(Object obj, int i) {
        this.f13050a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f13050a;
        Object obj = this.b;
        switch (i) {
            case 0:
                dmk dmk = (dmk) obj;
                Intrinsics.checkNotNullParameter(dmk, "this$0");
                Function1<? super Integer, Unit> function1 = dmk.m;
                if (function1 != null) {
                    function1.invoke(0);
                    return;
                }
                return;
            case 1:
                COUIIndividualStatementDialog.initView$lambda$3$lambda$2((COUIIndividualStatementDialog) obj, view);
                return;
            case 2:
                tki tki = (tki) obj;
                Intrinsics.checkNotNullParameter(tki, "this$0");
                tki.b.a();
                return;
            case 3:
                PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = (PersonPetAlbumSetHeaderView) obj;
                int i2 = PersonPetAlbumSetHeaderView.s;
                Intrinsics.checkNotNullParameter(personPetAlbumSetHeaderView, "this$0");
                Function0<Unit> function0 = personPetAlbumSetHeaderView.r;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 4:
                AIGraffitiSection aIGraffitiSection = (AIGraffitiSection) obj;
                doj doj = AIGraffitiSection.e0;
                Intrinsics.checkNotNullParameter(aIGraffitiSection, "this$0");
                if (!e8k.g()) {
                    han.e(aIGraffitiSection.j, "NotificationVM/NotificationAction", new wv(new yc(aIGraffitiSection)));
                    return;
                }
                return;
            case 5:
                InformationShareWithFunctionDetailActivity informationShareWithFunctionDetailActivity = (InformationShareWithFunctionDetailActivity) obj;
                int i3 = InformationShareWithFunctionDetailActivity.B;
                Intrinsics.checkNotNullParameter(informationShareWithFunctionDetailActivity, "this$0");
                informationShareWithFunctionDetailActivity.a0();
                return;
            case 6:
                fwj.b((SendMediaFragment) obj, view);
                return;
            default:
                TrackLayout trackLayout = (TrackLayout) obj;
                rae rae = trackLayout.m;
                if (rae != null) {
                    rae.a(!view.isSelected());
                }
                trackLayout.post(new cnm(trackLayout, !view.isSelected()));
                VideoEditorTrackerHelper.b("110", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                return;
        }
    }
}
