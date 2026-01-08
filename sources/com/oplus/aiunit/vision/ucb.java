package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.olive_editor.OLiveCreator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes9.dex */
public final class ucb implements OLiveCreator {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10750a;
    public final String b;
    public byte[] c;
    public final Lazy d = LazyKt.lazy(new a(this));

    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<xcb> {
        public final /* synthetic */ ucb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ucb ucb) {
            super(0);
            this.this$0 = ucb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xcb invoke() {
            ucb ucb = this.this$0;
            return new xcb(ucb.f10750a, ucb.b);
        }
    }

    public ucb(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "path");
        this.f10750a = context;
        this.b = str;
    }

    public final xcb a() {
        return (xcb) this.d.getValue();
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00d1  */
    @Override // com.oplus.gallery.olive_editor.OLiveCreator
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int setVideoData(java.io.InputStream r21, long r22, java.lang.String r24, java.lang.String r25) {
        /*
        // Method dump skipped, instructions count: 1157
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ucb.setVideoData(java.io.InputStream, long, java.lang.String, java.lang.String):int");
    }

    @Override // com.oplus.gallery.olive_editor.OLiveCreator
    public final boolean writeMpfData(bad bad) {
        Intrinsics.checkNotNullParameter(bad, "mpfInfo");
        return a().g(bad);
    }

    @Override // com.oplus.gallery.olive_editor.OLiveCreator
    public final boolean writeXmpData(yvh yvh) {
        Intrinsics.checkNotNullParameter(yvh, "primaryXmpInfo");
        return a().h(yvh);
    }
}
