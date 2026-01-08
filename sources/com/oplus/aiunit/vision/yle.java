package com.oplus.aiunit.vision;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.hs6;
import com.oplus.aiunit.vision.jle;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSSaveResultCode;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import com.oplus.gallery.timelinepage.TimelineTabViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.apache.commons.io.function.IOTriFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class yle implements haa, MediaStoreScannerHelper.c, hs6.a, fel.a, x4m, IOTriFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f12603a;

    public /* synthetic */ yle(Object obj) {
        this.f12603a = obj;
    }

    @Override // com.oplus.aiunit.vision.x4m
    public final List a() {
        String str;
        a aVar;
        TimelineTabViewModel timelineTabViewModel = (TimelineTabViewModel) this.f12603a;
        int i = TimelineTabViewModel.g0;
        Intrinsics.checkNotNullParameter(timelineTabViewModel, "this$0");
        e eVar = timelineTabViewModel.p;
        if (eVar == null || (aVar = eVar.e) == null) {
            str = null;
        } else {
            str = aVar.f13679a.f12011a;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -947784899:
                    if (str.equals("PICKED_DAY")) {
                        return CollectionsKt.listOf((Object[]) new String[]{"PICKED_DAY", "DAY", "PICKED_YEAR"});
                    }
                    break;
                case -304379175:
                    if (str.equals("DAY_MORE_COL")) {
                        return CollectionsKt.listOf((Object[]) new String[]{"DAY_MORE_COL", "MONTH", "YEAR"});
                    }
                    break;
                case -279500319:
                    if (str.equals("PICKED_MONTH")) {
                        return CollectionsKt.listOf((Object[]) new String[]{"PICKED_MONTH", "PICKED_DAY", "DAY"});
                    }
                    break;
                case 67452:
                    if (str.equals("DAY")) {
                        return CollectionsKt.listOf((Object[]) new String[]{"DAY", "MONTH", "YEAR"});
                    }
                    break;
                case 2719805:
                    if (str.equals("YEAR")) {
                        return CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH", "DAY"});
                    }
                    break;
                case 73542240:
                    if (str.equals("MONTH")) {
                        return CollectionsKt.listOf((Object[]) new String[]{"MONTH", "DAY", "YEAR"});
                    }
                    break;
                case 684067996:
                    if (str.equals("PICKED_YEAR")) {
                        return CollectionsKt.listOf((Object[]) new String[]{"PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY", "DAY"});
                    }
                    break;
                case 2004234013:
                    if (str.equals("DAY_LESS_COL")) {
                        return CollectionsKt.listOf((Object[]) new String[]{"DAY_LESS_COL", "MONTH", "YEAR"});
                    }
                    break;
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return ((Appendable) this.f12603a).append((CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        Activity activity = (Activity) this.f12603a;
        Intrinsics.checkNotNullParameter(activity, "$activity");
        new a7l.a((Object) activity, new Bundle(), new pkh("router://setting/third_party_info_sharing"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.m6.invoke$lambda$0((jle) this.f12603a);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.aiunit.vision.rrb, T] */
    @Override // com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper.c
    public final void onScanCompleted(String str, Uri uri) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) this.f12603a;
        Lazy<String> lazy = b.D;
        Intrinsics.checkNotNullParameter(objectRef, "$result");
        if (uri != null) {
            objectRef.element = new rrb(LnSSaveResultCode.SAVE_SUCCESS, uri);
        }
    }
}
