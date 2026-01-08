package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.arch.core.util.Function;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.tbl.exoplayer2.extractor.BinarySearchSeeker;
import com.oplus.tbl.exoplayer2.extractor.FlacStreamMetadata;
import java.net.URL;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.input.UncheckedBufferedReader;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class wnk implements ListenerSet.Event, Function, n2l.a, COUISegmentButtonLayout.OnSelectedSegmentChangeListener, BinarySearchSeeker.SeekTimestampConverter, IOSupplier, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11789a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wnk(Object obj, int i) {
        this.f11789a = i;
        this.b = obj;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        int i = this.f11789a;
        Object obj2 = this.b;
        switch (i) {
            case 1:
                return RoomDatabase.b((RoomDatabase) obj2, (SupportSQLiteDatabase) obj);
            default:
                return UncheckedBufferedReader.n((UncheckedBufferedReader) obj2, (char[]) obj);
        }
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        wwh wwh = (wwh) this.b;
        Intrinsics.checkNotNullParameter(wwh, "this$0");
        new a7l.a((Object) wwh.e, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return ((URL) this.b).openStream();
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.s((SimpleBasePlayer.State) this.b, (Player.Listener) obj);
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.OnSelectedSegmentChangeListener
    public final void onSelectedSegmentChange(int i, int i2, float f) {
        boolean z;
        brj brj = (brj) this.b;
        Intrinsics.checkNotNullParameter(brj, "this$0");
        kg8.c("SelectResolutionDialog", 3, new grj(i, i2, f));
        COUISegmentButtonLayout.OnSelectedSegmentChangeListener onSelectedSegmentChangeListener = brj.c;
        if (onSelectedSegmentChangeListener != null) {
            onSelectedSegmentChangeListener.onSelectedSegmentChange(i, i2, f);
        }
        if (((float) i2) == f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            VideoEditorTrackerHelper.b("703", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
    public final long timeUsToTargetTime(long j) {
        return ((FlacStreamMetadata) this.b).getSampleNumber(j);
    }
}
