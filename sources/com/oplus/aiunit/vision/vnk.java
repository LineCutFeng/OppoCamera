package com.oplus.aiunit.vision;

import androidx.arch.core.util.Function;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentKt;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.statement.COUIIndividualStatementDialog;
import com.oplus.aiunit.vision.nb6;
import com.oplus.gallery.business_lib.ui.dialog.SpringFestivalWatermarkGuidePanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.oplus.gallery.videoeditorpage.video.business.track.view.VideoLabelType;
import com.oplus.gallery.videoeditorpage.video.business.track.view.a;
import com.oplus.gallery.videoeditorpage.video.business.track.view.d;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriConsumer;
import org.apache.commons.io.input.UncheckedBufferedReader;
import org.apache.commons.io.output.UncheckedFilterWriter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class vnk implements ListenerSet.Event, Function, COUICheckBox.OnStateChangeListener, PanelDialog.d, nb6.b, a.AbstractC1045a, IOSupplier, IOTriConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f11350a;

    public /* synthetic */ vnk(Object obj) {
        this.f11350a = obj;
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog.d
    public final void a() {
        SpringFestivalWatermarkGuidePanelDialog springFestivalWatermarkGuidePanelDialog = (SpringFestivalWatermarkGuidePanelDialog) this.f11350a;
        int i = SpringFestivalWatermarkGuidePanelDialog.s;
        Intrinsics.checkNotNullParameter(springFestivalWatermarkGuidePanelDialog, "this$0");
        String str = springFestivalWatermarkGuidePanelDialog.r;
        if (str == null) {
            str = "";
        }
        FragmentKt.setFragmentResult(springFestivalWatermarkGuidePanelDialog, str, BundleKt.bundleOf(TuplesKt.to(FontsContractCompat.Columns.RESULT_CODE, -1)));
        springFestivalWatermarkGuidePanelDialog.dismiss();
    }

    @Override // org.apache.commons.io.function.IOTriConsumer
    public final void accept(Object obj, Object obj2, Object obj3) {
        UncheckedFilterWriter.c((UncheckedFilterWriter) this.f11350a, (String) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        return RoomDatabase.a((RoomDatabase) this.f11350a, (SupportSQLiteDatabase) obj);
    }

    public final void b(VideoLabelType videoLabelType, d dVar) {
        boolean z;
        boolean z2;
        TrackLayout trackLayout = (TrackLayout) this.f11350a;
        HashMap<VideoLabelType, d> hashMap = trackLayout.b;
        boolean z3 = true;
        if (hashMap.get(videoLabelType) != null) {
            z = true;
        } else {
            z = false;
        }
        if (dVar != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            z3 = false;
        }
        hashMap.put(videoLabelType, dVar);
        if (z3) {
            trackLayout.postInvalidate();
        }
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return UncheckedBufferedReader.t0((UncheckedBufferedReader) this.f11350a);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$41((SimpleBasePlayer.State) this.f11350a, (Player.Listener) obj);
    }

    @Override // com.coui.appcompat.checkbox.COUICheckBox.OnStateChangeListener
    public final void onStateChanged(COUICheckBox cOUICheckBox, int i) {
        COUIIndividualStatementDialog.e((COUIIndividualStatementDialog) this.f11350a, cOUICheckBox, i);
    }
}
