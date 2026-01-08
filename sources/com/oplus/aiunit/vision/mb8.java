package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.editor.EditingState;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameRenderingRequest.kt */
/* loaded from: classes9.dex */
public final class mb8 implements waa {

    /* renamed from: a  reason: collision with root package name */
    public final fhm f7105a;
    public final int b;
    public final String c;
    public final List<qnm> d;
    public final EditingState e;
    public final /* synthetic */ lb8 f;

    /* compiled from: FrameRenderingRequest.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public fhm f7106a;
        public int b;
        public waa d;
        public String c = "";
        public EditingState e = EditingState.PREVIEWING;
        public final ArrayList f = new ArrayList();
    }

    public mb8(fhm fhm, int i, String str, ArrayList arrayList, EditingState editingState, waa waa) {
        Intrinsics.checkNotNullParameter(fhm, "sampleTimestamp");
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        Intrinsics.checkNotNullParameter(arrayList, "trackRenderingRequests");
        Intrinsics.checkNotNullParameter(editingState, "state");
        this.f7105a = fhm;
        this.b = i;
        this.c = str;
        this.d = arrayList;
        this.e = editingState;
        this.f = new lb8(waa);
    }

    @Override // com.oplus.aiunit.vision.waa
    public final void G0(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMessage");
        this.f.G0(i, str);
    }

    @Override // com.oplus.aiunit.vision.waa
    public final void X(String str) {
        Intrinsics.checkNotNullParameter(str, "cause");
        this.f.X(str);
    }

    @Override // com.oplus.aiunit.vision.waa
    public final void n() {
        this.f.n();
    }
}
