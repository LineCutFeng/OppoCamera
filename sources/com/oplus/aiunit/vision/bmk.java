package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.RelativeLayout;
import com.coui.appcompat.statement.COUIIndividualStatementDialog;
import com.oplus.aiunit.vision.fm6;
import com.oplus.aiunit.vision.q6d;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsAlbumSetCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import java.util.function.IntConsumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class bmk implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2433a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bmk(Object obj, int i) {
        this.f2433a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Function0<Unit> function0;
        int i;
        int i2;
        int i3;
        int i4 = this.f2433a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                dmk dmk = (dmk) obj;
                Intrinsics.checkNotNullParameter(dmk, "this$0");
                if (!e8k.g() && (function0 = dmk.l) != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 1:
                COUIIndividualStatementDialog.initView$lambda$7((COUIIndividualStatementDialog) obj, view);
                return;
            case 2:
                PhotoDetailsAlbumSetCardView photoDetailsAlbumSetCardView = (PhotoDetailsAlbumSetCardView) obj;
                int i5 = PhotoDetailsAlbumSetCardView.m;
                Intrinsics.checkNotNullParameter(photoDetailsAlbumSetCardView, "this$0");
                PhotoDetailsBaseCardView.a onCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease = photoDetailsAlbumSetCardView.getOnCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease();
                if (onCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease != null) {
                    onCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease.onClick();
                    return;
                }
                return;
            case 3:
                fm6 fm6 = (fm6) obj;
                if (fm6.R) {
                    fm6.R = false;
                    fm6.G0();
                    fm6.d dVar = fm6.W;
                    if (dVar != null) {
                        ((q6d.b) dVar).a(1);
                    }
                    fm6.H0();
                    if (fm6.P == null) {
                        kg8.K("EditorMosaicUIController", "[hidePrivacyBtnWithAnimation]mPrivacyMosaicBtn can't be null", null);
                        return;
                    }
                    RelativeLayout relativeLayout = (RelativeLayout) fm6.g.findViewById(R$id.toolbar_layout);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) fm6.a0.getLayoutParams();
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) fm6.P.getLayoutParams();
                    if (fm6.g0) {
                        i = layoutParams2.topMargin;
                    } else {
                        i = layoutParams2.getMarginStart();
                    }
                    int itemSpacing = fm6.o.getItemSpacing();
                    if (fm6.g0) {
                        i2 = fm6.o.getItemHeight();
                    } else {
                        i2 = fm6.o.getItemWidth();
                    }
                    int i6 = i2 + itemSpacing;
                    boolean z = fm6.g0;
                    int i7 = fm6.X;
                    if (z) {
                        i3 = Math.min(i + i6, layoutParams3.topMargin + i7);
                    } else {
                        i3 = Math.min(i + i6, layoutParams3.getMarginStart() + i7);
                    }
                    fm6.K0();
                    fm6.R0(i3, 0, false, new IntConsumer(layoutParams, relativeLayout) { // from class: com.oplus.aiunit.vision.yl6
                        public final /* synthetic */ RelativeLayout.LayoutParams b;
                        public final /* synthetic */ RelativeLayout c;

                        {
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // java.util.function.IntConsumer
                        public final void accept(int i8) {
                            boolean z2 = fm6.this.g0;
                            RelativeLayout.LayoutParams layoutParams4 = this.b;
                            if (z2) {
                                layoutParams4.topMargin = i8;
                            } else {
                                layoutParams4.setMarginStart(i8);
                            }
                            this.c.requestLayout();
                        }
                    }, null);
                    return;
                }
                return;
            default:
                rae rae = ((TrackLayout) obj).m;
                if (rae != null) {
                    rae.b();
                    VideoEditorTrackerHelper.b("109", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                    return;
                }
                return;
        }
    }
}
